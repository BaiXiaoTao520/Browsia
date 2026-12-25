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
#   APPSHARE_LINK          必填，下载直链（publishVersion 要求；GitHub Actions 中来自手动运行输入）
#   APPSHARE_PASSWORD      可选，三方网盘提取码（无则留空；GitHub Actions 中来自手动运行输入）
#   APPSHARE_REUSE         可选，默认 true；上传地址为空时是否复用已有上传记录
#   APPSHARE_BASE_URL      可选，默认 https://sharess.app（国际线路）
#
# 用法：
#   APPSHARE_APP_ID=... APPSHARE_APP_KEY=... APPSHARE_APK=app-release.apk \
#   APPSHARE_VERSION_CODE=146 APPSHARE_VERSION_NAME=17.0.5 \
#   APPSHARE_UPDATE_LOG="更新说明" ./scripts/appshare_publish.sh
#
# 检查更新：
#   APPSHARE_APP_ID=... APPSHARE_APP_KEY=... ./scripts/appshare_publish.sh check 146 [type]

set -euo pipefail

BASE_URL="${APPSHARE_BASE_URL:-https://sharess.app}"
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
LINK="${APPSHARE_LINK:-}"
PASSWORD="${APPSHARE_PASSWORD:-}"
REUSE="${APPSHARE_REUSE:-true}"

[ -n "$APP_ID" ] || die "缺少 APPSHARE_APP_ID"
[ -n "$APP_KEY" ] || die "缺少 APPSHARE_APP_KEY"
[ -n "$APK" ] && [ -f "$APK" ] || die "APK 文件不存在：${APK:-未指定}"
[ -n "$VERSION_CODE" ] || die "缺少 APPSHARE_VERSION_CODE"
[ -n "$VERSION_NAME" ] || die "缺少 APPSHARE_VERSION_NAME"
[ -n "$LINK" ] || die "缺少 APPSHARE_LINK（publishVersion 必填的下载直链）"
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
# 预签名地址的 SignedHeaders 包含 content-length;content-md5;host，
# PUT 时必须同时带上与文件一致的 Content-Length（curl 自动）和 Content-MD5（base64 原始摘要）
if command -v xxd >/dev/null 2>&1; then
  FILE_MD5_B64=$(printf '%s' "$FILE_SIGN" | xxd -r -p | base64 | tr -d '\r\n')
elif command -v openssl >/dev/null 2>&1; then
  FILE_MD5_B64=$(openssl dgst -md5 -binary "$APK" | base64 | tr -d '\r\n')
else
  die "未找到 xxd/openssl，无法生成 Content-MD5"
fi
[ -n "$FILE_MD5_B64" ] || die "无法生成 Content-MD5"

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
  set +e
  PUT_HTTP=$(curl -sS --retry 3 --retry-delay 2 -X PUT "$PRESIGN_URL" \
    -H "Content-Type: application/octet-stream" \
    -H "Content-MD5: ${FILE_MD5_B64}" \
    -H 'Expect:' \
    --upload-file "$APK" \
    -o "$PUT_BODY_FILE" -w '%{http_code}')
  PUT_EXIT=$?
  set -e
  PUT_BODY=$(head -c 2000 "$PUT_BODY_FILE" 2>/dev/null || true)
  rm -f "$PUT_BODY_FILE"
  if [ "$PUT_EXIT" -ne 0 ] || [ "${PUT_HTTP:-000}" -lt 200 ] || [ "${PUT_HTTP:-000}" -ge 300 ]; then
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
  echo "==> 上传完成（HTTP ${PUT_HTTP}）"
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
  --data-urlencode "link=${LINK}" \
  --data-urlencode "password=${PASSWORD}" \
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
