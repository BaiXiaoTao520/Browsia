#!/usr/bin/env bash
# AppShare OAuth 手动发版脚本（仅维护者手动运行，不会由 Gradle 构建自动触发）
#
# 环境变量：
#   APPSHARE_APP_ID        必填，AppShare AppId（GitHub Actions 中来自手动运行输入）
#   APPSHARE_APP_KEY       必填，AppShare AppKey / Secret（GitHub Actions 中来自手动运行输入）
#   APPSHARE_APK           必填，要上传的 APK 路径
#   APPSHARE_VERSION_CODE  必填，versionCode
#   APPSHARE_VERSION_NAME  必填，versionName
#   APPSHARE_UPDATE_LOG    可选，更新说明
#   APPSHARE_TYPE          可选，默认 1
#   APPSHARE_SOURCE        可选，来源（≤512 字符；type=2 测试版必填，GitHub Actions 中来自手动运行输入）
#   说明：不使用三方网盘链接与提取码，link 固定传空字符串，password 不传。
#   APPSHARE_REUSE         可选，默认 true；上传地址为空时是否复用已有上传记录
#   APPSHARE_BASE_URL      可选，默认 https://app.sharess.cn
#
# 用法：
#   APPSHARE_APP_ID=... APPSHARE_APP_KEY=... APPSHARE_APK=app-release.apk \
#   APPSHARE_VERSION_CODE=146 APPSHARE_VERSION_NAME=17.0.5 \
#   APPSHARE_UPDATE_LOG="更新说明" ./scripts/appshare_publish.sh
#
# 检查更新：
#   APPSHARE_APP_ID=... APPSHARE_APP_KEY=... ./scripts/appshare_publish.sh check 146 [type]

set -euo pipefail

BASE_URL="${APPSHARE_BASE_URL:-https://app.sharess.cn}"
APP_ID="${APPSHARE_APP_ID:-}"
APP_KEY="${APPSHARE_APP_KEY:-}"
TYPE="${APPSHARE_TYPE:-1}"

die() { echo "错误：$*" >&2; exit 1; }

md5_str() {
  if command -v md5sum >/dev/null 2>&1; then
    printf '%s' "$1" | md5sum | awk '{print $1}'
  elif command -v md5 >/dev/null 2>&1; then
    printf '%s' "$1" | md5 | awk '{print $NF}'
  else
    die "未找到 md5sum/md5 命令"
  fi
}

json_get() {
  local json="$1"; shift
  local key value
  for key in "$@"; do
    value=$(printf '%s' "$json" | jq -r --arg k "$key" '
      if type == "object" then
        (.[$k] // (.data? | if type == "object" then .[$k] else null end) // empty)
      else empty end
    ' 2>/dev/null || true)
    if [ -n "$value" ] && [ "$value" != "null" ]; then
      printf '%s' "$value"
      return 0
    fi
  done
  return 0
}

check_update() {
  local version_code="$1" type="$2"
  local sign resp
  sign=$(md5_str "${APP_ID}${version_code}${type}${APP_KEY}")
  resp=$(curl -sS --fail-with-body -G "${BASE_URL}/oauth/v1/checkUpdate" \
    --data-urlencode "appId=${APP_ID}" \
    --data-urlencode "versionCode=${version_code}" \
    --data-urlencode "type=${type}" \
    --data-urlencode "sign=${sign}")
  printf '%s\n' "$resp"
}

if [ "${1:-}" = "check" ]; then
  [ -n "$APP_ID" ] || die "缺少 APPSHARE_APP_ID"
  [ -n "$APP_KEY" ] || die "缺少 APPSHARE_APP_KEY"
  [ $# -ge 2 ] || die "用法：$0 check <versionCode> [type]"
  check_update "$2" "${3:-$TYPE}"
  exit 0
fi

APK="${APPSHARE_APK:-}"
VERSION_CODE="${APPSHARE_VERSION_CODE:-}"
VERSION_NAME="${APPSHARE_VERSION_NAME:-}"
UPDATE_LOG="${APPSHARE_UPDATE_LOG:-}"
SOURCE="${APPSHARE_SOURCE:-}"
REUSE="${APPSHARE_REUSE:-true}"
# 不使用三方网盘与提取码：link 固定传空字符串，password 不发送

[ -n "$APP_ID" ] || die "缺少 APPSHARE_APP_ID"
[ -n "$APP_KEY" ] || die "缺少 APPSHARE_APP_KEY"
[ -n "$APK" ] && [ -f "$APK" ] || die "APK 文件不存在：${APK:-未指定}"
[ -n "$VERSION_CODE" ] || die "缺少 APPSHARE_VERSION_CODE"
[ -n "$VERSION_NAME" ] || die "缺少 APPSHARE_VERSION_NAME"
command -v curl >/dev/null 2>&1 || die "未找到 curl"
command -v jq >/dev/null 2>&1 || die "未找到 jq"

APK_NAME="$(basename "$APK")"
# 大文件使用 md5sum 直接计算，避免把 APK 内容放入命令行参数
if command -v md5sum >/dev/null 2>&1; then
  FILE_SIGN=$(md5sum "$APK" | awk '{print $1}')
elif command -v md5 >/dev/null 2>&1; then
  FILE_SIGN=$(md5 "$APK" | awk '{print $NF}')
else
  die "未找到 md5sum/md5 命令"
fi
BYTE_SIZE=$(wc -c < "$APK" | tr -d '[:space:]')

echo "==> 申请上传：${APK_NAME} (${BYTE_SIZE} bytes, md5=${FILE_SIGN})"
UPLOAD_SIGN=$(md5_str "${APP_ID}${APK_NAME}${FILE_SIGN}${APP_KEY}")
if ! UPLOAD_RESP=$(curl -sS --fail-with-body -G "${BASE_URL}/oauth/v1/generateUploadUrl" \
  --data-urlencode "appId=${APP_ID}" \
  --data-urlencode "name=${APK_NAME}" \
  --data-urlencode "fileSign=${FILE_SIGN}" \
  --data-urlencode "byteSize=${BYTE_SIZE}" \
  --data-urlencode "sign=${UPLOAD_SIGN}"); then
  die "generateUploadUrl 请求失败：${UPLOAD_RESP}"
fi

RECORD_ID=$(json_get "$UPLOAD_RESP" recordId id)
PRESIGN_URL=$(json_get "$UPLOAD_RESP" presignUrl uploadUrl url)
[ -n "$RECORD_ID" ] || die "generateUploadUrl 未返回 recordId：${UPLOAD_RESP}"
if [ -n "$PRESIGN_URL" ]; then
  # 兼容服务器返回 HTML 转义的 &amp;
  PRESIGN_URL="${PRESIGN_URL//&amp;/&}"
  echo "==> 上传 APK"
  PUT_BODY_FILE=$(mktemp)
  PUT_OK=0
  PUT_HTTP=""
  PUT_EXIT=1
  PUT_CT=""
  PUT_MODE=""
  # 优先按官方文档：Content-Type: application/octet-stream + 文件流上传；
  # 仅当存储端返回 SignatureDoesNotMatch 时，再尝试其他 Content-Type/上传方式，排除签名头不一致
  for variant in "application/octet-stream|file" "|file" "application/vnd.android.package-archive|file" "application/octet-stream|data"; do
    PUT_CT="${variant%%|*}"
    PUT_MODE="${variant##*|}"
    : > "$PUT_BODY_FILE"
    set +e
    PUT_ARGS=(-sS -X PUT "$PRESIGN_URL" -H 'Expect:' -o "$PUT_BODY_FILE" -w '%{http_code}')
    [ -n "$PUT_CT" ] && PUT_ARGS+=(-H "Content-Type: ${PUT_CT}")
    if [ "$PUT_MODE" = "file" ]; then
      PUT_ARGS+=(--upload-file "$APK")
    else
      PUT_ARGS+=(--data-binary @"$APK")
    fi
    PUT_HTTP=$(curl "${PUT_ARGS[@]}")
    PUT_EXIT=$?
    set -e
    if [ "$PUT_EXIT" -eq 0 ] && [ "${PUT_HTTP:-000}" -ge 200 ] && [ "${PUT_HTTP:-000}" -lt 300 ]; then
      PUT_OK=1
      echo "==> 上传完成（HTTP ${PUT_HTTP}，Content-Type=${PUT_CT:-未发送}，方式=${PUT_MODE}）"
      break
    fi
    if [ "$PUT_HTTP" = "403" ] && grep -q 'SignatureDoesNotMatch' "$PUT_BODY_FILE" 2>/dev/null; then
      continue
    fi
    break
  done
  PUT_BODY=$(head -c 2000 "$PUT_BODY_FILE" 2>/dev/null || true)
  rm -f "$PUT_BODY_FILE"
  if [ "$PUT_OK" -ne 1 ]; then
    echo "错误：APK 上传失败（curl exit=${PUT_EXIT}，HTTP=${PUT_HTTP:-无}）" >&2
    PRESIGN_BASE="${PRESIGN_URL%%\?*}"
    PRESIGN_QUERY=""
    if [[ "$PRESIGN_URL" == *\?* ]]; then
      PRESIGN_QUERY=$(printf '%s' "${PRESIGN_URL#*\?}" | tr '&' '\n' | sed 's/=.*//' | paste -sd, - 2>/dev/null || true)
    fi
    echo "预签名地址：${PRESIGN_BASE}（查询参数：${PRESIGN_QUERY:-无}）" >&2
    echo "X-Amz-SignedHeaders：$(printf '%s' "$PRESIGN_URL" | grep -oE 'X-Amz-SignedHeaders=[^&]*' | head -n 1 || true)" >&2
    [ -n "$PUT_BODY" ] && echo "响应内容：${PUT_BODY}" >&2
    exit 1
  fi
elif [ "$REUSE" = "true" ]; then
  echo "==> 未返回上传地址，按 reuse=true 跳过上传"
else
  die "generateUploadUrl 未返回 presignUrl：${UPLOAD_RESP}"
fi

echo "==> 发布版本 ${VERSION_NAME} (${VERSION_CODE})"
PUBLISH_SIGN=$(md5_str "${APP_ID}${RECORD_ID}${VERSION_CODE}${VERSION_NAME}${TYPE}${APP_KEY}")
if ! PUBLISH_RESP=$(curl -sS --fail-with-body -G "${BASE_URL}/oauth/v1/publishVersion" \
  --data-urlencode "appId=${APP_ID}" \
  --data-urlencode "recordId=${RECORD_ID}" \
  --data-urlencode "versionCode=${VERSION_CODE}" \
  --data-urlencode "versionName=${VERSION_NAME}" \
  --data-urlencode "type=${TYPE}" \
  --data-urlencode "updateLog=${UPDATE_LOG}" \
  --data-urlencode "link=" \
  --data-urlencode "source=${SOURCE}" \
  --data-urlencode "hideUploader=true" \
  --data-urlencode "sign=${PUBLISH_SIGN}"); then
  die "publishVersion 请求失败：${PUBLISH_RESP}"
fi
if ! jq -es '
  length == 1 and (.[0] |
    if type == "object" then
      (.code // (.data | objects | .code) // null) as $code |
      $code == 100 or $code == 0 or $code == "100" or $code == "0"
    else false end)
' >/dev/null 2>&1 <<< "$PUBLISH_RESP"; then
  die "发布失败：publishVersion 未返回有效的成功代码；响应：${PUBLISH_RESP}"
fi
echo "==> 发布请求已完成"
