/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.zex.zexbrowse.ui

import io.github.suqi8.coui.kmp.icon.COUIIcons
import io.github.suqi8.coui.kmp.icon.extended.Add
import io.github.suqi8.coui.kmp.icon.extended.Back
import io.github.suqi8.coui.kmp.icon.extended.Close
import io.github.suqi8.coui.kmp.icon.extended.Delete
import io.github.suqi8.coui.kmp.icon.extended.More
import io.github.suqi8.coui.kmp.basic.BasicComponent as CouiBasicComponent
import io.github.suqi8.coui.kmp.preference.SwitchPreference as CouiSwitchPreference
import io.github.suqi8.coui.kmp.preference.OverlayDropdownPreference as CouiOverlayDropdownPreference
import io.github.suqi8.coui.kmp.basic.Checkbox as CouiCheckbox
import io.github.suqi8.coui.kmp.basic.DropdownItem as CouiDropdownItem
import io.github.suqi8.coui.kmp.overlay.OverlayNavigationPopupMenu as CouiNavigationPopupMenu
import io.github.suqi8.coui.kmp.overlay.OverlayLoadingDialog as CouiLoadingDialog
import io.github.suqi8.coui.kmp.overlay.OverlayDialog as CouiOverlayDialog
import io.github.suqi8.coui.kmp.overlay.OverlayListPopup as CouiOverlayListPopup
import io.github.suqi8.coui.kmp.basic.ListPopupColumn as CouiListPopupColumn
import io.github.suqi8.coui.kmp.basic.DropdownImpl as CouiDropdownImpl
import io.github.suqi8.coui.kmp.layout.DialogButtonBar as CouiDialogButtonBar
import io.github.suqi8.coui.kmp.layout.DialogButtonBarAction as CouiDialogButtonBarAction
import io.github.suqi8.coui.kmp.basic.FloatingActionButton as CouiFloatingActionButton
import io.github.suqi8.coui.kmp.basic.Chip as CouiChip
import io.github.suqi8.coui.kmp.basic.SearchBar as CouiSearchBar
import io.github.suqi8.coui.kmp.basic.InputField as CouiInputField
import io.github.suqi8.coui.kmp.basic.SearchHistory as CouiSearchHistory
import io.github.suqi8.coui.kmp.basic.Card as CouiCard
import io.github.suqi8.coui.kmp.basic.CardListGroup as CouiCardListGroup
import io.github.suqi8.coui.kmp.preference.ArrowPreference as CouiArrowPreference
import io.github.suqi8.coui.kmp.basic.TopAppBar as CouiTopAppBar
import io.github.suqi8.coui.kmp.basic.TopAppBarSearchBar as CouiTopAppBarSearchBar
import io.github.suqi8.coui.kmp.basic.rememberTopAppBarSearchState
import io.github.suqi8.coui.kmp.basic.topAppBarSearchContent
import io.github.suqi8.coui.kmp.basic.topAppBarSearchResults
import io.github.suqi8.coui.kmp.basic.EmptyState as CouiEmptyState
import io.github.suqi8.coui.kmp.basic.SegmentButton as CouiSegmentButton
import io.github.suqi8.coui.kmp.basic.SmallTopAppBar as CouiSmallTopAppBar
import io.github.suqi8.coui.kmp.basic.VerticalScrollBar as CouiVerticalScrollBar
import io.github.suqi8.coui.kmp.basic.rememberScrollBarAdapter
import io.github.suqi8.coui.kmp.blur.TopAppBarGlow
import io.github.suqi8.coui.kmp.interfaces.ExperimentalScrollBarApi
import io.github.suqi8.coui.kmp.theme.COUITheme as CouiTheme
import io.github.suqi8.coui.kmp.utils.overScrollVertical
import io.github.suqi8.coui.kmp.utils.rememberCOUIFlingBehavior
import io.github.suqi8.coui.kmp.utils.scrollEndHaptic
import android.Manifest
import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.SystemClock
import android.provider.Settings
import android.provider.OpenableColumns
import android.webkit.MimeTypeMap
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.core.view.WindowCompat
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.BookmarkRemove
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.SelectAll
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.NewReleases
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tab
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Article
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.Cookie
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.ContactSupport
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteSweep
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.ManageSearch
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.NetworkCheck
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.GppGood
import androidx.compose.material.icons.rounded.GppMaybe
import androidx.compose.material.icons.rounded.GppBad
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Phishing
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Policy
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.AssistChip
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.ui.state.ToggleableState
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.WavyProgressIndicatorDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Shapes
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.key
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.composed
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.zex.zexbrowse.AppLocale
import com.zex.zexbrowse.CrashReporter
import com.zex.zexbrowse.PromotedNotification
import com.zex.zexbrowse.browser.AlertPromptData
import com.zex.zexbrowse.browser.BrowserViewModel
import com.zex.zexbrowse.browser.ChoicePromptData
import com.zex.zexbrowse.data.BrowserNotice
import com.zex.zexbrowse.data.BrowserSettings
import com.zex.zexbrowse.data.CUSTOM_SEARCH_PREFIX
import com.zex.zexbrowse.data.CustomSearchEngine
import com.zex.zexbrowse.data.decodeCustomSearchEngines
import com.zex.zexbrowse.data.DownloadEntity
import com.zex.zexbrowse.data.encodeCustomSearchEngines
import com.zex.zexbrowse.data.MirrorChyan
import com.zex.zexbrowse.data.AfdianSponsor
import com.zex.zexbrowse.data.FyHubMirror
import com.zex.zexbrowse.data.NetworkDiagnostics
import com.zex.zexbrowse.data.NetworkProbe
import com.zex.zexbrowse.data.RecommendCategory
import com.zex.zexbrowse.data.RecommendCategoryMeta
import com.zex.zexbrowse.data.appsInCategory
import com.zex.zexbrowse.data.countInCategory
import com.zex.zexbrowse.data.recommendCategoryMeta
import com.zex.zexbrowse.data.RecommendedApp
import com.zex.zexbrowse.data.SettingsStore
import com.zex.zexbrowse.data.SearchSuggestions
import com.zex.zexbrowse.data.UpdateChecker
import com.zex.zexbrowse.data.ReleaseInfo
import com.zex.zexbrowse.download.DownloadFileName
import com.zex.zexbrowse.download.DownloadTarget
import com.zex.zexbrowse.download.originalFileName
import com.zex.zexbrowse.util.DebugInfo
import com.zex.zexbrowse.util.ProcessDiagnostics
import com.zex.zexbrowse.util.DebugSettingsSnapshot
import com.zex.zexbrowse.util.DebugUnlock
import com.zex.zexbrowse.util.RootInstaller
import com.zex.zexbrowse.download.DownloadManager
import com.zex.zexbrowse.data.SecurityScanner
import com.zex.zexbrowse.ExternalLinkDiagnostics
import com.zex.zexbrowse.BuildConfig
import com.zex.zexbrowse.R
import coil.compose.AsyncImage
import com.zex.zexbrowse.util.StorageCleanupResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.isActive
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.net.URLDecoder
import org.mozilla.geckoview.GeckoSession
import org.mozilla.geckoview.GeckoView
import org.mozilla.geckoview.WebRequestError
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class Page { HOME, APP_RECOMMENDATIONS, BROWSER, INCOGNITO, TABS, SETTINGS, BOOKMARKS, DOWNLOADS, HISTORY, DOWNLOAD_DIRECTORY, GENERAL_SETTINGS, LANGUAGE, SITE_SETTINGS, DARK_READER, COOKIE_SETTINGS, STORAGE, HTTPS_ONLY, WEB_PERMISSIONS, SECURITY, ADBLOCK, ADBLOCK_SETTINGS, NOTIFICATION, ADVANCED_SETTINGS, DEBUG, ERROR_LOGS, NETWORK_DIAGNOSTICS, SEARCH_ENGINE, USER_AGENT, CUSTOM_USER_AGENT, CLIPBOARD_PERMISSION, MIC_PERMISSION, EXTERNAL_APP_PERMISSION, ABOUT, UPGRADE }

data class QuickSite(val title: String, val url: String, val icon: String)

/** 自定义浏览器标识：标题 + UA 内容 */
private data class CustomUserAgent(val title: String, val ua: String)

/** 设置搜索项：子选项标题 + 所属页面分组（决定副标题与图标）+ 可匹配关键词 + 点击跳转动作 */
private data class SettingSearchItem(
    val title: String,
    val group: SearchGroup,
    val keywords: List<String>,
    val onClick: () -> Unit,
    val accent: Boolean = false,
    val subtitle: String? = null
)

/** 设置子项所属的页面：副标题取该页面名称，图标与入口卡片保持一致 */
private enum class SearchGroup(val labelRes: Int, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    GENERAL(R.string.s166, Icons.Rounded.Tune),
    LANGUAGE(R.string.s173, Icons.Rounded.Language),
    SITE(R.string.s207, Icons.Rounded.Language),
    PRIVACY(R.string.s225, Icons.Rounded.PrivacyTip),
    WEB_PERMISSIONS(R.string.s250, Icons.Rounded.Security),
    SECURITY(R.string.s240, Icons.Rounded.GppGood),
    AD_BLOCK(R.string.ad_block_title, Icons.Rounded.Block),
    NOTIFICATION(R.string.notification_title, Icons.Rounded.Notifications),
    ADVANCED(R.string.debug_section_advanced, Icons.Rounded.Tune),
    DEBUG(R.string.debug_title, Icons.Rounded.BugReport),
    ERROR_LOGS(R.string.error_log_title, Icons.Rounded.Article),
    HISTORY(R.string.s058, Icons.Default.History),
    BOOKMARKS(R.string.s098, Icons.Rounded.Bookmarks),
    DEFAULT_BROWSER(R.string.s042, Icons.Rounded.Public),
    NETWORK(R.string.netdiag_title, Icons.Rounded.NetworkCheck),
    ABOUT(R.string.s281, Icons.Default.Info),
    CONTACT(R.string.s288, Icons.Rounded.ContactSupport)
}

/** 设置页入口卡片（搜索框为空时的默认展示） */
private data class SettingsEntryItem(
    val title: String,
    val subtitle: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val onClick: () -> Unit,
    val accent: Boolean = false
)

/** 赞助页地址（爱发电）：点击直接进入赞助页面，不再引导用户去找图片 */
private const val SPONSOR_PAGE_URL = "https://ifdian.net/a/ZexWanWu"

/**
 * 无痕页专用主色。
 *
 * 仅限 [IncognitoHomeScreen] 使用：其余所有页面一律跟随用户在「颜色主题」里的选择，
 * 不得引用本常量。用固定色而非主题色，是为了让无痕环境始终有一致的视觉特征，
 * 不受用户主题变化影响。
 */
private val IncognitoAccentColor = Color(0xFF7B4DDB)

/** 无痕深底：无痕首页整页背景 */
private val IncognitoBarBackground = Color(0xFF2A1B45)

/**
 * 无痕浏览页的顶栏/状态栏底色。
 *
 * 直接给一个不透明的淡紫：与底栏（主色 28% 叠在浅色卡面上）观感接近，
 * 状态栏与地址栏因此连成一片，不会出现「深色状态栏 + 浅紫工具栏」的断层。
 * 用固定色而非半透明叠色，是为了不依赖下层的网页内容，避免浅色/深色网页下颜色飘。
 */
private val IncognitoTopBarColor = Color(0xFFEDE6FA)

/** 联系我们的跳转地址 */
private const val CONTACT_URL = "https://qun.qq.com/universal-share/share?ac=1&authKey=hZ2q1pC54m7mYuZzrTkYZtjPGTtBXO%2BZBvcY8FDTKkSsZqzLOieav7wtZxCLEOnL&busi_data=eyJncm91cENvZGUiOiIxMTQwODg3OTA5IiwidG9rZW4iOiJKaWpjVUt5NzhYTHF6Q1FQM05DZzBRVkNsSlVXRTN3eTFHeW5VVzVVWXhPZUtrcE1uWUs1cWNPMkNNWWFsS3I0IiwidWluIjoiMTUzNzUxNTI1NiJ9&data=6uDKqznlAQ_oGsQEm_Yc-WvzilXpVQ1m1emyBOJOOTE6_7aRH_VbDB8lCUadtXmBpgHul2oeKGOHUQtQ3qKOKg&svctype=4&tempid=h5_group_info"

/** 书签序列化：每行「标题|网址」，与 DataStore 中的存储格式一致 */
private fun encodeBookmarks(sites: List<QuickSite>): String =
    sites.joinToString("\n") { "${it.title}|${it.url}" }

/**
 * 书签反序列化。与旧版快捷站点不同，空数据返回空列表而非默认站点：
 * 书签是用户自己的数据，全部删除后应当显示空态提示，而不是又冒出一批默认项。
 */
/**
 * 无痕浏览专属页面。
 *
 * 与普通主页、普通标签列表刻意区分：整页用紫色调打底（不跟随主题色），
 * 让用户一眼看出自己处在无痕环境，不会误以为在看普通标签。
 *
 * 版式参照网页报错页：大标题 + 说明条目 + 主按钮，居中排列。
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun IncognitoHomeScreen(
    onSearch: (String) -> Unit,
    onExit: () -> Unit
) {
    // 用 remember 而非 rememberSaveable：无痕页的搜索词不应进 savedInstanceState，
    // 否则会被系统的 Activity 状态持久化一同写盘，与本模式的承诺相违。
    var query by remember { mutableStateOf("") }
    // 无痕专属色：只在本页使用，不跟随用户的颜色主题
    val accent = IncognitoAccentColor
    val deep = Color(0xFF2A1B45)
    // 滚动状态提到 Column 外：verticalScroll 与聚焦时的自动滚动必须共用同一实例，
    // 否则 animateScrollTo 操作的是另一个 ScrollState，页面不会动
    val scrollState = rememberScrollState()
    val scope = rememberCoroutineScope()
    var searchTop by remember { mutableStateOf(0) }
    // 无痕搜索框的输入态：用于在页面根容器上接管“点空白处收起”
    var searchFocused by remember { mutableStateOf(false) }
    // 搜索框在根坐标系中的纵向范围：点中框内时保留焦点
    var searchTopPx by remember { mutableStateOf(0f) }
    var searchBottomPx by remember { mutableStateOf(0f) }
    val focusManager = LocalFocusManager.current

    Box(
        Modifier.fillMaxSize().background(deep)
            .dismissFocusOnOutsideTap(
                searchFocused,
                focusManager,
                inputYRange = if (searchBottomPx > searchTopPx) searchTopPx..searchBottomPx else null
            )
    ) {
        // 顶部光晕：深紫底色上铺一层同色系渐变，避免整屏纯色显得死板
        Box(
            Modifier
                .fillMaxWidth()
                .height(320.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(accent.copy(alpha = 0.55f), accent.copy(alpha = 0.12f), Color.Transparent)
                    )
                )
        )
        Column(
            // imePadding 让整页在键盘弹出时缩小而不是被遮挡，
            // 配合 verticalScroll 与聚焦时的自动滚动，输入框能滚到键盘上方
            Modifier.fillMaxSize().statusBarsPadding().imePadding()
                .verticalScroll(scrollState)
                .padding(horizontal = 28.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))
            AppIcon(
                Icons.Rounded.VisibilityOff,
                null,
                modifier = Modifier.size(56.dp),
                tint = Color(0xFFD6C4FF)
            )
            Spacer(Modifier.height(20.dp))
            Text(
                stringResource(R.string.incognito_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(10.dp))
            Text(
                stringResource(R.string.incognito_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFC9BCE8),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(28.dp))

            // 说明条目：与报错页一致的点列排版
            Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                listOf(
                    R.string.incognito_point_history,
                    R.string.incognito_point_cookie,
                    R.string.incognito_point_exit,
                    R.string.incognito_point_normal
                ).forEach { res ->
                    Row(verticalAlignment = Alignment.Top) {
                        Text("•", style = MaterialTheme.typography.bodyMedium, color = Color(0xFFB49BE8))
                        Spacer(Modifier.width(10.dp))
                        Text(
                            stringResource(res),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFD9CFF2)
                        )
                    }
                }
            }

            // 能力边界单独排版：上面几条是本模式能保证的，这条是不能保证的，
            // 混在同一个点列里容易被当成同一类承诺，因此用分隔线 + 更小字号区隔
            Spacer(Modifier.height(18.dp))
            HorizontalDivider(color = Color(0x33B49BE8))
            Spacer(Modifier.height(14.dp))
            Row(verticalAlignment = Alignment.Top) {
                AppIcon(
                    Icons.Rounded.Info,
                    null,
                    modifier = Modifier.size(16.dp),
                    tint = Color(0xFFB49BE8)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.incognito_point_limit),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFB7A8D6)
                )
            }

            Spacer(Modifier.height(32.dp))

            // 搜索入口：在无痕环境下直接搜，结果落在无痕标签里
            AppSearchField(
                value = query,
                onValueChange = { query = it },
                onSearch = { if (query.isNotBlank()) onSearch(query.trim()) },
                modifier = Modifier.fillMaxWidth()
                    .onGloballyPositioned { coords ->
                        val pos = coords.positionInRoot()
                        searchTopPx = pos.y
                        searchBottomPx = pos.y + coords.size.height
                        searchTop = pos.y.toInt()
                    }
                    .onFocusChanged { focus ->
                        searchFocused = focus.isFocused
                        if (focus.isFocused && searchTop > 0) {
                            scope.launch { scrollState.animateScrollTo(searchTop) }
                        }
                    },
                label = stringResource(R.string.incognito_search_hint)
            )

            Spacer(Modifier.height(20.dp))

            AppButton(
                onClick = onExit,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD6C4FF),
                    contentColor = Color(0xFF2A1B45)
                )
            ) {
                Text(stringResource(R.string.incognito_exit), fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

/**
 * 国内搜索引擎的隐私确认页。
 *
 * 不做拦截，而是在进入前给出提示：这类引擎会记录搜索内容与设备信息，
 * 用户确认后即可正常访问。
 *
 * 视觉上刻意与「禁止访问」区分：用橙黄色感叹号而非红色禁止图标，
 * 因为这是「需要你知情后自行决定」而非「绝对不行」。
 *
 * @param url 目标地址
 * @param host 命中的搜索主机
 * @param onBackHome 返回首页
 * @param onContinue 确认继续访问
 */
@Composable
private fun ComplianceConfirmView(
    url: String,
    host: String,
    onBackHome: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    // 橙黄色：介于警告与阻止之间，不作红色以免与「禁止访问」混淆
    val warnColor = Color(0xFFF0A020)
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 感叹号图标：用 WarningAmber 配合橙黄，语义比 GppBad（禁止）更贴合「提醒确认」
            AppIcon(
                Icons.Rounded.WarningAmber,
                null,
                modifier = Modifier.size(56.dp),
                tint = warnColor
            )
            Spacer(Modifier.height(18.dp))
            Text(
                stringResource(R.string.compliance_title),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(10.dp))
            Text(
                stringResource(R.string.compliance_host, host),
                style = MaterialTheme.typography.labelMedium,
                color = warnColor,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(18.dp))
            Text(
                stringResource(R.string.compliance_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            // 隐私提醒单独成卡，用橙黄边框强调：这是本页最需要被读到的信息
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = warnColor.copy(alpha = 0.10f),
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.Top) {
                    AppIcon(
                        Icons.Rounded.Security,
                        null,
                        modifier = Modifier.size(18.dp),
                        tint = warnColor
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        stringResource(R.string.compliance_hint),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Spacer(Modifier.height(14.dp))
            Text(
                url,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(24.dp))
            // 两个出口：默认安全项（返回首页）为主按钮，继续访问为次要按钮，
            // 避免误触；两个都做成明确可点的按钮而非容易误点的大片区域
            AppButton(onClick = onBackHome, modifier = Modifier.fillMaxWidth()) {
                AppIcon(appBackIcon(), null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.compliance_back_home))
            }
            Spacer(Modifier.height(10.dp))
            AppOutlinedButton(onClick = onContinue, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.compliance_continue))
            }
        }
    }
}

/**
 * 假冒站点的禁止访问页。
 *
 * 与隐私确认页不同：这里**没有「继续访问」**。
 * 假冒站点是直接侵害用户的操作，不存在「知情后自行决定」的正当理由，
 * 因此只保留一个出口（返回首页）。
 */
@Composable
private fun FakeSiteBlockedView(
    url: String,
    host: String,
    onBackHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AppIcon(
                Icons.Rounded.GppBad,
                null,
                modifier = Modifier.size(56.dp),
                tint = MaterialTheme.colorScheme.error
            )
            Spacer(Modifier.height(18.dp))
            Text(
                stringResource(R.string.fake_title),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(10.dp))
            Text(
                stringResource(R.string.fake_host, host),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(18.dp))
            Text(
                stringResource(R.string.fake_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(14.dp))
            Text(
                url,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.outline,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(24.dp))
            // 只给一个出口：不提供继续访问
            AppButton(onClick = onBackHome, modifier = Modifier.fillMaxWidth()) {
                AppIcon(appBackIcon(), null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.compliance_back_home))
            }
        }
    }
}

/**
 * 网页加载失败时的错误页：显示目标网址、无法访问的结论，以及若干条可读的失败原因。
 *
 * 错误码直接使用 [org.mozilla.geckoview.WebRequestError] 中的符号常量比较，
 * 不硬编码数值，避免内核升级后数值变动导致误判。
 *
 * 版式按「结论 → 原因 → 动作」三层排列：标题与一句话说明先回答「怎么了」，
 * 原因卡回答「为什么」，底部两个按钮回答「现在能做什么」。
 */
@Composable
private fun PageErrorView(
    url: String,
    errorCode: Int,
    errorCategory: Int,
    onRetry: () -> Unit,
    onBackHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val reasons = remember(errorCode, errorCategory) { describeLoadFailure(context, errorCode, errorCategory) }
    // 图标与副标题按错误类型分开：断网、超时、其它三类已经能覆盖绝大多数情况，
    // 再细分会让用户读到的都是同一句「加载失败」，反而失去信息量。
    val offline = errorCode == WebRequestError.ERROR_OFFLINE ||
        errorCode == WebRequestError.ERROR_NET_INTERRUPT
    val timeout = errorCode == WebRequestError.ERROR_NET_TIMEOUT
    val icon = if (offline) Icons.Default.WifiOff else Icons.Rounded.CloudOff
    val subtitle = when {
        offline -> stringResource(R.string.err_page_sub_offline)
        timeout -> stringResource(R.string.err_page_sub_timeout)
        else -> stringResource(R.string.err_page_sub_generic)
    }
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        // 内容可滚动、按钮固定在底部：整页塞进同一个滚动容器时，小屏上「返回首页」会被推到
        // 屏幕外，用户只看得到「重新加载」，看起来像错误页没有出口。
        Column(Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 20.dp)) {
            Column(
                Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(20.dp))
                // 双层圆形：外圈淡色底、内圈实底，比单层圆块更有层次，又不至于抢眼
                Box(contentAlignment = Alignment.Center) {
                    Surface(
                        modifier = Modifier.size(112.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.06f),
                        shape = CircleShape
                    ) {}
                    Surface(
                        modifier = Modifier.size(84.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shape = CircleShape
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            AppIcon(
                                icon,
                                null,
                                modifier = Modifier.size(38.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text(
                    stringResource(R.string.s000),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
                Spacer(Modifier.height(18.dp))
                // 网址单独放在一个弱化色块里：长链接不会与标题、按钮的文字混在一起，
                // 复制地址或核对是否输错都更容易
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(
                        url,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
                Spacer(Modifier.height(20.dp))
                // 排查建议收进一张卡里用分隔线区隔：三条建议各自一张卡时，
                // 页面会变成一堆同等权重的小方块，反而看不出「这是一组原因说明」
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                ) {
                    Column(Modifier.fillMaxWidth()) {
                        reasons.forEachIndexed { index, reason ->
                            if (index > 0) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(start = 40.dp, end = 12.dp),
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                                )
                            }
                            Row(
                                Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 11.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                AppIcon(
                                    Icons.Rounded.Info,
                                    null,
                                    modifier = Modifier.padding(top = 1.dp).size(16.dp),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(Modifier.width(10.dp))
                                Text(
                                    reason,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
            Spacer(Modifier.height(12.dp))
            AppButton(onClick = onRetry, modifier = Modifier.fillMaxWidth()) {
                AppIcon(Icons.Default.Refresh, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.s001))
            }
            Spacer(Modifier.height(10.dp))
            // 退出当前页：关掉这个标签并回首页，而不是只把错误页滑走留下一个空标签
            AppOutlinedButton(onClick = onBackHome, modifier = Modifier.fillMaxWidth()) {
                AppIcon(appBackIcon(), null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.compliance_back_home))
            }
        }
    }
}

/**
 * 将 GeckoView 的错误码与分类翻译成给用户看的原因列表。
 *
 * 返回值至少包含两条通用建议，保证任何错误都有可读说明；
 * 命中具体错误时会把最贴切的一条放在最前面。
 *
 * 不用 when 分支直接比对错误码：这些常量来自 Java 类的静态字段，
 * 用 if/else 链更直白，也避开了“分支必须为编译期常量”的限制。
 */
private fun describeLoadFailure(context: Context, errorCode: Int, errorCategory: Int): List<String> {
    val specific = when {
        errorCode == WebRequestError.ERROR_UNKNOWN_HOST -> context.getString(R.string.err_unknown_host)
        errorCode == WebRequestError.ERROR_OFFLINE -> context.getString(R.string.err_offline)
        errorCode == WebRequestError.ERROR_NET_TIMEOUT -> context.getString(R.string.err_timeout)
        errorCode == WebRequestError.ERROR_CONNECTION_REFUSED -> context.getString(R.string.err_refused)
        errorCode == WebRequestError.ERROR_NET_INTERRUPT -> context.getString(R.string.err_interrupted)
        errorCode == WebRequestError.ERROR_NET_RESET -> context.getString(R.string.err_reset)
        errorCode == WebRequestError.ERROR_REDIRECT_LOOP -> context.getString(R.string.err_redirect_loop)
        errorCode == WebRequestError.ERROR_PORT_BLOCKED -> context.getString(R.string.err_port_blocked)
        errorCode == WebRequestError.ERROR_SECURITY_SSL ||
            errorCode == WebRequestError.ERROR_SECURITY_BAD_CERT ||
            errorCode == WebRequestError.ERROR_BAD_HSTS_CERT -> context.getString(R.string.err_cert)
        errorCode == WebRequestError.ERROR_HTTPS_ONLY -> context.getString(R.string.err_https_required)
        errorCode == WebRequestError.ERROR_UNKNOWN_PROTOCOL -> context.getString(R.string.err_bad_protocol)
        errorCode == WebRequestError.ERROR_MALFORMED_URI -> context.getString(R.string.err_bad_url)
        errorCode == WebRequestError.ERROR_FILE_NOT_FOUND -> context.getString(R.string.err_file_missing)
        errorCode == WebRequestError.ERROR_FILE_ACCESS_DENIED -> context.getString(R.string.err_file_denied)
        errorCode == WebRequestError.ERROR_CORRUPTED_CONTENT -> context.getString(R.string.err_corrupt)
        errorCode == WebRequestError.ERROR_CONTENT_CRASHED -> context.getString(R.string.err_crashed)
        errorCode == WebRequestError.ERROR_UNSAFE_CONTENT_TYPE -> context.getString(R.string.err_bad_type)
        errorCode == WebRequestError.ERROR_INVALID_CONTENT_ENCODING -> context.getString(R.string.err_bad_encoding)
        errorCode == WebRequestError.ERROR_PROXY_CONNECTION_REFUSED -> context.getString(R.string.err_proxy_refused)
        errorCode == WebRequestError.ERROR_UNKNOWN_PROXY_HOST -> context.getString(R.string.err_proxy_host)
        errorCode == WebRequestError.ERROR_LOCAL_NETWORK_ACCESS_DENIED -> context.getString(R.string.err_local_denied)
        errorCode == WebRequestError.ERROR_SAFEBROWSING_MALWARE_URI -> context.getString(R.string.err_malware)
        errorCode == WebRequestError.ERROR_SAFEBROWSING_UNWANTED_URI -> context.getString(R.string.err_unwanted)
        errorCode == WebRequestError.ERROR_SAFEBROWSING_HARMFUL_URI -> context.getString(R.string.err_harmful)
        errorCode == WebRequestError.ERROR_SAFEBROWSING_PHISHING_URI -> context.getString(R.string.err_phishing)
        else -> null
    }

    val byCategory = when {
        errorCategory == WebRequestError.ERROR_CATEGORY_NETWORK -> context.getString(R.string.cat_network)
        errorCategory == WebRequestError.ERROR_CATEGORY_SECURITY -> context.getString(R.string.cat_security)
        errorCategory == WebRequestError.ERROR_CATEGORY_CONTENT -> context.getString(R.string.cat_content)
        errorCategory == WebRequestError.ERROR_CATEGORY_URI -> context.getString(R.string.cat_uri)
        errorCategory == WebRequestError.ERROR_CATEGORY_PROXY -> context.getString(R.string.cat_proxy)
        errorCategory == WebRequestError.ERROR_CATEGORY_SAFEBROWSING -> context.getString(R.string.cat_safebrowsing)
        else -> null
    }

    return buildList {
        specific?.let { add(it) }
        byCategory?.takeIf { it != specific }?.let { add(it) }
        add(context.getString(R.string.err_tip_retry))
        add(context.getString(R.string.err_tip_site))
    }
}

private fun decodeBookmarks(raw: String): List<QuickSite> =
    raw.split("\n").mapNotNull { line ->
        val title = line.substringBefore('|').trim()
        val url = line.substringAfter('|', "").trim()
        if (title.isEmpty() || url.isEmpty()) null else QuickSite(title, url, title.take(1))
    }

/** 自定义 UA 列表编解码，每行「标题|UA内容」 */
private fun decodeCustomUserAgents(raw: String): List<CustomUserAgent> =
    raw.split("\n").mapNotNull { line ->
        val title = line.substringBefore('|').trim()
        val ua = line.substringAfter('|', "").trim()
        if (title.isEmpty() || ua.isEmpty()) null else CustomUserAgent(title, ua)
    }

private fun encodeCustomUserAgents(list: List<CustomUserAgent>): String =
    list.joinToString("\n") { "${it.title}|${it.ua}" }

private fun Context.findActivity(): android.app.Activity? {
    var current: Context? = this
    while (current is android.content.ContextWrapper) {
        if (current is android.app.Activity) return current
        current = current.baseContext
    }
    return null
}

// 判断本应用是否为系统默认浏览器：系统会把网页链接的默认 handler 指向默认浏览器
private fun isAppDefaultBrowser(context: Context): Boolean {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://example.com"))
        .addCategory(Intent.CATEGORY_BROWSABLE)
    @Suppress("DEPRECATION")
    val resolved = context.packageManager.resolveActivity(intent, android.content.pm.PackageManager.MATCH_DEFAULT_ONLY)
    return resolved?.activityInfo?.packageName == context.packageName
}

/**
 * 构造系统「默认浏览器选择框」的 Intent（Android 10+ 的角色请求）。
 * 返回 null 表示当前系统不支持该角色，由调用方回退到默认应用设置页。
 *
 * 注意：必须用 ActivityResultLauncher 以 startActivityForResult 形式启动（见 BrowsiaApp），
 * 系统端 RequestRoleActivity 靠 getCallingPackage() 识别请求方，
 * 而该值仅在 startActivityForResult 启动时才非空；用 startActivity 会被系统直接忽略。
 */
private fun defaultBrowserRoleIntent(context: Context): Intent? {
    // minSdk 34 起 RoleManager 一定存在，不再需要版本分支
    return runCatching {
        val roleManager = context.getSystemService(android.app.role.RoleManager::class.java)
        if (roleManager == null || !roleManager.isRoleAvailable(android.app.role.RoleManager.ROLE_BROWSER)) return null
        roleManager.createRequestRoleIntent(android.app.role.RoleManager.ROLE_BROWSER)
    }.getOrNull()
}

/** 系统不支持角色请求时的兜底：打开系统「默认应用」设置页，再不济提示手动操作 */
private fun openDefaultAppSettings(context: Context) {
    val launched = runCatching {
        context.startActivity(Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }.isSuccess
    if (!launched) Toast.makeText(context, context.getString(R.string.toast_default_browser_hint), Toast.LENGTH_LONG).show()
}

@Composable
fun BrowsiaApp(incomingUrl: String? = null, incomingUrlSeq: Long = 0L, onIncomingUrlHandled: () -> Unit = {}) {
    val context = LocalContext.current
    val settingsStore = remember { SettingsStore(context) }
    LaunchedEffect(Unit) {
        // 首帧组合成功：清除「启动进行中」标记，表示本次启动已完成（未崩溃）
        CrashReporter.markStarted(context)
    }
    // Wait for persisted settings before opening the first session or handling an incoming URL.
    val storedSettings: BrowserSettings? by settingsStore.settings.collectAsState(initial = null)
    val settings = storedSettings ?: return
    val scope = rememberCoroutineScope()
    val browserViewModel: BrowserViewModel = viewModel()
    browserViewModel.securityMode = settings.securityMode
    browserViewModel.syncSettings(settings)
    val systemInstaller = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val install = browserViewModel.pendingSystemInstall ?: return@rememberLauncherForActivityResult
        browserViewModel.pendingSystemInstall = null
        browserViewModel.finishInstalling(install.progress)
        if (result.resultCode == Activity.RESULT_OK || result.resultCode == Activity.RESULT_FIRST_USER) {
            val message = if (result.resultCode == Activity.RESULT_OK) R.string.install_success else R.string.install_failed
            Toast.makeText(context, context.getString(message, install.progress.name), Toast.LENGTH_SHORT).show()
        }
        if (result.resultCode == Activity.RESULT_OK) {
            val appContext = context.applicationContext
            browserViewModel.viewModelScope.launch { cleanUpInstalledDownload(appContext, install.item) }
        }
    }
    val onInstallDownload: (DownloadEntity, () -> Unit) -> Unit = { item, onInstalled ->
        installDownloadEntry(
            context, item, settings.rootSilentInstall, settings.autoDeleteInstalledPackage, scope, browserViewModel,
            launchSystemInstaller = { systemInstaller.launch(it) },
            onInstalled = onInstalled
        )
    }
    val localNetworkPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }
    // 默认浏览器角色请求：结果由 ON_RESUME 时的 isAppDefaultBrowser 重新检测，这里无需处理返回值
    val defaultBrowserRoleLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { }
    // 引导用户设置默认浏览器：优先弹系统选择框（Android 10+）；
    // 系统不支持或启动失败时回退到「默认应用」设置页
    val requestDefaultBrowser: () -> Unit = {
        val roleIntent = defaultBrowserRoleIntent(context)
        if (roleIntent == null) {
            openDefaultAppSettings(context)
        } else {
            runCatching { defaultBrowserRoleLauncher.launch(roleIntent) }.onFailure { openDefaultAppSettings(context) }
        }
    }
    // 网页请求麦克风时待回传的引擎回调与设备 id；pendingMicSite 非空表示正在弹「是否允许」站点询问框
    val pendingMicCallback = remember { mutableStateOf<GeckoSession.PermissionDelegate.MediaCallback?>(null) }
    val pendingMicId = remember { mutableStateOf<String?>(null) }
    var pendingMicSite by remember { mutableStateOf<String?>(null) }
    val micPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        val callback = pendingMicCallback.value
        val microphoneId = pendingMicId.value
        pendingMicCallback.value = null
        pendingMicId.value = null
        if (callback != null) { if (granted) callback.grant(null, microphoneId) else callback.reject() }
    }
    // 首启提示里「设置外部存储」直接调起系统目录选择器并保存授权
    val externalDirPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            val displayPath = uri.path?.substringAfterLast(":")?.let { "/storage/emulated/0/$it/" } ?: ""
            scope.launch { settingsStore.downloadDirectory("external", uri.toString(), displayPath) }
            Toast.makeText(context, context.getString(R.string.s036), Toast.LENGTH_SHORT).show()
        }
    }

    // Android 17 (API 37) 起，访问局域网需 ACCESS_LOCAL_NETWORK 运行时权限（常量用字面量以避免 compileSdk 36 下不可用）
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= 37 && androidx.core.content.ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_LOCAL_NETWORK") != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            localNetworkPermissionLauncher.launch("android.permission.ACCESS_LOCAL_NETWORK")
        }
    }
    var navStack by rememberSaveable { mutableStateOf(listOf(Page.HOME)) }
    // 导航方向：true=前进（入栈），false=后退（出栈）。
    // 不能靠比较栈深度推断（状态更新时序不可靠），而是在导航时显式记录。
    var navForward by remember { mutableStateOf(true) }
    var pageVisit by remember { mutableStateOf(Any()) }
    val currentVisit = pageVisit
    val page = navStack.last()
    fun endDarkReaderVisit() {
        browserViewModel.consumeDarkReaderExit()
        browserViewModel.closeDarkReaderPage()
    }
    fun endAdBlockVisit() {
        browserViewModel.consumeAdBlockExit()
        browserViewModel.closeAdBlockPage()
    }
    fun setNavStack(next: List<Page>) {
        if (navStack == next) return
        // AnimatedContent can retain the outgoing page after navigation commits.
        if (navStack.last() == Page.DARK_READER) endDarkReaderVisit()
        if (navStack.last() == Page.ADBLOCK_SETTINGS) endAdBlockVisit()
        pageVisit = Any()
        navStack = next
    }
    val navigate: (Page) -> Unit = { navForward = true; setNavStack(navStack + it) }
    val goBack: () -> Unit = { if (navStack.size > 1) { navForward = false; setNavStack(navStack.dropLast(1)) } }
    val darkReaderExitRequested by browserViewModel.darkReaderExit.collectAsState()
    val adBlockExitRequested by browserViewModel.adBlockExit.collectAsState()
    LaunchedEffect(currentVisit, darkReaderExitRequested, adBlockExitRequested) {
        if (page == Page.DARK_READER && darkReaderExitRequested) {
            // 等返回手势的动画回调结束再改导航栈：
            // 手势进行中替换页面会让 navigationevent 找不到所属 dispatcher 而崩溃
            delay(150)
            if (pageVisit === currentVisit && browserViewModel.darkReaderExit.value) goBack()
        }
        if (page == Page.ADBLOCK_SETTINGS && adBlockExitRequested) {
            delay(150)
            if (pageVisit === currentVisit && browserViewModel.adBlockExit.value) {
                // 从广告拦截设置里点击外链：切到浏览器页显示新标签，而不是退回广告拦截页
                navForward = true
                setNavStack(navStack.dropLast(1) + Page.BROWSER)
            }
        }
    }
    DisposableEffect(browserViewModel) {
        onDispose {
            if (navStack.last() == Page.DARK_READER) endDarkReaderVisit()
            if (navStack.last() == Page.ADBLOCK_SETTINGS) endAdBlockVisit()
        }
    }
    // 在标签管理页选中某个标签后进入浏览页：把栈顶的标签管理页换成浏览页。
    // 从首页进来的话单纯 goBack 会退回首页、看不到刚选的标签；
    // 从浏览页进来的话直接出栈即可，不能再压一层 BROWSER，否则返回键会重复。
    val openBrowser: () -> Unit = {
        val withoutTabs = navStack.dropLast(1)
        if (withoutTabs.lastOrNull() == Page.BROWSER) {
            navForward = false
            setNavStack(withoutTabs)
        } else {
            navForward = true
            setNavStack(withoutTabs + Page.BROWSER)
        }
    }
    // 退出调试模式：直接回设置首页。解锁标志此时已清除，高级设置入口会立刻消失，
    // 只退一层会停在已失效的高级页，看起来像没退干净。
    val exitDebugMode: () -> Unit = {
        val settingsIndex = navStack.indexOf(Page.SETTINGS)
        navForward = false
        setNavStack(if (settingsIndex >= 0) {
            navStack.take(settingsIndex + 1)
        } else {
            listOf(Page.HOME, Page.SETTINGS)
        })
    }
    // 扩展详情页当前查看的扩展 id：只存 id，Gecko 对象不进界面状态
    var tabsIncognito by remember { mutableStateOf(false) }
    // 进入标签管理时的浏览上下文（是否来自无痕标签）。
    // tabsIncognito 只是面板里的筛选状态，用户点一下「无痕」筛选就会变，
    // 不能拿它决定是否显示「退出无痕」——那会让普通浏览时也能一键清掉无痕会话。
    var tabsEntryIncognito by remember { mutableStateOf(false) }
    var startupUpdate by remember { mutableStateOf<ReleaseInfo?>(null) }
    // 升级页目标版本：序列化保存，旋转屏幕或进程重建后仍能续上（下载文件同样可续传）
    var upgradeRelease by rememberSaveable { mutableStateOf<ReleaseInfo?>(null) }
    val pendingUpgradePrefs = remember(context) {
        context.getSharedPreferences("pending_upgrade", Context.MODE_PRIVATE)
    }
    var pendingUpgrade by remember(pendingUpgradePrefs) {
        val version = pendingUpgradePrefs.getString("version", null)
        val url = pendingUpgradePrefs.getString("url", null)
        val path = pendingUpgradePrefs.getString("path", null)
        mutableStateOf(
            if (version != null && url != null && path != null && UpdateChecker().isNewer(version)) {
                PendingUpgrade(ReleaseInfo(version, "", url), path)
            } else null
        )
    }
    val exitUpgrade: (String?) -> Unit = { deferredPath ->
        val release = upgradeRelease
        if (release != null) {
            if (deferredPath != null) {
                pendingUpgradePrefs.edit()
                    .putString("version", release.version)
                    .putString("url", release.downloadUrl)
                    .putString("path", deferredPath)
                    .apply()
                pendingUpgrade = PendingUpgrade(release, deferredPath)
            } else if (pendingUpgrade?.release?.version == release.version) {
                pendingUpgradePrefs.edit().clear().apply()
                pendingUpgrade = null
            }
            upgradeRelease = null
            goBack()
        }
    }
    val startUpgrade: (ReleaseInfo) -> Unit = { release ->
        upgradeRelease = release
        startupUpdate = null
        navigate(Page.UPGRADE)
    }
    // 赞助与支持：从「关于」页的卡片入口打开说明弹窗
    var sponsorInfo by remember { mutableStateOf(false) }
    // 语言选择：直接在当前页弹出底部面板，不再先跳一个独立页面
    var showLanguageSheet by remember { mutableStateOf(false) }
    // 首次启动引导：提醒下载目录为内部存储（仅首次，读取已持久化的真实值，避免默认初始值误触发）
    var showFirstRunStorageHint by remember { mutableStateOf(false) }
    // 首启引导第二弹：推荐将 Browsia 设为默认浏览器（在外部存储提示之后，仅首启展示一次）
    var showDefaultBrowserPrompt by remember { mutableStateOf(false) }
    // 本应用是否已被用户设为默认浏览器（用于决定是否展示设置项入口）
    var isDefaultBrowser by remember { mutableStateOf(isAppDefaultBrowser(context)) }

    val useDarkTheme = when (settings.darkMode) {
        "dark" -> true
        "light" -> false
        else -> androidx.compose.foundation.isSystemInDarkTheme()
    }

    LaunchedEffect(useDarkTheme, settings.forceDarkWeb) {
        browserViewModel.applyForceDark(useDarkTheme, settings.forceDarkWeb)
    }
    val showingSiteSettings = navStack.last() == Page.SITE_SETTINGS
    LaunchedEffect(showingSiteSettings) {
        // Reopening the settings page can retry a failed update without changing the saved switch.
        if (showingSiteSettings) browserViewModel.applyForceDark(useDarkTheme, settings.forceDarkWeb)
    }

    // 外部链接（默认浏览器 / 其它应用打开/分享链接）：新建普通标签打开
    // 以 incomingUrlSeq 为 key，保证即使目标 URL 与上次完全相同也能重新触发，不丢链接
    LaunchedEffect(incomingUrlSeq, incomingUrl) {
        val target = incomingUrl ?: return@LaunchedEffect
        android.util.Log.d("ZexIntent", "LaunchedEffect external url=$target seq=$incomingUrlSeq")
        // 外部链接优先复用当前标签：首次启动时已有一个空白首页标签，
        // 此时若无条件 newTab 就会出现两个标签页（原问题是两个空白页）。
        // 仅当当前标签已经加载过内容（非空白）时，才新建标签，避免覆盖用户正在看的网页。
        if (browserViewModel.loadExternalUrl(target)) {
            setNavStack(listOf(Page.HOME, Page.BROWSER))
        } else {
            browserViewModel.newTab(initialUrl = target)
            setNavStack(listOf(Page.HOME, Page.BROWSER))
        }
        onIncomingUrlHandled()
    }

    // 进入应用、切回前台（含从系统默认应用设置返回）时重新检测默认浏览器状态：
    // 已是默认则不显示入口；用户改选了其它浏览器后入口重新出现
    val lifecycleOwner = LocalLifecycleOwner.current
    // 首启引导：外部存储提示处理完后，再询问是否设为默认浏览器（两步互斥，避免弹窗叠加）
    LaunchedEffect(settings.storageHintShown, settings.downloadDirectoryMode, isDefaultBrowser) {
        if (settings.defaultBrowserHintShown || isDefaultBrowser) return@LaunchedEffect
        if (showFirstRunStorageHint) return@LaunchedEffect
        // 外部存储提示尚在等待处理（目录仍为内部存储且从未提示过）时先让位，
        // 否则已有外部存储的老用户会因 storageHintShown 永远为 false 而永远不触发
        val storageHintPending = !settings.storageHintShown && settings.downloadDirectoryMode == "internal"
        if (storageHintPending) return@LaunchedEffect
        if (startupUpdate != null) return@LaunchedEffect
        if (settingsStore.settings.first().defaultBrowserHintShown) return@LaunchedEffect
        kotlinx.coroutines.delay(600)
        if (startupUpdate == null && !isAppDefaultBrowser(context)) showDefaultBrowserPrompt = true
    }
    DisposableEffect(lifecycleOwner, navStack.last()) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) isDefaultBrowser = isAppDefaultBrowser(context)
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // 首次启动提示：下载目录仍为内部存储时，建议改为外部存储（用户可选稍后）
    // 稍作延迟，让更新检查先完成，避免与更新弹窗叠加
    LaunchedEffect(Unit) {
        val stored = settingsStore.settings.first()
        if (stored.downloadDirectoryMode != "internal" || stored.storageHintShown) return@LaunchedEffect
        kotlinx.coroutines.delay(1200)
        if (startupUpdate == null) showFirstRunStorageHint = true
    }

    // 旧版只有一个自定义搜索引擎，升级后列表为空会让已有配置从界面上消失。
    // 这里把那一份一次性搬进列表（仅当列表为空且旧配置完整时），移完再清空旧字段。
    LaunchedEffect(Unit) {
        val stored = settingsStore.settings.first()
        if (stored.customSearchEngines.isNotBlank()) return@LaunchedEffect
        val url = stored.customSearchUrl.trim()
        if (url.isEmpty() || !url.contains("{query}")) return@LaunchedEffect
        val engine = CustomSearchEngine(stored.customSearchTitle.ifBlank { context.getString(R.string.s037) }, url)
        settingsStore.customSearchEngines(encodeCustomSearchEngines(listOf(engine)))
        // 迁移前正选着这个自定义搜索时，选中值也要跟着换成新标识，否则它会变成选不中的孤儿
        if (stored.searchEngine == "custom") settingsStore.searchEngine(engine.value)
        settingsStore.customSearch("", "")
    }

    // 语言镜像同步：DataStore 是唯一事实源，SharedPreferences 只是给 attachBaseContext 的同步读缓存。
    // 两者可能因异常退出/备份恢复而不一致，启动时以 DataStore 为准修正一次。
    //
    // 必须只跑一次（Unit）而不是跟随 settings.language：
    // 用户刚在设置里选了新语言时 DataStore 已变、但当前界面仍是旧语言，
    // 若这里跟着改写缓存，本次运行中任何 Activity 重建都会念到新语言，
    // 与「重启后生效」的约定矛盾，还会把界面弄成半新半旧。
    LaunchedEffect(Unit) {
        val stored = settings.language
        if (AppLocale.current(context) != stored) {
            AppLocale.remember(context, stored)
        }
    }
    // 网页请求麦克风 → 按「网页权限管理 → 麦克风权限」策略处理：
    // 始终拒绝直接回绝，始终允许直接放行，每次询问则弹窗并把选择按站点记住。
    // 放行前必须持有系统录音权限：未授权时先走系统询问，用户允许后才回传引擎。
    browserViewModel.mediaPermissionHandler = { uri, audio, callback ->
        val microphoneId = audio.firstOrNull()?.id
        val site = microphoneOrigin(uri)
        val grantOrRequestSystem = {
            if (hasRecordAudioPermission(context)) callback.grant(null, microphoneId)
            else {
                pendingMicCallback.value = callback
                pendingMicId.value = microphoneId
                micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            }
        }
        scope.launch {
            val stored = settingsStore.settings.first()
            when (stored.micPolicy) {
                "allow" -> grantOrRequestSystem()
                "deny" -> callback.reject()
                else -> when {
                    site == null -> callback.reject()
                    stored.siteMicPermissions[site] == "allow" -> grantOrRequestSystem()
                    stored.siteMicPermissions[site] == "deny" -> callback.reject()
                    else -> {
                        pendingMicCallback.value = callback
                        pendingMicId.value = microphoneId
                        pendingMicSite = site
                    }
                }
            }
        }
    }
    // 只在「开启自动检查」时查一次。切换更新通道不在这里重查：
    // 用户只是改了个偏好，不该立刻弹出新版本面板；下次启动或手动检查时才生效。
    LaunchedEffect(settings.autoCheckUpdates) {
        if (settings.autoCheckUpdates) {
            val checker = UpdateChecker()
            val prerelease = settings.updateChannel == "beta"
            startupUpdate = runCatching { checker.latest(includePrerelease = prerelease) }
                .getOrNull()?.takeIf { checker.isNewer(it.version) }
        }
    }
    DisposableEffect(
        lifecycleOwner,
        settings.clearOnExit,
        settings.clearCookiesOnExit,
        settings.clearCacheOnExit,
        settings.clearHistoryOnExit
    ) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) {
                // 配置变更（如旋转）不算退出，不应清掉无痕标签
                if (context.findActivity()?.isChangingConfigurations == true) return@LifecycleEventObserver
                // 退出无痕浏览：离开应用即彻底关闭全部无痕标签并清除其 Cookie/缓存，普通标签不受影响
                browserViewModel.exitIncognito()
                if (settings.clearOnExit) {
                    browserViewModel.clearBrowserData(settings.clearCookiesOnExit, settings.clearCacheOnExit, settings.clearHistoryOnExit)
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    var startupCleared by remember { mutableStateOf(false) }
    LaunchedEffect(settings.clearOnExit) {
        if (settings.clearOnExit && !startupCleared) {
            startupCleared = true
            browserViewModel.clearBrowserData(settings.clearCookiesOnExit, settings.clearCacheOnExit, settings.clearHistoryOnExit)
        }
    }

    // Recreate the page transition when closing a tab from an error page, so the
    // outgoing browser cannot attach the next selected session during its exit animation.
    var browserExitReset by remember { mutableStateOf(0) }
    // 返回是否可以拦截：有可退的页面栈，或浏览器可后退。
    val canHandleBack = navStack.size > 1 || (page == Page.BROWSER && (browserViewModel.selected?.canGoBack == true || browserViewModel.selected?.restrictedEngine != null || browserViewModel.selected?.fakeSite != null))
    // 升级页自己的返回动作（完成时保留安装包离开，否则按放弃更新清理）
    val upgradeBackHandler = remember(currentVisit) { mutableStateOf<(() -> Unit)?>(null) }
    val performBack: () -> Unit = {
        if (page == Page.UPGRADE && upgradeBackHandler.value != null) {
            upgradeBackHandler.value?.invoke()
        } else if (page == Page.BROWSER && (browserViewModel.selected?.canGoBack == true || browserViewModel.selected?.restrictedEngine != null || browserViewModel.selected?.fakeSite != null)) {
            browserViewModel.back { navForward = false; setNavStack(listOf(Page.HOME)) }
        } else {
            goBack()
        }
    }

    // 系统侧滑返回由普通 BackHandler 接管，页面切换动画继续由 AnimatedContent 播放
    BackHandler(enabled = canHandleBack) {
        performBack()
    }

    LaunchedEffect(settings.userAgentMode, settings.customUserAgent, settings.simplifiedUserAgent) {
        browserViewModel.applyCurrentUserAgentToSelected()
    }
    // HTTPS-Only：开关或生效范围变化时同步到 Gecko 运行时
    LaunchedEffect(settings.httpsOnlyEnabled, settings.httpsOnlyMode) {
        browserViewModel.applyHttpsOnly(settings.httpsOnlyEnabled, settings.httpsOnlyMode)
    }
    // 广告拦截：开关变化时同步到 Gecko 运行时、现有会话与内置广告隐藏扩展
    LaunchedEffect(settings.adBlockEnabled) {
        browserViewModel.applyAdBlock(settings.adBlockEnabled)
    }
    val baseColorScheme = resolveColorScheme(settings, useDarkTheme, context)
    val couiStyle = settings.themeStyle.equals("coui", ignoreCase = true)
    val colorScheme = if (couiStyle) couiColorScheme(useDarkTheme, baseColorScheme) else baseColorScheme

    // 无痕浏览态：无痕首页整页深紫，无痕标签浏览页也属于无痕环境。
    // 状态栏与工具栏必须跟着变，否则用户只能从地址栏一圈紫光分辨，太弱。
    val allTabs by browserViewModel.tabs.collectAsState()
    val currentTabId by browserViewModel.selectedId.collectAsState()
    val incognitoActive = when (page) {
        Page.INCOGNITO -> true
        Page.TABS -> tabsIncognito
        Page.BROWSER -> allTabs.firstOrNull { it.id == currentTabId }?.incognito == true
        else -> false
    }

    // 状态栏图标明暗必须跟实际底色一致：
    // - 无痕首页：整页深紫 → 浅色图标
    // - 无痕浏览页：顶栏/状态栏是淡紫 IncognitoTopBarColor → 深色图标
    // - 无痕标签管理页：不再铺深紫，跟随主题表面 → 与其它页面一样跟随深浅
    val incognitoDeepChrome = page == Page.INCOGNITO
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = view.context.findActivity()?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                // 逐个列举底色，不用「取反」推导：
                // - 无痕首页：深紫底 → 浅色图标
                // - 无痕浏览页：淡紫底 → 深色图标
                // - 其余页面（含标签管理页）：跟随主题深浅
                isAppearanceLightStatusBars = when {
                    incognitoDeepChrome || page == Page.UPGRADE -> false
                    page == Page.BROWSER && incognitoActive -> true
                    else -> !useDarkTheme
                }
                // 导航栏区域（手势条）的底色：
                // - 无痕首页：整页深紫 → 浅色图标
                // - 无痕浏览页：底栏与手势条区都铺淡紫 → 深色图标
                // - 标签管理页等其余页面：主题表面 → 跟随深浅
                isAppearanceLightNavigationBars = when {
                    page == Page.UPGRADE -> false
                    page == Page.BROWSER && incognitoActive -> true
                    page == Page.INCOGNITO -> false
                    else -> !useDarkTheme
                }
            }
        }
    }

    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        shapes = if (couiStyle) couiShapes() else Shapes(
            extraSmall = RoundedCornerShape(8.dp),
            small = RoundedCornerShape(12.dp),
            medium = RoundedCornerShape(14.dp),
            large = RoundedCornerShape(20.dp),
            extraLarge = RoundedCornerShape(26.dp)
        ),
        typography = Typography()
    ) {
        CompositionLocalProvider(
            LocalVibrantTheme provides (isVibrantTheme(settings.colorTheme) && !couiStyle),
            LocalCouiStyle provides couiStyle,
            LocalAppDark provides useDarkTheme
        ) {
        CouiThemeScope(enabled = couiStyle, dark = useDarkTheme, seedColor = MaterialTheme.colorScheme.primary) {
        CouiRootScaffold(enabled = couiStyle) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CompositionLocalProvider(LocalCouiOpaqueOverlay provides (page == Page.BROWSER)) {
            Box(Modifier.fillMaxSize()) {
                // 页面跳转动效：前进时新页从右滑入、旧页向左滑出；后退时相反。
                key(browserExitReset) {
                    AnimatedContent(
                        targetState = page,
                        transitionSpec = {
                            val direction = if (navForward) AnimatedContentTransitionScope.SlideDirection.Left else AnimatedContentTransitionScope.SlideDirection.Right
                            slideIntoContainer(direction, animationSpec = tween(260)) togetherWith slideOutOfContainer(direction, animationSpec = tween(260))
                        },
                        label = "page"
                    ) { destination ->
                            val isCurrentVisit = remember(destination, currentVisit) {
                                { destination == navStack.last() && pageVisit === currentVisit }
                            }
                            val onUpgradeBackHandlerChange: ((() -> Unit)?) -> Unit = remember(isCurrentVisit, upgradeBackHandler) {
                                { handler ->
                                    if (isCurrentVisit()) upgradeBackHandler.value = handler
                                }
                            }
                            PageContent(
                                destination = destination,
                                isCurrentVisit = isCurrentVisit,
                                settings = settings,
                                darkTheme = useDarkTheme,
                                searchHistory = settings.searchHistory,
                                settingsStore = settingsStore,
                                browserViewModel = browserViewModel,
                                onInstallDownload = onInstallDownload,
                                scope = scope,
                                context = context,
                                isDefaultBrowser = isDefaultBrowser,
                                requestDefaultBrowser = requestDefaultBrowser,
                                micPermissionLauncher = micPermissionLauncher,
                                tabsIncognito = tabsIncognito,
                                onTabsIncognitoChange = { tabsIncognito = it },
                                tabsEntryIncognito = tabsEntryIncognito,
                                onTabsEntryIncognitoChange = { tabsEntryIncognito = it },
                                navigate = navigate,
                                openBrowser = openBrowser,
                                resetToHome = { navForward = false; setNavStack(listOf(Page.HOME)) },
                                resetToHomeImmediately = { browserExitReset++; navForward = false; setNavStack(listOf(Page.HOME)) },
                                goBack = goBack,
                                onSponsor = { sponsorInfo = true },
                                onLanguage = { showLanguageSheet = true },
                                onExitDebug = exitDebugMode,
                                upgradeRelease = upgradeRelease,
                                onStartUpgrade = startUpgrade,
                                pendingUpgrade = pendingUpgrade,
                                onUpgradeExit = exitUpgrade,
                                onUpgradeBackHandlerChange = onUpgradeBackHandlerChange
                            )
                        }
                    }
                // 管理标签页的状态栏不额外铺色：只让状态栏图标跟随主题，
                // 避免出现「深紫状态栏 + 浅色页面」的撞色（截图 2）
            }
            startupUpdate?.let { release ->
                UpdateDialog(
                    release = release,
                    onDismiss = { startupUpdate = null },
                    onStartUpgrade = startUpgrade
                )
            }
            if (sponsorInfo) SponsorDialog(onDismiss = { sponsorInfo = false })
            // 语言选择面板：挂在当前页之上，点入口就直接弹出，不经过页面切换
            if (showLanguageSheet) {
                LanguageSheet(
                    language = settings.language,
                    setLanguage = { tag ->
                        // 只写 DataStore，不重建 Activity：语言在下次启动时由 attachBaseContext 读取生效。
                        // 同步镜像一份 SharedPreferences，供下次启动同步读到（DataStore 读取是异步的）。
                        if (tag != settings.language) {
                            AppLocale.remember(context, tag)
                            scope.launch { settingsStore.language(tag) }
                            Toast.makeText(context, context.getString(R.string.toast_language_restart), Toast.LENGTH_LONG).show()
                        }
                    },
                    onDismiss = { showLanguageSheet = false }
                )
            }
            if (showFirstRunStorageHint && startupUpdate == null) {
                val dismissStorageHint: () -> Unit = {
                    showFirstRunStorageHint = false
                    scope.launch { settingsStore.storageHintShown(true) }
                }
                if (LocalCouiStyle.current) {
                    // COUI 官方悬浮对话框：标题与说明居中展示，底部胶囊按钮栏
                    CouiOverlayDialog(
                        show = true,
                        title = stringResource(R.string.s038),
                        summary = stringResource(R.string.s039),
                        onDismissRequest = dismissStorageHint,
                        materialBlur = !LocalCouiOpaqueOverlay.current,
                        content = {
                            CouiDialogButtonBar(
                                negative = CouiDialogButtonBarAction(
                                    text = stringResource(R.string.s041),
                                    onClick = dismissStorageHint
                                ),
                                positive = CouiDialogButtonBarAction(
                                    text = stringResource(R.string.s040),
                                    recommended = true,
                                    onClick = {
                                        dismissStorageHint()
                                        externalDirPicker.launch(null)
                                    }
                                )
                            )
                        }
                    )
                } else {
                    AppDialog(
                        onDismissRequest = dismissStorageHint,
                        icon = Icons.Rounded.Folder,
                        title = { Text(stringResource(R.string.s038)) },
                        text = { Text(stringResource(R.string.s039)) },
                        confirmButton = { AppTextButton(onClick = {
                            dismissStorageHint()
                            externalDirPicker.launch(null)
                        }) { Text(stringResource(R.string.s040)) } },
                        dismissButton = { dismiss -> AppTextButton(onClick = dismiss) { Text(stringResource(R.string.s041)) } }
                    )
                }
            }
            // 首启引导第二弹：外部存储提示处理完（或无需提示）后询问是否设为默认浏览器
            if (showDefaultBrowserPrompt && startupUpdate == null && !showFirstRunStorageHint) {
                // 显式标注 () -> Unit：末尾 scope.launch 返回 Job，存进变量后类型会被推成 () -> Job
                val dismissDefaultBrowserPrompt: () -> Unit = {
                    showDefaultBrowserPrompt = false
                    scope.launch { settingsStore.defaultBrowserHintShown(true) }
                }
                if (LocalCouiStyle.current) {
                    CouiOverlayDialog(
                        show = true,
                        title = stringResource(R.string.s042),
                        summary = stringResource(R.string.s043),
                        onDismissRequest = dismissDefaultBrowserPrompt,
                        materialBlur = !LocalCouiOpaqueOverlay.current,
                        content = {
                            CouiDialogButtonBar(
                                negative = CouiDialogButtonBarAction(
                                    text = stringResource(R.string.s041),
                                    onClick = dismissDefaultBrowserPrompt
                                ),
                                positive = CouiDialogButtonBarAction(
                                    text = stringResource(R.string.s044),
                                    recommended = true,
                                    onClick = {
                                        dismissDefaultBrowserPrompt()
                                        requestDefaultBrowser()
                                    }
                                )
                            )
                        }
                    )
                } else {
                    AppDialog(
                        onDismissRequest = dismissDefaultBrowserPrompt,
                        icon = Icons.Rounded.Public,
                        title = { Text(stringResource(R.string.s042)) },
                        text = { Text(stringResource(R.string.s043)) },
                        confirmButton = {
                            AppButton(onClick = {
                                dismissDefaultBrowserPrompt()
                                requestDefaultBrowser()
                            }) { Text(stringResource(R.string.s044)) }
                        },
                        dismissButton = { dismiss -> AppTextButton(onClick = dismiss) { Text(stringResource(R.string.s041)) } }
                    )
                }
            }
            InstallProgressSheet(browserViewModel)

            // 网页请求麦克风且策略为「每次询问」时：按站点询问并记住选择。
            // 允许时若系统尚未授权，则转为系统询问（保留 pendingMicCallback，交给 launcher 回传结果）。
            val micSite = pendingMicSite
            if (micSite != null) {
                val finishMic: (Boolean, Boolean) -> Unit = { allow, remember ->
                    val callback = pendingMicCallback.value
                    val microphoneId = pendingMicId.value
                    if (remember) scope.launch { settingsStore.setSiteMicPermission(micSite, if (allow) "allow" else "deny") }
                    pendingMicSite = null
                    if (allow && !hasRecordAudioPermission(context)) {
                        micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    } else {
                        pendingMicCallback.value = null
                        pendingMicId.value = null
                        if (allow) callback?.grant(null, microphoneId) else callback?.reject()
                    }
                }
                AppDialog(
                    onDismissRequest = { finishMic(false, false) },
                    icon = Icons.Rounded.Mic,
                    title = { Text(stringResource(R.string.s045)) },
                    text = { Text(stringResource(R.string.s046, micSite)) },
                    confirmButton = { AppTextButton(onClick = { finishMic(true, true) }) { Text(stringResource(R.string.s047)) } },
                    // 拒绝会立刻回调并销毁面板，动画无从播放，保持原样
                    dismissButton = { _ -> AppTextButton(onClick = { finishMic(false, true) }) { Text(stringResource(R.string.s048)) } }
                )
            }
            }
        }
        }
        }
        }
    }
}

/**
 * 单个页面的内容渲染。
 *
 * 抽成独立函数是为了让「当前页」与「侧滑返回时下层预渲染的目标页」共用同一份实现：
 * 手势滑动时上方页面被移走，下方显示的必须是真实的目标页（而不是空白），
 * 否则会先看到空白、松手后又瞬间切页，观感断裂。
 */
@Composable
private fun PageContent(
    destination: Page,
    isCurrentVisit: () -> Boolean = { false },
    settings: BrowserSettings,
    darkTheme: Boolean,
    searchHistory: List<String>,
    settingsStore: SettingsStore,
    browserViewModel: BrowserViewModel,
    onInstallDownload: (DownloadEntity, () -> Unit) -> Unit,
    scope: kotlinx.coroutines.CoroutineScope,
    context: Context,
    isDefaultBrowser: Boolean,
    requestDefaultBrowser: () -> Unit,
    micPermissionLauncher: androidx.activity.result.ActivityResultLauncher<String>,
    tabsIncognito: Boolean,
    onTabsIncognitoChange: (Boolean) -> Unit,
    tabsEntryIncognito: Boolean,
    onTabsEntryIncognitoChange: (Boolean) -> Unit,
    navigate: (Page) -> Unit,
    openBrowser: () -> Unit,
    resetToHome: () -> Unit,
    resetToHomeImmediately: () -> Unit,
    goBack: () -> Unit,
    onSponsor: () -> Unit,
    onLanguage: () -> Unit,
    onExitDebug: () -> Unit,
    upgradeRelease: ReleaseInfo?,
    onStartUpgrade: (ReleaseInfo) -> Unit,
    pendingUpgrade: PendingUpgrade?,
    onUpgradeExit: (String?) -> Unit,
    onUpgradeBackHandlerChange: ((() -> Unit)?) -> Unit
) {
    when (destination) {
        Page.HOME -> HomeScreen(
            settings = settings,
            searchHistory = settings.searchHistory,
            onRemoveSearchHistory = { scope.launch { settingsStore.removeSearchHistory(it) } },
            onClearSearchHistory = { scope.launch { settingsStore.clearSearchHistory() } },
            setQuickSites = { scope.launch { settingsStore.quickSites(it) } },
            onOpen = { address ->
                // Home searches always target a normal tab.
                scope.launch { settingsStore.addSearchHistory(address) }
                browserViewModel.loadFromHome(address); navigate(Page.BROWSER)
            },
            onHistory = { navigate(Page.HISTORY) },
            onSettings = { navigate(Page.SETTINGS) },
            onAppRecommendations = { navigate(Page.APP_RECOMMENDATIONS) },
            // 首页头部标签按钮：显示当前普通标签数量，点击进入标签管理
            tabCount = browserViewModel.tabs.collectAsState().value.count { !it.incognito },
            onTabs = { onTabsEntryIncognitoChange(false); onTabsIncognitoChange(false); navigate(Page.TABS) }
        )
        Page.APP_RECOMMENDATIONS -> AppRecommendationsScreen(
            browserViewModel = browserViewModel,
            onInstallDownload = onInstallDownload,
            onBack = goBack
        )
        Page.INCOGNITO -> IncognitoHomeScreen(
            onSearch = { address ->
                // 优先复用当前空白无痕标签，其次复用唯一可用的空白无痕标签；
                // 没有可复用的则新建，
                // 搜索内容随 initialUrl 一起交给新标签，不会落空。
                if (!browserViewModel.loadInIncognito(address)) {
                    browserViewModel.newTab(incognito = true, initialUrl = address)
                }
                navigate(Page.BROWSER)
            },
            onExit = {
                browserViewModel.exitIncognito()
                // 退出后直接回首页：把栈重置成只有首页，避免返回到已关掉的无痕页
                resetToHome()
            }
        )
        Page.BROWSER -> CompositionLocalProvider(LocalCouiOpaqueOverlay provides true) {
            BrowserScreen(
                viewModel = browserViewModel,
                isCurrentVisit = isCurrentVisit,
                settings = settings,
                settingsStore = settingsStore,
                darkTheme = darkTheme,
                onTabs = { incognito -> onTabsEntryIncognitoChange(incognito); onTabsIncognitoChange(incognito); navigate(Page.TABS) },
                onIncognitoHome = { navigate(Page.INCOGNITO) },
                onDownloads = { navigate(Page.DOWNLOADS) },
                onSettings = { navigate(Page.SETTINGS) },
                onOpenDarkReader = { navigate(Page.DARK_READER) },
                // 关掉最后一个标签（或点叉号）后回首页，而不是停在新建的 about 空白页；
                // 无痕环境同样回首页（首页会自动按当前模式进无痕入口）
                onAllTabsClosed = resetToHome,
                onReturnHomeImmediately = resetToHomeImmediately
            )
        }
        Page.TABS -> TabOverview(
            viewModel = browserViewModel,
            incognitoOnly = tabsIncognito,
            incognitoEntry = tabsEntryIncognito,
            onIncognitoOnlyChange = onTabsIncognitoChange,
            onBack = goBack,
            onSelectTab = { id -> browserViewModel.select(id); openBrowser() },
            onExitIncognito = resetToHome,
            onBackToHome = resetToHome,
            // 与浏览器工具栏的「新建标签」弹窗行为保持一致：
            // 选普通 → 新建空白标签并回到浏览页；选无痕 → 新建无痕标签并进入完整无痕页
            onNewTab = { incognito ->
                browserViewModel.newTab(incognito = incognito)
                // 普通新标签同样要替换掉标签管理页，否则返回键会先回到标签管理
                if (incognito) navigate(Page.INCOGNITO) else openBrowser()
            }
        )
        Page.SETTINGS -> SettingsScreen(
            settings = settings,
            isDefaultBrowser = isDefaultBrowser,
            onSetDefaultBrowser = {
                // 直接弹系统询问框由用户选择（不替用户决定）；成功后 OnResume 会自动刷新入口可见性
                requestDefaultBrowser()
            },
            onHistory = { navigate(Page.HISTORY) },
            onBookmarks = { navigate(Page.BOOKMARKS) },
            onGeneralSettings = { navigate(Page.GENERAL_SETTINGS) },
            onLanguage = onLanguage,
            onSiteSettings = { navigate(Page.SITE_SETTINGS) },
            onCookieSettings = { navigate(Page.COOKIE_SETTINGS) },
            onStorage = { navigate(Page.STORAGE) },
            onHttpsOnly = { navigate(Page.HTTPS_ONLY) },
            onWebPermissions = { navigate(Page.WEB_PERMISSIONS) },
            onSecurity = { navigate(Page.SECURITY) },
            onAdBlock = { navigate(Page.ADBLOCK) },
            onNotification = { navigate(Page.NOTIFICATION) },
            onAdvancedSettings = { navigate(Page.ADVANCED_SETTINGS) },
            onNetworkDiagnostics = { navigate(Page.NETWORK_DIAGNOSTICS) },
            onAbout = { navigate(Page.ABOUT) },
            onContactUs = { openInBrowser(context, CONTACT_URL) },
            onBack = goBack
        )
        Page.GENERAL_SETTINGS -> GeneralSettingsScreen(
            settings = settings,
            setMode = { scope.launch { settingsStore.mode(it) } },
            setHardwareAcceleration = { scope.launch { settingsStore.hardwareAcceleration(it) } },
            setColorTheme = { scope.launch { settingsStore.colorTheme(it) } },
            setThemeStyle = { scope.launch { settingsStore.themeStyle(it) } },
            setCustomColor = { scope.launch { settingsStore.customColor(it) } },
            setRootSilentInstall = { scope.launch { settingsStore.rootSilentInstall(it) } },
            setAutoDeleteInstalledPackage = { scope.launch { settingsStore.autoDeleteInstalledPackage(it) } },
            onDownloads = { navigate(Page.DOWNLOADS) },
            onDownloadDirectory = { navigate(Page.DOWNLOAD_DIRECTORY) },
            onBack = goBack
        )
        Page.LANGUAGE -> { /* 语言已改为在当前页直接弹底部面板，此页不再可达 */ }
        Page.ADVANCED_SETTINGS -> AdvancedSettingsScreen(
            onDebug = { navigate(Page.DEBUG) },
            onErrorLogs = { navigate(Page.ERROR_LOGS) },
            onBack = goBack
        )
        Page.DEBUG -> DebugScreen(
            settings = settings,
            onBack = goBack,
            // 退出调试后回设置首页：解锁标志已清，高级设置入口会立即消失，
            // 若只退一层就会停在已失效的高级页，看起来像没退干净
            onExitDebug = onExitDebug
        )
        Page.ERROR_LOGS -> ErrorLogScreen(onBack = goBack)
        Page.NETWORK_DIAGNOSTICS -> NetworkDiagnosticsScreen(onBack = goBack)
        Page.DARK_READER -> DarkReaderPageScreen(
            viewModel = browserViewModel,
            onBack = { if (isCurrentVisit()) goBack() }
        )
        Page.ADBLOCK_SETTINGS -> AdBlockPageScreen(
            viewModel = browserViewModel,
            onBack = { if (isCurrentVisit()) goBack() }
        )
        Page.SITE_SETTINGS -> WebSiteSettingsScreen(
            settings = settings,
            setForceDarkWeb = { scope.launch { settingsStore.forceDarkWeb(it) } },
            onSearchEngine = { navigate(Page.SEARCH_ENGINE) },
            onUserAgent = { navigate(Page.USER_AGENT) },
            onBack = goBack
        )
        Page.COOKIE_SETTINGS -> CookieSettingsScreen(
            settings = settings,
            setCookie = { scope.launch { settingsStore.cookies(it) } },
            setClearOnExit = { enabled, cookies, cache, history -> scope.launch { settingsStore.clearOnExit(enabled, cookies, cache, history) } },
            onHttpsOnly = { navigate(Page.HTTPS_ONLY) },
            onStorage = { navigate(Page.STORAGE) },
            onBack = goBack
        )
        Page.STORAGE -> StorageScreen(
            clearCache = browserViewModel::clearStorageCache,
            clearDownloads = browserViewModel::clearStorageDownloads,
            onBack = goBack
        )
        Page.HTTPS_ONLY -> HttpsOnlyScreen(
            settings = settings,
            onToggle = { scope.launch { settingsStore.httpsOnlyEnabled(it) } },
            onSelectMode = { scope.launch { settingsStore.httpsOnlyMode(it) } },
            onBack = goBack
        )
        Page.WEB_PERMISSIONS -> WebPermissionsScreen(
            settings = settings,
            onClipboard = { navigate(Page.CLIPBOARD_PERMISSION) },
            onExternalApp = { navigate(Page.EXTERNAL_APP_PERMISSION) },
            onMic = { navigate(Page.MIC_PERMISSION) },
            onBack = goBack
        )
        Page.SECURITY -> SecuritySettingsScreen(
            settings = settings,
            onSelectMode = { mode -> scope.launch { settingsStore.securityMode(mode) } },
            onBack = goBack
        )
        Page.ADBLOCK -> {
            // 进入页面时读一次累计拦截次数；开关变化后再读一次——刚切换时计数不会立刻跳，
            // 真正的增量来自之后的页面加载，所以这里不做轮询，避免无意义的后台查询
            var blockedCount by remember { mutableStateOf<Result<Long>?>(null) }
            var countRetry by remember { mutableIntStateOf(0) }
            DisposableEffect(settings.adBlockEnabled, countRetry) {
                var active = true
                blockedCount = null
                browserViewModel.loadBlockedCount { if (active) blockedCount = it }
                onDispose { active = false }
            }
            AdBlockScreen(
                settings = settings,
                setAdBlock = { enabled -> scope.launch { settingsStore.adBlock(enabled) } },
                blockedCount = blockedCount,
                onRetryCount = { countRetry++ },
                onOpenSettings = {
                    if (!settings.adBlockEnabled) {
                        Toast.makeText(context, context.getString(R.string.ad_block_settings_disabled), Toast.LENGTH_SHORT).show()
                    } else {
                        val url = runCatching {
                            val application = context.applicationContext as com.zex.zexbrowse.BrowsiaApplication
                            application.ensureAdBlockExtension()
                            application.adBlockOptionsUrl()
                        }.getOrNull()
                        if (url != null) {
                            browserViewModel.openAdBlockPage(url)
                            navigate(Page.ADBLOCK_SETTINGS)
                        } else {
                            Toast.makeText(context, context.getString(R.string.ad_block_settings_no_page), Toast.LENGTH_SHORT).show()
                        }
                    }
                },
                onBack = goBack
            )
        }
        Page.NOTIFICATION -> NotificationSettingsScreen(onBack = goBack)
        Page.DOWNLOADS -> DownloadsScreen(
            viewModel = browserViewModel,
            onInstallDownload = onInstallDownload,
            onBack = goBack
        )
        Page.BOOKMARKS -> BookmarksScreen(
            settings = settings,
            setQuickSites = { scope.launch { settingsStore.quickSites(it) } },
            onBack = goBack
        )
        Page.HISTORY -> HistoryScreen(viewModel = browserViewModel, hasSearchHistory = settings.searchHistory.isNotEmpty(), onOpen = { url -> browserViewModel.load(url); navigate(Page.BROWSER) }, onBack = goBack)
        Page.DOWNLOAD_DIRECTORY -> DownloadDirectoryScreen(
            settings = settings,
            onSave = { mode, uri, path ->
                scope.launch { settingsStore.downloadDirectory(mode, uri, path) }
                Toast.makeText(context, context.getString(R.string.s051), Toast.LENGTH_SHORT).show()
                goBack()
            },
            onBack = goBack
        )
        Page.SEARCH_ENGINE -> SearchEngineScreen(
            settings = settings,
            onSelect = { scope.launch { settingsStore.searchEngine(it) } },
            setEngines = { scope.launch { settingsStore.customSearchEngines(it) } },
            onBack = goBack
        )
        Page.USER_AGENT -> UserAgentScreen(
            settings = settings,
            onSelect = { scope.launch { settingsStore.userAgentMode(it) } },
            onSimplified = { scope.launch { settingsStore.simplifiedUserAgent(it) } },
            onCustom = { navigate(Page.CUSTOM_USER_AGENT) },
            onBack = goBack
        )
        Page.CUSTOM_USER_AGENT -> CustomUserAgentScreen(
            settings = settings,
            setUserAgents = { scope.launch { settingsStore.customUserAgents(it) } },
            selectUserAgent = { title, ua ->
                scope.launch { settingsStore.customUserAgent(title, ua); settingsStore.userAgentMode("custom") }
            },
            resetUserAgent = { scope.launch { settingsStore.userAgentMode("geckoview") } },
            onBack = goBack
        )
        Page.CLIPBOARD_PERMISSION -> ClipboardPermissionScreen(
            settings = settings,
            onSelect = { scope.launch { settingsStore.clipboardReadPolicy(it) } },
            onClear = {
                scope.launch { settingsStore.clearSitePermissions() }
                Toast.makeText(context, context.getString(R.string.s052), Toast.LENGTH_SHORT).show()
            },
            onBack = goBack
        )
        Page.MIC_PERMISSION -> MicPermissionScreen(
            settings = settings,
            onSelect = { policy ->
                scope.launch { settingsStore.micPolicy(policy) }
                // 同步系统录音权限：始终允许时申请一次，始终拒绝时撤销已授予的授权
                when (policy) {
                    "allow" -> if (!hasRecordAudioPermission(context)) micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    "deny" -> revokeRecordAudioPermission(context)
                }
            },
            onClear = {
                scope.launch { settingsStore.clearSiteMicPermissions() }
                Toast.makeText(context, context.getString(R.string.s052), Toast.LENGTH_SHORT).show()
            },
            onBack = goBack
        )
        Page.EXTERNAL_APP_PERMISSION -> SimplePolicyScreen(
            title = stringResource(R.string.s053),
            description = stringResource(R.string.s054),
            options = listOf("ask" to stringResource(R.string.s055), "allow" to stringResource(R.string.s047), "deny" to stringResource(R.string.s056)),
            current = settings.externalAppPolicy,
            onSelect = { scope.launch { settingsStore.externalAppPolicy(it) } },
            onBack = goBack
        )
        Page.UPGRADE -> {
            val release = upgradeRelease
            if (release == null) {
                // 目标版本丢失（极端情况下状态未恢复）：回到上一页，不留空白页
                LaunchedEffect(Unit) { if (isCurrentVisit()) goBack() }
            } else {
                UpgradeScreen(
                    release = release,
                    pendingApkPath = pendingUpgrade?.takeIf { it.release.version == release.version }?.apkPath,
                    rootSilentInstall = settings.rootSilentInstall,
                    onExit = { deferredPath -> if (isCurrentVisit()) onUpgradeExit(deferredPath) },
                    onBackHandlerChange = onUpgradeBackHandlerChange
                )
            }
        }
        Page.ABOUT -> AboutScreen(
            settings = settings,
            setAutoCheckUpdates = { scope.launch { settingsStore.autoCheckUpdates(it) } },
            setUpdateChannel = { scope.launch { settingsStore.updateChannel(it) } },
            onSponsor = onSponsor,
            onStartUpgrade = onStartUpgrade,
            pendingUpgrade = pendingUpgrade?.release,
            onBack = goBack
        )
    }
}

/**
 * 输入态下点击页面空白处就清除焦点（键盘、光晕、下拉面板一并收起）。
 *
 * 必须挂在页面根容器上：挂在输入框自身时，框外区域的点击根本不会派发到它。
 *
 * 用 Final 阶段 + 坐标判定：
 * - 不能靠 Main/Initial 的 isConsumed（LazyColumn 与可点卡片会先消费事件，
 *   且输入框自身的点击也会被消费），否则要么收不起、要么误收起；
 * - Final 是所有子节点处理完的最后阶段，这里只看坐标：
 *   按下位置落在输入框外才 clearFocus。
 * 这样点搜索框内部时坐标命中范围而直接跳过，不会先把焦点清掉再拿回（避免光晕闪一下）。
 *
 * @param enabled 仅当搜索框处于输入态时为 true，其余时候完全不拦截事件
 * @param inputYRange 输入框在根坐标系中的纵向范围；为 null 时退回事件消费判定
 */
private fun Modifier.dismissFocusOnOutsideTap(
    enabled: Boolean,
    focusManager: androidx.compose.ui.focus.FocusManager,
    inputYRange: ClosedFloatingPointRange<Float>? = null
): Modifier = this.composed {
    var coordinates by remember { mutableStateOf<androidx.compose.ui.layout.LayoutCoordinates?>(null) }
    if (!enabled) this else this.onGloballyPositioned { coordinates = it }.pointerInput(inputYRange, focusManager) {
        awaitPointerEventScope {
            while (true) {
                val event = awaitPointerEvent(androidx.compose.ui.input.pointer.PointerEventPass.Final)
                if (event.type != PointerEventType.Press) continue
                if (inputYRange != null) {
                    // 有输入框范围：按坐标判定，落在框内就不收起
                    val position = event.changes.firstOrNull()?.position ?: continue
                    val layout = coordinates?.takeIf { it.isAttached } ?: continue
                    val y = layout.localToRoot(position).y
                    if (y in inputYRange) continue
                } else if (event.changes.any { it.isConsumed }) {
                    // 无范围信息：退回事件消费判定
                    continue
                }
                focusManager.clearFocus()
            }
        }
    }
}

/**
 * 底部工具栏的毛玻璃容器。
 *
 * @param tint 可选的覆盖底色（如无痕态传入紫色）；为 null 时用主题表面色
 */
@Composable
private fun GlassSurface(modifier: Modifier = Modifier, tint: Color? = null, contentColor: Color? = null, content: @Composable RowScope.() -> Unit) {
    val containerColor = tint ?: MaterialTheme.colorScheme.surface.copy(alpha = 0.82f)
    Surface(
        modifier = modifier,
        color = containerColor,
        contentColor = contentColor ?: androidx.compose.material3.contentColorFor(containerColor),
        tonalElevation = 3.dp,
        shape = MaterialTheme.shapes.extraLarge
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, content = content)
    }
}

@Composable
private fun appBackIcon(): androidx.compose.ui.graphics.vector.ImageVector =
    if (LocalCouiStyle.current) COUIIcons.Back else Icons.Default.ArrowBack

@Composable
private fun appMoreIcon(): androidx.compose.ui.graphics.vector.ImageVector =
    if (LocalCouiStyle.current) COUIIcons.More else Icons.Default.MoreVert

@Composable
private fun appAddIcon(): androidx.compose.ui.graphics.vector.ImageVector =
    if (LocalCouiStyle.current) COUIIcons.Add else Icons.Default.Add

@Composable
private fun appCloseIcon(): androidx.compose.ui.graphics.vector.ImageVector =
    if (LocalCouiStyle.current) COUIIcons.Close else Icons.Default.Close

@Composable
private fun appDeleteIcon(): androidx.compose.ui.graphics.vector.ImageVector =
    if (LocalCouiStyle.current) COUIIcons.Delete else Icons.Default.Delete

/**
 * 首页头部：品牌名 + 时钟 + 标签管理/历史/设置入口。
 *
 * 不用 TopAppBar：首页内容本身可以滚到它下面，悬浮的渐变头图能带来更强的层次感；
 * 这里只保留一条轻量标题行，把主要空间留给搜索与常用站点。
 * 右侧三个按钮都是标准 IconButton（48dp 触控区）、同一抹 onSurfaceVariant 颜色，
 * 等距排列，不单独设置尺寸与间距，保证三者视觉重量一致。
 *
 * @param tabCount 当前标签数量，为 0 时不显示徽标
 * @param onTabs 进入标签管理
 * @param onHistory 进入历史页
 * @param onSettings 进入设置页
 */
@Composable
private fun HomeHeader(
    onMenu: () -> Unit,
    menuExpanded: Boolean = false,
    onMenuDismiss: () -> Unit = {},
    onTabs: () -> Unit = {},
    tabCount: Int = 0,
    onHistory: () -> Unit = {},
    onSettings: () -> Unit = {}
) {
    Row(
        Modifier.fillMaxWidth().padding(top = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                "Browsia",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(2.dp))
            ClockText()
        }
        // 顶栏只留一个竖三点：标签、历史、设置统一收进菜单
        Box {
            AppIconButton(onClick = onMenu) {
                AppIcon(appMoreIcon(), stringResource(R.string.home_menu_title), tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (LocalCouiStyle.current) {
                val items = listOf(
                    CouiDropdownItem(
                        text = stringResource(R.string.home_menu_tabs),
                        icon = { modifier -> AppIcon(Icons.Default.Tab, null, modifier, tint = couiOptionColor("tabs")) },
                        onClick = onTabs
                    ),
                    CouiDropdownItem(
                        text = stringResource(R.string.home_menu_history),
                        icon = { modifier -> AppIcon(Icons.Default.History, null, modifier, tint = couiOptionColor("history")) },
                        onClick = onHistory
                    ),
                    CouiDropdownItem(
                        text = stringResource(R.string.home_menu_settings),
                        icon = { modifier -> AppIcon(Icons.Default.Settings, null, modifier, tint = couiOptionColor("settings")) },
                        onClick = onSettings
                    )
                )
                CouiNavigationPopupMenu(
                    show = menuExpanded,
                    items = items,
                    onDismissRequest = onMenuDismiss
                )
            }
        }
    }
}

/**
 * 首页右上角竖三点的菜单面板。
 *
 * 用卡片行而不是纯文字列表：和设置页的入口卡片保持一致，
 * 后续加更多入口时也不会变成一列干巴巴的文本。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeMenuSheet(
    onTabs: () -> Unit,
    tabCount: Int,
    onHistory: () -> Unit,
    onSettings: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val run: (() -> Unit) -> Unit = { action ->
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
            action()
        }
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        if (LocalCouiStyle.current) {
            val scheme = CouiTheme.colorScheme
            CouiCard(
                modifier = Modifier.fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp)
            ) {
                CouiCardListGroup {
                    item {
                        CouiBasicComponent(
                            title = stringResource(R.string.home_menu_tabs),
                            onClick = { run(onTabs) },
                            startAction = { AppIcon(Icons.Default.Tab, null, tint = scheme.primary, modifier = Modifier.size(24.dp)) },
                            endActions = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (tabCount > 0) {
                                        Text(tabCount.toString(), style = MaterialTheme.typography.bodySmall, color = scheme.labelSecondary)
                                        Spacer(Modifier.width(8.dp))
                                    }
                                    AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.labelTertiary, modifier = Modifier.size(20.dp))
                                }
                            }
                        )
                    }
                    item {
                        CouiBasicComponent(
                            title = stringResource(R.string.home_menu_history),
                            onClick = { run(onHistory) },
                            startAction = { AppIcon(Icons.Default.History, null, tint = scheme.primary, modifier = Modifier.size(24.dp)) },
                            endActions = { AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.labelTertiary, modifier = Modifier.size(20.dp)) }
                        )
                    }
                    item {
                        CouiBasicComponent(
                            title = stringResource(R.string.home_menu_settings),
                            onClick = { run(onSettings) },
                            startAction = { AppIcon(Icons.Default.Settings, null, tint = scheme.primary, modifier = Modifier.size(24.dp)) },
                            endActions = { AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.labelTertiary, modifier = Modifier.size(20.dp)) }
                        )
                    }
                }
            }
        } else {
            Column(
                Modifier.fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HomeMenuRow(
                    icon = Icons.Default.Tab,
                    title = stringResource(R.string.home_menu_tabs),
                    badge = tabCount.takeIf { it > 0 }?.toString(),
                    onClick = { run(onTabs) }
                )
                HomeMenuRow(
                    icon = Icons.Default.History,
                    title = stringResource(R.string.home_menu_history),
                    onClick = { run(onHistory) }
                )
                HomeMenuRow(
                    icon = Icons.Default.Settings,
                    title = stringResource(R.string.home_menu_settings),
                    onClick = { run(onSettings) }
                )
            }
        }
    }
}

/** 菜单行：卡片 + 图标块 + 标题（可选 Beta 徽标）+ 箭头 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeMenuRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String? = null,
    badge: String? = null,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(36.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = MaterialTheme.shapes.small
            ) {
                Box(contentAlignment = Alignment.Center) {
                    AppIcon(icon, null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(title, style = MaterialTheme.typography.titleSmall)
                    if (badge != null) {
                        Spacer(Modifier.width(6.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = MaterialTheme.shapes.extraSmall
                        ) {
                            Text(
                                badge,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                            )
                        }
                    }
                }
                if (subtitle != null) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            AppIcon(
                Icons.Default.KeyboardArrowRight,
                null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/** 首页顶栏时钟：独立状态，每秒只重组自身，避免拖拽整个 HomeScreen 重组导致掉帧 */
@Composable
private fun ClockText() {
    val pattern = stringResource(R.string.s057)
    var now by remember { mutableStateOf(Date()) }
    LaunchedEffect(Unit) { while (true) { now = Date(); kotlinx.coroutines.delay(1_000) } }
    Text(SimpleDateFormat(pattern, Locale.getDefault()).format(now), style = MaterialTheme.typography.labelSmall)
}

/**
 * 首页：品牌标题头、搜索框、应用推荐入口与常用站点。
 *
 * 视觉上由整屏竖向氛围色打底，内容层叠在其上滚动。
 * 交互上负责两件页面级的事：
 * 1. 搜索框获得焦点时，接管「点击页面空白处」以收起输入态（光晕与键盘一并熄灭）；
 * 2. 提交搜索后交由 [onOpen] 跳转，历史记录由调用方决定是否写入。
 *
 * @param settings 浏览器设置（当前用于读取常用站点列表）
 * @param searchHistory 历史搜索词，用于输入框下拉建议
 * @param onRemoveSearchHistory 删除单条历史
 * @param onClearSearchHistory 清空全部搜索历史（COUI 搜索历史面板的清除按钮）
 * @param setQuickSites 保存常用站点（书签）列表
 * @param onOpen 提交搜索或打开网址
 * @param onHistory 进入历史页
 * @param onSettings 进入设置页
 * @param onAppRecommendations 进入应用推荐页
 * @param tabCount 当前标签数量，用于头部标签按钮的徽标
 * @param onTabs 从首页进入标签管理
 */
@Composable
private fun HomeScreen(settings: BrowserSettings, searchHistory: List<String>, onRemoveSearchHistory: (String) -> Unit, onClearSearchHistory: () -> Unit, setQuickSites: (String) -> Unit, onOpen: (String) -> Unit, onHistory: () -> Unit, onSettings: () -> Unit, onAppRecommendations: () -> Unit, tabCount: Int = 0, onTabs: () -> Unit = {}) {
    // 首页可能复用无痕标签；输入内容不能写入 Activity 的 savedInstanceState。
    var query by remember { mutableStateOf("") }
    val bookmarks = remember(settings.quickSites) { decodeBookmarks(settings.quickSites) }
    var showQuickSiteDialog by remember { mutableStateOf(false) }
    var editingBookmark by remember { mutableStateOf<QuickSite?>(null) }
    // 右上角竖三点的菜单面板
    var showMenu by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current
    // 搜索框是否处于输入态：用于决定要不要在页面级别接管“点空白处”
    var searchFocused by remember { mutableStateOf(false) }
    // 搜索框纵向范围：点中框内时保留焦点，否则才收起。
    // 搜索框横向铺满，纵向命中就代表点中了它。
    var searchTop by remember { mutableStateOf(0f) }
    var searchBottom by remember { mutableStateOf(0f) }

    // 无限循环的相位：驱动顶部色缓慢往复（仅 MD3 使用）
    val gradientTransition = rememberInfiniteTransition(label = "homeHeaderGradient")
    val gradientPhase by gradientTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6_500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "homeHeaderGradientPhase"
    )
    // 缤纷色彩：首页顶部换成三色淡彩呼吸，而不是单一色相
    val vibrant = isVibrantTheme(settings.colorTheme) && !LocalCouiStyle.current

    Box(
        Modifier
            .fillMaxSize()
            // 输入态下点页面其他位置即退出输入；点中搜索框本身则保留焦点
            .dismissFocusOnOutsideTap(
                searchFocused,
                focusManager,
                inputYRange = if (searchBottom > searchTop) searchTop..searchBottom else null
            )
    ) {
        if (LocalCouiStyle.current) {
            // COUI 风格首页：HyperOS 3 官方动态着色器背景（仅 COUI 使用）
            HomeShaderBackground(
                modifier = Modifier.fillMaxSize(),
                baseColor = appPageBackground(),
                dark = LocalAppDark.current
            )
        } else {
            // MD3 风格首页：恢复原有氛围色竖向渐变
            val surfaceColor = appPageBackground()
            val primaryTone = MaterialTheme.colorScheme.primaryContainer
            val tertiaryTone = MaterialTheme.colorScheme.tertiaryContainer
            val secondaryTone = MaterialTheme.colorScheme.secondaryContainer
            val topTone: Color
            val midTone: Color
            val lowTone: Color
            if (vibrant) {
                val pal = vibrantPalette
                val size = pal.size
                val pos = gradientPhase * size
                fun paletteAt(offset: Float): Color {
                    val p = (pos + offset) % size
                    val i = p.toInt().coerceIn(0, size - 1)
                    val frac = p - i
                    return androidx.compose.ui.graphics.lerp(pal[i], pal[(i + 1) % size], frac)
                }
                topTone = paletteAt(0f)
                midTone = paletteAt(size / 3f)
                lowTone = paletteAt(size * 2f / 3f)
            } else {
                topTone = androidx.compose.ui.graphics.lerp(primaryTone, tertiaryTone, gradientPhase * 0.5f)
                midTone = androidx.compose.ui.graphics.lerp(tertiaryTone, secondaryTone, gradientPhase * 0.5f)
                lowTone = androidx.compose.ui.graphics.lerp(secondaryTone, primaryTone, gradientPhase)
            }
            val topAlpha = if (vibrant) 0.42f else 0.80f
            val midAlpha = if (vibrant) 0.26f else 0.45f
            val lowAlpha = if (vibrant) 0.14f else 0.22f
            val tailAlpha = if (vibrant) 0.05f else 0.06f
            Box(
                Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.00f to topTone.copy(alpha = topAlpha),
                            0.18f to midTone.copy(alpha = midAlpha),
                            0.38f to lowTone.copy(alpha = lowAlpha),
                            0.62f to androidx.compose.ui.graphics.lerp(lowTone, surfaceColor, 0.5f).copy(alpha = tailAlpha),
                            0.82f to surfaceColor.copy(alpha = 0.35f),
                            1.00f to surfaceColor
                        )
                    )
            )
        }

        Column(
            // 内容整体可滚动：书签多、系统字体放大时底部也不会不可达
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HomeHeader(
                onMenu = { showMenu = true },
                menuExpanded = showMenu,
                onMenuDismiss = { showMenu = false },
                onTabs = { showMenu = false; onTabs() },
                tabCount = tabCount,
                onHistory = { showMenu = false; onHistory() },
                onSettings = { showMenu = false; onSettings() }
            )

            // 搜索框：毛玻璃卡片样式（半透明底 + 描边 + 聚焦发光环）。
            // 点击输入框之外的任意位置会先清掉焦点，光晕随之熄灭。
            if (LocalCouiStyle.current) {
                CouiHomeSearchField(
                    value = query,
                    onValueChange = { query = it },
                    onSubmit = { keyword -> if (keyword.isNotBlank()) onOpen(keyword) },
                    searchHistory = searchHistory,
                    onClearHistory = onClearSearchHistory,
                    onFocusChange = { searchFocused = it },
                    label = stringResource(R.string.s091),
                    modifier = Modifier.padding(top = 18.dp)
                        .onGloballyPositioned { coords ->
                            val pos = coords.positionInRoot()
                            searchTop = pos.y
                            searchBottom = pos.y + coords.size.height
                        }
                )
            } else {
                AddressInput(
                    value = query,
                    onValueChange = { query = it },
                    onSubmit = { onOpen(query) },
                    searchHistory = searchHistory,
                    onRemoveHistory = onRemoveSearchHistory,
                    onSearchFocusChange = { searchFocused = it },
                    modifier = Modifier.padding(top = 18.dp)
                        .onGloballyPositioned { coords ->
                            val pos = coords.positionInRoot()
                            searchTop = pos.y
                            searchBottom = pos.y + coords.size.height
                        }
                )
            }

            Spacer(Modifier.height(20.dp))
            AppRecommendationEntry(vibrant = vibrant, onClick = onAppRecommendations)

            Spacer(Modifier.height(24.dp))
            // 常用站点标题行：左边标题 + 数量，右边「添加」
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.s060), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    if (bookmarks.isNotEmpty()) {
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                bookmarks.size.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                if (LocalCouiStyle.current) {
                    AppButton(
                        onClick = { showQuickSiteDialog = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    ) {
                        AppIcon(appAddIcon(), null, Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(stringResource(R.string.s061))
                    }
                } else {
                    FilledTonalButton(onClick = { showQuickSiteDialog = true }, contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)) {
                        AppIcon(appAddIcon(), null, Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(stringResource(R.string.s061))
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            BookmarkGrid(
                sites = bookmarks,
                vibrant = vibrant,
                onOpen = onOpen,
                onEdit = { editingBookmark = it },
                onDelete = { site -> setQuickSites(encodeBookmarks(bookmarks.filter { it.url != site.url })) }
            )
            Spacer(Modifier.height(24.dp))
        }
    }

    if (showQuickSiteDialog) {
        BookmarkDialog(
            onSubmit = { site ->
                setQuickSites(encodeBookmarks(bookmarks + site))
                showQuickSiteDialog = false
            },
            onDismiss = { showQuickSiteDialog = false }
        )
    }

    val editing = editingBookmark
    if (editing != null) {
        BookmarkDialog(
            initial = editing,
            onSubmit = { site ->
                setQuickSites(encodeBookmarks(bookmarks.map { if (it.url == editing.url) site else it }))
                editingBookmark = null
            },
            onDismiss = { editingBookmark = null }
        )
    }

    if (showMenu && !LocalCouiStyle.current) {
        HomeMenuSheet(
            onTabs = onTabs,
            tabCount = tabCount,
            onHistory = onHistory,
            onSettings = onSettings,
            onDismiss = { showMenu = false }
        )
    }
}

@Composable
private fun DocumentPromptHost(viewModel: BrowserViewModel) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var filePickerCallback by remember { mutableStateOf<((Array<Uri>?) -> Unit)?>(null) }
    var choicePrompt by remember { mutableStateOf<Pair<ChoicePromptData, (Set<Int>?) -> Unit>?>(null) }
    fun finishFile(uris: Array<Uri>?) {
        val callback = filePickerCallback
        filePickerCallback = null
        callback?.invoke(uris)
    }
    fun finishChoice(picked: Set<Int>?) {
        val callback = choicePrompt?.second
        choicePrompt = null
        callback?.invoke(picked)
    }
    val filePickerSingle = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        val callback = filePickerCallback
        if (callback != null) {
            if (uri == null) {
                finishFile(null)
            } else {
                scope.launch {
                    val local = withContext(Dispatchers.IO) { copyUriToCacheForUpload(context, uri) }
                    if (filePickerCallback === callback) finishFile(local?.let { arrayOf(it) })
                }
            }
        }
    }
    val filePickerMultiple = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris ->
        val callback = filePickerCallback
        if (callback != null) {
            if (uris.isNullOrEmpty()) {
                finishFile(null)
            } else {
                scope.launch {
                    val locals = withContext(Dispatchers.IO) { uris.mapNotNull { copyUriToCacheForUpload(context, it) } }
                    if (filePickerCallback === callback) finishFile(locals.takeIf { it.isNotEmpty() }?.toTypedArray())
                }
            }
        }
    }
    DisposableEffect(viewModel) {
        val fileHandler: (Array<out String>?, Boolean, (Array<Uri>?) -> Unit) -> Unit =
            { mimeTypes, multiple, callback ->
                // 上一次请求若没正常收尾，先把它置空再处理本次请求：
                // 直接丢弃新请求会让网页点了上传却毫无反应
                filePickerCallback?.invoke(null)
                val mimes = mimeTypes?.toList()?.takeIf { it.isNotEmpty() }?.toTypedArray() ?: arrayOf("*/*")
                filePickerCallback = callback
                // 启动选择器可能失败（例如前台 Activity 不可用），失败时立刻回传空，
                // 避免回调一直挂着导致后续请求全部失效
                runCatching {
                    if (multiple) filePickerMultiple.launch(mimes) else filePickerSingle.launch(mimes)
                }.onFailure {
                    filePickerCallback = null
                    callback(null)
                }
            }
        val choiceHandler: (ChoicePromptData, (Set<Int>?) -> Unit) -> Unit = { data, callback ->
            finishChoice(null)
            choicePrompt = data to callback
        }
        viewModel.filePickerHandler = fileHandler
        viewModel.choicePromptHandler = choiceHandler
        onDispose {
            if (viewModel.filePickerHandler === fileHandler) viewModel.filePickerHandler = null
            if (viewModel.choicePromptHandler === choiceHandler) viewModel.choicePromptHandler = null
            finishFile(null)
            finishChoice(null)
        }
    }
    // A sheet can finish its hide animation after its request has been replaced.
    choicePrompt?.let { request ->
        key(request) {
            ChoicePromptSheet(data = request.first) { picked ->
                if (choicePrompt === request) finishChoice(picked)
            }
        }
    }
}

/**
 * 应用推荐页的屏幕状态。
 *
 * 用单一枚举而非「可空 Boolean + 布尔派生」的原因：Crossfade 过渡期间会同时
 * 组合并绘制退出与进入两份内容，若退出那份回头去读一个已经变了的变量，
 * 就会在过渡中画出错误的状态（表现为加载完成后闪一下报错页）。
 * 枚举把每个状态固化成独立值，退出内容始终重放它自己的状态。
 */
private enum class RecommendScreenState { LOADING, OFFLINE, READY }

/**
 * 应用推荐列表页。
 *
 * 下载行为沿用本应用已有的下载体系：
 * - APK 直链 → 走应用内下载（下载目录遵循「下载设置」的配置）；
 * - 网页/网盘类链接 → 交给系统处理，由系统默认浏览器或用户选择的应用打开。
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun AppRecommendationsScreen(
    browserViewModel: BrowserViewModel,
    onInstallDownload: (DownloadEntity, () -> Unit) -> Unit,
    onBack: () -> Unit
) {
    // 当前打开的分类；为 null 时展示分类卡片列表
    var openCategory by remember { mutableStateOf<RecommendCategory?>(null) }
    // 屏幕状态：加载中 / 不通 / 已就绪
    var screenState by remember { mutableStateOf(RecommendScreenState.LOADING) }
    // 重试计数：每次点重试递增，驱动下面的 LaunchedEffect 重新探测
    var probeAttempt by remember { mutableStateOf(0) }

    // 分类页是应用推荐内部的二级页面：返回键与侧滑返回应先退回分类列表。
    // 本回调注册在页面层，晚于外层整页返回的回调注册，因此优先级更高；
    // 若不加这一层，系统返回会直接弹出导航栈里的本页，表现为「跳回首页」。
    BackHandler(enabled = openCategory != null) {
        openCategory = null
    }

    // 已进入分类页：直接交给分类页，本页不再渲染任何内容
    val category = openCategory
    if (category != null) {
        RecommendCategoryScreen(
            category = category,
            browserViewModel = browserViewModel,
            onInstallDownload = onInstallDownload,
            onBack = { openCategory = null }
        )
        return
    }

    LaunchedEffect(probeAttempt) {
        screenState = RecommendScreenState.LOADING
        // 瞬时失败很常见（DNS 未就绪、首个连接被重置、弱网丢包）。
        // 若第一次失败就写 OFFLINE，Crossfade 会真的把报错页画出来，
        // 等第二次成功再淡入内容，用户看到的就是「瞬间报错页随后正常」。
        // 因此失败不写状态，先静默重试；两次都失败才确定是不通。
        var ok = NetworkProbe.isReachable()
        if (!ok) {
            kotlinx.coroutines.delay(600)
            ok = NetworkProbe.isReachable()
        }
        screenState = if (ok) RecommendScreenState.READY else RecommendScreenState.OFFLINE
    }

    // 警示牌默认展开，由用户手动收起。
    // 状态用 remember 而非 rememberSaveable：离开页面时组合被销毁，
    // 重新进入会重建并回到展开状态，避免上次的收起状态粘住。
    var noticeExpanded by remember { mutableStateOf(true) }

    AppScaffold(
        topBar = {
            AppTopAppBar(
                title = stringResource(R.string.s062),
                navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }
            )
        }
    ) { padding ->
        val layoutDirection = LocalLayoutDirection.current
        // 三态 Crossfade：key 直接是屏幕状态本身，退出内容始终重放它自己的
        // 状态值，不会再回头读到「已经变成 READY」的变量而画成报错页
        Crossfade(
            targetState = screenState,
            animationSpec = tween(durationMillis = 320),
            label = "recommendationsCrossfade"
        ) { state ->
            when (state) {
                // 探测中：形变指示器自带官方容器背景（圆形色块），
                // 不传 polygons 即使用官方的 7 种默认形状序列
                RecommendScreenState.LOADING -> {
                    if (LocalCouiStyle.current) {
                        Box(Modifier.fillMaxSize().padding(padding))
                    } else {
                        Box(
                            Modifier.fillMaxSize().padding(padding),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                AppLoadingSpinner(size = 64.dp)
                                Spacer(Modifier.height(20.dp))
                                Text(
                                    stringResource(R.string.recommend_loading),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
                // 不通：给出提示与重试入口
                RecommendScreenState.OFFLINE -> Box(
                    Modifier.fillMaxSize().padding(padding).padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        AppIcon(
                            Icons.Rounded.CloudOff,
                            null,
                            modifier = Modifier.size(44.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(14.dp))
                        Text(
                            stringResource(R.string.recommend_offline),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(18.dp))
                        if (LocalCouiStyle.current) {
                            AppButton(onClick = { probeAttempt++ }) {
                                Text(stringResource(R.string.recommend_retry))
                            }
                        } else {
                            FilledTonalButton(onClick = { probeAttempt++ }) {
                                Text(stringResource(R.string.recommend_retry))
                            }
                        }
                    }
                }
                // 就绪：分类卡片列表，点击进入各分类详情页
                RecommendScreenState.READY -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = padding.calculateStartPadding(layoutDirection) + 16.dp,
                        end = padding.calculateEndPadding(layoutDirection) + 16.dp,
                        top = padding.calculateTopPadding() + 16.dp,
                        bottom = padding.calculateBottomPadding() + 16.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text(stringResource(R.string.s064), style = MaterialTheme.typography.titleMedium)
                    }
                    item {
                        Text(stringResource(R.string.s065), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    // 法规与服务调整警示牌：置于列表标题之后、分类卡片之前。
                    // 收起/展开由警示牌自己在内部处理，列表下方内容随之伸缩。
                    item {
                        RecommendationServiceNotice(
                            expanded = noticeExpanded,
                            onToggle = { noticeExpanded = !noticeExpanded }
                        )
                    }
                    items(recommendCategoryMeta.size) { index ->
                        val meta = recommendCategoryMeta[index]
                        val count = countInCategory(meta.category)
                        if (count > 0) {
                            RecommendationCategoryCard(
                                meta = meta,
                                count = count,
                                iconIndex = index,
                                onClick = { openCategory = meta.category }
                            )
                        }
                    }
                    // 网络提示置于列表末尾：完整读完推荐内容后才看到，且与上述
                    // 法规警示牌（errorContainer）区分开，用中性色不抢注意力
                    item { RecommendationNetworkNotice() }
                }
            }
        }
    }
    if (LocalCouiStyle.current) {
        CouiLoadingDialog(
            show = screenState == RecommendScreenState.LOADING,
            text = stringResource(R.string.recommend_loading),
            // 加载中禁止点击外部或返回误触退出
            onDismissRequest = null
        )
    }
}

/**
 * 分类详情页：展示单一分类下的推荐条目。
 *
 * 下载/弹窗逻辑与原先的推荐页一致，只是作用范围缩到该分类：
 * - APK 直链 → 应用内下载；
 * - 网页/网盘 → 二次说明后交给系统浏览器；
 * - 弹窗状态全部留在本页，返回分类列表时自然丢弃。
 */
@Composable
private fun RecommendCategoryScreen(
    category: RecommendCategory,
    browserViewModel: BrowserViewModel,
    onInstallDownload: (DownloadEntity, () -> Unit) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var detail by remember { mutableStateOf<RecommendedApp?>(null) }
    var downloadingApp by remember { mutableStateOf<RecommendedApp?>(null) }
    var downloadId by remember { mutableStateOf<String?>(null) }
    var browserNoticeApp by remember { mutableStateOf<RecommendedApp?>(null) }

    val meta = recommendCategoryMeta.firstOrNull { it.category == category }
    val apps = remember(category) { appsInCategory(category) }

    AppScaffold(
        topBar = {
            AppTopAppBar(
                title = stringResource(meta?.titleRes ?: R.string.s062),
                navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }
            )
        }
    ) { padding ->
        val layoutDirection = LocalLayoutDirection.current
        if (apps.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text(
                    stringResource(R.string.recommend_cat_empty),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            val coui = LocalCouiStyle.current
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = padding.calculateStartPadding(layoutDirection) + 16.dp,
                    end = padding.calculateEndPadding(layoutDirection) + 16.dp,
                    top = padding.calculateTopPadding() + 16.dp,
                    bottom = padding.calculateBottomPadding() + 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (coui) {
                    item {
                        CouiCard(modifier = Modifier.fillMaxWidth()) {
                            CouiCardListGroup {
                                apps.forEach { app ->
                                    item {
                                        CouiBasicComponent(
                                            title = app.displayName,
                                            summary = app.summary,
                                            onClick = { detail = app },
                                            startAction = {
                                                AppIcon(
                                                    app.icon,
                                                    null,
                                                    tint = couiOptionColor(app.displayName),
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            },
                                            endActions = {
                                                AppIcon(
                                                    Icons.Default.KeyboardArrowRight,
                                                    null,
                                                    tint = CouiTheme.colorScheme.labelTertiary,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    items(apps.size) { index ->
                        val app = apps[index]
                        RecommendationCard(app = app, iconIndex = index) { detail = app }
                    }
                }
            }
        }
    }

    detail?.let { app ->
        RecommendationInfoDialog(
            app = app,
            onDownload = {
                detail = null
                when {
                    app.isApk -> {
                        downloadingApp = app
                        browserViewModel.enqueueDownload(app.downloadUrl, app.fileName, "") { id -> downloadId = id }
                    }
                    // 网页/网盘类链接：先弹二次说明（下载步骤、网盘提取码等），确认后再交给系统打开
                    app.browserNotice != null -> browserNoticeApp = app
                    else -> openInBrowser(context, app.downloadUrl)
                }
            },
            onDismiss = { detail = null }
        )
    }

    downloadingApp?.let { app ->
        // 下载列表的订阅只发生在弹窗内部：下载过程中进度每秒会更新多次，
        // 若在页面层订阅，每次更新都会让下面整个推荐卡片列表重组，产生卡顿。
        RecommendationDownloadDialogHost(
            app = app,
            downloads = browserViewModel.downloads,
            downloadId = downloadId,
            onInstall = { record ->
                onInstallDownload(record) {
                    if (downloadId == record.id) {
                        downloadingApp = null
                        downloadId = null
                    }
                }
            },
            onCancelDownload = {
                // 按地址定位任务：记录 Id 可能还没回填，但地址一定是对的
                browserViewModel.cancelAndRemoveDownloadByUrl(app.downloadUrl)
            },
            onDismiss = { downloadingApp = null; downloadId = null }
        )
    }

    val noticeApp = browserNoticeApp
    val notice = noticeApp?.browserNotice
    if (noticeApp != null && notice != null) {
        BrowserNoticeDialog(
            notice = notice,
            onOpen = { browserNoticeApp = null; openInBrowser(context, noticeApp.downloadUrl) },
            onDismiss = { browserNoticeApp = null }
        )
    }
}

/**
 * 用外部浏览器打开链接。
 *
 * 设计原则：永远不替用户指定「用哪个浏览器」。
 *
 * Android 没有公开 API 可以查询「别人的默认浏览器是谁」（RoleManager 只公开
 * isRoleAvailable / isRoleHeld / createRequestRoleIntent）。能反映当前默认处理器的
 * 公开手段只有 resolveActivity。因此：
 *
 * 1. resolveActivity 返回的是真浏览器 → 它就是用户设置的默认浏览器，直接用它；
 * 2. 返回的不是浏览器（应用宝、微信等抢占了 http）→ 不自作主张挑一个，
 *    而是弹系统选择器并仅保留真浏览器，由用户自己决定；
 * 3. 设备上只有一个浏览器时，直接用那个（不存在选择余地）。
 */
/**
 * 用本应用自己的浏览器打开链接。
 *
 * 用于枫源镜像的下载验证页：站点要求页面内完成 PoW 验证，而 GeckoView 是 Firefox 内核，
 * HTTPS 下 `isSecureContext` 与 `crypto.subtle` 都可用，验证能在应用内正常跑完。
 *
 * 不能复用 [openInBrowser]——那个函数刻意避开自身（那是为「跳浏览器」场景设计的）。
 */
private fun openSelfBrowser(context: Context, url: String) {
    if (openInOwnBrowser(context, url)) return
    openInBrowser(context, url)
}

/** 用本应用自己的 Activity 打开链接；成功返回 true */
private fun openInOwnBrowser(context: Context, url: String): Boolean {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        .setPackage(context.packageName)
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    return runCatching { context.startActivity(intent) }.isSuccess
}

/**
 * 启动外部应用处理自定义 scheme / intent:// 链接。
 * 兼容 `intent://` 形式及 `browser_fallback_url` 回退，失败返回 false。
 */
private fun launchExternalApp(context: Context, uri: String): Boolean {
    val intents = mutableListOf<Intent>()
    var fallbackUrl: String? = null
    if (uri.startsWith("intent:", ignoreCase = true)) {
        runCatching { Intent.parseUri(uri, Intent.URI_INTENT_SCHEME) }.getOrNull()?.let { intent ->
            fallbackUrl = intent.getStringExtra("browser_fallback_url")
            // 网页传入的 intent:// 不可信：清除显式组件与 selector，只保留包路由与浏览类别，
            // 启动标志在下方统一重置，避免通过组件/危险 flag 拉起应用私有 Activity
            intent.component = null
            intent.selector = null
            intent.addCategory(Intent.CATEGORY_BROWSABLE)
            intents.add(intent)
        }
    } else {
        intents.add(Intent(Intent.ACTION_VIEW, Uri.parse(uri)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }
    for (intent in intents) {
        // 不保留网页提供的启动标志。
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        if (runCatching { context.startActivity(intent) }.isSuccess) return true
    }
    // 回退地址仅允许普通网页链接，避免把 tel:/file: 等非网页 scheme 交给系统直接打开
    val fallbackUri = fallbackUrl?.takeIf { it.isNotBlank() }?.let { runCatching { Uri.parse(it) }.getOrNull() }
    val fallbackScheme = fallbackUri?.scheme?.lowercase()
    if (fallbackUri != null && (fallbackScheme == "http" || fallbackScheme == "https")) {
        return runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, fallbackUri).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }.isSuccess
    }
    return false
}

/**
 * 用外部浏览器打开普通网页类链接（联系我们、关于页主页、赞助页等）。
 *
 * 这类链接不涉及一次性令牌，本应用自己打开也不会出问题，所以正常交给
 * 用户设置的默认处理器即可；只在默认处理器不是浏览器（应用宝、微信等抢占）
 * 时，才改从真浏览器里选，避免链接莫名跳进应用商店。
 */
private fun openInBrowser(context: android.content.Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    val pm = context.packageManager

    // 1) 默认处理器：最好是真浏览器，要么就是本应用（本应用也是浏览器）
    @Suppress("DEPRECATION")
    val defaultPkg = pm.resolveActivity(intent, android.content.pm.PackageManager.MATCH_DEFAULT_ONLY)
        ?.activityInfo?.packageName
    if (defaultPkg != null && (defaultPkg == context.packageName || isRealBrowser(pm, defaultPkg))) {
        // 直接 startActivity 即可：若默认是本应用，系统会自己路由回当前应用
        if (runCatching { context.startActivity(intent) }.isSuccess) return
    }

    // 2) 默认处理器不是浏览器：改从真浏览器里挑
    val browsers = installedBrowsers(context, intent)
    if (browsers.size == 1) {
        intent.setPackage(browsers.first())
        if (runCatching { context.startActivity(intent) }.isSuccess) return
        intent.setPackage(null)
    }

    // 3) 仍有多个候选：交给选择器（已排除非浏览器）
    if (browsers.size > 1) {
        showBrowserChooser(context, intent)
        return
    }

    // 4) 未识别到外部浏览器（部分荣耀/小米等机型系统浏览器未声明标准浏览器入口）：
    // 先用本应用自身浏览器打开，避免出现「未找到浏览器」的死路
    if (openInOwnBrowser(context, url)) return

    // 5) 最后兜底：交给系统处理原始 VIEW 意图
    runCatching { context.startActivity(Intent.createChooser(intent, context.getString(R.string.chooser_browser)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
        .onFailure { Toast.makeText(context, context.getString(R.string.toast_no_browser), Toast.LENGTH_LONG).show() }
}

/** 列出能处理该链接的真实浏览器（排除本应用） */
private fun installedBrowsers(context: Context, view: Intent): List<String> {
    val pm = context.packageManager
    return pm.queryIntentActivities(view, 0)
        .mapNotNull { it.activityInfo?.packageName }
        .distinct()
        .filter { it != context.packageName && isRealBrowser(pm, it) }
}

/**
 * 弹系统选择器，并把非浏览器应用从候选里排除。
 *
 * EXTRA_EXCLUDE_COMPONENTS 能逐项排除，这里把所有「非真浏览器」与自身都排掉，
 * 这样选择器里只剩浏览器。且它仍然是系统原生选择器，用户可在其中勾选「始终」。
 */
private fun showBrowserChooser(context: Context, view: Intent) {
    val pm = context.packageManager
    val excluded = pm.queryIntentActivities(view, 0)
        .filter { info ->
            val pkg = info.activityInfo.packageName
            pkg == context.packageName || !isRealBrowser(pm, pkg)
        }
        .map { android.content.ComponentName(it.activityInfo.packageName, it.activityInfo.name) }
        .distinct()
        .toTypedArray()

    val handlers = installedBrowsers(context, view)
    if (handlers.isEmpty()) {
        runCatching { context.startActivity(Intent.createChooser(view, context.getString(R.string.chooser_browser)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
            .onFailure { Toast.makeText(context, context.getString(R.string.toast_no_browser), Toast.LENGTH_LONG).show() }
        return
    }

    val chooser = Intent.createChooser(view, context.getString(R.string.chooser_browser)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    if (excluded.isNotEmpty()) chooser.putExtra(Intent.EXTRA_EXCLUDE_COMPONENTS, excluded)
    runCatching { context.startActivity(chooser) }
        .onFailure { Toast.makeText(context, context.getString(R.string.toast_no_app), Toast.LENGTH_SHORT).show() }
}

/**
 * 判断一个包是不是真正的浏览器。
 *
 * 两个依据任一成立即可：
 * 1. 能响应 ACTION_MAIN + CATEGORY_APP_BROWSER（安卓给浏览器专用的入口类别）；
 * 2. 在已知浏览器白名单里（兼底未声明 APP_BROWSER 的真浏览器）；
 *
 * 应用宝、微信、淘宝这类只声明普通 http VIEW 的应用两者都不满足，会被排除。
 */
private fun isRealBrowser(pm: android.content.pm.PackageManager, pkg: String): Boolean {
    if (pkg in KNOWN_BROWSERS) return true
    return runCatching {
        val browserIntent = Intent(Intent.ACTION_MAIN)
            .addCategory(Intent.CATEGORY_APP_BROWSER)
            .setPackage(pkg)
        pm.queryIntentActivities(browserIntent, 0).isNotEmpty()
    }.getOrDefault(false)
}

/**
 * 已知浏览器包名。
 *
 * 用于兼底未声明 CATEGORY_APP_BROWSER 的真浏览器，避免把它们误判为非浏览器。
 * 不含应用宝（com.tencent.android.qqdownloader）、微信、淘宝等应用商店/社交类应用。
 */
private val KNOWN_BROWSERS = setOf(
    "com.android.chrome", "com.chrome.beta", "com.chrome.dev", "com.chrome.canary",
    "com.microsoft.emmx", "org.mozilla.firefox", "org.mozilla.firefox_beta",
    "com.brave.browser", "com.opera.browser", "com.opera.mini.native",
    "com.sec.android.app.sbrowser", "org.chromium.chrome",
    "com.UCMobile", "com.uc.browser", "com.quark.browser", "com.tencent.mtt",
    "com.baidu.browser.apps", "com.baidu.searchbox.lite", "com.vivo.browser",
    "com.miui.browser", "com.android.browser", "com.oppo.browser",
    "com.heytap.browser", "com.coloros.browser", "com.bbk.browser",
    "com.hihonor.browser", "com.huawei.browser", "com.huawei.browserhome",
    "com.mi.globalbrowser", "com.iqoo.browser",
    "com.transsion.phoenix", "com.ecosia.android", "com.duckduckgo.mobile.android",
    "org.mozilla.focus", "com.yandex.browser", "com.qwant.mobile",
    "com.browser", "com.androidhtmlviewer", "org.lineageos.jelly",
    // 专为轻量/第三方浏览器留位；不收录应用宝、微信、淘宝、QQ 等
    "com.kiwibrowser.browser", "com.explore.web.browser", "com.hsv.freeadblockerbrowser",
    "com.jamal2367.maxthonbrowser", "com.leesc.chrome", "org.chromium.webview_shell"
)

/**
 * 推荐分类卡片：图标 + 分类名 + 条目数 + 进入箭头。
 *
 * 与条目卡片同一套视觉语言（同圆角、同内边距），但用 secondaryContainer
 * 图标底板区分层级，一眼能看出它不是单个应用。
 */
@Composable
private fun RecommendationCategoryCard(
    meta: RecommendCategoryMeta,
    count: Int,
    iconIndex: Int = 0,
    onClick: () -> Unit
) {
    // 缤纷色彩下每个分类拿不同颜色
    val (catBg, catFg) = cardIconColors(LocalVibrantTheme.current, iconIndex)
    val scheme = MaterialTheme.colorScheme
    val cardBrush = expressiveCardBrush()
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush).padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(
                    Brush.linearGradient(listOf(catBg, catBg.copy(alpha = 0.62f)))
                ),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(meta.icon, null, tint = catFg, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(stringResource(meta.titleRes), fontWeight = FontWeight.Bold, maxLines = 1)
                Text(
                    stringResource(R.string.recommend_cat_count, count),
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier.size(24.dp).clip(CircleShape).background(scheme.surfaceContainerHighest.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.onSurfaceVariant, modifier = Modifier.size(14.dp))
            }
        }
    }
}

/**
 * 法规与服务调整警示牌。
 *
 * 用 errorContainer 而非 error，保证在深浅色下都能读且不至于像错误弹窗那样刺眼。
 * 可收起：收起后只保留图标与标题，正文则随动效伸缩。
 * 点击无水波纹：展开/收起是就地切换状态，不需要暗示跳转的水波纹。
 *
 * @param expanded 正文是否展开
 * @param onToggle 点击标题行或右侧按钮时切换展开状态
 */
@Composable
private fun RecommendationServiceNotice(expanded: Boolean, onToggle: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.errorContainer,
        contentColor = MaterialTheme.colorScheme.onErrorContainer,
        shape = MaterialTheme.shapes.large
    ) {
        Column(Modifier.fillMaxWidth()) {
            // 标题行始终可点：图标 + 标题 + 「展开/收起」+ 旋转箭头。
            // 用无 indication 的 clickable：展开/收起是状态切换而非跳转，
            // 水波纹会让人误以为要点进另一个页面，这里只用箭头与文字变化做反馈。
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onToggle
                    )
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppIcon(
                    Icons.Rounded.WarningAmber,
                    null,
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.error
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    stringResource(R.string.recommend_notice_title),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(
                        if (expanded) R.string.notice_collapse else R.string.notice_expand
                    ),
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(Modifier.width(4.dp))
                // 箭头随展开状态旋转，给出与文字一致的视觉反馈
                val arrowRotation by animateFloatAsState(
                    targetValue = if (expanded) 90f else 0f,
                    animationSpec = tween(220),
                    label = "noticeArrowRotation"
                )
                AppIcon(
                    Icons.Default.ArrowForward,
                    null,
                    modifier = Modifier
                        .size(18.dp)
                        .rotate(arrowRotation)
                )
            }
            // 正文：展开/收起同时做淡入淡出与垂直伸缩，收起后不留空隙
            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn(animationSpec = tween(180)) +
                    expandVertically(animationSpec = tween(260)),
                exit = fadeOut(animationSpec = tween(140)) +
                    shrinkVertically(animationSpec = tween(220))
            ) {
                Text(
                    stringResource(R.string.recommend_notice_body),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 44.dp, end = 14.dp, bottom = 12.dp)
                )
            }
        }
    }
}

/**
 * 下载稳定性提示。
 *
 * 用 surfaceContainerHigh 而非 errorContainer：这只是使用建议，不是警告，
 * 与上方的法规警示牌在视觉上要能区分开。
 */
@Composable
private fun RecommendationNetworkNotice() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        shape = MaterialTheme.shapes.large
    ) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp)) {
            AppIcon(Icons.Rounded.Info, null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(10.dp))
            Text(
                stringResource(R.string.recommend_network_tip),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

/**
 * 推荐条目卡片。
 *
 * 水波纹说明：[Card] 的 onClick 重载内部用卡片自身的 [shape] 作为水波纹边界，
 * 因此水波纹与卡片圆角完全一致；同时 [Card] 默认 clip 内容，图标方块也不会溢出。
 */
@Composable
private fun RecommendationCard(app: RecommendedApp, iconIndex: Int = 0, onClick: () -> Unit) {
    val shape = MaterialTheme.shapes.large
    // 缤纷色彩下每个推荐条目拿不同颜色
    val (appBg, appFg) = cardIconColors(LocalVibrantTheme.current, iconIndex)
    val scheme = MaterialTheme.colorScheme
    val cardBrush = expressiveCardBrush()
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush).padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 图标小正方形背景
            Box(
                modifier = Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(
                    Brush.linearGradient(listOf(appBg, appBg.copy(alpha = 0.62f)))
                ),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(app.icon, null, tint = appFg, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(app.name, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(app.subtitle, style = MaterialTheme.typography.bodySmall, color = scheme.onSurfaceVariant, maxLines = 2)
            }
            Box(
                modifier = Modifier.size(24.dp).clip(CircleShape).background(scheme.surfaceContainerHighest.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.onSurfaceVariant, modifier = Modifier.size(14.dp))
            }
        }
    }
}

/**
 * 推荐详情面板：展示完整说明，底部只有「取消」与「下载」两个动作。
 *
 * 用底部面板而不是对话框：介绍文字长短不一，对话框在小屏上要么被截断、
 * 要么把按钮挤出屏幕；底部面板按内容自适应高度、内部可滚动，与语言选择、
 * 更新说明保持同一种观感。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RecommendationInfoDialog(
    app: RecommendedApp,
    onDownload: () -> Unit,
    onDismiss: () -> Unit
) {
    if (LocalCouiStyle.current) {
        CouiAlertDialog(
            title = app.displayName,
            summary = app.summary,
            confirmText = if (app.isApk) stringResource(R.string.dl_title) else stringResource(R.string.dl_open_browser),
            onConfirm = onDownload,
            dismissText = stringResource(R.string.s071),
            onDismiss = onDismiss,
            body = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = CouiTheme.colorScheme.cardPressed,
                    contentColor = CouiTheme.colorScheme.labelPrimary
                ) {
                    Text(
                        app.description.ifBlank { app.summary },
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 280.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(14.dp)
                    )
                }
            }
        )
        return
    }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    // 「取消」需要主动收起面板：先播完隐藏动画再销毁，否则会被立刻从组合中摘下
    val scope = rememberCoroutineScope()
    var isDismissing by remember { mutableStateOf(false) }
    val animateDismiss: () -> Unit = {
        if (!isDismissing) {
            isDismissing = true
            scope.launch {
                runCatching { sheetState.hide() }
                onDismiss()
            }
        }
    }
    AppBottomSheet(
        onDismissRequest = {
            isDismissing = true
            onDismiss()
        },
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 标题区：图标 + 名称与版本，与列表卡片的视觉语言一致
            Row(verticalAlignment = Alignment.CenterVertically) {
                val (appBg, appFg) = cardIconColors(LocalVibrantTheme.current, 0)
                Surface(modifier = Modifier.size(40.dp), color = appBg, shape = MaterialTheme.shapes.medium) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(app.icon, null, tint = appFg, modifier = Modifier.size(22.dp))
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        app.displayName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        app.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            // 正文：限高可滚，长介绍不会把下面的按钮顶出面板
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Text(
                    app.description.ifBlank { app.summary },
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 320.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(14.dp)
                )
            }
            // 只有两个动作：取消在左、下载在右
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AppOutlinedButton(onClick = animateDismiss, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.s071))
                }
                AppButton(onClick = {
                    if (isDismissing) return@AppButton
                    onDownload()
                }, modifier = Modifier.weight(1f)) {
                    AppIcon(if (app.isApk) Icons.Default.Download else Icons.Default.Language, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (app.isApk) stringResource(R.string.dl_title) else stringResource(R.string.dl_open_browser))
                }
            }
        }
    }
}

/**
 * 网页/网盘下载的二次说明面板：打开浏览器前先说明下载步骤或网盘信息（如蓝奏云提取码），
 * 确认后才跳转。对应原项目 ZexNote 中 AppShare 的下载说明弹窗。
 *
 * 与推荐详情、下载进度保持同一种底部面板形式。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BrowserNoticeDialog(
    notice: BrowserNotice,
    onOpen: () -> Unit,
    onDismiss: () -> Unit
) {
    if (LocalCouiStyle.current) {
        CouiAlertDialog(
            title = stringResource(notice.title),
            summary = stringResource(notice.content),
            confirmText = stringResource(notice.confirmLabel),
            onConfirm = onOpen,
            dismissText = stringResource(R.string.s071),
            onDismiss = onDismiss
        )
        return
    }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    var isDismissing by remember { mutableStateOf(false) }
    val animateDismiss: () -> Unit = {
        if (!isDismissing) {
            isDismissing = true
            scope.launch {
                runCatching { sheetState.hide() }
                onDismiss()
            }
        }
    }
    AppBottomSheet(
        onDismissRequest = {
            isDismissing = true
            onDismiss()
        },
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                stringResource(notice.title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f, fill = false),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Text(
                    stringResource(notice.content),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 320.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(14.dp)
                )
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AppOutlinedButton(onClick = animateDismiss, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.s071))
                }
                AppButton(onClick = {
                    if (isDismissing) return@AppButton
                    onOpen()
                }, modifier = Modifier.weight(1f)) {
                    AppIcon(Icons.Default.Language, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(notice.confirmLabel))
                }
            }
        }
    }
}

/**
 * 下载进度弹窗的宿主：把下载记录的订阅限定在弹窗作用域内，
 * 避免进度高频更新波及上层的推荐卡片列表。
 */
@Composable
private fun RecommendationDownloadDialogHost(
    app: RecommendedApp,
    downloads: kotlinx.coroutines.flow.Flow<List<DownloadEntity>>,
    downloadId: String?,
    onInstall: (DownloadEntity) -> Unit,
    onCancelDownload: () -> Unit,
    onDismiss: () -> Unit
) {
    val records by downloads.collectAsState(initial = emptyList())
    val record = remember(records, downloadId) { records.firstOrNull { it.id == downloadId } }
    RecommendationDownloadDialog(
        app = app,
        record = record,
        finished = record?.status == "completed" || record?.status == "hash_mismatch",
        onInstall = { record?.let(onInstall) },
        onDismiss = onDismiss,
        // 取消：停任务并删掉记录与已写入文件，避免半成品残留。
        // 不依赖 record 是否已回填——记录尚未就绪时按 URL 定位任务。
        onCancel = { onCancelDownload(); onDismiss() }
    )
}

/**
 * 应用内下载进度面板：进度直接取自下载记录（与「下载设置 → 下载记录」同一数据源），
 * 下载完成后原地切换为「安装」。
 *
 * 与详情面板同一种底部面板形式，避免同一个推荐流程里一会儿对话框、一会儿面板。
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun RecommendationDownloadDialog(
    app: RecommendedApp,
    record: DownloadEntity?,
    finished: Boolean,
    onInstall: () -> Unit,
    onDismiss: () -> Unit,
    onCancel: () -> Unit
) {
    // 取消是用户主动行为，不是失败：只把真正的失败当成错误原因展示
    val cancelled = record?.status == "cancelled"
    val failed = record?.status == "failed" || record?.status == "hash_mismatch"
    if (LocalCouiStyle.current) {
        CouiAlertDialog(
            title = stringResource(R.string.s072, app.displayName),
            confirmText = stringResource(if (finished) R.string.s077 else R.string.btn_bg_download),
            onConfirm = if (finished) onInstall else onDismiss,
            dismissText = stringResource(if (finished) R.string.btn_close else R.string.s078),
            onDismiss = onDismiss,
            onDismissButtonClick = if (finished) onDismiss else onCancel,
            body = {
                when {
                    finished -> Text(stringResource(R.string.s073), style = MaterialTheme.typography.bodyMedium)
                    failed || cancelled -> Text(
                        record?.errorMessage?.ifBlank { stringResource(R.string.dl_status_failed) } ?: stringResource(R.string.dl_status_failed),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    else -> {
                        val progress = record?.progress ?: 0
                        if (progress > 0) {
                            WavyProgressBar(progress = progress / 100f, modifier = Modifier.fillMaxWidth())
                            Text(stringResource(R.string.s075, progress), style = MaterialTheme.typography.bodyMedium)
                        } else {
                            AppLoadingBar(modifier = Modifier.fillMaxWidth())
                            Text(stringResource(R.string.s076), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        )
        return
    }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    var isDismissing by remember { mutableStateOf(false) }
    val animateDismiss: () -> Unit = {
        if (!isDismissing) {
            isDismissing = true
            scope.launch {
                runCatching { sheetState.hide() }
                onDismiss()
            }
        }
    }
    AppBottomSheet(
        onDismissRequest = {
            isDismissing = true
            onDismiss()
        },
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                stringResource(R.string.s072, app.displayName),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Column(
                Modifier.fillMaxWidth().weight(1f, fill = false)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when {
                    finished -> Text(stringResource(R.string.s073), style = MaterialTheme.typography.bodyMedium)
                    failed || cancelled -> Text(
                        record?.errorMessage?.ifBlank { stringResource(R.string.dl_status_failed) } ?: stringResource(R.string.dl_status_failed),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    else -> {
                        val progress = record?.progress ?: 0
                        if (progress > 0) {
                            // 确定态：平滑插值的波浪条，10% 起波、95% 收平
                            WavyProgressBar(progress = progress / 100f, modifier = Modifier.fillMaxWidth())
                            Text(stringResource(R.string.s075, progress), style = MaterialTheme.typography.bodyMedium)
                        } else {
                            // 连接中：不确定态波浪条，无限滚动
                            AppLoadingBar(modifier = Modifier.fillMaxWidth())
                            Text(stringResource(R.string.s076), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (finished) {
                    AppOutlinedButton(onClick = animateDismiss, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.btn_close))
                    }
                    AppButton(onClick = {
                        if (isDismissing) return@AppButton
                        onInstall()
                    }, modifier = Modifier.weight(1f)) {
                        AppIcon(Icons.Default.OpenInNew, null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.s077))
                    }
                } else {
                    AppOutlinedButton(onClick = {
                        if (isDismissing) return@AppOutlinedButton
                        isDismissing = true
                        onCancel()
                    }, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.s078))
                    }
                    AppButton(onClick = {
                        if (isDismissing) return@AppButton
                        isDismissing = true
                        onDismiss()
                    }, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.btn_bg_download))
                    }
                }
            }
        }
    }
}

/**
 * 首页「应用推荐」入口卡片。
 *
 * 水波纹说明：使用 [Card] 的 onClick 重载（内部自带与卡片形状一致的 ripple），
 * 不再用 Modifier.clickable（矩形水波纹会超出圆角卡片边界造成错位）。
 */
@Composable
private fun AppRecommendationEntry(vibrant: Boolean, onClick: () -> Unit) {
    if (LocalCouiStyle.current) {
        val scheme = CouiTheme.colorScheme
        CouiCard(modifier = Modifier.fillMaxWidth()) {
            CouiCardListGroup {
                item {
                    CouiArrowPreference(
                        title = stringResource(R.string.s062),
                        summary = stringResource(R.string.s081),
                        onClick = onClick,
                        startAction = {
                            AppIcon(Icons.Rounded.Apps, null, tint = couiOptionColor("recommend"), modifier = Modifier.size(24.dp))
                        }
                    )
                }
            }
        }
        return
    }
    // MD3 紧凑入口：缩小卡片高度与图标，避免在首页占用过多空间
    val shape = MaterialTheme.shapes.large
    val cardBrush = expressiveCardBrush()
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush).padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val (entryBg, entryFg) = cardIconColors(vibrant, 0)
            Surface(
                modifier = Modifier.size(32.dp),
                color = entryBg,
                shape = MaterialTheme.shapes.small
            ) {
                Box(contentAlignment = Alignment.Center) {
                    AppIcon(Icons.Rounded.Apps, null, tint = entryFg, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.s062), style = MaterialTheme.typography.titleSmall)
                Text(
                    stringResource(R.string.s081),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.width(8.dp))
            AppIcon(
                Icons.Default.ArrowForward,
                null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

/**
 * 地址栏的护盾标识。
 *
 * 图标随结论变化：安全为实心护盾，未加密为开口锁，可疑为感叹护盾，危险为尖叉护盾。
 * 颜色同步变化，点击后由父层弹窗解释具体原因。
 */
@Composable
private fun ShieldBadge(
    assessment: SecurityScanner.RiskAssessment,
    onClick: () -> Unit,
    compact: Boolean = false
) {
    val context = LocalContext.current
    val (icon, tint) = when (assessment.level) {
        SecurityScanner.RiskLevel.SAFE -> Icons.Rounded.GppGood to MaterialTheme.colorScheme.primary
        SecurityScanner.RiskLevel.INSECURE -> Icons.Rounded.LockOpen to MaterialTheme.colorScheme.tertiary
        SecurityScanner.RiskLevel.SUSPICIOUS -> Icons.Rounded.GppMaybe to MaterialTheme.colorScheme.tertiary
        SecurityScanner.RiskLevel.DANGEROUS -> Icons.Rounded.GppBad to MaterialTheme.colorScheme.error
    }
    val label = when (assessment.level) {
        SecurityScanner.RiskLevel.SAFE -> context.getString(R.string.risk_safe)
        SecurityScanner.RiskLevel.INSECURE -> assessment.reason(context).ifBlank { context.getString(R.string.risk_insecure) }
        SecurityScanner.RiskLevel.SUSPICIOUS -> assessment.reason(context).ifBlank { context.getString(R.string.risk_suspicious) }
        SecurityScanner.RiskLevel.DANGEROUS -> assessment.reason(context).ifBlank { context.getString(R.string.risk_dangerous) }
    }
    // compact 时一并缩交互区：IconButton 默认最小 48dp，在 48dp 容器里会顶满甚至溢出
    if (LocalCouiStyle.current) {
        Box(
            Modifier.size(if (compact) 36.dp else 40.dp).clip(CircleShape).clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            AppIcon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(if (compact) 20.dp else 22.dp))
        }
        return
    }
    AppIconButton(onClick = onClick, modifier = Modifier.size(if (compact) 36.dp else 40.dp), material = false) {
        AppIcon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(if (compact) 20.dp else 22.dp))
    }
}

/**
 * 护盾说明弹窗：把判定依据展开讲清楚，避免只给一个颜色让用户猜。
 */
@Composable
private fun SecurityDetailDialog(
    host: String,
    assessment: SecurityScanner.RiskAssessment,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val title = when (assessment.level) {
        SecurityScanner.RiskLevel.SAFE -> context.getString(R.string.risk_safe)
        SecurityScanner.RiskLevel.INSECURE -> context.getString(R.string.risk_insecure)
        SecurityScanner.RiskLevel.SUSPICIOUS -> context.getString(R.string.risk_suspicious)
        SecurityScanner.RiskLevel.DANGEROUS -> context.getString(R.string.risk_dangerous)
    }
    if (LocalCouiStyle.current) {
        val detail = assessment.detail(context).ifBlank {
            if (assessment.level == SecurityScanner.RiskLevel.SAFE) context.getString(R.string.risk_no_risk) else ""
        }
        CouiAlertDialog(
            title = title,
            summary = listOf(host, detail).filter { it.isNotBlank() }.joinToString("\n"),
            confirmText = stringResource(R.string.s087),
            onConfirm = onDismiss,
            onDismiss = onDismiss
        )
        return
    }
    AppDialog(
        onDismissRequest = onDismiss,
        icon = Icons.Rounded.Security,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (host.isNotBlank()) {
                    Text(host, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text(
                    assessment.detail(context).ifBlank {
                        if (assessment.level == SecurityScanner.RiskLevel.SAFE) {
                            context.getString(R.string.risk_no_risk)
                        } else ""
                    }
                )
            }
        },
        confirmButton = { AppTextButton(onClick = onDismiss) { Text(stringResource(R.string.s087)) } }
    )
}

/**
 * 风险站点拦截弹窗：必须由用户明确选择是否继续。
 *
 * 默认动作是「返回」，避免误触后直接进入风险页面。
 */
@Composable
private fun RiskySiteDialog(
    host: String,
    assessment: SecurityScanner.RiskAssessment,
    onProceed: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    if (LocalCouiStyle.current) {
        val detail = assessment.detail(context).ifBlank { stringResource(R.string.risk_default_detail) }
        CouiAlertDialog(
            title = assessment.reason(context).ifBlank { stringResource(R.string.risk_default_title) },
            summary = listOf(host, detail).filter { it.isNotBlank() }.joinToString("\n"),
            confirmText = stringResource(R.string.s063),
            onConfirm = onBack,
            dismissText = stringResource(R.string.s090),
            onDismiss = onProceed
        )
        return
    }
    AppDialog(
        onDismissRequest = onBack,
        icon = Icons.Rounded.Phishing,
        destructive = true,
        title = { Text(assessment.reason(context).ifBlank { stringResource(R.string.risk_default_title) }) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (host.isNotBlank()) {
                    Text(host, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text(assessment.detail(context).ifBlank { stringResource(R.string.risk_default_detail) })
            }
        },
        confirmButton = {
            AppTextButton(onClick = onBack) { Text(stringResource(R.string.s063)) }
        },
        dismissButton = { _ ->
            AppTextButton(onClick = onProceed) { Text(stringResource(R.string.s090)) }
        }
    )
}

// COUI SearchBar 文档：搜索结果面板以 response 0.35 弹簧淡入、response 0.1 弹簧淡出（无回弹）
private val CouiSearchResultsEnter = spring<Float>(
    dampingRatio = Spring.DampingRatioNoBouncy,
    stiffness = (2f * kotlin.math.PI.toFloat() / 0.35f).let { it * it },
    visibilityThreshold = 0.001f
)
private val CouiSearchResultsExit = spring<Float>(
    dampingRatio = Spring.DampingRatioNoBouncy,
    stiffness = (2f * kotlin.math.PI.toFloat() / 0.1f).let { it * it },
    visibilityThreshold = 0.001f
)

/**
 * COUI 首页搜索框：官方 SearchBar + InputField 玻璃胶囊。
 *
 * 输入时按防抖拉取搜索建议（SearchSuggestions），用 COUI 的 BasicComponent 行展示；
 * 输入为空或没有远程建议时，使用官方 SearchHistory 组件展示搜索历史（胶囊流式布局、
 * 折叠/展开、清空按钮均按 COUI 17 文档实现），不再手写历史行。
 */
@Composable
private fun CouiHomeSearchField(
    value: String,
    onValueChange: (String) -> Unit,
    onSubmit: (String) -> Unit,
    searchHistory: List<String>,
    onClearHistory: () -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    onFocusChange: (Boolean) -> Unit = {}
) {
    val focusManager = LocalFocusManager.current
    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()
    LaunchedEffect(focused) { onFocusChange(focused) }

    val keyword = value.trim()
    // 不按 keyword 重置 suggestions：退出淡出期间仍渲染上一轮快照，避免建议行在动画开始前瞬间消失
    var suggestions by remember { mutableStateOf<List<String>>(emptyList()) }
    var suggestionsKeyword by remember { mutableStateOf("") }
    // 防抖拉取联想词：与 MD3 首页保持相同节奏，避免逐字刷接口
    LaunchedEffect(keyword) {
        if (keyword.isEmpty()) return@LaunchedEffect
        kotlinx.coroutines.delay(250)
        val fetched = SearchSuggestions.fetch(keyword)
        suggestions = fetched
        suggestionsKeyword = keyword
    }

    val matchedHistory = remember(searchHistory, keyword) {
        if (keyword.isEmpty()) searchHistory.take(8)
        else searchHistory.filter { it.contains(keyword, ignoreCase = true) }.take(8)
    }
    val suggestionsCurrent = keyword.isNotEmpty() && suggestionsKeyword == keyword && suggestions.isNotEmpty()
    val showSuggestions = suggestionsCurrent
    val expanded = focused
    val onExpandedChange: (Boolean) -> Unit = { requestedExpanded ->
        if (!requestedExpanded) focusManager.clearFocus()
    }

    CouiSearchBar(
        inputField = {
            CouiInputField(
                query = value,
                onQueryChange = onValueChange,
                onSearch = { text ->
                    val target = text.ifBlank { value }
                    if (target.isNotBlank()) onSubmit(target)
                },
                expanded = expanded,
                onExpandedChange = onExpandedChange,
                modifier = Modifier.fillMaxWidth(),
                label = label,
                interactionSource = interactionSource
            )
        },
        onExpandedChange = onExpandedChange,
        expanded = expanded,
        insideMargin = DpSize(0.dp, 6.dp),
        modifier = modifier
    ) {
        // 搜索建议：按 COUI 官方示例放进 Card，使用 BasicComponent 行
        AnimatedVisibility(
            visible = showSuggestions,
            enter = fadeIn(CouiSearchResultsEnter),
            exit = fadeOut(CouiSearchResultsExit)
        ) {
            CouiCard(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) {
                suggestions.forEach { suggestion ->
                    CouiBasicComponent(
                        title = suggestion,
                        onClick = {
                            // 退场快照只做淡出展示，不响应点击，避免提交旧关键词的建议
                            if (suggestionsCurrent) {
                                onValueChange(suggestion)
                                onSubmit(suggestion)
                            }
                        }
                    )
                }
            }
        }
        // 搜索历史：保持挂载以保留 SearchHistory 自带的清空淡出动画；无历史时不绘制任何内容
        AnimatedVisibility(
            visible = !showSuggestions,
            enter = fadeIn(CouiSearchResultsEnter),
            exit = fadeOut(CouiSearchResultsExit)
        ) {
            CouiSearchHistory(
                title = stringResource(R.string.search_history_title),
                items = matchedHistory,
                onItemClick = { item ->
                    onValueChange(item)
                    onSubmit(item)
                },
                onClear = onClearHistory,
                maxLinesFolded = 2,
                clearContentDescription = stringResource(R.string.search_history_clear)
            )
        }
    }
}

/**
 * 地址/搜索输入框，首页与浏览器地址栏共用。
 *
 * 外壳是毛玻璃风格：半透明白底、细描边，聚焦时叠三道主色发光环；
 * 内层 [OutlinedTextField] 的边框与容器全部透明，由外层统一绘制，避免双层描边错位。
 *
 * @param value 当前输入内容
 * @param onValueChange 输入变化
 * @param onSubmit 按下键盘「前往」时触发
 * @param modifier 外层布局修饰符
 * @param onFocusChange 焦点变化（浏览器页用于缩放工具栏等）
 * @param searchHistory 历史词，输入为空时展示
 * @param onRemoveHistory 删除单条历史词
 * @param showSuggestionsPanel 是否启用联想与历史下拉；浏览器页关闭以免遮挡网页
 * @param security 当前页安全结论；为 null 时不显示护盾
 * @param onSecurityClick 点击护盾查看详情
 * @param compact 紧凑模式：浏览器页用更矮的高度
 * @param onSearchFocusChange 输入态变化，供页面层接管「点空白处收起」
 * @param accentColor 强调色；无痕页传入专属紫，为 null 时跟随主题主色
 */
@Composable
private fun AddressInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
    onFocusChange: (Boolean) -> Unit = {},
    searchHistory: List<String> = emptyList(),
    onRemoveHistory: (String) -> Unit = {},
    // 是否启用联想与历史下拉：首页需要，浏览器地址栏不需要（会遮挡网页）
    showSuggestionsPanel: Boolean = true,
    // 当前页面的安全结论；为 null 时不显示护盾（首页/空标签）
    security: SecurityScanner.RiskAssessment? = null,
    onSecurityClick: () -> Unit = {},
    // 紧凑模式：浏览器页地址栏用更矮的输入框，把竖向空间留给网页内容与加载条
    compact: Boolean = false,
    // 输入态变化通知：页面层可用它在根节点接管“点空白处收起输入”
    onSearchFocusChange: (Boolean) -> Unit = {},
    // 强调色：无痕页传入专属紫，其余页面为 null（跟随主题主色）
    accentColor: Color? = null
) {
    if (LocalCouiStyle.current) {
        val interactionSource = remember { MutableInteractionSource() }
        val focused by interactionSource.collectIsFocusedAsState()
        LaunchedEffect(focused) {
            onFocusChange(focused)
            onSearchFocusChange(focused)
        }
        Column(modifier.fillMaxWidth()) {
            CouiSearchBar(
                inputField = {
                    CouiInputField(
                        query = value,
                        onQueryChange = onValueChange,
                        onSearch = { if (value.isNotBlank()) onSubmit() },
                        expanded = false,
                        onExpandedChange = {},
                        modifier = Modifier.fillMaxWidth(),
                        label = stringResource(R.string.s091),
                        leadingIcon = if (security != null) {
                            { ShieldBadge(assessment = security, onClick = onSecurityClick, compact = true) }
                        } else null,
                        interactionSource = interactionSource
                    )
                },
                onExpandedChange = {},
                expanded = false,
                insideMargin = DpSize(0.dp, 0.dp),
                modifier = Modifier.fillMaxWidth(),
                content = {}
            )
        }
        return
    }
    var focused by remember { mutableStateOf(false) }
    // 交互源只为了在点击输入框内部时不把这次点击当成「点外面」
    val interactionSource = remember { MutableInteractionSource() }
    val inputShape = RoundedCornerShape(26.dp)
    val inputShapeRadius = 26.dp
    // 聚焦光晕：展开时淡入，失去焦点时淡出
    val ringAlpha by animateFloatAsState(
        targetValue = if (focused) 1f else 0f,
        animationSpec = tween(220),
        label = "inputFocusRing"
    )
    // drawBehind 的绘制作用域不是 @Composable，不能在里直接读 MaterialTheme。
    // 颜色必须先在组合阶段取好，再给绘制块使用。
    val glassColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.42f)
    val borderColor = MaterialTheme.colorScheme.outline
    val focusColor = accentColor ?: MaterialTheme.colorScheme.primary
    // 远程联想结果；每次输入变化后由防抖效应刷新
    var suggestions by remember { mutableStateOf<List<String>>(emptyList()) }
    // 本地过滤后的搜索历史（仅在无远程建议或未输入时展示）
    val matchedHistory = remember(searchHistory, value) {
        val keyword = value.trim()
        if (keyword.isEmpty()) searchHistory.take(8)
        else searchHistory.filter { it.contains(keyword, ignoreCase = true) }.take(8)
    }

    // 防抖拉取联想词：每次输入变更后延时 250ms 再请求，取消上一次任务，避免逐字刷接口
    LaunchedEffect(value) {
        val keyword = value.trim()
        if (!showSuggestionsPanel || keyword.isEmpty()) { suggestions = emptyList(); return@LaunchedEffect }
        kotlinx.coroutines.delay(250)
        suggestions = SearchSuggestions.fetch(keyword)
    }

    // 无输入时优先展示历史；有输入时优先远程建议，无建议时回退历史
    val showHistory = value.isBlank() && matchedHistory.isNotEmpty()
    val showSuggestions = value.isNotBlank() && suggestions.isNotEmpty()
    val fallbackHistory = value.isNotBlank() && suggestions.isEmpty() && matchedHistory.isNotEmpty()
    val expanded = showSuggestionsPanel && focused && (showHistory || showSuggestions || fallbackHistory)

    Column(modifier.fillMaxWidth()) {
        // 毛玻璃外层：半透明底 + 细描边，聚焦时叠一层主色发光环。
        // 必须在输入框之前绘制：OutlinedTextField 自身会有不透明的容器色，
        // 若把毛玻璃画在它上面，会盖掉文字。
        Box(
            Modifier
                .fillMaxWidth()
                // drawBehind：在子内容下方绘制，输入框文字与图标始终在上层；
                // 若用 drawWithContent 而忘了调 drawContent()，孩子内容会整个不显示。
                .drawBehind {
                    val radius = inputShapeRadius.toPx()
                    val corner = CornerRadius(radius, radius)
                    // 描边默认以路径为中心向两侧各占一半，直接画在边界上会有半个线宽
                    // 溢出色块之外（看起来“比输入框大一圈”）。下面所有描边都把绘制盒
                    // 缩小一个线宽、起点偏移半个线宽，让线条完整落在圆角矩形内部。
                    // 半透明底：比不透明容器轻一些，透出背后的动态渐变头图
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.08f),
                        size = size,
                        cornerRadius = corner
                    )
                    drawRoundRect(
                        color = glassColor,
                        size = size,
                        cornerRadius = corner
                    )
                    // 描边：常态细而淡，聚焦时交给下面的发光环表达
                    val borderWidth = 1.dp.toPx()
                    drawRoundRect(
                        color = borderColor.copy(alpha = 0.22f + 0.18f * ringAlpha),
                        topLeft = Offset(borderWidth / 2f, borderWidth / 2f),
                        size = Size(size.width - borderWidth, size.height - borderWidth),
                        cornerRadius = CornerRadius(radius - borderWidth / 2f, radius - borderWidth / 2f),
                        style = Stroke(width = borderWidth)
                    )
                    // 发光环：由外向内三道主色描边，透明度递减，形成柔和的光晕
                    if (ringAlpha > 0.01f) {
                        val base = focusColor
                        listOf(5.dp, 3.dp, 1.5.dp).forEachIndexed { index, strokeDp ->
                            val strokePx = strokeDp.toPx()
                            val half = strokePx / 2f
                            drawRoundRect(
                                color = base.copy(alpha = (0.16f + 0.22f * index) * ringAlpha),
                                topLeft = Offset(half, half),
                                size = Size(size.width - strokePx, size.height - strokePx),
                                cornerRadius = CornerRadius(radius - half, radius - half),
                                style = Stroke(width = strokePx)
                            )
                        }
                    }
                }
        ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            // 紧凑模式压到 52dp：M3 文本框自然高度是 OutlinedTextFieldDefaults.MinHeight（56dp）。
            // 这里用固定 height 覆盖（低于 min 的 heightIn 不起作用）。
            // 不能再矮：value:String 重载没有 contentPadding 参数，默认垂直内边距固定 16dp，
            // 文字行高约 20dp，16+20+16 恰好 52dp，再压就会把字形裁掉。
            modifier = Modifier.fillMaxWidth()
                .then(if (compact) Modifier.height(52.dp) else Modifier.heightIn(min = 56.dp))
                .onFocusChanged {
                    focused = it.isFocused
                    onFocusChange(it.isFocused)
                    onSearchFocusChange(it.isFocused)
                },
            placeholder = { Text(stringResource(R.string.s091), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) },
            singleLine = true,
            shape = inputShape,
            // 容器是半透明的，文字颜色必须显式指定跟随主题，
            // 否则在浅色/深色主题或浏览器深色网页上可能对比不足。
            textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
            interactionSource = interactionSource,
            leadingIcon = if (security != null) {
                {
                    ShieldBadge(assessment = security, onClick = onSecurityClick, compact = compact)
                }
            } else {
                // 无护盾时用放大镜占位，保持左侧图标位置稳定，避免输入前后文字左右跳动
                { AppIcon(Icons.Default.Search, null, modifier = Modifier.size(if (compact) 20.dp else 24.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant) }
            },
            trailingIcon = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (value.isNotBlank()) {
                        // 不加 size 的 IconButton 最小交互区是 48dp，会与 48dp 容器顶满；
                        // 显式限制为 36dp，避免撑高与视觉拥挤
                        AppIconButton(onClick = { onValueChange("") }, modifier = Modifier.size(36.dp)) {
                            AppIcon(appCloseIcon(), stringResource(R.string.s092), modifier = Modifier.size(18.dp))
                        }
                    }
                }
            },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(imeAction = ImeAction.Go),
            keyboardActions = androidx.compose.foundation.text.KeyboardActions(onGo = { if (value.isNotBlank()) onSubmit() }),
            colors = OutlinedTextFieldDefaults.colors(
                // 毛玻璃风：边框与容器都交给外面那层绘制，输入框自身保持透明，
                // 否则它的不透明容器色会把毛玻璃底与发光环盖掉。
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent
            )
        )
        }

        // 展开/收起动效：高度伸展 + 淡入淡出同步进行，展开与收起都保持顺滑
        AnimatedVisibility(
            visible = expanded,
            enter = expandVertically(animationSpec = tween(200), expandFrom = Alignment.Top) + fadeIn(animationSpec = tween(200)),
            exit = shrinkVertically(animationSpec = tween(160), shrinkTowards = Alignment.Top) + fadeOut(animationSpec = tween(120))
        ) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
            ) {
                // 每条建议独立成卡片、之间留小间距：
                // 原先所有行挤在同一张卡里只靠内边距分隔，点击区域边界看不清；
                // 改为卡片列表后每一项的可点区域一目了然
                Column(
                    Modifier.fillMaxWidth().padding(vertical = 6.dp, horizontal = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val items = when {
                        showSuggestions -> suggestions
                        showHistory || fallbackHistory -> matchedHistory
                        else -> emptyList()
                    }
                    items.forEach { keyword ->
                        Row(
                            Modifier.fillMaxWidth()
                                .clip(MaterialTheme.shapes.medium)
                                .clickable { onValueChange(keyword); onSubmit() }
                                .padding(start = 12.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AppIcon(
                                if (showSuggestions) Icons.Default.Search else Icons.Default.History,
                                null,
                                modifier = Modifier.size(18.dp),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(
                                keyword,
                                maxLines = 1,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.weight(1f)
                            )
                            if (!showSuggestions) {
                                AppIconButton(onClick = { onRemoveHistory(keyword) }, modifier = Modifier.size(36.dp)) {
                                    AppIcon(appCloseIcon(), stringResource(R.string.s094), modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            } else {
                                AppIcon(Icons.Default.ArrowForward, null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(Modifier.width(12.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BookmarkGrid(sites: List<QuickSite>, vibrant: Boolean, onOpen: (String) -> Unit, onEdit: (QuickSite) -> Unit, onDelete: (QuickSite) -> Unit) {
    // 用普通 Column 而非 LazyColumn：本组件始终嵌在带 verticalScroll 的首页里，
    // 纵向可滚动组件不能在无限高度约束下测量（会直接抛异常导致启动闪退）；
    // 书签数量本就很少，无需懒加载。
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (sites.isEmpty()) {
            // 空态：给一张提示卡，而不是一行灰字，避免首页下半部分显得残缺
            if (LocalCouiStyle.current) {
                CouiCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        Modifier.fillMaxWidth().padding(vertical = 22.dp, horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AppIcon(
                            Icons.Rounded.Bookmarks,
                            null,
                            tint = CouiTheme.colorScheme.primary.copy(alpha = 0.7f),
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            stringResource(R.string.s095),
                            style = MaterialTheme.typography.bodyMedium,
                            color = CouiTheme.colorScheme.labelSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Column(
                        Modifier.fillMaxWidth().padding(vertical = 22.dp, horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AppIcon(
                            Icons.Rounded.Bookmarks,
                            null,
                            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            stringResource(R.string.s095),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            sites.chunked(2).forEachIndexed { rowIndex, row ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    row.forEachIndexed { colIndex, site ->
                        BookmarkCard(
                            site = site,
                            onOpen = onOpen,
                            onEdit = onEdit,
                            onDelete = onDelete,
                            // 传格子序号：缤纷主题下相邻书签拿到不同颜色
                            colorIndex = rowIndex * 2 + colIndex,
                            vibrant = vibrant,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(2 - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}

/** 书签卡片：长按弹菜单（编辑/删除） */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun BookmarkCard(site: QuickSite, onOpen: (String) -> Unit, onEdit: (QuickSite) -> Unit, onDelete: (QuickSite) -> Unit, colorIndex: Int = 0, vibrant: Boolean = false, modifier: Modifier = Modifier) {
    var menuExpanded by remember { mutableStateOf(false) }
    // 缤纷色彩下每个书签的徽标取不同颜色
    val (badgeBg, badgeFg) = cardIconColors(vibrant, colorIndex)
    val scheme = MaterialTheme.colorScheme
    val cardBrush = expressiveCardBrush()
    if (LocalCouiStyle.current) {
        val couiColors = CouiTheme.colorScheme
        Box(modifier) {
            CouiCard(
                modifier = Modifier.fillMaxWidth().height(72.dp),
                insideMargin = PaddingValues(horizontal = 12.dp, vertical = 9.dp),
                onClick = { onOpen(site.url) },
                onLongPress = { menuExpanded = true }
            ) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(32.dp).clip(CircleShape).background(couiColors.primary.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(site.icon.take(1), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, color = couiColors.primary)
                    }
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(site.title, maxLines = 1, style = MaterialTheme.typography.titleSmall, color = couiColors.labelPrimary)
                        Spacer(Modifier.height(2.dp))
                        Text(
                            Uri.parse(site.url).host?.removePrefix("www.") ?: site.url,
                            maxLines = 1,
                            style = MaterialTheme.typography.labelSmall,
                            color = couiColors.labelSecondary
                        )
                    }
                }
            }
            CouiOverlayListPopup(show = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                CouiListPopupColumn {
                    CouiDropdownImpl(
                        text = stringResource(R.string.s096),
                        optionSize = 2,
                        isSelected = false,
                        index = 0,
                        onSelectedIndexChange = { menuExpanded = false; onEdit(site) }
                    )
                    CouiDropdownImpl(
                        text = stringResource(R.string.s097),
                        optionSize = 2,
                        isSelected = false,
                        index = 1,
                        onSelectedIndexChange = { menuExpanded = false; onDelete(site) }
                    )
                }
            }
        }
        return
    }
    Box(modifier) {
        Card(
            modifier = Modifier.fillMaxWidth().height(72.dp),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = Color.Transparent)
        ) {
            // 长按弹菜单；点击打开书签
            Row(
                Modifier.fillMaxSize()
                    .background(cardBrush)
                    .combinedClickable(onClick = { onOpen(site.url) }, onLongClick = { menuExpanded = true })
                    .padding(horizontal = 12.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // 首字母徽标：比直接放大号字符更整齐，也不会因 emoji/多字标题错位
                Surface(
                    modifier = Modifier.size(32.dp),
                    shape = CircleShape,
                    color = badgeBg
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            site.icon.take(1),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = badgeFg
                        )
                    }
                }
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(site.title, maxLines = 1, style = MaterialTheme.typography.titleSmall)
                    Spacer(Modifier.height(2.dp))
                    Text(
                        Uri.parse(site.url).host?.removePrefix("www.") ?: site.url,
                        maxLines = 1,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.s096)) },
                leadingIcon = { AppIcon(Icons.Default.Edit, null) },
                onClick = { menuExpanded = false; onEdit(site) }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.s097)) },
                leadingIcon = { AppIcon(appDeleteIcon(), null) },
                onClick = { menuExpanded = false; onDelete(site) }
            )
        }
    }
}

/**
 * 书签管理页：与首页书签卡片共用同一份数据（[BrowserSettings.quickSites]），
 * 任一侧新增/删除都会立即反映到另一侧。
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun BookmarksScreen(settings: BrowserSettings, setQuickSites: (String) -> Unit, onBack: () -> Unit) {
    val bookmarks = remember(settings.quickSites) { decodeBookmarks(settings.quickSites) }
    var showAddDialog by remember { mutableStateOf(false) }
    var editingBookmark by remember { mutableStateOf<QuickSite?>(null) }

    AppScaffold(topBar = {
        AppTopAppBar(
            title = stringResource(R.string.s098),
            navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } },
            actions = {
                AppIconButton(onClick = { showAddDialog = true }) { AppIcon(appAddIcon(), stringResource(R.string.s099)) }
            }
        )
    }) { padding ->
        if (bookmarks.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(stringResource(R.string.s100), style = MaterialTheme.typography.titleMedium)
                    Text(stringResource(R.string.s101), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    AppButton(onClick = { showAddDialog = true }) { Text(stringResource(R.string.s099)) }
                }
            }
        } else {
            LazyColumn(Modifier.fillMaxSize().padding(padding)) {
                items(bookmarks, key = { it.url }) { site ->
                    BookmarkManageRow(
                        site = site,
                        onEdit = { editingBookmark = site },
                        onDelete = { setQuickSites(encodeBookmarks(bookmarks.filter { it.url != site.url })) }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        BookmarkDialog(
            onSubmit = { site ->
                // 同一网址不重复添加，避免首页出现重复卡片
                if (bookmarks.none { it.url == site.url }) setQuickSites(encodeBookmarks(bookmarks + site))
                showAddDialog = false
            },
            onDismiss = { showAddDialog = false }
        )
    }

    val editing = editingBookmark
    if (editing != null) {
        BookmarkDialog(
            initial = editing,
            onSubmit = { site ->
                setQuickSites(encodeBookmarks(bookmarks.map { if (it.url == editing.url) site else it }))
                editingBookmark = null
            },
            onDismiss = { editingBookmark = null }
        )
    }
}

/** 书签管理列表行：长按弹菜单（编辑/删除） */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun BookmarkManageRow(site: QuickSite, onEdit: () -> Unit, onDelete: () -> Unit) {
    var menuExpanded by remember { mutableStateOf(false) }
    if (LocalCouiStyle.current) {
        val scheme = CouiTheme.colorScheme
        Box {
            CouiPreferenceCard {
                CouiBasicComponent(
                    title = site.title,
                    summary = site.url,
                    startAction = {
                        val badgeColor = couiOptionColor(site.title)
                        Box(
                            Modifier.size(32.dp).clip(CircleShape).background(badgeColor.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(site.icon, style = MaterialTheme.typography.titleSmall, color = badgeColor)
                        }
                    },
                    endActions = {
                        AppIconButton(onClick = { menuExpanded = true }, material = false) {
                            AppIcon(appMoreIcon(), stringResource(R.string.s115))
                        }
                    }
                )
            }
            CouiOverlayListPopup(show = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                CouiListPopupColumn {
                    CouiDropdownImpl(
                        text = stringResource(R.string.s096),
                        optionSize = 2,
                        isSelected = false,
                        index = 0,
                        onSelectedIndexChange = { menuExpanded = false; onEdit() }
                    )
                    CouiDropdownImpl(
                        text = stringResource(R.string.s097),
                        optionSize = 2,
                        isSelected = false,
                        index = 1,
                        onSelectedIndexChange = { menuExpanded = false; onDelete() }
                    )
                }
            }
        }
        return
    }
    Box {
        ListItem(
            headlineContent = { Text(site.title, maxLines = 1) },
            supportingContent = { Text(site.url, style = MaterialTheme.typography.bodySmall, maxLines = 1) },
            leadingContent = {
                Surface(
                    modifier = Modifier.size(40.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) { Text(site.icon, style = MaterialTheme.typography.titleMedium) }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .combinedClickable(onClick = {}, onLongClick = { menuExpanded = true })
                .padding(vertical = 2.dp)
        )
        DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.s096)) },
                leadingIcon = { AppIcon(Icons.Default.Edit, null) },
                onClick = { menuExpanded = false; onEdit() }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.s097)) },
                leadingIcon = { AppIcon(appDeleteIcon(), null) },
                onClick = { menuExpanded = false; onDelete() }
            )
        }
    }
}

/** 书签对话框：initial 为 null 时是「添加」，否则是「编辑」并预填当前值 */
@Composable
private fun BookmarkDialog(initial: QuickSite? = null, onSubmit: (QuickSite) -> Unit, onDismiss: () -> Unit) {
    var title by remember(initial) { mutableStateOf(initial?.title ?: "") }
    var url by remember(initial) { mutableStateOf(initial?.url ?: "") }
    val isEdit = initial != null
    val valid = title.isNotBlank() && url.isNotBlank()
    FormSheet(
        title = stringResource(if (isEdit) R.string.s096 else R.string.s099),
        icon = Icons.Rounded.Bookmarks,
        subtitle = stringResource(R.string.form_bookmark_hint),
        confirmText = stringResource(if (isEdit) R.string.s104 else R.string.s061),
        confirmEnabled = valid,
        onConfirm = { if (valid) onSubmit(QuickSite(title.trim(), url.trim(), title.trim().take(1))) },
        onDismiss = onDismiss
    ) {
        AppTextField(
            value = title,
            onValueChange = { title = it },
            label = stringResource(R.string.s102),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        AppTextField(
            value = url,
            onValueChange = { url = it },
            label = stringResource(R.string.s103),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

/**
 * 没有任何标签时的占位页。
 *
 * 正常情况下这里只会出现一帧——关掉最后一个标签会立刻回首页。
 * 之所以还要渲染：万一导航没跟上，用户看到的是一张有图有说明、能点回首页的页面，
 * 而不是一片空白。
 */
@Composable
private fun NoTabPlaceholder(onBackHome: () -> Unit) {
    Box(
        Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AppIcon(
                Icons.Default.Tab,
                null,
                modifier = Modifier.size(52.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
            )
            Spacer(Modifier.height(14.dp))
            Text(
                stringResource(R.string.s107),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(18.dp))
            AppButton(onClick = onBackHome) { Text(stringResource(R.string.compliance_back_home)) }
        }
    }
}

/**
 * 工具箱里的单个卡片。
 *
 * 用「图标 + 文字」的方块而不是列表行：底部面板一屏能放九个入口，
 * 比原来那条横向工具栏更好点，也不至于把常用动作藏进二级菜单。
 */
@Composable
private fun ToolboxCard(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    badge: String? = null,
    iconRes: Int? = null,
    onClick: () -> Unit
) {
    if (LocalCouiStyle.current) {
        val scheme = CouiTheme.colorScheme
        val tint = if (enabled) scheme.labelPrimary else scheme.labelTertiary
        CouiCard(
            modifier = modifier,
            insideMargin = PaddingValues(vertical = 14.dp, horizontal = 8.dp),
            onClick = if (enabled) onClick else null
        ) {
            Column(
                Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box {
                    if (iconRes != null) {
                        Image(
                            painter = painterResource(iconRes),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                            alpha = if (enabled) 1f else 0.4f
                        )
                    } else {
                        AppIcon(icon, null, modifier = Modifier.size(24.dp), tint = tint)
                    }
                    if (badge != null) {
                        Surface(
                            modifier = Modifier.align(Alignment.TopEnd).offset(x = 12.dp, y = (-10).dp),
                            shape = CircleShape,
                            color = scheme.primary
                        ) {
                            Text(
                                badge,
                                style = MaterialTheme.typography.labelSmall,
                                color = scheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    label,
                    style = MaterialTheme.typography.labelMedium,
                    color = tint,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        return
    }
    val tint = if (enabled) MaterialTheme.colorScheme.onSurface
    else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .clickable(enabled = enabled, onClick = onClick)
                .padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box {
                if (iconRes != null) {
                    Image(
                        painter = painterResource(iconRes),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        alpha = if (enabled) 1f else 0.4f
                    )
                } else {
                    AppIcon(icon, null, modifier = Modifier.size(24.dp), tint = tint)
                }
                if (badge != null) {
                    Surface(
                        modifier = Modifier.align(Alignment.TopEnd).offset(x = 12.dp, y = (-10).dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Text(
                            badge,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                label,
                style = MaterialTheme.typography.labelMedium,
                color = tint,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * 工具箱面板：原先常驻底部的工具栏整体收进这里。
 *
 * 三列卡片，一行三个；后退/前进不可用时整块置灰而不是隐藏，
 * 位置固定，用户不用每次重新找。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BrowserToolboxSheet(
    canGoBack: Boolean,
    canGoForward: Boolean,
    loading: Boolean,
    tabCount: Int,
    bookmarked: Boolean,
    desktopMode: Boolean,
    onBack: () -> Unit,
    onForward: () -> Unit,
    onReload: () -> Unit,
    onStop: () -> Unit,
    onNewTab: () -> Unit,
    onTabs: () -> Unit,
    onToggleDesktop: () -> Unit,
    onToggleBookmark: () -> Unit,
    onDownloads: () -> Unit,
    onSettings: () -> Unit,
    darkReaderEnabled: Boolean,
    darkTheme: Boolean,
    onDarkReaderSettings: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    // 先播收起动画再执行动作：动作大多会切换页面，反过来会让面板停在屏幕上
    val run: (() -> Unit) -> Unit = { action ->
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
            action()
        }
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                stringResource(R.string.toolbox_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ToolboxCard(stringResource(R.string.action_back), appBackIcon(), Modifier.weight(1f), enabled = canGoBack) { run(onBack) }
                ToolboxCard(stringResource(R.string.action_forward), Icons.Default.ArrowForward, Modifier.weight(1f), enabled = canGoForward) { run(onForward) }
                if (loading) {
                    ToolboxCard(stringResource(R.string.action_stop_loading), appCloseIcon(), Modifier.weight(1f)) { run(onStop) }
                } else {
                    ToolboxCard(stringResource(R.string.s112), Icons.Default.Refresh, Modifier.weight(1f)) { run(onReload) }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ToolboxCard(stringResource(R.string.s113), appAddIcon(), Modifier.weight(1f)) { run(onNewTab) }
                ToolboxCard(stringResource(R.string.s114), Icons.Default.Tab, Modifier.weight(1f), badge = tabCount.toString()) { run(onTabs) }
                ToolboxCard(stringResource(R.string.s116), Icons.Default.Computer, Modifier.weight(1f), badge = if (desktopMode) "✓" else null) { run(onToggleDesktop) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ToolboxCard(
                    // 已收藏显示「删除书签」，未收藏显示「添加书签」，文字与图标必须同步
                    stringResource(if (bookmarked) R.string.s097 else R.string.s099),
                    if (bookmarked) Icons.Default.BookmarkRemove else Icons.Default.BookmarkAdd,
                    Modifier.weight(1f)
                ) { run(onToggleBookmark) }
                ToolboxCard(stringResource(R.string.s117), Icons.Default.Download, Modifier.weight(1f)) { run(onDownloads) }
                ToolboxCard(stringResource(R.string.s118), Icons.Default.Settings, Modifier.weight(1f)) { run(onSettings) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ToolboxCard(
                    stringResource(R.string.toolbox_darkreader),
                    Icons.Rounded.DarkMode,
                    Modifier.weight(1f),
                    enabled = darkReaderEnabled,
                    iconRes = if (darkTheme) {
                        R.drawable.darkreader_icon_dark
                    } else {
                        R.drawable.darkreader_icon_light
                    }
                ) { run(onDarkReaderSettings) }
                Spacer(Modifier.weight(1f))
                Spacer(Modifier.weight(1f))
            }
        }
    }
}

/**
 * 长按链接的菜单：复制链接、下载链接、在新标签页打开。
 *
 * 只做这三项：Firefox 那套还有分享、添加到主屏幕等，这里没有对应能力，
 * 摆出来点了没反应比不摆更糟。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LinkMenuSheet(
    uri: String,
    text: String?,
    onCopy: () -> Unit,
    onDownload: () -> Unit,
    onOpenInNewTab: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val run: (() -> Unit) -> Unit = { action ->
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
            action()
        }
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // 标题区：链接文字优先，没有就显示域名，再没有才显示完整地址
            Column(Modifier.padding(horizontal = 4.dp, vertical = 4.dp)) {
                Text(
                    text?.takeIf { it.isNotBlank() } ?: Uri.parse(uri).host ?: uri,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    uri,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            MenuRow(stringResource(R.string.menu_copy_link), Icons.Default.ContentCopy) { run(onCopy) }
            MenuRow(stringResource(R.string.s155), Icons.Default.Download) { run(onDownload) }
            MenuRow(stringResource(R.string.menu_open_in_new_tab), Icons.Default.OpenInNew) { run(onOpenInNewTab) }
        }
    }
}

/** 文本选择操作面板：动作项由 Gecko 的 availableActions 决定，这里只负责显示 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SelectionMenuSheet(
    actions: List<String>,
    onAction: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val run: (String) -> Unit = { action ->
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
            onAction(action)
        }
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            actions.forEach { action ->
                val spec = selectionActionSpec(action) ?: return@forEach
                MenuRow(spec.first, spec.second) { run(action) }
            }
        }
    }
}

/** 选择动作 id → 文案与图标；未列出的动作不展示，避免出现看不懂的条目 */
@Composable
private fun selectionActionSpec(action: String): Pair<String, androidx.compose.ui.graphics.vector.ImageVector>? = when (action) {
    GeckoSession.SelectionActionDelegate.ACTION_COPY -> stringResource(R.string.s252) to Icons.Default.ContentCopy
    GeckoSession.SelectionActionDelegate.ACTION_CUT -> stringResource(R.string.menu_cut) to Icons.Default.ContentCut
    GeckoSession.SelectionActionDelegate.ACTION_PASTE -> stringResource(R.string.s253) to Icons.Default.ContentPaste
    GeckoSession.SelectionActionDelegate.ACTION_SELECT_ALL -> stringResource(R.string.s141) to Icons.Default.SelectAll
    GeckoSession.SelectionActionDelegate.ACTION_UNSELECT -> stringResource(R.string.menu_unselect) to appCloseIcon()
    GeckoSession.SelectionActionDelegate.ACTION_DELETE -> stringResource(R.string.menu_delete) to appDeleteIcon()
    else -> null
}

/** 面板里的一行动作 */
@Composable
private fun MenuRow(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AppIcon(icon, null, modifier = Modifier.size(22.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.width(14.dp))
        Text(label, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun BrowserScreen(
    viewModel: BrowserViewModel,
    isCurrentVisit: () -> Boolean,
    settings: BrowserSettings,
    settingsStore: SettingsStore,
    darkTheme: Boolean = false,
    onTabs: (Boolean) -> Unit,
    onDownloads: () -> Unit,
    onSettings: () -> Unit,
    onOpenDarkReader: () -> Unit,
    onIncognitoHome: () -> Unit,
    onAllTabsClosed: () -> Unit,
    onReturnHomeImmediately: () -> Unit
) {
    val tabs by viewModel.tabs.collectAsState()
    val selectedId by viewModel.selectedId.collectAsState()
    val selectedTab = tabs.firstOrNull { it.id == selectedId }
    // 选中的标签被移除后，selectedId 可能短暂指向已不存在的 id。
    // 不兜底的话浏览器页会停在「有标签但没内容」的状态，看起来就是一张空白页。
    LaunchedEffect(tabs, selectedId) {
        if (tabs.isNotEmpty() && selectedTab == null) viewModel.select(tabs.last().id)
    }
    // 标签被全部关掉后不再自动补空白 about 标签，这里直接退回首页。
    // 首次进入时没有标签或标签从非空变为空时，都返回首页。
    var previousTabCount by remember { mutableStateOf<Int?>(null) }
    LaunchedEffect(tabs.size) {
        val previous = previousTabCount
        previousTabCount = tabs.size
        if (tabs.isEmpty() && (previous == null || previous > 0)) onAllTabsClosed()
    }
    // 只展示与当前标签同类型的标签，避免无痕与普通标签在同一列混合
    var input by remember(selectedTab?.id) { mutableStateOf(selectedTab?.url.orEmpty()) }
    var inputFocused by remember { mutableStateOf(false) }
    // 地址栏在根坐标系中的纵向范围：点中它时保留焦点，否则才收起
    var barTop by remember { mutableStateOf(0f) }
    var barBottom by remember { mutableStateOf(0f) }
    // 无痕标签下地址栏用专属紫，不跟随主题；普通浏览仍用主题主色
    val incognitoActive = selectedTab?.incognito == true
    val focusManager = LocalFocusManager.current
    var downloadUrl by remember { mutableStateOf<String?>(null) }
    var hashResult by remember { mutableStateOf<String?>(null) }
    var selectedFileName by remember { mutableStateOf("") }
    var showNewTabDialog by remember { mutableStateOf(false) }
    // 工具箱面板：原底部工具栏的全部入口都收在这里
    var showToolbox by remember { mutableStateOf(false) }
    // 工具箱里的「扩展管理」：先收起工具箱，再单独弹出已安装扩展列表
    // 扩展按钮只出现在扩展管理页，工具箱保持固定几格，避免装多了把面板挤爆
    val riskySiteWarnings by viewModel.riskySiteWarnings.collectAsState()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val notificationPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        // 用户拒绝了通知权限：前台服务仍会运行，但通知栏里看不到任何下载进度
        if (!granted) {
            Toast.makeText(context, context.getString(R.string.toast_notif_denied), Toast.LENGTH_LONG).show()
        }
    }
    var alertPrompt by remember(viewModel) { mutableStateOf<Pair<AlertPromptData, (Boolean, String?) -> Unit>?>(null) }
    // 长按链接 / 文本选择：与选择框同一套「快照 + 回调」模式，避免回调丢失
    var linkMenu by remember(viewModel) { mutableStateOf<Triple<String, String?, Boolean>?>(null) }
    var selectionMenu by remember(viewModel) { mutableStateOf<Pair<List<String>, (String) -> Unit>?>(null) }
    fun finishAlert(ok: Boolean, input: String?) {
        val callback = alertPrompt?.second
        alertPrompt = null
        callback?.invoke(ok, input)
    }
    // 网页打开外部应用：待确认的链接及其跳转动作
    var pendingExternalAppUri by remember { mutableStateOf<String?>(null) }
    var pendingExternalApp by remember { mutableStateOf<(() -> Unit)?>(null) }
    // 网站读取剪贴板：待确认的站点与结果回调
    var clipboardReadSite by remember { mutableStateOf<String?>(null) }
    var clipboardReadCallback by remember { mutableStateOf<((Boolean) -> Unit)?>(null) }

    LaunchedEffect(selectedTab?.url) {
        if (!inputFocused) input = selectedTab?.url.orEmpty()
    }

    // 当前网址是否已是书签：与首页书签卡片、设置页书签管理共用同一份数据，
    // 用户在任一处增删后，这里的菜单文案会自动跟着变
    val currentBookmarks = remember(settings.quickSites) { decodeBookmarks(settings.quickSites) }
    val currentUrl = selectedTab?.url.orEmpty()
    val bookmarked = currentBookmarks.any { it.url == currentUrl }
    val toggleBookmark: () -> Unit = {
        if (currentUrl.isNotBlank() && currentUrl != "about:blank") {
            if (bookmarked) {
                scope.launch { settingsStore.quickSites(encodeBookmarks(currentBookmarks.filter { it.url != currentUrl })) }
                Toast.makeText(context, context.getString(R.string.toast_bookmark_deleted), Toast.LENGTH_SHORT).show()
            } else {
                // 标题为空或为默认值时回退到域名，避免出现一批「新标签页」书签
                val title = selectedTab?.title?.takeIf { it.isNotBlank() && it != context.getString(R.string.s107) }
                    ?: Uri.parse(currentUrl).host?.removePrefix("www.")
                    ?: currentUrl
                scope.launch {
                    settingsStore.quickSites(encodeBookmarks(currentBookmarks + QuickSite(title, currentUrl, title.take(1))))
                }
                Toast.makeText(context, context.getString(R.string.toast_bookmark_added), Toast.LENGTH_SHORT).show()
            }
        }
    }

    viewModel.onExternalDownload = { url -> scope.launch { downloadUrl = url } }

    // 正在展示的护盾说明
    var securityDetail by remember { mutableStateOf<Pair<String, SecurityScanner.RiskAssessment>?>(null) }
    DocumentPromptHost(viewModel)
    DisposableEffect(viewModel) {
        val alertHandler: (AlertPromptData, (Boolean, String?) -> Unit) -> Unit = { data, callback ->
            finishAlert(false, null)
            alertPrompt = data to callback
        }
        val linkHandler: (String, String?, Boolean) -> Unit = { uri, text, incognito ->
            linkMenu = Triple(uri, text, incognito)
        }
        val selectionHandler: (List<String>, (String) -> Unit) -> Unit = { actions, run ->
            selectionMenu = actions to run
        }
        val selectionHide: () -> Unit = { selectionMenu = null }
        viewModel.alertPromptHandler = alertHandler
        viewModel.linkMenuHandler = linkHandler
        viewModel.selectionActionHandler = selectionHandler
        viewModel.selectionHideHandler = selectionHide
        onDispose {
            if (viewModel.alertPromptHandler === alertHandler) viewModel.alertPromptHandler = null
            if (viewModel.linkMenuHandler === linkHandler) viewModel.linkMenuHandler = null
            if (viewModel.selectionActionHandler === selectionHandler) viewModel.selectionActionHandler = null
            if (viewModel.selectionHideHandler === selectionHide) viewModel.selectionHideHandler = null
            finishAlert(false, null)
            linkMenu = null
            selectionMenu = null
        }
    }
    // 网页请求打开外部应用 → 按「跳转至外部 APP 权限」策略处理：始终拒绝直接拦截，始终允许直接跳转，否则弹窗询问
    viewModel.externalAppHandler = { uri ->
        when (settings.externalAppPolicy) {
            "deny" -> Unit
            "allow" -> if (!launchExternalApp(context, uri)) {
                Toast.makeText(context, context.getString(R.string.toast_no_app), Toast.LENGTH_SHORT).show()
            }
            else -> {
                pendingExternalApp = {
                    if (!launchExternalApp(context, uri)) {
                        Toast.makeText(context, context.getString(R.string.toast_no_app), Toast.LENGTH_SHORT).show()
                    }
                }
                pendingExternalAppUri = uri
            }
        }
    }
    // 网站请求读取剪贴板 → 按全局策略处理：始终允许/拒绝直接放行，询问则弹窗并将选择按站点永久记住
    viewModel.clipboardReadHandler = { site, callback ->
        scope.launch {
            val stored = settingsStore.settings.first()
            when (stored.clipboardReadPolicy) {
                "allow" -> callback(true)
                "deny" -> callback(false)
                else -> when (stored.sitePermissions[site]) {
                    "allow" -> callback(true)
                    "deny" -> callback(false)
                    else -> { clipboardReadCallback = callback; clipboardReadSite = site }
                }
            }
        }
    }

    val openDarkReaderSettings: () -> Unit = openSettings@{
        if (!isCurrentVisit()) return@openSettings
        if (!darkTheme) {
            Toast.makeText(
                context,
                context.getString(R.string.toolbox_darkreader_light_only),
                Toast.LENGTH_SHORT
            ).show()
            return@openSettings
        }
        val url = runCatching {
            val application = context.applicationContext as com.zex.zexbrowse.BrowsiaApplication
            application.ensureDarkExtension()
            application.darkReaderOptionsUrl()
        }.getOrNull()
        if (url != null) {
            viewModel.openDarkReaderPage(url)
            onOpenDarkReader()
        } else {
            Toast.makeText(
                context,
                context.getString(R.string.toolbox_darkreader_no_page),
                Toast.LENGTH_SHORT
            ).show()
        }
    }
    AppScaffold(
        contentWindowInsets = androidx.compose.foundation.layout.WindowInsets(0, 0, 0, 0),
        topBar = {
            Column(Modifier.fillMaxWidth()) {
                val couiTopBar = LocalCouiStyle.current
                val topBarBackground = when {
                    incognitoActive -> IncognitoTopBarColor
                    couiTopBar -> appPageBackground()
                    else -> Color.Transparent
                }
                // 状态栏区域：无痕时用与地址栏同一档淡紫，而不是深紫黑，
                // 否则截图里会出现「深色状态栏 + 浅紫工具栏」的断层
                Spacer(Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.statusBars)
                    .background(topBarBackground))
                Row(
                    Modifier.fillMaxWidth()
                        .background(topBarBackground)
                        // COUI 模式下左右留白加大、右侧按钮向内收，避免顶栏拥挤
                        .padding(start = if (couiTopBar) 8.dp else 10.dp, end = if (couiTopBar) 16.dp else 4.dp)
                        // 底部留白：地址栏不要贴着网页/加载条，给一条呼吸缝。
                        // 固定 dp 而不是随加载状态变化，所以不会上下跳。
                        .padding(top = if (couiTopBar) 6.dp else 0.dp, bottom = if (couiTopBar) 8.dp else 6.dp)
                        // 记录地址栏纵向范围，供「点空白处收起输入」判断
                        .onGloballyPositioned { coords ->
                            val pos = coords.positionInRoot()
                            barTop = pos.y
                            barBottom = pos.y + coords.size.height
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AddressInput(
                        modifier = Modifier.weight(1f),
                        value = input,
                        onValueChange = { input = it },
                        onSubmit = { viewModel.load(input) },
                        onFocusChange = { inputFocused = it },
                        showSuggestionsPanel = false,
                        // 无痕标签下用专属紫，与普通标签一眼可分
                        accentColor = if (incognitoActive) IncognitoAccentColor else null,
                        // 浏览器地址栏比较缩：顶部紧贴状态栏，把高度让给网页与加载条；
                        // 无痕提示条、进度条、网页内容都能多出一行可视区域
                        compact = true,
                        // 仅在已加载的 http(s) 页面上显示护盾，空白页/内部页不显示
                        security = selectedTab?.risk?.takeIf {
                            val u = selectedTab.url
                            u.startsWith("http", ignoreCase = true)
                        },
                        onSecurityClick = {
                            val tab = selectedTab
                            if (tab != null) {
                                securityDetail = Uri.parse(tab.url).host.orEmpty() to tab.risk
                            }
                        }
                    )
                    // 工具栏全部收进这个入口：COUI 使用官方导航弹出菜单
                    Box {
                        AppIconButton(onClick = { showToolbox = true }, material = false) {
                            AppIcon(appMoreIcon(), stringResource(R.string.toolbox_title))
                        }
                        if (couiTopBar) {
                            val canBack = selectedTab?.canGoBack == true || selectedTab?.restrictedEngine != null || selectedTab?.fakeSite != null
                            val canForward = selectedTab?.canGoForward == true
                            val isLoading = selectedTab?.loading == true
                            val isBookmarked = bookmarked
                            val isDesktop = selectedTab?.session?.settings?.userAgentOverride?.contains("X11") == true
                            val toolboxItems = listOf(
                                CouiDropdownItem(
                                    text = stringResource(R.string.action_back),
                                    enabled = canBack,
                                    icon = { modifier -> AppIcon(appBackIcon(), null, modifier) },
                                    onClick = { viewModel.back(onAllTabsClosed) }
                                ),
                                CouiDropdownItem(
                                    text = stringResource(R.string.action_forward),
                                    enabled = canForward,
                                    icon = { modifier -> AppIcon(Icons.Default.ArrowForward, null, modifier) },
                                    onClick = { viewModel.forward() }
                                ),
                                if (isLoading) {
                                    CouiDropdownItem(
                                        text = stringResource(R.string.action_stop_loading),
                                        icon = { modifier -> AppIcon(appCloseIcon(), null, modifier) },
                                        onClick = { viewModel.stopLoading() }
                                    )
                                } else {
                                    CouiDropdownItem(
                                        text = stringResource(R.string.s112),
                                        icon = { modifier -> AppIcon(Icons.Default.Refresh, null, modifier) },
                                        onClick = { viewModel.reload() }
                                    )
                                },
                                CouiDropdownItem(
                                    text = stringResource(R.string.s113),
                                    icon = { modifier -> AppIcon(appAddIcon(), null, modifier) },
                                    onClick = { showNewTabDialog = true }
                                ),
                                CouiDropdownItem(
                                    text = stringResource(R.string.s114),
                                    icon = { modifier -> AppIcon(Icons.Default.Tab, null, modifier) },
                                    onClick = { onTabs(selectedTab?.incognito == true) }
                                ),
                                CouiDropdownItem(
                                    text = stringResource(R.string.s116),
                                    selected = isDesktop,
                                    icon = { modifier -> AppIcon(Icons.Default.Computer, null, modifier) },
                                    onClick = { viewModel.toggleDesktopUserAgent() }
                                ),
                                CouiDropdownItem(
                                    text = stringResource(if (isBookmarked) R.string.s097 else R.string.s099),
                                    icon = { modifier -> AppIcon(if (isBookmarked) Icons.Default.BookmarkRemove else Icons.Default.BookmarkAdd, null, modifier) },
                                    onClick = toggleBookmark
                                ),
                                CouiDropdownItem(
                                    text = stringResource(R.string.s117),
                                    icon = { modifier -> AppIcon(Icons.Default.Download, null, modifier) },
                                    onClick = onDownloads
                                ),
                                CouiDropdownItem(
                                    text = stringResource(R.string.s118),
                                    icon = { modifier -> AppIcon(Icons.Default.Settings, null, modifier) },
                                    onClick = onSettings
                                ),
                                CouiDropdownItem(
                                    text = stringResource(R.string.toolbox_darkreader),
                                    enabled = settings.forceDarkWeb,
                                    icon = { modifier ->
                                        AppIcon(
                                            painterResource(if (darkTheme) R.drawable.darkreader_icon_dark else R.drawable.darkreader_icon_light),
                                            null,
                                            modifier
                                        )
                                    },
                                    onClick = openDarkReaderSettings
                                )
                            )
                            CouiNavigationPopupMenu(
                                show = showToolbox,
                                items = toolboxItems,
                                onDismissRequest = { showToolbox = false },
                                materialBlur = !LocalCouiOpaqueOverlay.current
                            )
                        }
                    }
                }
            }
        },
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding)
                // 地址栏输入态下点页面其他位置即收起键盘与光晕
                .dismissFocusOnOutsideTap(
                    inputFocused,
                    focusManager,
                    inputYRange = if (barBottom > barTop) barTop..barBottom else null
                )
        ) {
            // 标签条不再展示：浏览器页只应专注当前网页，标签切换统一走工具箱面板的
            // 标签管理入口。顶部再堆一排 Chip 会挤压网页可视高度，也容易与地址栏抢注意力。
            if (selectedTab != null) {
                Box(modifier = Modifier.fillMaxSize()) {
                    // 加载进度条叠在网页顶部而非占据一行：
                    // 原先它作为独立行插入，加载开始/结束时网页会被顶下去再弹回，
                    // 阅读位置跟着跳动；改成覆盖层后网页高度恒定。
                    DisposableEffect(selectedTab.id, settings.hardwareAcceleration) {
                        onDispose { viewModel.onSessionDetached(selectedTab.id) }
                    }
                    key(settings.hardwareAcceleration) {
                        AndroidView(
                            factory = { ctx ->
                                GeckoView(ctx).apply {
                                    // 开启硬件加速时保持 GeckoView 默认的 SurfaceView，
                                    // 不要显式调用 setViewBackend(SURFACE_VIEW)：
                                    // 该调用会 removeView/addView 重建渲染层，在 Compose 的
                                    // AndroidView 中会破坏渲染时序，导致网页黑屏。
                                    // 仅关闭时才切换 TextureView（必须在 setSession 之前）。
                                    if (!settings.hardwareAcceleration) {
                                        runCatching { setViewBackend(GeckoView.BACKEND_TEXTURE_VIEW) }
                                    }
                                }
                            },
                            update = { view ->
                                view.setSession(selectedTab.session)
                                // 会话挂载后再触发待加载地址（外部链接），否则 loadUri 会被丢弃
                                view.post { viewModel.onSessionAttached(selectedTab.id) }
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    // 错误页盖在 GeckoView 之上：失败时页面本身已无内容，
                    // 但下层仍需保留渲染层，用户重试后无需重建视图。
                    // 必须写在 Box 内部才能使用 matchParentSize 铺满整个网页区域。
                    // 提示页优先级：假冒站点 > 受限引擎 > 普通错误页。
                    // 三者不会同时出现：命中的那个会先 return，不会走到发请求，
                    // 因此 failed 在拦截时恒为 false。
                    val fakeSite = selectedTab.fakeSite
                    val restricted = selectedTab.restrictedEngine
                    // 完整报错页的「返回首页」：关闭当前标签并回首页。
                    // 这个标签本身就不可恢复，留着只会让用户下次点标签又回到报错页。
                    // 关闭标签前先重置页面，避免退出动画显示切换后的标签。
                    val backHomeAndClose: () -> Unit = {
                        onReturnHomeImmediately()
                        viewModel.close(selectedTab.id)
                        if (!selectedTab.incognito) onAllTabsClosed()
                    }
                    if (fakeSite != null) {
                        // 假冒站点：只有返回首页，没有继续访问
                        FakeSiteBlockedView(
                            url = selectedTab.url,
                            host = fakeSite,
                            onBackHome = backHomeAndClose,
                            modifier = Modifier.matchParentSize()
                        )
                    } else if (restricted != null) {
                        // 受限搜索引擎：二次确认，确认后只放行这一次
                        ComplianceConfirmView(
                            url = selectedTab.url,
                            host = restricted,
                            onBackHome = backHomeAndClose,
                            onContinue = { viewModel.continueToRestricted(selectedTab.url) },
                            modifier = Modifier.matchParentSize()
                        )
                    } else if (selectedTab.failed) {
                        PageErrorView(
                            url = selectedTab.failedUrl.ifBlank { selectedTab.url },
                            errorCode = selectedTab.errorCode,
                            errorCategory = selectedTab.errorCategory,
                            onRetry = { viewModel.reload() },
                            onBackHome = backHomeAndClose,
                            modifier = Modifier.matchParentSize()
                        )
                    }
                    // 加载进度条：盖在网页顶端，不占布局高度，
                    // 因此网页不会在加载开始/结束时上下跳动。
                    // 尺寸用 WavyProgressBar 的默认值（容器 10dp / 线体 4dp / 波长 30dp），
                    // 与下载记录里的进度条完全一致。
                    if (selectedTab.loading) {
                        val barColor = when {
                            incognitoActive -> IncognitoAccentColor
                            LocalVibrantTheme.current -> vibrantColorAt((selectedTab.progress / 12).toInt())
                            else -> MaterialTheme.colorScheme.primary
                        }
                        WavyProgressBar(
                            progress = (selectedTab.progress / 100f).coerceIn(0f, 1f),
                            modifier = Modifier.align(Alignment.TopCenter).fillMaxWidth(),
                            color = barColor
                        )
                    }
                }
            } else {
                NoTabPlaceholder(onBackHome = onAllTabsClosed)
            }
        }
    }

    if (showNewTabDialog) {
        AppDialog(
            onDismissRequest = { showNewTabDialog = false },
            icon = appAddIcon(),
            title = { Text(stringResource(R.string.s113)) },
            text = { Text(stringResource(R.string.s122)) },
            confirmButton = { AppTextButton(onClick = { viewModel.newTab(); showNewTabDialog = false; onTabs(false) }) { Text(stringResource(R.string.s123)) } },
            // 无痕是第二个动作而不是「取消」，跳转本身会卸载面板，不套收起动画
            dismissButton = { _ ->
                AppTextButton(onClick = {
                    viewModel.newTab(incognito = true)
                    showNewTabDialog = false
                    // 不再跳标签管理，而是进入独立的无痕浏览页
                    onIncognitoHome()
                }) { Text(stringResource(R.string.s124)) }
            }
        )
    }
    // 护盾说明弹窗
    securityDetail?.let { (host, assessment) ->
        SecurityDetailDialog(
            host = host,
            assessment = assessment,
            onDismiss = { securityDetail = null }
        )
    }
    // 风险站点拦截弹窗：默认「返回」，避免误触进入风险页
    val warningTabId = selectedId
    val riskyWarning = warningTabId?.let { riskySiteWarnings[it] }
    if (warningTabId != null && riskyWarning != null) {
        RiskySiteDialog(
            host = Uri.parse(riskyWarning.uri).host.orEmpty(),
            assessment = riskyWarning.assessment,
            onProceed = { viewModel.proceedRiskySite(warningTabId, riskyWarning) },
            onBack = { viewModel.dismissRiskySite(warningTabId, riskyWarning) }
        )
    }
    alertPrompt?.let { request ->
        key(request) {
            AlertPromptSheet(data = request.first) { ok, input ->
                if (alertPrompt === request) finishAlert(ok, input)
            }
        }
    }
    if (showToolbox && !LocalCouiStyle.current) {
        BrowserToolboxSheet(
            canGoBack = selectedTab?.canGoBack == true || selectedTab?.restrictedEngine != null || selectedTab?.fakeSite != null,
            canGoForward = selectedTab?.canGoForward == true,
            loading = selectedTab?.loading == true,
            tabCount = tabs.count { it.incognito == (selectedTab?.incognito ?: false) },
            bookmarked = bookmarked,
            desktopMode = selectedTab?.session?.settings?.userAgentOverride?.contains("X11") == true,
            onBack = { viewModel.back(onAllTabsClosed) },
            onForward = viewModel::forward,
            onReload = viewModel::reload,
            onStop = viewModel::stopLoading,
            onNewTab = { showNewTabDialog = true },
            onTabs = { onTabs(selectedTab?.incognito == true) },
            onToggleDesktop = viewModel::toggleDesktopUserAgent,
            onToggleBookmark = toggleBookmark,
            onDownloads = onDownloads,
            onSettings = onSettings,
            darkReaderEnabled = settings.forceDarkWeb,
            darkTheme = darkTheme,
            onDarkReaderSettings = openDarkReaderSettings,
            onDismiss = { showToolbox = false }
        )
    }
    linkMenu?.let { request ->
        key(request) {
            LinkMenuSheet(
                uri = request.first,
                text = request.second,
                onCopy = {
                    val clipboard = context.getSystemService(android.content.ClipboardManager::class.java)
                    clipboard?.setPrimaryClip(android.content.ClipData.newPlainText("link", request.first))
                    Toast.makeText(context, context.getString(R.string.toast_link_copied), Toast.LENGTH_SHORT).show()
                },
                // 复用现有的下载弹窗：文件名可改，与网页里点下载走同一条链路
                onDownload = { downloadUrl = request.first },
                onOpenInNewTab = { viewModel.newTab(incognito = request.third, initialUrl = request.first) },
                onDismiss = { if (linkMenu === request) linkMenu = null }
            )
        }
    }
    selectionMenu?.let { request ->
        key(request) {
            SelectionMenuSheet(
                actions = request.first,
                onAction = { action ->
                    if (selectionMenu === request) selectionMenu = null
                    request.second(action)
                },
                onDismiss = { if (selectionMenu === request) selectionMenu = null }
            )
        }
    }
    if (downloadUrl != null) {
        DownloadDialog(
            url = downloadUrl!!,
            onDownload = { fileName ->
                selectedFileName = fileName
                viewModel.enqueueDownload(downloadUrl!!, selectedFileName, "")
                Toast.makeText(context, context.getString(R.string.toast_download_started), Toast.LENGTH_SHORT).show()
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                downloadUrl = null
            },
            onDismiss = { downloadUrl = null }
        )
    }
    if (hashResult != null) {
        AppDialog(
            onDismissRequest = { hashResult = null },
            icon = Icons.Rounded.CheckCircle,
            title = { Text(stringResource(R.string.s126)) },
            text = { Text(hashResult!!) },
            confirmButton = { AppTextButton(onClick = { hashResult = null }) { Text(stringResource(R.string.s127)) } }
        )
    }
    // 先取出局部变量：pendingExternalAppUri 是委托属性，不能直接做智能转换
    val pendingUri = pendingExternalAppUri
    if (pendingUri != null) {
        AppDialog(
            onDismissRequest = { pendingExternalAppUri = null; pendingExternalApp = null },
            icon = Icons.Default.OpenInNew,
            title = { Text(stringResource(R.string.s128)) },
            text = { Text(stringResource(R.string.s129, pendingUri)) },
            confirmButton = { AppTextButton(onClick = { pendingExternalApp?.invoke(); pendingExternalAppUri = null; pendingExternalApp = null }) { Text(stringResource(R.string.s093)) } },
            dismissButton = { dismiss -> AppTextButton(onClick = dismiss) { Text(stringResource(R.string.s071)) } }
        )
    }
    if (clipboardReadSite != null) {
        val site = clipboardReadSite!!
        val finishClipboard: (Boolean, Boolean) -> Unit = { allow, remember ->
            clipboardReadCallback?.invoke(allow)
            if (remember) scope.launch { settingsStore.setSitePermission(site, if (allow) "allow" else "deny") }
            clipboardReadSite = null
            clipboardReadCallback = null
        }
        AppDialog(
            onDismissRequest = { finishClipboard(false, false) },
            icon = Icons.Rounded.ContentPaste,
            title = { Text(stringResource(R.string.s130)) },
            text = { Text(stringResource(R.string.s131, siteHost(site))) },
            confirmButton = { AppTextButton(onClick = { finishClipboard(true, true) }) { Text(stringResource(R.string.s047)) } },
            dismissButton = { _ -> AppTextButton(onClick = { finishClipboard(false, true) }) { Text(stringResource(R.string.s048)) } }
        )
    }
}

@Composable
private fun TabOverview(viewModel: BrowserViewModel, incognitoOnly: Boolean, incognitoEntry: Boolean, onIncognitoOnlyChange: (Boolean) -> Unit, onBack: () -> Unit, onSelectTab: (String) -> Unit, onExitIncognito: () -> Unit, onBackToHome: () -> Unit, onNewTab: (Boolean) -> Unit) {
    val tabs by viewModel.tabs.collectAsState()
    // 新建标签弹窗：跟浏览器页一致，让用户自己选普通还是无痕
    var showNewTabDialog by remember { mutableStateOf(false) }
    val displayedTabs = tabs.filter { it.incognito == incognitoOnly }
    AppScaffold(
        topBar = {
            AppTopAppBar(
                title = stringResource(R.string.s132),
                navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } },
                actions = {
                    // 只有「筛选与进入时的上下文一致」才给操作入口：
                    // 普通浏览下切到无痕筛选只是查看列表，不应该出现「退出无痕」，
                    // 更不应该让人在这里一键销毁无痕会话；反过来无痕浏览下切到普通
                    // 筛选同理，不在这里关普通标签。
                    if (incognitoOnly == incognitoEntry) {
                        AppTextButton(onClick = {
                            if (incognitoEntry) {
                                // 退出无痕：关闭全部无痕标签并清 Cookie/缓存，然后直接回首页
                                // （不能只走 onBack，无痕标签已全部消失，停在标签页没有意义）
                                viewModel.exitIncognito()
                                onExitIncognito()
                            } else {
                                viewModel.closeAllNormal()
                                // 普通标签全部关完后直接回首页，不在标签页展示空列表
                                if (viewModel.tabs.value.isEmpty()) onBackToHome()
                            }
                        }) { Text(stringResource(if (incognitoEntry) R.string.incognito_exit_all else R.string.s134)) }
                    }
                }
            )
        },
        // 右下角新建标签：先弹窗让用户选普通还是无痕，选完直接回首页
        floatingActionButton = {
            if (LocalCouiStyle.current) {
                CouiFloatingActionButton(onClick = { showNewTabDialog = true }) {
                    AppIcon(appAddIcon(), stringResource(R.string.s113))
                }
            } else {
                FloatingActionButton(onClick = { showNewTabDialog = true }) {
                    AppIcon(appAddIcon(), stringResource(R.string.s113))
                }
            }
        }
    ) { padding ->
        val coui = LocalCouiStyle.current
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)
                // 底部留出悬浮按钮的高度，避免最后一项被遮住
                .padding(top = 16.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Row {
                    if (coui) {
                        CouiChip(
                            selected = !incognitoOnly,
                            onClick = { onIncognitoOnlyChange(false) },
                            label = stringResource(R.string.s123)
                        )
                        Spacer(Modifier.width(8.dp))
                        CouiChip(
                            selected = incognitoOnly,
                            onClick = { onIncognitoOnlyChange(true) },
                            label = stringResource(R.string.s124)
                        )
                    } else {
                        AssistChip(onClick = { onIncognitoOnlyChange(false) }, label = { Text(stringResource(R.string.s123)) }, leadingIcon = { if (!incognitoOnly) AppIcon(Icons.Default.Check, null) })
                        Spacer(Modifier.width(8.dp))
                        AssistChip(onClick = { onIncognitoOnlyChange(true) }, label = { Text(stringResource(R.string.s124)) }, leadingIcon = { if (incognitoOnly) AppIcon(Icons.Default.Check, null) })
                    }
                }
            }
            if (displayedTabs.isEmpty()) item {
                // 空态：给出图标与说明，而不是一行灰字，避免看起来像加载失败
                if (coui) {
                    CouiEmptyState(
                        title = stringResource(if (incognitoOnly) R.string.s135 else R.string.s136),
                        modifier = Modifier.fillMaxWidth().padding(top = 48.dp)
                    )
                } else {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        Column(
                            Modifier.fillMaxWidth().padding(vertical = 28.dp, horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            AppIcon(
                                Icons.Default.Tab,
                                null,
                                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                stringResource(if (incognitoOnly) R.string.s135 else R.string.s136),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
            items(displayedTabs, key = { it.id }) { tab ->
                val closeTab: () -> Unit = {
                    // 普通模式的最后一个标签不关空：清空网页后补一个空白标签，
                    // 回到新标签页。直接关掉会让浏览页停在「有地址栏、没内容」的白页，
                    // 而用户要的是「回到新标签页」。
                    val lastNormalTab = !incognitoOnly && viewModel.tabs.value.count { !it.incognito } == 1
                    viewModel.close(tab.id)
                    if (lastNormalTab) {
                        viewModel.newTab()
                        onBackToHome()
                    } else if (viewModel.tabs.value.isEmpty()) {
                        // 无痕：最后一个标签关掉后退出无痕并清 Cookie/缓存，不能落到普通标签页
                        if (incognitoOnly) onExitIncognito() else onBackToHome()
                    } else if (incognitoOnly && viewModel.tabs.value.none { it.incognito }) {
                        onExitIncognito()
                    } else if (!incognitoOnly && viewModel.tabs.value.none { !it.incognito }) {
                        // 普通标签已关完、只剩无痕标签：停在空的普通标签页没有意义
                        onBackToHome()
                    }
                }
                val tabContent: @Composable () -> Unit = {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(Modifier.size(52.dp), color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                            Box(contentAlignment = Alignment.Center) { AppIcon(Icons.Default.Language, null) }
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.fillMaxWidth(0.72f)) {
                            Text(tab.title.ifBlank { stringResource(R.string.s107) }, maxLines = 1)
                            Text(tab.url.ifEmpty { stringResource(R.string.s107) }, maxLines = 1, style = MaterialTheme.typography.bodySmall)
                        }
                        AppIconButton(onClick = closeTab, material = false) {
                            AppIcon(appCloseIcon(), stringResource(R.string.s079))
                        }
                    }
                }
                if (coui) {
                    CouiCard(
                        modifier = Modifier.fillMaxWidth(),
                        insideMargin = PaddingValues(0.dp),
                        onClick = { onSelectTab(tab.id) }
                    ) { tabContent() }
                } else {
                    ElevatedCard(onClick = { onSelectTab(tab.id) }, modifier = Modifier.fillMaxWidth()) {
                        tabContent()
                    }
                }
            }
        }
    }
    if (showNewTabDialog) {
        AppDialog(
            onDismissRequest = { showNewTabDialog = false },
            icon = appAddIcon(),
            title = { Text(stringResource(R.string.s113)) },
            text = { Text(stringResource(R.string.s122)) },
            confirmButton = {
                AppTextButton(onClick = {
                    showNewTabDialog = false
                    onNewTab(false)
                }) { Text(stringResource(R.string.s123)) }
            },
            dismissButton = { _ ->
                AppTextButton(onClick = {
                    showNewTabDialog = false
                    onNewTab(true)
                }) { Text(stringResource(R.string.s124)) }
            }
        )
    }
}

@Composable
private fun DownloadsScreen(
    viewModel: BrowserViewModel,
    onInstallDownload: (DownloadEntity, () -> Unit) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val downloads by viewModel.downloads.collectAsState(initial = emptyList())
    // 待确认安装的条目：APK 家族的文件点开时先弹面板确认，不直接拉起安装器
    var installTarget by remember { mutableStateOf<DownloadEntity?>(null) }
    var selectedIds by remember { mutableStateOf(setOf<String>()) }
    // 待删除集合与选择状态分开：菜单里的单项删除不应该把页面拖进选择模式
    var deleteTargets by remember { mutableStateOf(setOf<String>()) }
    var showDeleteConfirmation by remember { mutableStateOf(false) }
    var deleteFiles by remember { mutableStateOf(false) }
    // 日志面板当前展示的下载项 id（null 表示不展示）。
    // 存 id 而非快照：列表会因删除/状态变化而刷新，直接持有实体可能拿到已删除的记录
    var logItemId by remember { mutableStateOf<String?>(null) }
    // 选择模式：由长按进入，选中为空时自动退出。
    // 不在判断里掺入删除弹窗开关：那会让弹窗一开就退回浏览态，顶栏标题和全选按钮跟着闪一下
    val selectionMode = selectedIds.isNotEmpty()
    // 系统返回键优先退出选择模式，而不是直接关掉整个下载页
    BackHandler(enabled = selectionMode) { selectedIds = emptySet() }
    AppScaffold(topBar = { AppTopAppBar(title = if (!selectionMode) stringResource(R.string.s117) else stringResource(R.string.s137, selectedIds.size), navigationIcon = { AppIconButton(onClick = { if (selectionMode) selectedIds = emptySet() else onBack() }) { AppIcon(if (selectionMode) appCloseIcon() else appBackIcon(), stringResource(if (selectionMode) R.string.s071 else R.string.s063)) } }, actions = { if (selectionMode) AppIconButton(onClick = { deleteTargets = selectedIds; showDeleteConfirmation = true }) { AppIcon(appDeleteIcon(), stringResource(R.string.s138)) } }) }) { padding ->
        if (downloads.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { Text(stringResource(R.string.s139)) }
        } else {
            val lifecycleOwner = LocalLifecycleOwner.current
            val clock = produceState(System.currentTimeMillis(), lifecycleOwner) {
                lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    while (true) {
                        value = System.currentTimeMillis()
                        kotlinx.coroutines.delay(1_000L)
                    }
                }
            }
            LazyColumn(Modifier.fillMaxSize().padding(padding)) {
                // 全选入口只在选择模式下出现：默认状态不占位置
                if (selectionMode) {
                    item {
                        AppTextButton(
                            onClick = { selectedIds = if (selectedIds.size == downloads.size) emptySet() else downloads.map { it.id }.toSet() },
                            modifier = Modifier.padding(horizontal = 8.dp)
                        ) {
                            Text(stringResource(if (selectedIds.size == downloads.size) R.string.s140 else R.string.s141))
                        }
                    }
                }
                itemsIndexed(downloads, key = { _, item -> item.id }) { index, item ->
                    DownloadRecordCard(
                        item = item,
                        clock = clock,
                        selected = item.id in selectedIds,
                        selectionMode = selectionMode,
                        onSelect = { selectedIds = selectedIds.toggle(item.id) },
                        onCancel = { viewModel.cancelDownload(item.id) },
                        onPause = { viewModel.pauseDownload(item.id) },
                        onResume = { viewModel.resumeDownload(item.id) },
                        onRetry = { viewModel.retryDownload(item.id) },
                        onOpen = {
                            if (isInstallableArchive(item.fileName)) installTarget = item
                            else openDownload(context, item)
                        },
                        onShare = { shareDownload(context, item) },
                        onDelete = { deleteTargets = setOf(item.id); showDeleteConfirmation = true },
                        onViewLog = { logItemId = item.id }
                    )
                    // 平铺列表靠细分割线划出条目边界，最后一条不画
                    if (index < downloads.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(start = 16.dp, end = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                        )
                    }
                }
            }
        }
    }
    // 从最新列表里取；记录已被删除时用副作用清空，不在组合期间直接写状态
    val logItem = logItemId?.let { id -> downloads.firstOrNull { it.id == id } }
    LaunchedEffect(logItemId, logItem) {
        if (logItemId != null && logItem == null) logItemId = null
    }
    logItem?.let { item ->
        DownloadLogSheet(item = item, onDismiss = { logItemId = null })
    }
    installTarget?.let { item ->
        val name = originalFileName(item.fileName, item.id)
        InstallConfirmSheet(
            name = name,
            onConfirm = { onInstallDownload(item) {} },
            onDismiss = { installTarget = null }
        )
    }

    if (showDeleteConfirmation) AppDialog(onDismissRequest = { showDeleteConfirmation = false; selectedIds = emptySet(); deleteTargets = emptySet() }, icon = appDeleteIcon(), destructive = true, title = { Text(stringResource(R.string.s142)) }, text = { Column { Text(stringResource(R.string.s143, deleteTargets.size)) ; CheckRow(stringResource(R.string.s144), deleteFiles) { deleteFiles = it } } }, confirmButton = { AppTextButton(onClick = { downloads.filter { it.id in deleteTargets }.forEach { viewModel.deleteDownload(it.id, it.targetUri, deleteFiles) }; Toast.makeText(context, context.getString(R.string.s050), Toast.LENGTH_SHORT).show(); selectedIds = emptySet(); deleteTargets = emptySet(); showDeleteConfirmation = false }) { Text(stringResource(R.string.s145)) } }, dismissButton = { dismiss -> AppTextButton(onClick = dismiss) { Text(stringResource(R.string.s071)) } })
}

/**
 * 下载失败的日志：底部面板展示该条下载的诊断信息，只提供一个分享入口。
 *
 * 日志不直接铺在列表卡片上：一长串异常栈会淹没「文件到底怎么了」，
 * 用户真正需要的是一个能拿去反馈的文本。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DownloadLogSheet(item: DownloadEntity, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val configuration = LocalConfiguration.current
    val logText = remember(item, context, configuration) { buildDownloadLog(context, item) }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(
                            Icons.Rounded.Article,
                            null,
                            tint = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(Modifier.width(14.dp))
                Text(
                    stringResource(R.string.dl_log_title),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f, fill = false).heightIn(max = 320.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                shape = MaterialTheme.shapes.medium
            ) {
                Column(
                    Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(14.dp)
                ) {
                    Text(
                        logText,
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                AppButton(onClick = { shareDownloadLog(context, item, logText) }) {
                    AppIcon(Icons.Rounded.Share, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.dl_log_share))
                }
            }
        }
    }
}

/** 组装一条下载失败的诊断文本：包含文件名、来源、状态与错误信息 */
private fun buildDownloadLog(context: Context, item: DownloadEntity): String = buildString {
    appendLine("Browsia ${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
    appendLine("Android ${android.os.Build.VERSION.RELEASE} (SDK ${android.os.Build.VERSION.SDK_INT})")
    appendLine()
    appendLine(context.getString(R.string.dl_log_file, item.fileName))
    appendLine(context.getString(R.string.dl_log_source, item.sourceUrl))
    appendLine(context.getString(R.string.dl_log_status, downloadStatus(context, item)))
    appendLine(context.getString(
        R.string.dl_log_progress,
        item.progress.toString(),
        formatBytes(context, item.downloadedBytes),
        formatBytes(context, item.totalBytes)
    ))
    if (item.expectedSha256.isNotBlank()) {
        appendLine(context.getString(R.string.dl_log_expected_sha256, item.expectedSha256))
        appendLine(context.getString(R.string.dl_log_actual_sha256, item.sha256.ifBlank { context.getString(R.string.dl_log_hash_missing) }))
    } else if (item.sha256.isNotBlank()) {
        appendLine(context.getString(R.string.dl_log_sha256, item.sha256))
    }
    appendLine()
    append(item.errorMessage.ifBlank { context.getString(R.string.dl_log_empty) })
}.trimEnd()

/** 分享日志文本：优先走系统分享面板，失败时退回剪贴板 */
private fun shareDownloadLog(context: Context, item: DownloadEntity, logText: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, item.fileName)
        putExtra(Intent.EXTRA_TEXT, logText)
    }
    runCatching { context.startActivity(Intent.createChooser(intent, context.getString(R.string.dl_log_share))) }
        .onFailure {
            // 没有任何应用能接收分享时，退回剪贴板，至少让用户能把日志拷走
            val clipboard = context.getSystemService(android.content.ClipboardManager::class.java)
            clipboard?.setPrimaryClip(android.content.ClipData.newPlainText(context.getString(R.string.dl_log_title), logText))
            Toast.makeText(context, context.getString(R.string.toast_link_copied), Toast.LENGTH_SHORT).show()
        }
}

private fun Set<String>.toggle(id: String): Set<String> = if (id in this) this - id else this + id

@Composable
private fun HistoryScreen(viewModel: BrowserViewModel, hasSearchHistory: Boolean, onOpen: (String) -> Unit, onBack: () -> Unit) {
    val context = LocalContext.current
    val history by viewModel.history.collectAsState(initial = emptyList())
    var showClearConfirmation by remember { mutableStateOf(false) }
    AppScaffold(topBar = { AppTopAppBar(title = stringResource(R.string.s058), navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }, actions = { if (history.isNotEmpty() || hasSearchHistory) AppTextButton(onClick = { showClearConfirmation = true }) { Text(stringResource(R.string.s146)) } }) }) { padding ->
        if (history.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { Text(stringResource(R.string.s147)) }
        } else {
            LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(history, key = { it.id }) { item ->
                    ElevatedCard(onClick = { onOpen(item.url) }, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(item.title.ifBlank { item.url }, maxLines = 1)
                            Text(item.url, maxLines = 1, style = MaterialTheme.typography.bodySmall)
                            Text(SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date(item.visitedAt)), style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }
        }
    }
    if (showClearConfirmation) {
        ConfirmDialog(stringResource(R.string.s148), stringResource(R.string.s149), {
            viewModel.clearHistory { success ->
                Toast.makeText(context, context.getString(if (success) R.string.s150 else R.string.clear_data_failed), Toast.LENGTH_SHORT).show()
            }
            showClearConfirmation = false
        }, { showClearConfirmation = false })
    }
}

@Composable
private fun InstallProgressSheet(viewModel: BrowserViewModel) {
    // 安装进行中的面板：安装器是异步的，这里用不确定态进度条表示「正在进行」
    val installing by viewModel.installing.collectAsState()
    installing?.let { attempt ->
        if (LocalCouiStyle.current) {
            val c = CouiTheme.colorScheme
            CouiOverlayDialog(
                show = true,
                title = stringResource(R.string.install_in_progress_title),
                onDismissRequest = {},
                materialBlur = !LocalCouiOpaqueOverlay.current,
                customContent = {
                    CompositionLocalProvider(LocalContentColor provides c.labelPrimary) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = c.cardPressed
                        ) {
                            Column(
                                Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    attempt.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = c.labelPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Clip,
                                    modifier = Modifier.fillMaxWidth().basicMarquee()
                                )
                                AppLoadingBar(modifier = Modifier.fillMaxWidth())
                            }
                        }
                    }
                },
                content = {
                    CouiDialogButtonBar(
                        negative = CouiDialogButtonBarAction(
                            text = stringResource(R.string.s071),
                            onClick = { viewModel.finishInstalling(attempt) }
                        ),
                        positive = null
                    )
                }
            )
            return@let
        }
        AppBottomSheet(
            // 安装进行中不让误触关闭：点外部、下滑都不收起，只留「取消」按钮
            onDismissRequest = {},
            sheetState = rememberModalBottomSheetState(
                skipPartiallyExpanded = true,
                confirmValueChange = { it != SheetValue.Hidden }
            ),
            sheetGesturesEnabled = false,
            shape = appSheetShape(),
            containerColor = appSheetContainerColor(),
            scrimColor = appSheetScrimColor(),
            dragHandle = { AppSheetDragHandle() }
        ) {
            Column(
                Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AppIcon(
                        Icons.Default.Download,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        stringResource(R.string.install_in_progress_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                // 文件名放在进度条上方，先说明装的是哪个包
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                ) {
                    Text(
                        attempt.name,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(12.dp)
                    )
                }
                if (LocalCouiStyle.current) AppLoadingBar(modifier = Modifier.fillMaxWidth()) else LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                AppTextButton(
                    onClick = { viewModel.finishInstalling(attempt) },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text(stringResource(R.string.s071))
                }
            }
        }
    }
}

private fun installDownloadEntry(
    context: Context,
    item: DownloadEntity,
    rootSilentInstall: Boolean,
    autoDeleteInstalledPackage: Boolean,
    scope: kotlinx.coroutines.CoroutineScope,
    viewModel: BrowserViewModel,
    launchSystemInstaller: (Intent) -> Unit,
    onInstalled: () -> Unit
) {
    if (!rootSilentInstall && viewModel.pendingSystemInstall != null) return
    scope.launch {
        val name = originalFileName(item.fileName, item.id)
        val attempt = viewModel.beginInstalling(name)
        try {
            if (!rootSilentInstall) {
                // Give the shared progress sheet time to appear before handing off to Android.
                delay(300)
                if (viewModel.installing.value !== attempt) return@launch
                if (!autoDeleteInstalledPackage || !item.fileName.endsWith(".apk", ignoreCase = true)) {
                    openDownload(context, item)
                } else if (!openDownloadForInstall(context, item, viewModel, attempt, launchSystemInstaller)) {
                    return@launch
                }
                delay(1200)
                return@launch
            }
            val result = withContext(Dispatchers.IO) { installDownloadWithRoot(context, item) }
            Toast.makeText(
                context,
                context.getString(if (result.isSuccess) R.string.install_success else R.string.install_failed, name),
                Toast.LENGTH_SHORT
            ).show()
            if (result.isFailure) return@launch
        } finally {
            viewModel.finishInstalling(attempt)
        }
        onInstalled()
        cleanUpInstalledDownload(context.applicationContext, item)
    }
}

@Suppress("DEPRECATION") // The system confirmation UI can report the outcome of this specific APK.
private fun openDownloadForInstall(
    context: Context,
    item: DownloadEntity,
    viewModel: BrowserViewModel,
    progress: BrowserViewModel.InstallProgress,
    launch: (Intent) -> Unit
): Boolean {
    if (viewModel.pendingSystemInstall != null) return false
    val uri = downloadOpenUri(context, item) ?: return false
    val intent = Intent(Intent.ACTION_INSTALL_PACKAGE)
        .setDataAndType(uri, "application/vnd.android.package-archive")
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        .putExtra(Intent.EXTRA_RETURN_RESULT, true)
    // Only trust a system installer to authorize deletion of a download.
    val handler = context.packageManager.queryIntentActivities(
        intent, PackageManager.MATCH_SYSTEM_ONLY or PackageManager.MATCH_DEFAULT_ONLY
    ).firstOrNull()?.activityInfo
    if (handler == null) {
        openDownload(context, item)
        return true
    }
    intent.component = ComponentName(handler.packageName, handler.name)
    viewModel.pendingSystemInstall = BrowserViewModel.SystemInstall(item, progress)
    var launched = false
    try {
        launch(intent)
        launched = true
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, R.string.toast_no_file_app, Toast.LENGTH_SHORT).show()
    } catch (_: SecurityException) {
        Toast.makeText(context, R.string.toast_allow_unknown, Toast.LENGTH_SHORT).show()
    } finally {
        if (!launched) viewModel.pendingSystemInstall = null
    }
    return launched
}

private suspend fun cleanUpInstalledDownload(context: Context, item: DownloadEntity) {
    if (!isInstallableArchive(item.fileName)) return
    val cleanedUp = try {
        if (!SettingsStore(context).settings.first().autoDeleteInstalledPackage) return
        withContext(Dispatchers.IO) {
            if (!item.ownsTarget || !DownloadTarget.delete(context, Uri.parse(item.targetUri))) {
                return@withContext false
            }
            com.zex.zexbrowse.data.BrowserDatabase.create(context).downloadDao().delete(item.id)
            true
        }
    } catch (error: CancellationException) {
        throw error
    } catch (failure: Exception) {
        android.util.Log.w("InstallDownload", "Could not complete automatic installer cleanup", failure)
        false
    }
    if (!cleanedUp) {
        Toast.makeText(context, R.string.install_cleanup_failed, Toast.LENGTH_LONG).show()
    }
}

/** 安装一个本地 APK 文件：应用内更新下载完成后走这里 */
private suspend fun installLocalApkWithRoot(
    context: android.content.Context,
    file: java.io.File,
    displayName: String
) {
    val result = withContext(Dispatchers.IO) { RootInstaller.install(context, file) }
    Toast.makeText(
        context,
        context.getString(if (result.isSuccess) R.string.install_success else R.string.install_failed, displayName),
        Toast.LENGTH_SHORT
    ).show()
}

private fun openUpdateApk(context: android.content.Context, file: java.io.File) {
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    val intent = Intent(Intent.ACTION_VIEW)
        .setDataAndType(uri, "application/vnd.android.package-archive")
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, context.getString(R.string.toast_no_installer), Toast.LENGTH_SHORT).show()
    }
}

private fun downloadOpenUri(context: Context, item: DownloadEntity): Uri? {
    val source = Uri.parse(item.targetUri)
    if (source.scheme != "file") return source
    return runCatching {
        val file = DownloadTarget.checkedFile(File(context.filesDir, "downloads"), File(source.path.orEmpty()))
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    }.getOrElse {
        Toast.makeText(context, R.string.dl_err_cannot_read, Toast.LENGTH_SHORT).show()
        null
    }
}

private fun openDownload(context: Context, item: DownloadEntity) {
    val uri = downloadOpenUri(context, item) ?: return
    val isApk = item.fileName.endsWith(".apk", true)
    val type = downloadMimeType(item.fileName)
    val action = Intent(Intent.ACTION_VIEW).setDataAndType(uri, type)
    action.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    try {
        if (isApk) {
            action.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(action)
        } else {
            context.startActivity(Intent.createChooser(action, context.getString(R.string.chooser_open_file)))
        }
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, context.getString(R.string.toast_no_file_app), Toast.LENGTH_SHORT).show()
    } catch (_: SecurityException) {
        Toast.makeText(context, context.getString(R.string.toast_allow_unknown), Toast.LENGTH_SHORT).show()
    }
}

/** APK 家族的安装包：点开时先确认再安装，不直接拉起安装器 */
private fun isInstallableArchive(fileName: String): Boolean {
    val lower = fileName.lowercase()
    return lower.endsWith(".apk") || lower.endsWith(".apks") ||
        lower.endsWith(".xapk") || lower.endsWith(".apkm")
}

private fun installDownloadWithRoot(context: android.content.Context, item: DownloadEntity): Result<Unit> =
    runCatching {
        val source = Uri.parse(item.targetUri)
        when (source.scheme) {
            "file" -> {
                val file = DownloadTarget.checkedFile(File(context.filesDir, "downloads"), File(source.path.orEmpty()))
                RootInstaller.install(context, file).getOrThrow()
            }
            "content" -> {
                val suffix = if (item.fileName.endsWith(".apk", ignoreCase = true)) ".apk" else ".zip"
                val file = File.createTempFile("root_install_", suffix, context.cacheDir)
                try {
                    checkNotNull(context.contentResolver.openInputStream(source)) { "无法读取安装文件" }.use { input ->
                        file.outputStream().use { output -> input.copyTo(output) }
                    }
                    RootInstaller.install(context, file).getOrThrow()
                } finally {
                    file.delete()
                }
            }
            else -> error("无法读取安装文件")
        }
    }

/**
 * 安装确认面板。
 *
 * 先播完收起动画再触发安装：面板还在屏幕上时弹 Toast 会盖在面板上，
 * 看起来像「点了没反应、面板卡住」。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun InstallConfirmSheet(name: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    if (LocalCouiStyle.current) {
        val c = CouiTheme.colorScheme
        CouiOverlayDialog(
            show = true,
            title = stringResource(R.string.install_button),
            summary = stringResource(R.string.install_sheet_body),
            onDismissRequest = onDismiss,
            materialBlur = !LocalCouiOpaqueOverlay.current,
            customContent = {
                CompositionLocalProvider(LocalContentColor provides c.labelPrimary) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = c.cardPressed
                    ) {
                        Text(
                            name,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = c.labelPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Clip,
                            modifier = Modifier
                                .fillMaxWidth()
                                .basicMarquee()
                                .padding(horizontal = 16.dp, vertical = 14.dp)
                        )
                    }
                }
            },
            content = {
                CouiDialogButtonBar(
                    negative = CouiDialogButtonBarAction(text = stringResource(R.string.s071), onClick = onDismiss),
                    positive = CouiDialogButtonBarAction(
                        text = stringResource(R.string.install_button),
                        recommended = true,
                        onClick = {
                            onConfirm()
                            onDismiss()
                        }
                    )
                )
            }
        )
        return
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(
                            Icons.Default.Download,
                            null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(Modifier.width(14.dp))
                Text(
                    stringResource(R.string.install_sheet_title, name),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Text(
                stringResource(R.string.install_sheet_body),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AppOutlinedButton(
                    onClick = {
                        scope.launch {
                            runCatching { sheetState.hide() }
                            onDismiss()
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(stringResource(R.string.s071))
                }
                AppButton(
                    onClick = {
                        scope.launch {
                            try {
                                runCatching { sheetState.hide() }
                            } catch (cancelled: CancellationException) {
                                throw cancelled
                            } catch (failure: Exception) {
                                android.util.Log.w("InstallConfirmSheet", "Could not hide confirmation sheet", failure)
                                Toast.makeText(context, context.getString(R.string.install_failed, name), Toast.LENGTH_SHORT).show()
                                return@launch
                            }
                            ensureActive()
                            if (sheetState.isVisible) return@launch
                            onConfirm()
                            onDismiss()
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(stringResource(R.string.install_button))
                }
            }
        }
    }
}

private fun copyDownloadLink(context: android.content.Context, url: String) {
    val clipboard = context.getSystemService(android.content.ClipboardManager::class.java)
    // 非 @Composable 函数不能调用 stringResource，改用 Context.getString
    clipboard.setPrimaryClip(android.content.ClipData.newPlainText(context.getString(R.string.s155), url))
}

/** 按扩展名给出 MIME：打开与分享都要用，抽出来避免两处判断不一致 */
private fun downloadMimeType(fileName: String): String = when {
    fileName.endsWith(".apk", true) -> "application/vnd.android.package-archive"
    fileName.endsWith(".pdf", true) -> "application/pdf"
    fileName.endsWith(".zip", true) -> "application/zip"
    else -> MimeTypeMap.getSingleton()
        .getMimeTypeFromExtension(fileName.substringAfterLast('.', "").lowercase())
        ?: "application/octet-stream"
}

/**
 * 分享已下载的文件。
 *
 * 内部存储里的文件不能直接把 file:// 交给别的应用（从 Android 7 起会抛 FileUriExposedException），
 * 所以先换成 FileProvider 的 content:// 地址，并带上读权限标记。
 */
private fun shareDownload(context: android.content.Context, item: DownloadEntity) {
    val source = Uri.parse(item.targetUri)
    val uri = if (source.scheme == "file") {
        val file = runCatching {
            DownloadTarget.checkedFile(java.io.File(context.filesDir, "downloads"), java.io.File(source.path.orEmpty()))
        }.getOrElse {
            Toast.makeText(context, context.getString(R.string.dl_err_cannot_read), Toast.LENGTH_SHORT).show()
            return
        }
        FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    } else source
    val send = Intent(Intent.ACTION_SEND).apply {
        type = downloadMimeType(item.fileName)
        putExtra(Intent.EXTRA_STREAM, uri)
        // 主题里带上文件名：邮件、笔记类应用会直接用它当标题
        putExtra(Intent.EXTRA_SUBJECT, item.fileName)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    try {
        context.startActivity(Intent.createChooser(send, context.getString(R.string.dl_share)))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, context.getString(R.string.toast_no_file_app), Toast.LENGTH_SHORT).show()
    }
}
@OptIn(ExperimentalFoundationApi::class)
/**
 * 下载时间的展示规则。
 *
 * 一个月内用相对时间（刚刚 / N 分钟前 / N 小时前 / N 天前），一眼能判断新旧；
 * 超过 30 天直接给「日期 + 时间」，因为「几个月前」既没法核对也无法排序。
 */
private fun formatDownloadTime(context: android.content.Context, millis: Long, nowMillis: Long): String {
    if (millis <= 0L) return ""
    val diff = (nowMillis - millis).coerceAtLeast(0L)
    val minute = 60_000L
    val hour = 60 * minute
    val day = 24 * hour
    return when {
        diff < minute -> context.getString(R.string.time_just_now)
        diff < hour -> context.getString(R.string.time_minutes_ago, (diff / minute).toInt())
        diff < day -> context.getString(R.string.time_hours_ago, (diff / hour).toInt())
        diff < 30 * day -> context.getString(R.string.time_days_ago, (diff / day).toInt())
        else -> {
            val date = android.text.format.DateFormat.getMediumDateFormat(context).format(java.util.Date(millis))
            val time = android.text.format.DateFormat.getTimeFormat(context).format(java.util.Date(millis))
            "$date $time"
        }
    }
}

@Composable
private fun DownloadRecordCard(item: DownloadEntity, clock: State<Long>, selected: Boolean, selectionMode: Boolean, onSelect: () -> Unit, onCancel: () -> Unit, onPause: () -> Unit, onResume: () -> Unit, onRetry: () -> Unit, onOpen: () -> Unit, onShare: () -> Unit, onDelete: () -> Unit, onViewLog: () -> Unit) {
    val context = LocalContext.current
    val running = item.status == "queued" || item.status == "downloading"
    val paused = item.status == "paused"
    // 真正的失败：中断、网络波动、哈希不符。只有这些情况才有日志可看
    val failed = item.status == "failed" || item.status == "hash_mismatch"
    // 取消是用户主动行为，不算失败：只说「已取消」，不报错也不给日志入口
    val cancelled = item.status == "cancelled"
    val completed = item.status == "completed"
    var menuExpanded by remember { mutableStateOf(false) }
    // 不再用卡片包裹：下载列表应采用「直接贴在页面上」的平铺行，
    // 卡片背景会在密集列表中叠出一堆独立色块，显得碎片化、列表变短。
    // 选中态用一层淡主题色整行高亮：平铺列表没有卡片底，
    // 只用主题色很低透明度的叠色，既不跳眼又能与未选中行区分
    val rowBackground = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
        else Color.Transparent
    Column(Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .fillMaxWidth()
                .background(rowBackground)
                .combinedClickable(
                    onClick = { if (selectionMode) onSelect() else if (completed) onOpen() },
                    onLongClick = onSelect
                )
                .semantics { if (selectionMode) this.selected = selected }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 选中标识：只在选择模式下出现，用对勾而非复选框
            if (selectionMode) {
                AppIcon(
                    if (selected) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                    contentDescription = null,
                    tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(10.dp))
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                // 落盘名带 -<任务 id> 后缀用于防重名，展示时必须还原成用户保存的名字，
                // 否则列表里会显示「应用宝-0a8d8d8e-....apk」这种和弹窗对不上的名字
                Text(
                    remember(item.fileName, item.id) { originalFileName(item.fileName, item.id) },
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Clip,
                    modifier = Modifier.basicMarquee()
                )
                // 状态行：完成且无错误时不显示任何状态文字（不写「下载成功」）；
                // 失败直接给出原因（如「服务器返回 HTTP 404」），不再让用户去「更多 → 查看日志」里找；
                // 原因本身为空时才退回「可在更多中查看日志」的提示，日志面板仍保留完整诊断信息；
                // 用户自己取消的只说「下载已取消」，用普通文字色，不营造错误观感；
                // 跑满且哈希校验通过后明确告知「下载已完成」，不再什么都不显示
                val subtitle = when {
                    completed -> stringResource(R.string.dl_done_hint)
                    cancelled -> stringResource(R.string.dl_err_cancelled)
                    failed -> when {
                        item.errorMessage.isNotBlank() -> item.errorMessage
                        item.status == "hash_mismatch" -> stringResource(R.string.dl_status_hash_mismatch)
                        else -> stringResource(R.string.dl_failed_hint)
                    }
                    running || paused -> downloadStatus(context, item)
                    else -> null
                }
                if (subtitle != null) {
                    Text(
                        subtitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (failed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (running || paused) {
                    Spacer(Modifier.height(4.dp))
                    // 与浏览器顶栏用同一种波浪条：进度变化有平滑插值，
                    // 不会像普通进度条那样一格一格跳
                    WavyProgressBar(
                        progress = (item.progress / 100f).coerceIn(0f, 1f),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        "${item.progress}% · ${formatBytes(context, item.downloadedBytes)} / ${formatBytes(context, item.totalBytes)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                // 已完成：补一行文件大小。放在下载时间上方——
                // 大小是文件本身的属性，时间和它并列时，先看大小再看时间更自然。
                if (completed) {
                    val size = if (item.totalBytes > 0L) item.totalBytes else item.downloadedBytes
                    if (size > 0L) {
                        Text(
                            stringResource(R.string.dl_file_size, formatBytes(context, size)),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                // 下载时间：一个月内给相对时间，超过就换成具体日期与时间，
                // 只写「几个月前」没法核对到底是哪一次。
                // 放在进度条下方：进度条和百分比是同一组信息，时间属于补充说明，
                // 夹在中间会把「文件名 → 状态 → 时间 → 进度」切成两段。
                val createdText = formatDownloadTime(context, item.createdAt, clock.value)
                if (createdText.isNotBlank()) {
                    Text(
                        createdText,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Spacer(Modifier.width(6.dp))
            // 操作区：一律图标按钮，不铺文字；
            // 只在选择模式外显示，避免与勾选操作抢点击
            if (!selectionMode) {
                when {
                    running -> {
                        AppIconButton(onClick = onPause, modifier = Modifier.size(36.dp)) {
                            AppIcon(Icons.Rounded.Pause, stringResource(R.string.s156), modifier = Modifier.size(20.dp))
                        }
                        AppIconButton(onClick = onCancel, modifier = Modifier.size(36.dp)) {
                            AppIcon(appCloseIcon(), stringResource(R.string.dl_cancel_download), modifier = Modifier.size(20.dp))
                        }
                    }
                    paused -> {
                        AppIconButton(onClick = onResume, modifier = Modifier.size(36.dp)) {
                            AppIcon(Icons.Rounded.PlayArrow, stringResource(R.string.s157), modifier = Modifier.size(20.dp))
                        }
                        AppIconButton(onClick = onCancel, modifier = Modifier.size(36.dp)) {
                            AppIcon(appCloseIcon(), stringResource(R.string.dl_cancel_download), modifier = Modifier.size(20.dp))
                        }
                    }
                    completed -> {
                        AppIconButton(onClick = onOpen, modifier = Modifier.size(36.dp)) {
                            AppIcon(Icons.Default.OpenInNew, stringResource(R.string.s152), modifier = Modifier.size(20.dp))
                        }
                    }
                    // 已取消与失败都给重试：这两类都是「没拿到文件但可以再试一次」，
                    // 重试是用户在这种状态下最想要的动作，放在行内一键直达
                    failed || cancelled -> {
                        AppIconButton(onClick = onRetry, modifier = Modifier.size(36.dp)) {
                            AppIcon(Icons.Default.Refresh, stringResource(R.string.s437), modifier = Modifier.size(20.dp))
                        }
                    }
                }
            }
            Box {
                AppIconButton(onClick = { menuExpanded = true }, modifier = Modifier.size(36.dp)) {
                    AppIcon(appMoreIcon(), stringResource(R.string.s115), modifier = Modifier.size(20.dp))
                }
                DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                    if (failed) {
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.dl_view_log)) },
                            leadingIcon = { AppIcon(Icons.Rounded.Article, null) },
                            onClick = { menuExpanded = false; onViewLog() }
                        )
                    }
                    // 行内只留一个重试图标，菜单里再放一份文字版，
                    // 否则只看图标不一定能认出这是「重试」
                    if (failed || cancelled) {
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.s437)) },
                            leadingIcon = { AppIcon(Icons.Default.Refresh, null) },
                            onClick = { menuExpanded = false; onRetry() }
                        )
                    }
                    if (completed) {
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.dl_open_file)) },
                            leadingIcon = { AppIcon(Icons.Default.OpenInNew, null) },
                            onClick = { menuExpanded = false; onOpen() }
                        )
                        // 只有已完成的文件才能分享：下载中/暂停时磁盘上是不完整的内容，
                        // 发给别人只会得到一个打不开的残包
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.dl_share)) },
                            leadingIcon = { AppIcon(Icons.Rounded.Share, null) },
                            onClick = { menuExpanded = false; onShare() }
                        )
                    }
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.s145)) },
                        leadingIcon = { AppIcon(appDeleteIcon(), null) },
                        onClick = { menuExpanded = false; onDelete() }
                    )
                }
            }
        }
    }
}

private fun downloadStatus(context: Context, item: DownloadEntity): String = when (item.status) {
    "queued" -> context.getString(R.string.dl_status_queued)
    "downloading" -> context.getString(R.string.dl_status_downloading)
    "paused" -> context.getString(R.string.dl_status_paused)
    "completed" -> context.getString(R.string.dl_status_completed)
    "hash_mismatch" -> context.getString(R.string.dl_status_hash_mismatch)
    "cancelled" -> context.getString(R.string.dl_status_cancelled)
    else -> context.getString(R.string.dl_status_failed)
}

private fun formatBytes(context: Context, value: Long): String = when {
    value < 0 -> context.getString(R.string.common_unknown)
    value >= 1024 * 1024 -> "%.1f MB".format(value / 1024.0 / 1024.0)
    value >= 1024 -> "%.1f KB".format(value / 1024.0)
    else -> "$value B"
}

@Composable
private fun SettingsScreen(
    settings: BrowserSettings,
    isDefaultBrowser: Boolean,
    onSetDefaultBrowser: () -> Unit,
    onHistory: () -> Unit,
    onBookmarks: () -> Unit,
    onGeneralSettings: () -> Unit,
    onLanguage: () -> Unit,
    onSiteSettings: () -> Unit,
    onCookieSettings: () -> Unit,
    onStorage: () -> Unit,
    onHttpsOnly: () -> Unit,
    onWebPermissions: () -> Unit,
    onSecurity: () -> Unit,
    onAdBlock: () -> Unit,
    onNotification: () -> Unit,
    onAdvancedSettings: () -> Unit,
    onNetworkDiagnostics: () -> Unit,
    onAbout: () -> Unit,
    onContactUs: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    // 设置搜索：按关键词过滤上方入口卡片
    var searchQuery by rememberSaveable { mutableStateOf("") }
    // 设置页搜索框的输入态：用于在页面根容器上接管“点空白处收起”
    var searchFocused by remember { mutableStateOf(false) }
    // 搜索框在页面坐标系中的纵向范围：判断按下是否落在输入框内。
    // 搜索框横向铺满，只需看纵向就能确认有没有点中它。
    var searchTop by remember { mutableStateOf(0f) }
    var searchBottom by remember { mutableStateOf(0f) }
    val focusManager = LocalFocusManager.current
    // 搜索索引：子选项 -> 所属页面。搜索命中后直接展示子选项，点击即跳转到对应页面。
    // 不用 remember：内部需调用 stringResource，而 remember 的 lambda 不是组合上下文。
    // 条目只有十几个，每次重组重建的开销可忽略。
    val searchIndex = listOf(
        SettingSearchItem(stringResource(R.string.s165), SearchGroup.GENERAL, listOf("主题", "浅色", "深色", "夜间", "跟随系统", "亮色", "暗色", "theme", "light", "dark", "night", "system"), onGeneralSettings),
        SettingSearchItem(stringResource(R.string.s173), SearchGroup.LANGUAGE, listOf("语言", "language", "中文", "英文", "繁体", "简体", "chinese", "english"), onLanguage),
        SettingSearchItem(stringResource(R.string.color_theme_section), SearchGroup.GENERAL, listOf("颜色", "主题", "配色", "取色", "动态", "莫奈", "Monet", "自定义颜色", "主题色", "color", "theme", "palette", "monet"), onGeneralSettings),
        SettingSearchItem(stringResource(R.string.theme_style_title), SearchGroup.GENERAL, listOf("主题风格", "风格", "md3", "material design", "coui", "coloros", "style"), onGeneralSettings),
        SettingSearchItem(stringResource(R.string.s184), SearchGroup.GENERAL, listOf("硬件加速", "渲染", "性能", "GPU", "卡顿", "流畅", "掉帧", "加速", "hardware", "acceleration", "render", "performance", "lag", "smooth"), onGeneralSettings),
        SettingSearchItem(stringResource(R.string.s117), SearchGroup.GENERAL, listOf("下载", "记录", "下载记录", "文件", "进度", "download", "record", "file", "progress"), onGeneralSettings),
        SettingSearchItem(stringResource(R.string.s194), SearchGroup.GENERAL, listOf("路径", "保存位置", "存储", "目录", "下载位置", "下载路径", "path", "folder", "storage", "directory"), onGeneralSettings),
        SettingSearchItem(stringResource(R.string.s206), SearchGroup.SITE, listOf("深色", "黑暗", "夜间", "网页", "暗色", "适配", "网页渲染", "网页深色", "dark", "web", "page", "render"), onSiteSettings),
        // 关键词保留「百度」：用户可能想找这个设置项，命中后能直接看到百度已下架；
        // 但不能让搜索索引把它当成可用引擎的暗示
        SettingSearchItem(stringResource(R.string.s213), SearchGroup.SITE, listOf("搜索", "引擎", "百度", "必应", "DuckDuckGo", "谷歌", "搜索引擎", "search", "engine", "google", "baidu", "bing"), onSiteSettings),
        SettingSearchItem(stringResource(R.string.s219), SearchGroup.SITE, listOf("浏览器标识", "UA", "User-Agent", "桌面", "标识", "网页标识", "桌面模式", "user agent", "desktop"), onSiteSettings),
        SettingSearchItem(stringResource(R.string.s224), SearchGroup.PRIVACY, listOf("Cookie", "追踪", "隐私", "数据", "Cookies", "tracking", "privacy", "data"), onCookieSettings),
        SettingSearchItem(stringResource(R.string.s228), SearchGroup.PRIVACY, listOf("存储", "空间", "占用", "缓存", "清除", "Cookie", "数据", "清理", "storage", "space", "cache", "clear", "data"), onStorage),
        SettingSearchItem(stringResource(R.string.s232), SearchGroup.PRIVACY, listOf("退出", "清除", "数据", "无痕", "清理", "退出时清除", "exit", "clear", "incognito"), onCookieSettings),
        SettingSearchItem("HTTPS-Only", SearchGroup.PRIVACY, listOf("HTTPS", "加密", "安全", "协议", "Only", "强制加密", "隐私标签页", "encrypt", "secure", "protocol", "private"), onHttpsOnly),
        SettingSearchItem(stringResource(R.string.s240), SearchGroup.SECURITY, listOf("安全", "防护", "拦截", "诈骗", "木马", "护盾", "钓鱼", "风险", "银狐", "security", "protection", "block", "phishing", "malware", "risk"), onSecurity),
        SettingSearchItem(stringResource(R.string.ad_block_title), SearchGroup.AD_BLOCK, listOf("广告", "拦截", "广告拦截", "追踪", "跟踪", "弹窗", "推广", "adblock", "ublock", "uBlock Origin", "过滤规则", "ad", "ads", "去广告", "block", "tracker", "popup"), onAdBlock),
        SettingSearchItem(stringResource(R.string.notification_title), SearchGroup.NOTIFICATION, listOf("通知", "实时", "流体云", "灵动岛", "实时活动", "状态栏", "notification", "live update", "live activity", "promoted"), onNotification),
        SettingSearchItem(stringResource(R.string.debug_section_advanced), SearchGroup.ADVANCED, listOf("高级", "高级设置", "实验", "开发者", "advanced", "experiment", "developer"), onAdvancedSettings),
        SettingSearchItem(stringResource(R.string.debug_title), SearchGroup.DEBUG, listOf("调试", "开发者", "诊断", "日志", "崩溃", "内核", "签名", "debug", "developer", "diagnostic", "log", "crash", "engine", "signature"), onAdvancedSettings),
        SettingSearchItem(stringResource(R.string.error_log_title), SearchGroup.ERROR_LOGS, listOf("错误", "日志", "崩溃", "诊断", "error", "log", "crash", "diagnostic"), onAdvancedSettings),
        SettingSearchItem(stringResource(R.string.s249), SearchGroup.WEB_PERMISSIONS, listOf("剪贴板", "复制", "粘贴", "权限", "读取", "clipboard", "copy", "paste", "permission"), onWebPermissions),
        SettingSearchItem(stringResource(R.string.s053), SearchGroup.WEB_PERMISSIONS, listOf("外部", "跳转", "APP", "应用", "Intent", "权限", "external", "app", "link", "permission"), onWebPermissions),
        SettingSearchItem(stringResource(R.string.s259), SearchGroup.WEB_PERMISSIONS, listOf("麦克风", "录音", "权限", "语音", "音频", "microphone", "mic", "record", "audio", "permission"), onWebPermissions),
        SettingSearchItem(stringResource(R.string.s058), SearchGroup.HISTORY, listOf("历史", "访问", "记录", "足迹", "历史记录", "history", "visit", "visited"), onHistory),
        SettingSearchItem(stringResource(R.string.s098), SearchGroup.BOOKMARKS, listOf("书签", "收藏", "收藏夹", "书签管理", "首页", "bookmark", "bookmarks", "favorite", "home"), onBookmarks),
        SettingSearchItem(stringResource(R.string.s042), SearchGroup.DEFAULT_BROWSER, listOf("默认", "浏览器", "角色", "默认应用", "默认浏览器", "default", "browser", "role"), onSetDefaultBrowser, accent = true, subtitle = stringResource(R.string.set_default_sub)),
        SettingSearchItem(stringResource(R.string.netdiag_title), SearchGroup.NETWORK, listOf("网络", "诊断", "检测", "延迟", "DNS", "连通", "测速", "network", "diagnostics", "ping", "latency", "dns", "connectivity"), onNetworkDiagnostics),
        // 外链诊断已移入高级设置：它属于排查工具，跟日常设置不是一类，
        // 归到 ADVANCED 分组后也随调试解锁状态一起隐藏
        SettingSearchItem(stringResource(R.string.s277), SearchGroup.ADVANCED, listOf("外链", "诊断", "Intent", "跳转", "链接", "link", "diagnostics", "external"), onAdvancedSettings),
        SettingSearchItem(stringResource(R.string.s281), SearchGroup.ABOUT, listOf("关于", "版本", "许可", "贡献者", "赞助", "更新", "about", "version", "license", "contributor", "sponsor", "update"), onAbout),
        SettingSearchItem(stringResource(R.string.s288), SearchGroup.CONTACT, listOf("联系", "反馈", "建议", "问题", "contact", "feedback", "suggestion", "issue"), onContactUs)
    )
    // 默认入口卡片（搜索框为空时展示，保持原有视觉）
    // 注意：remember 的 lambda 不是 @Composable 上下文，不能在里面调用 stringResource，
    // 所以先把需要的文案取成局部变量，再在 remember 里使用。
    val entryGeneral = stringResource(R.string.s166)
    val entryLanguage = stringResource(R.string.s173)
    val entryLanguageSub = stringResource(R.string.settings_language_sub)
    val entrySite = stringResource(R.string.s207)
    val entryWebsiteSub = stringResource(R.string.s295)
    val entryWebPerm = stringResource(R.string.s250)
    val entryWebPermSub = stringResource(R.string.s296)
    val entrySecurity = stringResource(R.string.s240)
    val entryHistory = stringResource(R.string.s058)
    val entryHistorySub = stringResource(R.string.s297)
    val entryBookmarks = stringResource(R.string.s098)
    val entryBookmarksSub = stringResource(R.string.s298)
    val entryDefaultBrowser = stringResource(R.string.s042)
    val entryDefaultBrowserSub = stringResource(R.string.s276)
    val entryNetDiag = stringResource(R.string.netdiag_title)
    val entryNetDiagSub = stringResource(R.string.netdiag_sub)
    val entryAbout = stringResource(R.string.s281)
    val entryAboutSub = stringResource(R.string.s300)
    val entryContact = stringResource(R.string.s288)
    val entryContactSub = stringResource(R.string.s301)
    val entryGeneralSub = stringResource(R.string.s293)
    val entryPrivacy = stringResource(R.string.s225)
    val entryAdBlock = stringResource(R.string.ad_block_title)
    val entryNotification = stringResource(R.string.notification_title)
    val entryNotificationSub = stringResource(R.string.notification_sub)
    val entryAdvanced = stringResource(R.string.debug_section_advanced)
    val entryAdvancedSub = stringResource(R.string.advanced_sub)
    // 调试入口只在内存解锁后才追加到列表末尾；未解锁时完全不出现
    val debugUnlocked = DebugUnlock.unlocked
    val entries = remember(isDefaultBrowser, settings.cookiesEnabled, settings.clearOnExit, debugUnlocked, entryGeneral, entryLanguage, entryLanguageSub, entrySite, entryWebsiteSub, entryWebPerm, entryWebPermSub, entrySecurity, entryHistory, entryHistorySub, entryBookmarks, entryBookmarksSub, entryDefaultBrowser, entryDefaultBrowserSub, entryNetDiag, entryNetDiagSub, entryAbout, entryAboutSub, entryContact, entryContactSub, entryGeneralSub, entryPrivacy, entryAdBlock, settings.adBlockEnabled, entryNotification, entryNotificationSub, entryAdvanced, entryAdvancedSub) {
        listOfNotNull(
            SettingsEntryItem(entryGeneral, entryGeneralSub, Icons.Rounded.Tune, onGeneralSettings),
            SettingsEntryItem(entryLanguage, entryLanguageSub, Icons.Rounded.Public, onLanguage),
            SettingsEntryItem(entrySite, entryWebsiteSub, Icons.Rounded.Language, onSiteSettings),
            SettingsEntryItem(entryPrivacy, cookieSettingsSubtitle(context, settings), Icons.Rounded.PrivacyTip, onCookieSettings),
            SettingsEntryItem(entryWebPerm, entryWebPermSub, Icons.Rounded.Security, onWebPermissions),
            SettingsEntryItem(entrySecurity, securityModeSubtitle(context, settings), Icons.Rounded.GppGood, onSecurity),
            SettingsEntryItem(entryAdBlock, adBlockSubtitle(context, settings), Icons.Rounded.Block, onAdBlock),
            SettingsEntryItem(entryNotification, entryNotificationSub, Icons.Rounded.Notifications, onNotification),
            SettingsEntryItem(entryHistory, entryHistorySub, Icons.Default.History, onHistory),
            SettingsEntryItem(entryBookmarks, entryBookmarksSub, Icons.Rounded.Bookmarks, onBookmarks),
            SettingsEntryItem(entryDefaultBrowser, entryDefaultBrowserSub, Icons.Rounded.Public, onSetDefaultBrowser, accent = true),
            SettingsEntryItem(entryNetDiag, entryNetDiagSub, Icons.Rounded.NetworkCheck, onNetworkDiagnostics),
            SettingsEntryItem(entryAbout, entryAboutSub, Icons.Default.Info, onAbout),
            SettingsEntryItem(entryContact, entryContactSub, Icons.Rounded.ContactSupport, onContactUs),
            if (debugUnlocked) SettingsEntryItem(entryAdvanced, entryAdvancedSub, Icons.Rounded.Tune, onAdvancedSettings) else null
        ).filterNotNull().filter { !it.accent || !isDefaultBrowser }
    }
    // 搜索命中结果（仅在搜索框有输入时使用）
    // 调试相关条目只在内存解锁后才参与搜索，避免从搜索绕过连点解锁
    val filtered = remember(searchQuery, isDefaultBrowser, debugUnlocked) {
        val q = searchQuery.trim()
        if (q.isEmpty()) emptyList()
        else searchIndex.filter { item ->
            (debugUnlocked || (item.group != SearchGroup.DEBUG &&
                item.group != SearchGroup.ADVANCED && item.group != SearchGroup.ERROR_LOGS)) &&
                (!item.accent || !isDefaultBrowser) &&
                (item.title.contains(q, ignoreCase = true) || item.keywords.any { it.contains(q, ignoreCase = true) })
        }
    }
    val couiStyleActive = LocalCouiStyle.current
    if (couiStyleActive) {
        CouiSettingsScreen(
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            rows = entries.map { CouiSettingsRowData(it.title, it.subtitle, it.icon, it.accent, it.onClick) },
            resultRows = filtered.map { CouiSettingsRowData(it.title, it.subtitle ?: stringResource(it.group.labelRes), it.group.icon, it.accent, it.onClick) },
            emptyText = stringResource(R.string.s303),
            onBack = onBack
        )
        return
    }
    Box(
        Modifier.fillMaxSize()
            // 拦截挂在页面最外层（包含状态栏区域）：
            // 之前挂在 Scaffold 的内容区，状态栏属于顶栏自己的 inset，
            // 点击那里不会派发到内容区，所以点了没反应。
            .dismissFocusOnOutsideTap(
                searchFocused,
                focusManager,
                inputYRange = if (searchBottom > searchTop) searchTop..searchBottom else null
            )
    ) {
    AppScaffold(topBar = { AppTopAppBar(title = stringResource(R.string.s059), navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }) }) { padding ->
      Box(
          Modifier.fillMaxSize()
      ) {
        LazyColumn(Modifier.fillMaxSize(), contentPadding = padding) {
            // 设置搜索框
            item {
                // 外层 Box 只负责留白；输入框自身不写死 height。
                // 之前把 padding 与 height 写在同一串修饰符上，
                // 固定的 52dp 把上下留白也算进去，内部内容区被压窄，
                // 放大镜图标与占位文字就与输入框中心线错位。
                Box(
                    Modifier.fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                        // 记录输入框在根坐标系中的纵向范围，供点外检测用。
                        // 必须与 dismissFocusOnOutsideTap 里的 localToRoot 同一基准。
                        .onGloballyPositioned { coords ->
                            val pos = coords.positionInRoot()
                            searchTop = pos.y
                            searchBottom = pos.y + coords.size.height
                        }
                ) {
                AppSearchField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    onSearch = {},
                    modifier = Modifier.fillMaxWidth()
                        .onFocusChanged { searchFocused = it.isFocused },
                    label = stringResource(R.string.s302)
                )
                }
            }
            if (searchQuery.isBlank()) {
                // 默认展示入口卡片
                entries.forEachIndexed { index, entry ->
                    item {
                        SettingsEntry(
                            title = entry.title,
                            subtitle = entry.subtitle,
                            icon = entry.icon,
                            onClick = entry.onClick,
                            accent = entry.accent,
                            colorIndex = index
                        )
                    }
                }
            } else if (filtered.isEmpty()) {
                item {
                    Text(
                        stringResource(R.string.s303),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 32.dp)
                    )
                }
            } else {
                filtered.forEachIndexed { index, entry ->
                    item {
                        SettingsEntry(
                            title = entry.title,
                            subtitle = entry.subtitle ?: stringResource(entry.group.labelRes),
                            icon = entry.group.icon,
                            onClick = entry.onClick,
                            accent = entry.accent,
                            colorIndex = index
                        )
                    }
                }
            }
        }
    }
    }
    }
}

/** 隐私入口副标题：概括当前各项开关状态 */
private fun cookieSettingsSubtitle(context: Context, settings: BrowserSettings): String {
    val cookieState = context.getString(if (settings.cookiesEnabled) R.string.sub_cookie_on else R.string.sub_cookie_off)
    val exitState = context.getString(if (settings.clearOnExit) R.string.sub_exit_clear else R.string.sub_exit_keep)
    return "$cookieState · $exitState"
}

/** 安全防护入口副标题：显示当前模式 */
private fun securityModeSubtitle(context: Context, settings: BrowserSettings): String = when (settings.securityMode) {
    "enhanced" -> context.getString(R.string.sub_sec_enhanced)
    "basic" -> context.getString(R.string.sub_sec_basic)
    else -> context.getString(R.string.sub_sec_standard)
}

private data class CouiSettingsRowData(
    val title: String,
    val subtitle: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val accent: Boolean,
    val onClick: () -> Unit
)

/**
 * COUI 官方设置页：TopAppBar 折叠大标题 + 与顶栏联动的 TopAppBarSearchBar。
 * 搜索进入时页面淡出、结果列表淡入；结果与内容各自持有列表状态。
 */
@OptIn(ExperimentalScrollBarApi::class)
@Composable
private fun CouiSettingsScreen(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    rows: List<CouiSettingsRowData>,
    resultRows: List<CouiSettingsRowData>,
    emptyText: String,
    onBack: () -> Unit
) {
    var searching by rememberSaveable { mutableStateOf(false) }
    val searchState = rememberTopAppBarSearchState(active = searching)
    val pageListState = rememberLazyListState()
    val colors = CouiTheme.colorScheme
    // 系统返回键优先退出搜索，而不是直接返回上一页
    BackHandler(enabled = searching) {
        searching = false
        onSearchQueryChange("")
    }
    AppScaffold(
        topBar = {
            val backdrop = LocalCouiBackdrop.current
            val scrollBehavior = LocalCouiScrollBehavior.current
            val glow: (@Composable BoxScope.() -> Unit)? = if (backdrop != null) {
                {
                    TopAppBarGlow(
                        backdrop = backdrop,
                        scrollOffsetPx = { scrollBehavior?.state?.glowScrollOffsetPx ?: 0f },
                        isDark = colors.isDark,
                        baseColor = colors.backgroundWithCard,
                        enabled = true
                    )
                }
            } else null
            CouiTopAppBar(
                title = stringResource(R.string.s059),
                color = if (glow != null) Color.Transparent else colors.backgroundWithCard,
                scrollBehavior = scrollBehavior,
                expandedHeight = 116.dp,
                largeTitleFontSize = 40.sp,
                titlePadding = 24.dp,
                largeTitleBottomMargin = 18.dp,
                fadeLargeTitleOnCollapse = true,
                searchState = searchState,
                glow = glow,
                navigationIcon = {
                    // 严格使用官方顶栏返回图标写法：普通 IconButton + 主题图标色，
                    // 不使用带材质圆环的 AppIconButton；进入搜索时淡出收回，退出搜索时淡入恢复
                    AnimatedVisibility(
                        visible = !searching,
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        IconButton(onClick = onBack, enabled = !searching) {
                            AppIcon(
                                appBackIcon(),
                                stringResource(R.string.s063),
                                tint = colors.labelPrimary
                            )
                        }
                    }
                },
                bottomContent = {
                    // 保持 COUI 官方 TopAppBarSearchBar 的透明材质胶囊效果，不关闭材质层
                    CouiTopAppBarSearchBar(
                        query = searchQuery,
                        onQueryChange = onSearchQueryChange,
                        expanded = searching,
                        onExpandedChange = {
                            searching = it
                            if (!it) onSearchQueryChange("")
                        },
                        cancelText = stringResource(R.string.s071),
                        label = stringResource(R.string.s302)
                    )
                }
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize()) {
            if (searchState.isContentVisible) {
                LazyColumn(
                    state = pageListState,
                    modifier = Modifier.fillMaxSize()
                        .scrollEndHaptic()
                        .overScrollVertical()
                        .topAppBarSearchContent(searchState),
                    contentPadding = padding,
                    flingBehavior = rememberCOUIFlingBehavior()
                ) {
                    item { CouiSettingsGroup(rows) }
                }
                CouiVerticalScrollBar(
                    adapter = rememberScrollBarAdapter(pageListState),
                    modifier = Modifier.align(Alignment.CenterEnd).fillMaxHeight(),
                    trackPadding = padding
                )
            }
            if (searchState.isResultsVisible) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                        .scrollEndHaptic()
                        .overScrollVertical()
                        .topAppBarSearchResults(searchState),
                    contentPadding = padding,
                    flingBehavior = rememberCOUIFlingBehavior()
                ) {
                    if (resultRows.isEmpty()) {
                        item {
                            CouiEmptyState(
                                title = emptyText,
                                modifier = Modifier.fillMaxWidth().padding(top = 48.dp)
                            )
                        }
                    } else {
                        item { CouiSettingsGroup(resultRows) }
                    }
                }
            }
        }
    }
}

/** COUI 风格设置分组：单张平滑圆角卡片 + 行间细分隔线（对应 Card + CardListGroup）。 */
@Composable
private fun CouiSettingsGroup(rows: List<CouiSettingsRowData>) {
    val scheme = CouiTheme.colorScheme
    CouiCard(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp)
    ) {
        CouiCardListGroup {
            rows.forEachIndexed { index, row ->
                item {
                    CouiArrowPreference(
                        title = row.title,
                        summary = row.subtitle,
                        onClick = row.onClick,
                        startAction = {
                            AppIcon(
                                row.icon,
                                null,
                                tint = if (row.accent) scheme.error else couiOptionColor(index),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun CouiPreferenceCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    CouiCard(modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp)) {
        CouiCardListGroup {
            item { content() }
        }
    }
}

/**
 * 设置页合并入口项：带图标小方块背景的卡片。
 *
 * 水波纹说明：使用 [Card] 的 onClick 重载，水波纹由卡片自身的 [shape] 裁剪，
 * 与实际卡片形状完全一致；若改用 Modifier.clickable，水波纹会溢出圆角边界。
 */@Composable
private fun SettingsEntry(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit, horizontalPadding: androidx.compose.ui.unit.Dp = 10.dp, accent: Boolean = false, colorIndex: Int = 0, enabled: Boolean = true) {
    if (LocalCouiStyle.current) {
        val tint = if (accent) CouiTheme.colorScheme.error else couiOptionColor(title)
        CouiPreferenceCard() {
            CouiArrowPreference(
                title = title,
                summary = subtitle,
                onClick = onClick,
                enabled = enabled,
                startAction = { AppIcon(icon, null, tint = tint, modifier = Modifier.size(24.dp)) }
            )
        }
        return
    }
    // 缤纷色彩下每个入口图标取不同颜色；accent（如「设为默认浏览器」）保持红色警示色，
    // 因为它表达的是「待办/需注意」而非普通入口
    val (iconBg, iconFg) = if (accent) {
        MaterialTheme.colorScheme.error to MaterialTheme.colorScheme.onError
    } else {
        cardIconColors(LocalVibrantTheme.current, colorIndex)
    }
    val scheme = MaterialTheme.colorScheme
    val coui = LocalCouiStyle.current
    val cardContent = if (accent) scheme.onErrorContainer else scheme.onSurface
    val cardBrush = expressiveCardBrush(accent = accent)
    val outerHorizontal = if (coui && horizontalPadding != 0.dp) 16.dp else horizontalPadding
    Card(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth().padding(horizontal = outerHorizontal, vertical = 4.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent, contentColor = cardContent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush)
                .heightIn(min = if (coui) 48.dp else 0.dp)
                .padding(horizontal = if (coui) 16.dp else 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (coui) {
                AppIcon(icon, null, tint = cardContent, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
            } else {
                Box(
                    modifier = Modifier.size(38.dp).clip(RoundedCornerShape(12.dp)).background(
                        Brush.linearGradient(listOf(iconBg, iconBg.copy(alpha = 0.62f)))
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(icon, null, tint = iconFg, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = if (coui) FontWeight.Medium else FontWeight.SemiBold)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (coui && !accent) scheme.onSurfaceVariant else cardContent.copy(alpha = 0.72f),
                    maxLines = 2
                )
            }
            Spacer(Modifier.width(6.dp))
            if (coui) {
                AppIcon(Icons.Default.KeyboardArrowRight, null, tint = cardContent.copy(alpha = 0.5f), modifier = Modifier.size(20.dp))
            } else {
                Box(
                    modifier = Modifier.size(24.dp).clip(CircleShape).background(scheme.surfaceContainerHighest.copy(alpha = 0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(Icons.Default.KeyboardArrowRight, null, tint = cardContent.copy(alpha = 0.72f), modifier = Modifier.size(15.dp))
                }
            }
        }
    }
}

/**
 * 与 [SettingsEntry] 同款式的入口卡，但图标用 Drawable 资源（如 GitHub 品牌 logo）。
 *
 * Material Icons 里没有 GitHub 标志，只能用自带的矢量图；
 * 品牌色不宜再叠主题色块，因此图标区直接透明、按品牌原色绘制。
 */
@Composable
private fun SettingsEntryWithPainter(
    title: String,
    subtitle: String,
    @androidx.annotation.DrawableRes painterRes: Int,
    onClick: () -> Unit,
    horizontalPadding: androidx.compose.ui.unit.Dp = 10.dp,
    colorIndex: Int = 0,
    enabled: Boolean = true
) {
    if (LocalCouiStyle.current) {
        CouiPreferenceCard() {
            CouiArrowPreference(
                title = title,
                summary = subtitle,
                onClick = onClick,
                enabled = enabled,
                startAction = { AppIcon(painterResource(painterRes), null, modifier = Modifier.size(24.dp)) }
            )
        }
        return
    }
    val scheme = MaterialTheme.colorScheme
    val coui = LocalCouiStyle.current
    val iconBg = scheme.surfaceContainerHighest
    val iconFg = scheme.onSurface
    val cardBrush = expressiveCardBrush()
    val outerHorizontal = if (coui && horizontalPadding != 0.dp) 16.dp else horizontalPadding
    Card(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth().padding(horizontal = outerHorizontal, vertical = 4.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush)
                .heightIn(min = if (coui) 48.dp else 0.dp)
                .padding(horizontal = if (coui) 16.dp else 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (coui) {
                AppIcon(painterResource(painterRes), null, tint = iconFg, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
            } else {
                Box(
                    modifier = Modifier.size(38.dp).clip(RoundedCornerShape(12.dp)).background(
                        Brush.linearGradient(listOf(iconBg, iconBg.copy(alpha = 0.62f)))
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(
                        painterResource(painterRes),
                        null,
                        tint = iconFg,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = if (coui) FontWeight.Medium else FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = scheme.onSurfaceVariant, maxLines = 2)
            }
            Spacer(Modifier.width(6.dp))
            if (coui) {
                AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.onSurface.copy(alpha = 0.5f), modifier = Modifier.size(20.dp))
            } else {
                Box(
                    modifier = Modifier.size(24.dp).clip(CircleShape).background(scheme.surfaceContainerHighest.copy(alpha = 0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.onSurfaceVariant, modifier = Modifier.size(15.dp))
                }
            }
        }
    }
}

@Composable
private fun CheckRow(title: String, checked: Boolean, changed: (Boolean) -> Unit) {
    if (LocalCouiStyle.current) {
        Row(
            Modifier.fillMaxWidth()
                .clickable { changed(!checked) }
                .padding(vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                title,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium,
                color = CouiTheme.colorScheme.labelPrimary
            )
            Spacer(Modifier.width(12.dp))
            CouiCheckbox(
                state = if (checked) ToggleableState.On else ToggleableState.Off,
                onClick = { changed(!checked) }
            )
        }
        return
    }
    Row(Modifier.fillMaxWidth().clickable { changed(!checked) }, verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = changed)
        Text(title)
    }
}

/**
 * 根据「颜色主题」设置解析出实际使用的配色。
 *
 * - dynamic：走系统动态取色；无动态取色时退回默认配色
 * - 预设：用种子色推导明暗两套完整色调
 * - vibrant（缤纷色彩）：**不改变全局配色**，白底黑字照旧。
 *   它的效果只作用于首页顶部动态渐变与卡片图标，见 isVibrantTheme 的使用处。
 * - custom：用户自选的种子色，非法值回退默认自定义色
 */
@Composable
private fun resolveColorScheme(settings: BrowserSettings, dark: Boolean, context: android.content.Context): androidx.compose.material3.ColorScheme {
    // 全程 runCatching 兜底：颜色推导一旦抛异常会直接闪退，
    // 宁可回退到默认配色也不能崩。
    return runCatching {
        val theme = ColorTheme.entries.firstOrNull { it.name.equals(settings.colorTheme, ignoreCase = true) }
            ?: ColorTheme.DYNAMIC
        if (theme == ColorTheme.DYNAMIC) {
            if (dark) androidx.compose.material3.dynamicDarkColorScheme(context) else androidx.compose.material3.dynamicLightColorScheme(context)
        } else if (theme == ColorTheme.VIBRANT) {
            // 缤纷色彩只影响首页渐变与卡片图标，不参与全局配色：
            // 这里用系统动态取色/默认配色，避免把整个应用染成蓝紫
            if (dark) androidx.compose.material3.dynamicDarkColorScheme(context) else androidx.compose.material3.dynamicLightColorScheme(context)
        } else {
            val seed: Color
            val neutral: Color?
            if (theme == ColorTheme.CUSTOM) {
                seed = parseColorOrNull(settings.customColor) ?: defaultCustomSeed
                neutral = null
            } else {
                seed = presetSeeds[theme] ?: defaultCustomSeed
                neutral = presetNeutrals[theme]
            }
            if (dark) buildDarkScheme(seed, neutral) else buildLightScheme(seed, neutral)
        }
    }.getOrElse {
        if (dark) androidx.compose.material3.darkColorScheme() else androidx.compose.material3.lightColorScheme()
    }
}

/**
 * COUI 官方悬浮对话框封装：标题/摘要居中，正文放在 customContent，按钮统一使用 DialogButtonBar 胶囊按钮。
 */
@Composable
private fun CouiAlertDialog(
    title: String? = null,
    summary: String? = null,
    confirmText: String? = null,
    onConfirm: (() -> Unit)? = null,
    confirmEnabled: Boolean = true,
    dismissText: String? = null,
    onDismiss: (() -> Unit)? = null,
    onDismissButtonClick: (() -> Unit)? = onDismiss,
    danger: Boolean = false,
    compact: Boolean = false,
    body: (@Composable ColumnScope.() -> Unit)? = null
) {
    CouiOverlayDialog(
        show = true,
        title = title,
        summary = summary,
        onDismissRequest = onDismiss ?: onConfirm ?: {},
        materialBlur = !LocalCouiOpaqueOverlay.current,
        customContent = if (body != null) {
            {
                CompositionLocalProvider(LocalContentColor provides CouiTheme.colorScheme.labelPrimary) {
                    Column(
                        Modifier.fillMaxWidth().padding(horizontal = if (compact) 16.dp else 20.dp).padding(top = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(if (compact) 8.dp else 10.dp),
                        content = body
                    )
                }
            }
        } else null,
        content = {
            if (danger) {
                Row(
                    Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(top = 8.dp, bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (dismissText != null) {
                        AppButton(
                            onClick = { onDismissButtonClick?.invoke() },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        ) {
                            Text(dismissText)
                        }
                    }
                    if (confirmText != null) {
                        AppButton(
                            onClick = { onConfirm?.invoke() },
                            enabled = confirmEnabled,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error,
                                contentColor = MaterialTheme.colorScheme.onError
                            )
                        ) {
                            Text(confirmText)
                        }
                    }
                }
            } else {
                CouiDialogButtonBar(
                    negative = dismissText?.let { text ->
                        CouiDialogButtonBarAction(text = text, onClick = { onDismissButtonClick?.invoke() })
                    },
                    positive = confirmText?.let { text ->
                        CouiDialogButtonBarAction(
                            text = text,
                            enabled = confirmEnabled,
                            recommended = true,
                            onClick = { onConfirm?.invoke() }
                        )
                    }
                )
            }
        }
    )
}

/**
 * 统一的应用内对话框外壳。
 *
 * 参数与 AlertDialog 对齐，调用方写法完全不变，只是容器从居中对话框换成底部面板。
 * 版式分三层：标题、内容框、按钮行。
 *
 * - 标题统一升到 titleMedium 半粗：调用方传的多是裸 Text，不套文字样式的话
 *   标题与正文同号，面板看起来像一段没重点的说明文字；
 * - 内容套一层 surfaceContainerHigh 的圆角框：浅底面板里正文直接铺在背景上会糊成一片，
 *   有框才能看出「这是说明内容」；
 * - 按钮左右各占一半：原来右对齐的两个文字按钮在小面板里显得零散，等宽后像正常的一对操作。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppDialog(
    onDismissRequest: () -> Unit,
    icon: androidx.compose.ui.graphics.vector.ImageVector = Icons.Rounded.Info,
    destructive: Boolean = false,
    title: (@Composable () -> Unit)? = null,
    text: (@Composable () -> Unit)? = null,
    confirmButton: @Composable () -> Unit = {},
    dismissButton: (@Composable (dismiss: () -> Unit) -> Unit)? = null
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    // 先播完收起动画再回调：直接把 onDismissRequest 交给按钮，面板会被立刻从组合中摘下，
    // 用户看到的就是「点一下直接消失」，没有任何过渡。
    val dismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismissRequest()
        }
    }
    val iconContainer = if (destructive) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer
    val iconTint = if (destructive) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onPrimaryContainer
    if (LocalCouiStyle.current) {
        val couiColors = CouiTheme.colorScheme
        CouiOverlayDialog(
            show = true,
            onDismissRequest = onDismissRequest,
            materialBlur = !LocalCouiOpaqueOverlay.current,
            customContent = {
                CompositionLocalProvider(LocalContentColor provides couiColors.labelPrimary) {
                    Column(
                        Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(top = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (title != null) {
                            CompositionLocalProvider(
                                LocalTextStyle provides MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = couiColors.labelPrimary,
                                    textAlign = TextAlign.Center
                                )
                            ) {
                                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { title() }
                            }
                        }
                        if (text != null) {
                            Surface(
                                modifier = Modifier.fillMaxWidth().weight(1f, fill = false),
                                shape = RoundedCornerShape(16.dp),
                                color = couiColors.cardPressed,
                                contentColor = couiColors.labelPrimary
                            ) {
                                CompositionLocalProvider(
                                    LocalTextStyle provides MaterialTheme.typography.bodyMedium.copy(color = couiColors.labelPrimary)
                                ) {
                                    Box(
                                        Modifier.fillMaxWidth()
                                            .heightIn(max = 300.dp)
                                            .verticalScroll(rememberScrollState())
                                            .padding(horizontal = 14.dp, vertical = 12.dp)
                                    ) { text() }
                                }
                            }
                        }
                    }
                }
            },
            content = {
                Row(
                    Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(top = 8.dp, bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (dismissButton != null) {
                        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            CompositionLocalProvider(LocalCouiDialogActionStyle provides CouiDialogActionStyle.Secondary) {
                                dismissButton(onDismissRequest)
                            }
                        }
                        Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            CompositionLocalProvider(
                                LocalCouiDialogActionStyle provides if (destructive) CouiDialogActionStyle.Danger else CouiDialogActionStyle.Primary
                            ) {
                                confirmButton()
                            }
                        }
                    } else {
                        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                            CompositionLocalProvider(
                                LocalCouiDialogActionStyle provides if (destructive) CouiDialogActionStyle.Danger else CouiDialogActionStyle.Primary
                            ) {
                                confirmButton()
                            }
                        }
                    }
                }
            }
        )
        return
    }
    AppBottomSheet(
        onDismissRequest = dismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 标题行：图标 + 标题。图标不再由调用方传裸 Icon，统一成色块里的矢量图，
            // 一眼能区分「这是提示」「这是警告」「这是删除」
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = iconContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(icon, null, tint = iconTint, modifier = Modifier.size(22.dp))
                    }
                }
                if (title != null) {
                    Spacer(Modifier.width(14.dp))
                    CompositionLocalProvider(
                        LocalTextStyle provides MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                    ) {
                        Box(Modifier.weight(1f)) { title() }
                    }
                }
            }
            if (text != null) {
                // 内容区自适应：内容少时按内容高度收，内容多时封顶 320dp 内部滚动，
                // 不会把下面的按钮挤出屏幕
                Surface(
                    modifier = Modifier.fillMaxWidth().weight(1f, fill = false),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                ) {
                    CompositionLocalProvider(LocalTextStyle provides MaterialTheme.typography.bodyMedium) {
                        Box(
                            Modifier.fillMaxWidth()
                                .heightIn(max = 320.dp)
                                .verticalScroll(rememberScrollState())
                                .padding(14.dp)
                        ) { text() }
                    }
                }
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (dismissButton != null) {
                    // 居中而不是贴左：文字按钮本身宽度有限，放在半宽盒子的左端会显得偏
                    Box(Modifier.weight(1f), contentAlignment = Alignment.Center) { dismissButton(dismiss) }
                    Box(Modifier.weight(1f), contentAlignment = Alignment.Center) { confirmButton() }
                } else {
                    // 只有一个动作时铺满整行，不留半格空白
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { confirmButton() }
                }
            }
        }
    }
}

/**
 * 二次确认面板：是否要执行某个不可撤销的操作。
 *
 * 与 [AppDialog] 分开是因为这类面板结构固定（图标 + 标题 + 说明 + 两个按钮），
 * 交给通用外壳只能拼出「一段文字加两个按钮」，看着简陋；这里把结构写死，
 * 危险操作统一用 error 配色，用户一眼能看出这不是普通确认。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ConfirmSheet(
    title: String,
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    confirmText: String = stringResource(R.string.s127),
    dismissText: String = stringResource(R.string.s071),
    destructive: Boolean = true
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    // 先播完收起动画再回调，否则面板会瞬间消失
    val dismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    val accent = if (destructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
    val accentContainer = if (destructive) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer
    val onAccentContainer = if (destructive) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onPrimaryContainer
    if (LocalCouiStyle.current) {
        CouiOverlayDialog(
            show = true,
            title = title,
            summary = message,
            onDismissRequest = onDismiss,
            materialBlur = !LocalCouiOpaqueOverlay.current,
            content = {
                CouiDialogButtonBar(
                    negative = CouiDialogButtonBarAction(text = dismissText, onClick = onDismiss),
                    positive = CouiDialogButtonBarAction(text = confirmText, recommended = true, onClick = onConfirm)
                )
            }
        )
        return
    }
    AppBottomSheet(
        onDismissRequest = dismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = accentContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(
                            if (destructive) Icons.Rounded.WarningAmber else Icons.Rounded.Info,
                            null,
                            tint = onAccentContainer,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(Modifier.width(14.dp))
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Text(
                    message,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth().padding(14.dp)
                )
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AppOutlinedButton(onClick = dismiss, modifier = Modifier.weight(1f)) {
                    Text(dismissText)
                }
                AppButton(
                    onClick = onConfirm,
                    modifier = Modifier.weight(1f),
                    colors = if (destructive) {
                        ButtonDefaults.buttonColors(containerColor = accent, contentColor = MaterialTheme.colorScheme.onError)
                    } else {
                        ButtonDefaults.buttonColors()
                    }
                ) {
                    Text(confirmText)
                }
            }
        }
    }
}

@Composable
private fun ConfirmDialog(
    title: String,
    message: String,
    confirm: () -> Unit,
    dismiss: () -> Unit,
    destructive: Boolean = true
) {
    ConfirmSheet(
        title = title,
        message = message,
        onConfirm = confirm,
        onDismiss = dismiss,
        destructive = destructive
    )
}

/**
 * 表单类底部面板：添加/编辑书签、搜索引擎、浏览器标识共用。
 *
 * 与 [AppDialog] 的区别是内容不是一段说明文字，而是一组输入框，所以：
 * - 顶部给图标 + 标题 + 一行副标题，先说明这块表单在做什么；
 * - 输入框统一等宽、等间距，不再像以前那样两个框紧贴在一起；
 * - 按钮用描边 + 实心，禁用态直接体现在确认按钮上，比文字按钮的灰字更明确。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FormSheet(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    subtitle: String? = null,
    confirmText: String = stringResource(R.string.s061),
    confirmEnabled: Boolean = true,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    // 先播完收起动画再回调，否则面板会瞬间消失
    val dismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    if (LocalCouiStyle.current) {
        CouiOverlayDialog(
            show = true,
            title = title,
            summary = subtitle,
            onDismissRequest = onDismiss,
            materialBlur = !LocalCouiOpaqueOverlay.current,
            customContent = {
                CompositionLocalProvider(LocalContentColor provides CouiTheme.colorScheme.labelPrimary) {
                    Column(
                        Modifier.fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp)
                            .padding(top = 8.dp, bottom = 4.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        content = content
                    )
                }
            },
            content = {
                CouiDialogButtonBar(
                    negative = CouiDialogButtonBarAction(text = stringResource(R.string.s071), onClick = onDismiss),
                    positive = CouiDialogButtonBarAction(
                        text = confirmText,
                        enabled = confirmEnabled,
                        recommended = true,
                        onClick = onConfirm
                    )
                )
            }
        )
        return
    }
    AppBottomSheet(
        onDismissRequest = dismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(icon, null, tint = MaterialTheme.colorScheme.onPrimaryContainer, modifier = Modifier.size(22.dp))
                    }
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    if (subtitle != null) {
                        Spacer(Modifier.height(2.dp))
                        Text(
                            subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Column(
                Modifier.fillMaxWidth().weight(1f, fill = false)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                content = content
            )
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AppOutlinedButton(onClick = dismiss, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.s071))
                }
                AppButton(onClick = onConfirm, enabled = confirmEnabled, modifier = Modifier.weight(1f)) {
                    Text(confirmText)
                }
            }
        }
    }
}

private fun searchEngineLabel(context: Context, settings: BrowserSettings) = when {
    // 百度已下架：旧配置仍为 baidu 时，引擎实际回退到 Google，
    // 这里也跟着显示 Google，避免「设置里写着百度、实际用着 Google」的不一致
    settings.searchEngine == "baidu" -> "Google"
    settings.searchEngine == "bing" -> context.getString(R.string.label_bing)
    settings.searchEngine == "duckduckgo" -> "DuckDuckGo"
    settings.searchEngine == "yuanbao" -> context.getString(R.string.engine_yuanbao)
    // 自定义搜索引擎的选中值是「custom:<标题>」，显示时去掉前缀只留标题
    settings.searchEngine.startsWith(CUSTOM_SEARCH_PREFIX) -> settings.searchEngine.removePrefix(CUSTOM_SEARCH_PREFIX)
    // 升级前配置的单个自定义搜索
    settings.searchEngine == "custom" -> settings.customSearchTitle
    else -> "Google"
}

private fun userAgentLabel(context: Context, settings: BrowserSettings) = when (settings.userAgentMode) {
    "android_chrome" -> "Android Chrome"
    "desktop_chrome" -> context.getString(R.string.label_desktop_chrome)
    "desktop_firefox" -> context.getString(R.string.label_desktop_firefox)
    "custom" -> settings.customUserAgentTitle
    else -> context.getString(R.string.label_default_geckoview)
}

@Composable
private fun DownloadDirectoryScreen(settings: BrowserSettings, onSave: (String, String, String) -> Unit, onBack: () -> Unit) {
    val context = LocalContext.current
    var externalUri by remember(settings.externalDownloadTreeUri) { mutableStateOf(settings.externalDownloadTreeUri) }
    var externalPath by remember(settings.externalDownloadDisplayPath) { mutableStateOf(settings.externalDownloadDisplayPath) }
    var useExternal by remember(settings.downloadDirectoryMode) { mutableStateOf(settings.downloadDirectoryMode == "external") }
    val treeLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocumentTree()) { uri ->
        if (uri != null) {
            context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            externalUri = uri.toString()
            externalPath = uri.path?.substringAfterLast(":")?.let { "/storage/emulated/0/$it/" } ?: ""
        }
    }
    AppScaffold(topBar = { AppTopAppBar(title = stringResource(R.string.s194), navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }, actions = {
        if (!useExternal || externalUri.isNotBlank()) {
            AppTextButton(onClick = { onSave(if (useExternal) "external" else "internal", externalUri, externalPath) }) { Text(stringResource(R.string.s127)) }
        }
    }) }) { padding ->
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ChoiceItem(stringResource(R.string.s315), !useExternal) { useExternal = false }
            Text(stringResource(R.string.s316), style = MaterialTheme.typography.bodySmall)
            ChoiceItem(stringResource(R.string.s317), useExternal) { useExternal = true }
            Text(externalPath.ifEmpty { stringResource(R.string.s318) }, style = MaterialTheme.typography.bodySmall)
            AppOutlinedButton(enabled = useExternal, onClick = { treeLauncher.launch(null) }) { Text(stringResource(R.string.s319)) }
            Text(stringResource(R.string.s320), style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun SearchEngineScreen(
    settings: BrowserSettings,
    onSelect: (String) -> Unit,
    setEngines: (String) -> Unit,
    onBack: () -> Unit
) {
    // 顺序：Google → 元宝 → 必应 → DuckDuckGo。
    // 元宝上提两位：它是国内引擎且不需提醒，放在常用位置更合理
    val engines = listOf(
        Triple("google", "Google", R.drawable.ic_search_google),
        Triple("yuanbao", stringResource(R.string.engine_yuanbao), R.drawable.ic_search_yuanbao),
        Triple("bing", stringResource(R.string.engine_bing), R.drawable.ic_search_bing),
        Triple("duckduckgo", "DuckDuckGo", R.drawable.ic_search_duckduckgo)
    )
    val customEngines = remember(settings.customSearchEngines) { decodeCustomSearchEngines(settings.customSearchEngines) }
    var showAddDialog by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<CustomSearchEngine?>(null) }
    val coui = LocalCouiStyle.current

    SelectionScreen(stringResource(R.string.s213), onBack, actions = {
        AppIconButton(onClick = { showAddDialog = true }) { AppIcon(appAddIcon(), stringResource(R.string.s321)) }
    }) {
        // 内置引擎：COUI 使用官方 Card + CardListGroup 分组行；MD3 保持独立卡片
        if (coui) {
            item {
                CouiCard(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 16.dp)
                ) {
                    CouiCardListGroup {
                        engines.forEach { engine ->
                            item {
                                CouiBasicComponent(
                                    title = engine.second,
                                    selected = settings.searchEngine == engine.first,
                                    onClick = { onSelect(engine.first) },
                                    startAction = {
                                        AppIcon(
                                            painterResource(engine.third),
                                            null,
                                            tint = Color.Unspecified,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    },
                                    endIcon = if (settings.searchEngine == engine.first) {
                                        { AppIcon(Icons.Default.Check, null, tint = CouiTheme.colorScheme.primary) }
                                    } else null
                                )
                            }
                        }
                    }
                }
            }
        } else {
            items(engines, key = { it.first }) { engine ->
                SearchEngineCard(
                    title = engine.second,
                    iconRes = engine.third,
                    selected = settings.searchEngine == engine.first,
                    onClick = { onSelect(engine.first) },
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
        }
        item { SectionHeader(stringResource(R.string.s037)) }
        if (customEngines.isEmpty()) {
            item {
                Text(
                    stringResource(R.string.s322),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        } else {
            // 不用标题做 key：编辑时可能改成与其它条目同名，重复 key 会直接崩溃
            items(customEngines) { engine ->
                CustomSearchEngineRow(
                    engine = engine,
                    selected = settings.searchEngine == engine.value,
                    onSelect = { onSelect(engine.value) },
                    onEdit = { editing = engine },
                    onDelete = {
                        setEngines(encodeCustomSearchEngines(customEngines.filter { it.title != engine.title }))
                        // 删除的是当前选中项时退回 Google，避免选中值指向已不存在的条目
                        if (settings.searchEngine == engine.value) onSelect("google")
                    }
                )
            }
        }
    }

    // 添加与编辑共用一个对话框：editing 为 null 表示新增
    if (showAddDialog) {
        CustomSearchEngineDialog(
            onSubmit = { engine ->
                if (customEngines.none { it.title == engine.title }) {
                    setEngines(encodeCustomSearchEngines(customEngines + engine))
                    onSelect(engine.value)
                }
                showAddDialog = false
            },
            onDismiss = { showAddDialog = false }
        )
    }

    val editingEngine = editing
    if (editingEngine != null) {
        CustomSearchEngineDialog(
            initial = editingEngine,
            onSubmit = { engine ->
                setEngines(encodeCustomSearchEngines(customEngines.map { if (it.title == editingEngine.title) engine else it }))
                // 改名后同步选中值，否则当前选中的条目会因标题变化而失效
                if (settings.searchEngine == editingEngine.value) onSelect(engine.value)
                editing = null
            },
            onDismiss = { editing = null }
        )
    }
}

/** 自定义搜索引擎行：点击选中，长按弹编辑/删除 */
@OptIn(ExperimentalFoundationApi::class)
/**
 * 内置搜索引擎卡片。
 *
 * 图标 + 标题 + 选中标记，整张卡片可点。
 * 选中时用主色容器作底并显示勾，未选中用中性容器色，
 * 尺寸与设置页其它卡片保持同一量级，不抢眼也不至于拥挤。
 */
@Composable
private fun SearchEngineCard(
    title: String,
    @androidx.annotation.DrawableRes iconRes: Int,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (LocalCouiStyle.current) {
        CouiCard(modifier = modifier.fillMaxWidth()) {
            CouiCardListGroup {
                item {
                    CouiBasicComponent(
                        title = title,
                        selected = selected,
                        onClick = onClick,
                        startAction = {
                            AppIcon(
                                painterResource(iconRes),
                                null,
                                tint = Color.Unspecified,
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        endIcon = if (selected) {
                            { AppIcon(Icons.Default.Check, null, tint = CouiTheme.colorScheme.primary) }
                        } else null
                    )
                }
            }
        }
        return
    }
    val content = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.onSurface

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent, contentColor = content)
    ) {
        Row(
            Modifier.fillMaxWidth().background(expressiveCardBrush(selected = selected)).padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(32.dp).clip(RoundedCornerShape(11.dp)).background(
                    if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                    else MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.55f)
                ),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(
                    painterResource(iconRes),
                    null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Text(
                title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )
            if (selected) {
                AppIcon(Icons.Default.Check, stringResource(R.string.engine_selected), modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
private fun CustomSearchEngineRow(
    engine: CustomSearchEngine,
    selected: Boolean,
    onSelect: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    // 状态绑定到当前条目：列表按位置复用槽位时不会把上一行的展开状态带给另一行
    var menuExpanded by remember(engine) { mutableStateOf(false) }
    if (LocalCouiStyle.current) {
        Box {
            CouiPreferenceCard() {
                CouiBasicComponent(
                    title = engine.title,
                    summary = engine.url,
                    selected = selected,
                    onClick = onSelect,
                    startAction = if (selected) {
                        { AppIcon(Icons.Default.Check, null) }
                    } else null,
                    endActions = {
                        AppIconButton(onClick = { menuExpanded = true }) {
                            AppIcon(appMoreIcon(), stringResource(R.string.s115))
                        }
                    }
                )
            }
            CouiOverlayListPopup(show = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                CouiListPopupColumn {
                    CouiDropdownImpl(
                        text = stringResource(R.string.s323),
                        optionSize = 2,
                        isSelected = false,
                        index = 0,
                        onSelectedIndexChange = { menuExpanded = false; onEdit() }
                    )
                    CouiDropdownImpl(
                        text = stringResource(R.string.s145),
                        optionSize = 2,
                        isSelected = false,
                        index = 1,
                        onSelectedIndexChange = { menuExpanded = false; onDelete() }
                    )
                }
            }
        }
        return
    }
    Box {
        ListItem(
            headlineContent = { Text(engine.title, maxLines = 1) },
            supportingContent = { Text(engine.url, style = MaterialTheme.typography.bodySmall, maxLines = 2) },
            leadingContent = { if (selected) AppIcon(Icons.Default.Check, null) },
            modifier = Modifier
                .fillMaxWidth()
                .combinedClickable(onClick = onSelect, onLongClick = { menuExpanded = true })
        )
        DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.s323)) },
                leadingIcon = { AppIcon(Icons.Default.Edit, null) },
                onClick = { menuExpanded = false; onEdit() }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.s145)) },
                leadingIcon = { AppIcon(appDeleteIcon(), null) },
                onClick = { menuExpanded = false; onDelete() }
            )
        }
    }
}

/** 自定义搜索引擎对话框：initial 为 null 时是「添加」，否则是「编辑」 */
@Composable
private fun CustomSearchEngineDialog(
    initial: CustomSearchEngine? = null,
    onSubmit: (CustomSearchEngine) -> Unit,
    onDismiss: () -> Unit
) {
    var title by remember(initial) { mutableStateOf(initial?.title ?: "") }
    var url by remember(initial) { mutableStateOf(initial?.url ?: "") }
    val isEdit = initial != null
    // URL 必须含 {query} 占位符，否则搜索词无处可去
    val valid = title.isNotBlank() && url.contains("{query}")
    FormSheet(
        title = stringResource(if (isEdit) R.string.s324 else R.string.s321),
        icon = Icons.Default.Search,
        subtitle = stringResource(R.string.form_engine_hint),
        confirmText = stringResource(if (isEdit) R.string.s104 else R.string.s061),
        confirmEnabled = valid,
        onConfirm = { if (valid) onSubmit(CustomSearchEngine(title.trim(), url.trim())) },
        onDismiss = onDismiss
    ) {
        AppTextField(
            value = title,
            onValueChange = { title = it },
            label = stringResource(R.string.s102),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        AppTextField(
            value = url,
            onValueChange = { url = it },
            label = stringResource(R.string.s325),
            supportingText = stringResource(R.string.s326),
            isError = url.isNotBlank() && !url.contains("{query}"),
            minLines = 2,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun UserAgentScreen(settings: BrowserSettings, onSelect: (String) -> Unit, onSimplified: (Boolean) -> Unit, onCustom: () -> Unit, onBack: () -> Unit) {
    // 每项带图标 + 一句副标题：单纯四个名字看不出区别，
    // 用户需要知道「桌面版会变成网页版布局」这类差异。
    // 第四项 desc 视为字符串资源 id。
    val agents = listOf(
        Triple("geckoview", stringResource(R.string.s314), Icons.Rounded.Public),
        Triple("android_chrome", "Android Chrome", Icons.Default.Computer),
        Triple("desktop_chrome", stringResource(R.string.ua_desktop_chrome), Icons.Default.Computer),
        Triple("desktop_firefox", stringResource(R.string.ua_desktop_firefox), Icons.Default.Computer)
    )
    val customCount = decodeCustomUserAgents(settings.customUserAgents).size
    SelectionScreen(stringResource(R.string.s219), onBack) {
        item {
            Text(
                stringResource(R.string.ua_section_desc),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
        items(agents, key = { it.first }) { agent ->
            UserAgentCard(
                title = agent.second,
                icon = agent.third,
                subtitle = when (agent.first) {
                    "geckoview" -> stringResource(R.string.ua_desc_geckoview)
                    "android_chrome" -> stringResource(R.string.ua_desc_android_chrome)
                    "desktop_chrome" -> stringResource(R.string.ua_desc_desktop_chrome)
                    else -> stringResource(R.string.ua_desc_desktop_firefox)
                },
                selected = settings.userAgentMode == agent.first,
                onClick = { onSelect(agent.first) },
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }
        item {
            Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp)) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                ) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(36.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                AppIcon(Icons.Default.Computer, null, modifier = Modifier.size(20.dp))
                            }
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(stringResource(R.string.s327), style = MaterialTheme.typography.titleSmall)
                            Spacer(Modifier.height(2.dp))
                            Text(
                                stringResource(R.string.s328),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        AppSwitch(checked = settings.simplifiedUserAgent, onCheckedChange = onSimplified)
                    }
                }
            }
        }
        item {
            Card(
                onClick = onCustom,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            AppIcon(Icons.Default.Edit, null, modifier = Modifier.size(20.dp))
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.s329), style = MaterialTheme.typography.titleSmall)
                        Spacer(Modifier.height(2.dp))
                        Text(
                            if (customCount > 0) stringResource(R.string.s330, customCount) else stringResource(R.string.s331),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    AppIcon(Icons.Default.ArrowForward, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

/** 浏览器标识卡片：图标 + 标题 + 副标题 + 选中勾 */
@Composable
private fun UserAgentCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (LocalCouiStyle.current) {
        CouiCard(modifier = modifier.fillMaxWidth()) {
            CouiCardListGroup {
                item {
                    CouiBasicComponent(
                        title = title,
                        summary = subtitle,
                        selected = selected,
                        onClick = onClick,
                        startAction = { AppIcon(icon, null, tint = couiOptionColor(title), modifier = Modifier.size(24.dp)) },
                        endIcon = if (selected) {
                            { AppIcon(Icons.Default.Check, null, tint = CouiTheme.colorScheme.primary) }
                        } else null
                    )
                }
            }
        }
        return
    }
    val content = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.onSurface
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent, contentColor = content)
    ) {
        Row(
            Modifier.fillMaxWidth().background(expressiveCardBrush(selected = selected)).padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(32.dp).clip(RoundedCornerShape(11.dp)).background(
                    if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                    else MaterialTheme.colorScheme.secondaryContainer
                ),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(icon, null, modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = content.copy(alpha = 0.75f)
                )
            }
            if (selected) {
                AppIcon(Icons.Default.Check, stringResource(R.string.engine_selected), modifier = Modifier.size(20.dp))
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun CustomUserAgentScreen(
    settings: BrowserSettings,
    setUserAgents: (String) -> Unit,
    selectUserAgent: (String, String) -> Unit,
    resetUserAgent: () -> Unit,
    onBack: () -> Unit
) {
    val agents = remember(settings.customUserAgents) { decodeCustomUserAgents(settings.customUserAgents) }
    var showAddDialog by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<CustomUserAgent?>(null) }

    AppScaffold(topBar = {
        AppTopAppBar(
            title = stringResource(R.string.s329),
            navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } },
            actions = { AppIconButton(onClick = { showAddDialog = true }) { AppIcon(appAddIcon(), stringResource(R.string.s061)) } }
        )
    }) { padding ->
        if (agents.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(stringResource(R.string.s332), style = MaterialTheme.typography.titleMedium)
                    Text(stringResource(R.string.s333), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    AppButton(onClick = { showAddDialog = true }) { Text(stringResource(R.string.s061)) }
                }
            }
        } else {
            LazyColumn(Modifier.fillMaxSize().padding(padding)) {
                items(agents, key = { it.title }) { agent ->
                    val selected = settings.userAgentMode == "custom" && settings.customUserAgentTitle == agent.title
                    CustomUserAgentRow(
                        agent = agent,
                        selected = selected,
                        onSelect = { selectUserAgent(agent.title, agent.ua) },
                        onEdit = { editing = agent },
                        onDelete = {
                            setUserAgents(encodeCustomUserAgents(agents.filter { it.title != agent.title }))
                            if (selected) resetUserAgent()
                        }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        CustomUserAgentDialog(
            onSubmit = { agent ->
                if (agents.none { it.title == agent.title }) setUserAgents(encodeCustomUserAgents(agents + agent))
                showAddDialog = false
            },
            onDismiss = { showAddDialog = false }
        )
    }

    val editingAgent = editing
    if (editingAgent != null) {
        CustomUserAgentDialog(
            initial = editingAgent,
            onSubmit = { agent ->
                setUserAgents(encodeCustomUserAgents(agents.map { if (it.title == editingAgent.title) agent else it }))
                // 若编辑的是当前选中的，同步更新生效内容
                if (settings.customUserAgentTitle == editingAgent.title) selectUserAgent(agent.title, agent.ua)
                editing = null
            },
            onDismiss = { editing = null }
        )
    }
}

/** 自定义 UA 列表行：点击选中，长按弹编辑/删除 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun CustomUserAgentRow(agent: CustomUserAgent, selected: Boolean, onSelect: () -> Unit, onEdit: () -> Unit, onDelete: () -> Unit) {
    var menuExpanded by remember { mutableStateOf(false) }
    if (LocalCouiStyle.current) {
        Box {
            CouiPreferenceCard() {
                CouiBasicComponent(
                    title = agent.title,
                    summary = agent.ua,
                    selected = selected,
                    onClick = onSelect,
                    startAction = if (selected) {
                        { AppIcon(Icons.Default.Check, null) }
                    } else null,
                    endActions = {
                        AppIconButton(onClick = { menuExpanded = true }) {
                            AppIcon(appMoreIcon(), stringResource(R.string.s115))
                        }
                    }
                )
            }
            CouiOverlayListPopup(show = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                CouiListPopupColumn {
                    CouiDropdownImpl(
                        text = stringResource(R.string.s323),
                        optionSize = 2,
                        isSelected = false,
                        index = 0,
                        onSelectedIndexChange = { menuExpanded = false; onEdit() }
                    )
                    CouiDropdownImpl(
                        text = stringResource(R.string.s145),
                        optionSize = 2,
                        isSelected = false,
                        index = 1,
                        onSelectedIndexChange = { menuExpanded = false; onDelete() }
                    )
                }
            }
        }
        return
    }
    Box {
        ListItem(
            headlineContent = { Text(agent.title, maxLines = 1) },
            supportingContent = { Text(agent.ua, style = MaterialTheme.typography.bodySmall, maxLines = 2) },
            leadingContent = { if (selected) AppIcon(Icons.Default.Check, null) },
            modifier = Modifier
                .fillMaxWidth()
                .combinedClickable(onClick = onSelect, onLongClick = { menuExpanded = true })
        )
        DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.s323)) },
                leadingIcon = { AppIcon(Icons.Default.Edit, null) },
                onClick = { menuExpanded = false; onEdit() }
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.s145)) },
                leadingIcon = { AppIcon(appDeleteIcon(), null) },
                onClick = { menuExpanded = false; onDelete() }
            )
        }
    }
}

/** 自定义 UA 对话框：initial 为 null 时是「添加」，否则是「编辑」 */
@Composable
private fun CustomUserAgentDialog(initial: CustomUserAgent? = null, onSubmit: (CustomUserAgent) -> Unit, onDismiss: () -> Unit) {
    var title by remember(initial) { mutableStateOf(initial?.title ?: "") }
    var ua by remember(initial) { mutableStateOf(initial?.ua ?: "") }
    val isEdit = initial != null
    val valid = title.isNotBlank() && ua.isNotBlank()
    FormSheet(
        title = stringResource(if (isEdit) R.string.s334 else R.string.s335),
        icon = Icons.Default.Computer,
        subtitle = stringResource(R.string.form_ua_hint),
        confirmText = stringResource(if (isEdit) R.string.s104 else R.string.s061),
        confirmEnabled = valid,
        onConfirm = { if (valid) onSubmit(CustomUserAgent(title.trim(), ua.trim())) },
        onDismiss = onDismiss
    ) {
        AppTextField(
            value = title,
            onValueChange = { title = it },
            label = stringResource(R.string.s336),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        AppTextField(
            value = ua,
            onValueChange = { ua = it },
            label = stringResource(R.string.s337),
            minLines = 4,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun ClipboardPermissionScreen(settings: BrowserSettings, onSelect: (String) -> Unit, onClear: () -> Unit, onBack: () -> Unit) {
    SelectionScreen(stringResource(R.string.s249), onBack) {
        item { ChoiceItem(stringResource(R.string.s338), settings.clipboardReadPolicy == "ask") { onSelect("ask") } }
        item { ChoiceItem(stringResource(R.string.s047), settings.clipboardReadPolicy == "allow") { onSelect("allow") } }
        item { ChoiceItem(stringResource(R.string.s056), settings.clipboardReadPolicy == "deny") { onSelect("deny") } }
        // 说明文字：上下留白，避免贴到上方选项与下方按钮的边缘
        item { Text(stringResource(R.string.s339), style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) }
        item { Spacer(Modifier.height(24.dp)) }
        item { AppOutlinedButton(onClick = onClear, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) { Text(stringResource(R.string.s340)) } }
    }
}

/**
 * 通用权限策略选择页（麦克风 / 外部 APP 跳转）。
 *
 * 这些策略会实时作用于对应权限回调（见 BrowserViewModel 中的 policy 判断），
 * 不是仅保存设置的「摆设」。
 */
@Composable
private fun SimplePolicyScreen(
    title: String,
    description: String,
    options: List<Pair<String, String>>,
    current: String,
    onSelect: (String) -> Unit,
    onBack: () -> Unit
) {
    SelectionScreen(title, onBack) {
        options.forEach { (value, label) ->
            item { ChoiceItem(label, current == value) { onSelect(value) } }
        }
        item { Text(description, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) }
    }
}

/** 通用设置：主题设置（主题 / 动态取色）与下载设置的合并页 */
@Composable
private fun GeneralSettingsScreen(
    settings: BrowserSettings,
    setMode: (String) -> Unit,
    setHardwareAcceleration: (Boolean) -> Unit,
    setColorTheme: (String) -> Unit,
    setThemeStyle: (String) -> Unit,
    setCustomColor: (String) -> Unit,
    setRootSilentInstall: (Boolean) -> Unit,
    setAutoDeleteInstalledPackage: (Boolean) -> Unit,
    onDownloads: () -> Unit,
    onDownloadDirectory: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var showCustomColor by remember { mutableStateOf(false) }
    var showRootConfirm by remember { mutableStateOf(false) }
    var checkingRoot by remember { mutableStateOf(false) }
    SelectionScreen(stringResource(R.string.s166), onBack) {
        item { SectionHeader(stringResource(R.string.s341)) }
        item {
            ThemeSettingCard(
                title = stringResource(R.string.theme_mode_title),
                subtitle = stringResource(R.string.s391),
                icon = Icons.Rounded.DarkMode,
                current = settings.darkMode,
                options = listOf(
                    "system" to stringResource(R.string.theme_follow_system),
                    "light" to stringResource(R.string.theme_light),
                    "dark" to stringResource(R.string.theme_dark)
                ),
                onSelect = setMode,
                colorIndex = 0
            )
        }
        item {
            ThemeSettingCard(
                title = stringResource(R.string.theme_style_title),
                subtitle = stringResource(R.string.theme_style_desc),
                icon = Icons.Rounded.Tune,
                current = settings.themeStyle,
                options = listOf(
                    "md3" to stringResource(R.string.theme_style_md3),
                    "coui" to stringResource(R.string.theme_style_coui)
                ),
                onSelect = setThemeStyle,
                colorIndex = 1
            )
        }
        item {
            ColorThemeCard(
                settings = settings,
                onPick = { setColorTheme(it.name.lowercase()) },
                onEditCustom = { showCustomColor = true },
                colorIndex = 2
            )
        }
        item { SectionHeader(stringResource(R.string.s_performance)) }
        item { SwitchRow(stringResource(R.string.s184), stringResource(R.string.s343), settings.hardwareAcceleration, setHardwareAcceleration, leading = Icons.Rounded.Speed) }
        item { SectionHeader(stringResource(R.string.root_install_section)) }
        item {
            SwitchRow(
                title = stringResource(R.string.root_install_title),
                subtitle = stringResource(R.string.root_install_desc),
                checked = settings.rootSilentInstall,
                // 开启前先验一次 root：没有 root 权限这个开关没有意义，
                // 直接拦下来，不写进设置。真正的开启动作在二次确认面板里完成。
                onCheckedChange = { want ->
                    if (!want) {
                        setRootSilentInstall(false)
                    } else if (!checkingRoot) {
                        checkingRoot = true
                        scope.launch {
                            val hasRoot = withContext(Dispatchers.IO) { RootInstaller.hasRoot() }
                            checkingRoot = false
                            if (hasRoot) {
                                showRootConfirm = true
                            } else {
                                Toast.makeText(context, context.getString(R.string.root_install_no_root), Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                },
                leading = Icons.Rounded.AdminPanelSettings
            )
        }
        item { SectionHeader(stringResource(R.string.s344)) }
        item {
            SwitchRow(
                stringResource(R.string.auto_delete_package_title),
                stringResource(R.string.auto_delete_package_sub),
                settings.autoDeleteInstalledPackage,
                setAutoDeleteInstalledPackage,
                leading = Icons.Rounded.DeleteSweep
            )
        }
        item { SettingsNavCard(stringResource(R.string.s117), stringResource(R.string.s345), Icons.Default.Download, onDownloads, colorIndex = 0) }
        item { SettingsNavCard(stringResource(R.string.s194), downloadDirectoryLabel(context, settings), Icons.Rounded.Folder, onDownloadDirectory, colorIndex = 1) }
    }

    if (showCustomColor) {
        CustomColorDialog(
            initialHex = settings.customColor,
            onConfirm = { hex ->
                setCustomColor(hex)
                setColorTheme("custom")
                showCustomColor = false
            },
            onDismiss = { showCustomColor = false }
        )
    }

    if (showRootConfirm) {
        RootInstallConfirmSheet(
            onConfirm = {
                setRootSilentInstall(true)
                showRootConfirm = false
            },
            onDismiss = { showRootConfirm = false }
        )
    }
}

/**
 * Root 静默安装的二次确认。
 *
 * 右侧按钮做成 10 秒倒计时且不可点：这类高风险开关不该被顺手点掉，
 * 倒计时结束才亮起，用户有时间把提示读完。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RootInstallConfirmSheet(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    var remaining by remember { mutableIntStateOf(10) }
    val animateDismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    LaunchedEffect(Unit) {
        while (remaining > 0) {
            delay(1000)
            remaining -= 1
        }
    }
    if (LocalCouiStyle.current) {
        CouiAlertDialog(
            title = stringResource(R.string.root_install_warning_title),
            summary = stringResource(R.string.root_install_warning_subtitle),
            confirmText = if (remaining > 0) remaining.toString() else stringResource(R.string.root_install_enable),
            confirmEnabled = remaining == 0,
            onConfirm = {
                if (remaining == 0) {
                    onConfirm()
                    onDismiss()
                }
            },
            dismissText = stringResource(R.string.root_install_cancel),
            onDismiss = onDismiss,
            danger = true,
            body = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f),
                    contentColor = CouiTheme.colorScheme.labelPrimary
                ) {
                    Text(
                        stringResource(R.string.root_install_warning_body),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.fillMaxWidth().heightIn(max = 260.dp)
                            .verticalScroll(rememberScrollState()).padding(14.dp)
                    )
                }
            }
        )
        return
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(36.dp),
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = MaterialTheme.shapes.small
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(
                            Icons.Rounded.WarningAmber,
                            null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    // 标题用常规文字色：整块红字压迫感太强，风险感交给下面的红色说明块
                    Text(
                        stringResource(R.string.root_install_warning_title),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(2.dp))
                    // 只有一行大标题太单薄，补一句引导，让用户先读说明再决定
                    Text(
                        stringResource(R.string.root_install_warning_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f)
            ) {
                Text(
                    stringResource(R.string.root_install_warning_body),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.fillMaxWidth().heightIn(max = 260.dp)
                        .verticalScroll(rememberScrollState()).padding(14.dp)
                )
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AppOutlinedButton(onClick = animateDismiss, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.root_install_cancel))
                }
                AppButton(
                    onClick = {
                        if (remaining == 0) {
                            onConfirm()
                            animateDismiss()
                        }
                    },
                    enabled = remaining == 0,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        if (remaining > 0) remaining.toString()
                        else stringResource(R.string.root_install_enable)
                    )
                }
            }
        }
    }
}

/** 强制深色模式开启前的二次确认：说明由内置 Dark Reader 提供，并提示兼容性 */
@Composable
private fun DarkReaderConfirmSheet(onConfirm: () -> Unit, onDismiss: () -> Unit) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    var remaining by remember { mutableIntStateOf(10) }
    val animateDismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    LaunchedEffect(Unit) {
        while (remaining > 0) {
            delay(1000)
            remaining -= 1
        }
    }
    if (LocalCouiStyle.current) {
        CouiAlertDialog(
            title = stringResource(R.string.dark_confirm_title),
            summary = stringResource(R.string.dark_confirm_subtitle),
            confirmText = if (remaining > 0) remaining.toString() else stringResource(R.string.dark_confirm_enable),
            confirmEnabled = remaining == 0,
            onConfirm = {
                if (remaining == 0) {
                    onConfirm()
                    onDismiss()
                }
            },
            dismissText = stringResource(R.string.dark_confirm_cancel),
            onDismiss = onDismiss,
            danger = true,
            body = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = CouiTheme.colorScheme.cardPressed,
                    contentColor = CouiTheme.colorScheme.labelPrimary
                ) {
                    Text(
                        stringResource(R.string.dark_confirm_body),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.fillMaxWidth().heightIn(max = 260.dp)
                            .verticalScroll(rememberScrollState()).padding(14.dp)
                    )
                }
            }
        )
        return
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // 直接用扩展图标本身，不加底色方块
                Image(
                    painter = painterResource(R.drawable.darkreader_icon),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        stringResource(R.string.dark_confirm_title),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        stringResource(R.string.dark_confirm_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Surface(
                modifier = Modifier.fillMaxWidth().weight(1f, fill = false),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Text(
                    stringResource(R.string.dark_confirm_body),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.fillMaxWidth().heightIn(max = 260.dp)
                        .verticalScroll(rememberScrollState()).padding(14.dp)
                )
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                AppOutlinedButton(onClick = animateDismiss, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.dark_confirm_cancel))
                }
                AppButton(
                    onClick = {
                        if (remaining == 0) {
                            onConfirm()
                            animateDismiss()
                        }
                    },
                    enabled = remaining == 0,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        if (remaining > 0) remaining.toString()
                        else stringResource(R.string.dark_confirm_enable)
                    )
                }
            }
        }
    }
}

/** Dark Reader 自己的设置页：独立成页，返回时释放会话 */
@Composable
private fun DarkReaderPageScreen(viewModel: BrowserViewModel, onBack: () -> Unit) {
    val session by viewModel.darkReaderSession.collectAsState()
    ExtensionPageScreen(
        session = session,
        title = stringResource(R.string.toolbox_darkreader),
        onBack = onBack
    )
}

/** uBlock Origin 仪表盘设置页：独立成页，返回时释放会话 */
@Composable
private fun AdBlockPageScreen(viewModel: BrowserViewModel, onBack: () -> Unit) {
    val session by viewModel.adBlockSession.collectAsState()
    ExtensionPageScreen(
        session = session,
        title = stringResource(R.string.ad_block_settings_title),
        onBack = onBack
    )
}

/** 扩展专属设置页通用容器（Dark Reader / uBlock Origin 共用） */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ExtensionPageScreen(session: GeckoSession?, title: String, onBack: () -> Unit) {
    val current = session
    AppScaffold(topBar = {
        AppTopAppBar(
            title = title,
            navigationIcon = {
                AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) }
            },
            actions = {
                AppIconButton(onClick = { runCatching { current?.reload() } }) {
                    AppIcon(Icons.Default.Refresh, stringResource(R.string.s112))
                }
            }
        )
    }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            if (current != null) {
                key(current) {
                    AndroidView(
                        factory = { GeckoView(it).apply { setSession(current) } },
                        modifier = Modifier.fillMaxSize(),
                        onRelease = { it.releaseSession() }
                    )
                }
            }
        }
    }
}

/** 设置页内的分组标题 */
@Composable
private fun SectionHeader(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 14.dp, top = 12.dp, bottom = 2.dp)
    )
}

/** 新版卡片底色：低对比渐变 + 主题色轻染色 */
@Composable
private fun expressiveCardBrush(selected: Boolean = false, accent: Boolean = false): Brush {
    val scheme = MaterialTheme.colorScheme
    if (LocalCouiStyle.current) {
        // COUI 卡片：官方浅色为纯白卡片，深色为 0x1AFFFFFF 叠在黑色页底上
        val color = when {
            accent -> scheme.errorContainer
            selected -> scheme.primary.copy(alpha = 0.14f)
            LocalAppDark.current -> Color(0x1AFFFFFF)
            else -> Color.White
        }
        return SolidColor(color)
    }
    return when {
        accent -> Brush.linearGradient(listOf(scheme.errorContainer, scheme.errorContainer.copy(alpha = 0.78f)))
        selected -> Brush.linearGradient(listOf(scheme.primaryContainer, scheme.primaryContainer.copy(alpha = 0.78f)))
        else -> Brush.linearGradient(listOf(scheme.surfaceContainerLow, scheme.surfaceContainerHigh, scheme.primary.copy(alpha = 0.10f)))
    }
}

private fun downloadDirectoryLabel(context: Context, settings: BrowserSettings): String = when {
    settings.downloadDirectoryMode == "external" && settings.externalDownloadDisplayPath.isBlank() -> context.getString(R.string.label_ext_dir_unset)
    settings.downloadDirectoryMode == "external" -> settings.externalDownloadDisplayPath
    else -> context.getString(R.string.label_internal_dir)
}

/**
 * 网站设置：把原「强制适配深色模式」（属于网页渲染）与
 * 「搜索引擎」「浏览器标识」合并到同一页。
 */
@Composable
private fun WebSiteSettingsScreen(
    settings: BrowserSettings,
    setForceDarkWeb: (Boolean) -> Unit,
    onSearchEngine: () -> Unit,
    onUserAgent: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var showDarkConfirm by remember { mutableStateOf(false) }
    if (showDarkConfirm) {
        DarkReaderConfirmSheet(
            onConfirm = { setForceDarkWeb(true) },
            onDismiss = { showDarkConfirm = false }
        )
    }
    SelectionScreen(stringResource(R.string.s207), onBack) {
        item { SectionHeader(stringResource(R.string.web_render_section)) }
        item {
            SwitchRow(
                stringResource(R.string.s206),
                stringResource(R.string.s348),
                settings.forceDarkWeb,
                onCheckedChange = { want ->
                    // 只在「从关到开」时弹确认；关闭直接生效
                    if (want && !settings.forceDarkWeb) showDarkConfirm = true else setForceDarkWeb(want)
                },
                leading = Icons.Rounded.DarkMode,
            )
        }
        item { SectionHeader(stringResource(R.string.s349)) }
        item { SettingsNavCard(stringResource(R.string.s213), searchEngineLabel(context, settings), Icons.Rounded.ManageSearch, onSearchEngine, colorIndex = 2) }
        item { SettingsNavCard(stringResource(R.string.s219), userAgentLabel(context, settings), Icons.Default.Computer, onUserAgent, colorIndex = 3) }
    }
}

/** 隐私（原 Cookie 设置）：Cookie 追踪 / 清除缓存与 Cookie / 退出时清除浏览器数据 */
@Composable
private fun CookieSettingsScreen(
    settings: BrowserSettings,
    setCookie: (Boolean) -> Unit,
    setClearOnExit: (Boolean, Boolean, Boolean, Boolean) -> Unit,
    onHttpsOnly: () -> Unit,
    onStorage: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var showExitOptions by remember { mutableStateOf(false) }
    var exitCookies by remember(settings.clearCookiesOnExit) { mutableStateOf(settings.clearCookiesOnExit) }
    var exitCache by remember(settings.clearCacheOnExit) { mutableStateOf(settings.clearCacheOnExit) }
    var exitHistory by remember(settings.clearHistoryOnExit) { mutableStateOf(settings.clearHistoryOnExit) }
    SelectionScreen(stringResource(R.string.s225), onBack) {
        item { SwitchRow(stringResource(R.string.s224), stringResource(R.string.s350), settings.cookiesEnabled, setCookie, leading = Icons.Rounded.Cookie) }
        item {
            SettingsNavCard("HTTPS-Only", httpsOnlySubtitle(context, settings), Icons.Rounded.Lock, onHttpsOnly, colorIndex = 5)
        }
        // 存储空间单独成页：原来这里直接弹一个「清除缓存」确认框，
        // 用户既看不到到底占了多少，也没法只清缓存而不动 Cookie
        item { SettingsNavCard(stringResource(R.string.s228), stringResource(R.string.s351), appDeleteIcon(), onStorage, colorIndex = 4) }
        item { SwitchRow(stringResource(R.string.s232), stringResource(R.string.s352), settings.clearOnExit, { showExitOptions = true }, leading = appDeleteIcon()) }
    }
    if (showExitOptions) {
        AppDialog(
            onDismissRequest = { showExitOptions = false },
            icon = Icons.Rounded.Cookie,
            title = { Text(stringResource(R.string.s232)) },
            text = {
                Column {
                    CheckRow(stringResource(R.string.s355), exitCookies) { exitCookies = it }
                    CheckRow(stringResource(R.string.s356), exitCache) { exitCache = it }
                    CheckRow(stringResource(R.string.s058), exitHistory) { exitHistory = it }
                }
            },
            confirmButton = {
                AppTextButton(onClick = {
                    setClearOnExit(exitCookies || exitCache || exitHistory, exitCookies, exitCache, exitHistory)
                    showExitOptions = false
                }) { Text(stringResource(R.string.s127)) }
            },
            dismissButton = { dismiss -> AppTextButton(onClick = dismiss) { Text(stringResource(R.string.s071)) } }
        )
    }
}

/** 扫描态的最短展示时长：保证用户能看清「在扫什么」，不影响统计结果的真实性 */
private const val MinScanDisplayMillis = 1600L
/** 扫描进度条每推进一段的动画时长：三段合计约 1.35 秒，配合最短展示时长约 1.6 秒 */
private const val ScanStageMillis = 450

/** 一次存储统计的结果：各目录实际占用与设备容量，单位均为字节 */
private data class StorageStats(
    val cache: Long,
    val downloads: Long,
    val appData: Long,
    val deviceTotal: Long,
    val deviceFree: Long
) {
    /** 应用自身占用：缓存 + 下载文件 + 其余应用数据 */
    val appUsed: Long get() = cache + downloads + appData
}

/** 递归统计目录占用；目录不存在时返回 0 */
private fun File.sizeRecursively(): Long =
    if (!exists()) 0L else walkTopDown().filter { it.isFile }.sumOf { it.length() }

private fun formatSize(context: android.content.Context, bytes: Long): String =
    android.text.format.Formatter.formatFileSize(context, bytes)

/**
 * 存储空间页。
 *
 * 打开后先做一次真实扫描：缓存、下载、其余数据三段分别统计，进度按段推进。
 * 扫描期间不渲染清理按钮，扫完才出现，避免数字还没出来就让人去点。
 * 所有数字都读自文件系统本身，清理后重新扫描，不做「假装清了」的乐观更新。
 */
@Composable
private fun StorageScreen(
    clearCache: (includeBrowserData: Boolean, onComplete: (StorageCleanupResult) -> Unit) -> Unit,
    clearDownloads: (onComplete: (StorageCleanupResult) -> Unit) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var stats by remember { mutableStateOf<StorageStats?>(null) }
    var scanning by remember { mutableStateOf(true) }
    var step by remember { mutableStateOf(0) }
    var showClearConfirmation by remember { mutableStateOf(false) }
    val appContext = context.applicationContext
    fun showCleanupResult(success: Boolean, successMessage: Int) {
        val message = context.getString(if (success) successMessage else R.string.clear_data_failed)
        Toast.makeText(appContext, message, Toast.LENGTH_SHORT).show()
    }

    // 进度条用 Animatable 平滑推进：三段扫描本身几十毫秒就结束，
    // 直接把 0 → 1/3 → 2/3 → 1 赋值会让进度条一格一格跳，看起来像卡住。
    val progressAnim = remember { Animatable(0f) }

    // 真实扫描：缓存、下载、其余数据三段分别统计，每段结束才推进进度。
    // 数字都读自文件系统本身，进度条只是把真实进度平滑地画出来。
    val refresh: () -> Unit = {
        scope.launch {
            scanning = true
            stats = null
            step = 0
            progressAnim.snapTo(0f)
            val startedAt = SystemClock.elapsedRealtime()
            val cache = withContext(Dispatchers.IO) { context.cacheDir.sizeRecursively() }
            step = 1
            progressAnim.animateTo(1f / 3f, tween(ScanStageMillis, easing = FastOutSlowInEasing))
            val downloads = withContext(Dispatchers.IO) { File(context.filesDir, "downloads").sizeRecursively() }
            step = 2
            progressAnim.animateTo(2f / 3f, tween(ScanStageMillis, easing = FastOutSlowInEasing))
            val appData = withContext(Dispatchers.IO) {
                val databases = context.getDatabasePath("zexbrowse.db").parentFile?.sizeRecursively() ?: 0L
                (context.filesDir.sizeRecursively() - downloads).coerceAtLeast(0L) + databases
            }
            step = 3
            progressAnim.animateTo(1f, tween(ScanStageMillis, easing = FastOutSlowInEasing))
            val stat = runCatching { android.os.StatFs(context.filesDir.absolutePath) }.getOrNull()
            // 三段动画已经把时间撑起来了，这里只兜住极小数据集的情况
            val elapsed = SystemClock.elapsedRealtime() - startedAt
            if (elapsed < MinScanDisplayMillis) delay(MinScanDisplayMillis - elapsed)
            stats = StorageStats(
                cache = cache,
                downloads = downloads,
                appData = appData,
                deviceTotal = stat?.totalBytes ?: 0L,
                deviceFree = stat?.availableBytes ?: 0L
            )
            scanning = false
        }
    }
    // 只在进入页面时扫一次：清理之后不再自动重扫，避免数字跳来跳去；
    // 想看新数字重新进这个页面即可。
    LaunchedEffect(Unit) { refresh() }

    AppScaffold(topBar = {
        AppTopAppBar(
            title = stringResource(R.string.s228),
            navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }
        )
    }) { padding ->
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(padding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val current = stats
            if (scanning || current == null) {
                // 扫描期间只留这一张卡：数字还没出来，先给进度与当前阶段，
                // 两个清理按钮在这段时间整体不渲染，避免点了却在扫半截
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                ) {
                    Column(Modifier.fillMaxWidth().padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                modifier = Modifier.size(44.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    AppIcon(Icons.Default.Storage, null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                                }
                            }
                            Spacer(Modifier.width(14.dp))
                            Column(Modifier.weight(1f)) {
                                Text(
                                    stringResource(R.string.storage_scan_title),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    stringResource(
                                        when (step) {
                                            0 -> R.string.storage_scan_cache
                                            1 -> R.string.storage_scan_downloads
                                            2 -> R.string.storage_scan_data
                                            else -> R.string.storage_scan_finishing
                                        }
                                    ),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(Modifier.height(18.dp))
                        if (LocalCouiStyle.current) {
                            AppProgressBar(progress = progressAnim.value, modifier = Modifier.fillMaxWidth())
                        } else {
                            LinearProgressIndicator(
                                progress = { progressAnim.value.coerceIn(0f, 1f) },
                                modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape)
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "${(progressAnim.value * 100).toInt()}%",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                // 总览卡：一个数字回答「占了多少」，下面小字给比例与设备容量
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                ) {
                    Column(Modifier.fillMaxWidth().padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                modifier = Modifier.size(44.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    AppIcon(Icons.Default.Storage, null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                                }
                            }
                            Spacer(Modifier.width(14.dp))
                            Text(stringResource(R.string.storage_app_used), style = MaterialTheme.typography.titleSmall)
                        }
                        Spacer(Modifier.height(16.dp))
                        Text(
                            formatSize(context, current.appUsed),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            if (current.deviceTotal <= 0L) {
                                stringResource(R.string.storage_scanning)
                            } else {
                                stringResource(R.string.storage_ratio, formatPercent(current.appUsed, current.deviceTotal))
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (current.deviceTotal > 0L) {
                            Spacer(Modifier.height(12.dp))
                            if (LocalCouiStyle.current) {
                                AppProgressBar(progress = current.appUsed.toFloat() / current.deviceTotal, modifier = Modifier.fillMaxWidth())
                            } else {
                                LinearProgressIndicator(
                                    progress = { (current.appUsed.toFloat() / current.deviceTotal).coerceIn(0f, 1f) },
                                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape)
                                )
                            }
                            Spacer(Modifier.height(10.dp))
                            Text(
                                stringResource(
                                    R.string.storage_device,
                                    formatSize(context, current.deviceTotal),
                                    formatSize(context, current.deviceFree)
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                // 明细卡：每行带一个彩色图标块，比三行纯文字更容易分辨
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
                ) {
                    Column(Modifier.fillMaxWidth()) {
                        Text(
                            stringResource(R.string.storage_breakdown),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(start = 16.dp, top = 14.dp, bottom = 6.dp)
                        )
                        StorageRow(
                            label = stringResource(R.string.storage_cache),
                            value = formatSize(context, current.cache),
                            icon = Icons.Rounded.Folder,
                            container = MaterialTheme.colorScheme.tertiaryContainer,
                            content = MaterialTheme.colorScheme.onTertiaryContainer,
                            onClear = {
                                clearCache(false) { result ->
                                    result.remainingBytes?.let { bytes -> stats = stats?.copy(cache = bytes) }
                                    showCleanupResult(result.success, R.string.storage_cleared)
                                }
                            }
                        )
                        if (!LocalCouiStyle.current) HorizontalDivider(modifier = Modifier.padding(start = 68.dp, end = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        StorageRow(
                            label = stringResource(R.string.storage_downloads),
                            value = formatSize(context, current.downloads),
                            icon = Icons.Default.Download,
                            container = MaterialTheme.colorScheme.primaryContainer,
                            content = MaterialTheme.colorScheme.onPrimaryContainer,
                            onClear = {
                                clearDownloads { result ->
                                    result.remainingBytes?.let { bytes -> stats = stats?.copy(downloads = bytes) }
                                    showCleanupResult(result.success, R.string.s050)
                                }
                            }
                        )
                        if (!LocalCouiStyle.current) HorizontalDivider(modifier = Modifier.padding(start = 68.dp, end = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                        StorageRow(
                            label = stringResource(R.string.storage_other_data),
                            value = formatSize(context, current.appData),
                            icon = Icons.Default.Storage,
                            container = MaterialTheme.colorScheme.secondaryContainer,
                            content = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Spacer(Modifier.height(6.dp))
                    }
                }
                // 其他数据是什么：说明放在卡片下方，不挤占明细行的空间
                Text(
                    stringResource(R.string.storage_other_desc),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Spacer(Modifier.height(4.dp))
                AppButton(
                    onClick = { showClearConfirmation = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AppIcon(appDeleteIcon(), null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.storage_clear_all))
                }
            }
        }
    }

    if (showClearConfirmation) {
        ConfirmDialog(stringResource(R.string.s353), stringResource(R.string.s354), {
            showClearConfirmation = false
            clearCache(true) { result ->
                result.remainingBytes?.let { bytes -> stats = stats?.copy(cache = bytes) }
                showCleanupResult(result.success, R.string.s050)
            }
        }, { showClearConfirmation = false })
    }
}

/** 明细行：彩色图标块 + 名称 +（可选）清理按钮 + 大小 */
@Composable
private fun StorageRow(
    label: String,
    value: String?,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    container: androidx.compose.ui.graphics.Color,
    content: androidx.compose.ui.graphics.Color,
    onClear: (() -> Unit)? = null
) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(36.dp),
            color = container,
            shape = MaterialTheme.shapes.small
        ) {
            Box(contentAlignment = Alignment.Center) {
                AppIcon(icon, null, tint = content, modifier = Modifier.size(18.dp))
            }
        }
        Spacer(Modifier.width(12.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        // 清理按钮贴着名称放，比挪到最右侧更容易和「清哪一项」对上
        if (onClear != null) {
            AppIconButton(onClick = onClear, modifier = Modifier.size(32.dp)) {
                AppIcon(
                    appDeleteIcon(),
                    stringResource(R.string.storage_clear_action, label),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Text(
            value ?: stringResource(R.string.storage_scanning),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/** 占比文案：极小时不显示成 0%，避免让人以为没占空间 */
private fun formatPercent(part: Long, total: Long): String {
    if (total <= 0L) return "0%"
    val percent = part.toDouble() / total * 100
    return when {
        percent <= 0.0 -> "0%"
        percent < 0.1 -> "<0.1%"
        percent < 10 -> String.format(java.util.Locale.US, "%.1f%%", percent)
        else -> String.format(java.util.Locale.US, "%.0f%%", percent)
    }
}

/**
 * HTTPS-Only 设置页：开关 + 生效范围两个单选。
 * 开启后自动尝试以 HTTPS 加密协议连接网站，降低明文传输与降级攻击风险。
 */
@Composable
private fun HttpsOnlyScreen(
    settings: BrowserSettings,
    onToggle: (Boolean) -> Unit,
    onSelectMode: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val coui = LocalCouiStyle.current
    SelectionScreen("HTTPS-Only", onBack) {
        item {
            SwitchRow(
                title = stringResource(R.string.s357),
                subtitle = httpsOnlySubtitle(context, settings),
                checked = settings.httpsOnlyEnabled,
                onCheckedChange = onToggle,
                leading = Icons.Rounded.Lock
            )
        }
        if (!coui) item { HorizontalDivider() }
        item {
            SecurityModeOption(
                title = stringResource(R.string.s358),
                summary = stringResource(R.string.s359),
                detail = stringResource(R.string.s360),
                selected = settings.httpsOnlyMode == "all",
                enabled = settings.httpsOnlyEnabled,
                onClick = { onSelectMode("all") }
            )
        }
        item {
            SecurityModeOption(
                title = stringResource(R.string.s361),
                summary = stringResource(R.string.s362),
                detail = stringResource(R.string.s363),
                selected = settings.httpsOnlyMode == "private",
                enabled = settings.httpsOnlyEnabled,
                onClick = { onSelectMode("private") }
            )
        }
        item {
            SettingsInfoCard(
                title = stringResource(R.string.s364),
                subtitle = stringResource(R.string.s365),
                icon = Icons.Rounded.Policy,
                colorIndex = 2
            )
        }
    }
}

/** HTTPS-Only 入口副标题：关闭时显示「已关闭」，开启时提示生效范围 */
private fun httpsOnlySubtitle(context: Context, settings: BrowserSettings): String = when {
    !settings.httpsOnlyEnabled -> context.getString(R.string.https_off)
    settings.httpsOnlyMode == "private" -> context.getString(R.string.https_private)
    else -> context.getString(R.string.https_all)
}

/**
 * 安全防护设置页：选择防护模式，并说明各模式差异。
 */
@Composable
private fun SecuritySettingsScreen(
    settings: BrowserSettings,
    onSelectMode: (String) -> Unit,
    onBack: () -> Unit
) {
    AppScaffold(topBar = {
        AppTopAppBar(
            title = stringResource(R.string.s240),
            navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }
        )
    }) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item {
                SettingsInfoCard(
                    title = stringResource(R.string.s369),
                    subtitle = stringResource(R.string.s370),
                    icon = Icons.Rounded.GppGood,
                    colorIndex = 0
                )
            }
            item { SecurityModeOption(stringResource(R.string.s371), stringResource(R.string.s372), stringResource(R.string.s373), settings.securityMode == "enhanced") { onSelectMode("enhanced") } }
            item { SecurityModeOption(stringResource(R.string.s374), stringResource(R.string.s375), stringResource(R.string.s376), settings.securityMode == "standard") { onSelectMode("standard") } }
            item { SecurityModeOption(stringResource(R.string.s377), stringResource(R.string.s378), stringResource(R.string.s379), settings.securityMode == "basic") { onSelectMode("basic") } }
            item {
                SettingsInfoCard(
                    title = stringResource(R.string.s380),
                    subtitle = stringResource(R.string.s381),
                    icon = Icons.Rounded.Policy,
                    colorIndex = 1
                )
            }
        }
    }
}

/** 广告拦截入口副标题 */
private fun adBlockSubtitle(context: Context, settings: BrowserSettings): String =
    context.getString(if (settings.adBlockEnabled) R.string.ad_block_on else R.string.ad_block_off)

/**
 * 广告拦截设置页。
 *
 * 版式：顶部一张主状态卡（大号拦截次数 + 开关），下面「广告拦截设置」入口与说明卡。
 * 拦截次数是用户最关心的「到底有没有用」的直接证据，因此单独做成大卡片，
 * 而不是混在一行设置项里。
 *
 * 开启后由 GeckoView 原生跟踪保护在请求层拦截，同时启用内置 uBlock Origin 扩展
 * 负责广告/追踪请求拦截与页面元素隐藏；「广告拦截设置」可进入 uBlock Origin 仪表盘。
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun AdBlockScreen(
    settings: BrowserSettings,
    setAdBlock: (Boolean) -> Unit,
    blockedCount: Result<Long>?,
    onRetryCount: () -> Unit,
    onOpenSettings: () -> Unit,
    onBack: () -> Unit
) {
    val enabled = settings.adBlockEnabled
    // 开启时用主色强调，关闭时用中性容器色，避免"关了还一片高亮"的误导
    val statsContainer = if (enabled) MaterialTheme.colorScheme.primaryContainer
        else MaterialTheme.colorScheme.surfaceContainerHigh
    val statsContent = if (enabled) MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.onSurfaceVariant
    val countText = blockedCount?.getOrNull()?.toString() ?: "--"

    if (LocalCouiStyle.current) {
        val countTitle = when {
            blockedCount == null -> stringResource(R.string.ad_block_count_loading)
            blockedCount.isFailure -> stringResource(R.string.ad_block_count_error)
            else -> stringResource(R.string.ad_block_count_value, countText)
        }
        val countSummary = when {
            blockedCount?.isFailure == true -> stringResource(R.string.s437)
            enabled -> stringResource(R.string.ad_block_count_hint)
            else -> stringResource(R.string.ad_block_count_hint_off)
        }
        SelectionScreen(stringResource(R.string.ad_block_title), onBack) {
            item {
                CouiCard(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp)) {
                    CouiCardListGroup {
                        item {
                            CouiSwitchPreference(
                                title = stringResource(R.string.ad_block_switch_title),
                                summary = stringResource(if (enabled) R.string.ad_block_on else R.string.ad_block_off),
                                checked = enabled,
                                onCheckedChange = setAdBlock,
                                startAction = {
                                    AppIcon(
                                        if (enabled) Icons.Rounded.GppGood else Icons.Rounded.GppBad,
                                        null,
                                        tint = couiOptionColor("adblock_switch"),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            )
                        }
                        item {
                            CouiBasicComponent(
                                title = countTitle,
                                summary = countSummary,
                                onClick = if (blockedCount?.isFailure == true) onRetryCount else null,
                                startAction = {
                                    AppIcon(
                                        Icons.Rounded.VerifiedUser,
                                        null,
                                        tint = couiOptionColor("adblock_count"),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            )
                        }
                    }
                }
            }
            item {
                CouiCard(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp)) {
                    CouiCardListGroup {
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.ad_block_settings_title),
                                summary = stringResource(R.string.ad_block_settings_summary),
                                onClick = onOpenSettings,
                                startAction = {
                                    AppIcon(
                                        Icons.Default.Settings,
                                        null,
                                        tint = couiOptionColor("adblock_settings"),
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            )
                        }
                    }
                }
            }
            item {
                CouiCard(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp)) {
                    CouiCardListGroup {
                        item {
                            CouiBasicComponent(
                                title = stringResource(R.string.ad_block_switch_title),
                                summary = stringResource(R.string.ad_block_switch_sub),
                                startAction = {
                                    AppIcon(Icons.Rounded.VerifiedUser, null, tint = couiOptionColor("adblock_info"), modifier = Modifier.size(24.dp))
                                }
                            )
                        }
                        item {
                            CouiBasicComponent(
                                title = stringResource(R.string.s364),
                                summary = stringResource(R.string.ad_block_how_it_works),
                                startAction = {
                                    AppIcon(Icons.Rounded.Policy, null, tint = couiOptionColor("adblock_how"), modifier = Modifier.size(24.dp))
                                }
                            )
                        }
                        item {
                            CouiBasicComponent(
                                title = stringResource(R.string.ad_block_tip_title),
                                summary = stringResource(R.string.ad_block_tip),
                                startAction = {
                                    AppIcon(Icons.Rounded.Info, null, tint = couiOptionColor("adblock_tip"), modifier = Modifier.size(24.dp))
                                }
                            )
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(12.dp)) }
        }
        return
    }

    SelectionScreen(stringResource(R.string.ad_block_title), onBack) {
        // 主状态卡：拦截次数 + 开关
        item {
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(containerColor = statsContainer, contentColor = statsContent)
            ) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AppIcon(
                            if (enabled) Icons.Rounded.GppGood else Icons.Rounded.GppBad,
                            null,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            stringResource(R.string.ad_block_switch_title),
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.weight(1f))
                        AppSwitch(checked = enabled, onCheckedChange = setAdBlock)
                    }
                    Spacer(Modifier.height(18.dp))
                    // 大号计数：允许换行，窄屏或大字体下仍能读到完整数值
                    Text(
                        text = countText,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        // 查询失败与加载中分别显示状态，只有成功时显示计数单位
                        stringResource(
                            when {
                                blockedCount == null -> R.string.ad_block_count_loading
                                blockedCount.isFailure -> R.string.ad_block_count_error
                                else -> R.string.ad_block_count_unit
                            }
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = statsContent.copy(alpha = 0.8f)
                    )
                    if (blockedCount?.isFailure == true) {
                        AppTextButton(onClick = onRetryCount) {
                            Text(stringResource(R.string.s437))
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(
                            if (enabled) R.string.ad_block_count_hint else R.string.ad_block_count_hint_off
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = statsContent.copy(alpha = 0.72f)
                    )
                }
            }
        }
        // 广告拦截设置入口：打开 uBlock Origin 仪表盘
        item {
            Card(
                onClick = onOpenSettings,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            AppIcon(Icons.Default.Settings, null, modifier = Modifier.size(20.dp))
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.ad_block_settings_title), style = MaterialTheme.typography.titleSmall)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            stringResource(R.string.ad_block_settings_summary),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                    AppIcon(
                        Icons.Default.KeyboardArrowRight,
                        null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
        // 说明卡片
        item {
            AdBlockInfoCard(
                icon = Icons.Rounded.VerifiedUser,
                title = stringResource(R.string.ad_block_switch_title),
                body = stringResource(R.string.ad_block_switch_sub),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }
        item {
            AdBlockInfoCard(
                icon = Icons.Rounded.Policy,
                title = stringResource(R.string.s364),
                body = stringResource(R.string.ad_block_how_it_works),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }
        item {
            AdBlockInfoCard(
                icon = Icons.Rounded.Info,
                title = stringResource(R.string.ad_block_tip_title),
                body = stringResource(R.string.ad_block_tip),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }
        // 底部留白，最后一张卡片不贴屏幕底边
        item { Spacer(Modifier.height(12.dp)) }
    }
}

/** 广告拦截页的说明卡片：图标在左，标题与正文在右 */
@Composable
private fun AdBlockInfoCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    body: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        Row(Modifier.fillMaxWidth().padding(16.dp)) {
            Surface(
                modifier = Modifier.size(36.dp),
                color = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                shape = MaterialTheme.shapes.medium
            ) {
                Box(contentAlignment = Alignment.Center) {
                    AppIcon(icon, null, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(4.dp))
                Text(
                    body,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * 通知设置页。
 *
 * 目前只有一项「实时通知」。它不存在本地开关：
 * 能否升格为流体云 / 灵动岛 / 实时活动完全由系统掌控，
 * 所以这里做的是「实时查询 + 跳转系统设置」，而不是伪造一个开关。
 * 这样用户在系统里改完回来，这里的状态也是真的。
 */
@Composable
private fun NotificationSettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var notificationsEnabled by remember { mutableStateOf(PromotedNotification.areNotificationsEnabled(context)) }
    var promotedEnabled by remember { mutableStateOf(PromotedNotification.isEnabled(context)) }
    val supported = PromotedNotification.isSupported()

    // 回到本页时重新读取：用户可能刚在系统设置里改过开关
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                notificationsEnabled = PromotedNotification.areNotificationsEnabled(context)
                promotedEnabled = PromotedNotification.isEnabled(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    SelectionScreen(stringResource(R.string.notification_title), onBack) {
        item {
            // 状态色：开启用主色、异常用错误色、不支持/未开启用中性色。
            // 用颜色区分状态，比一行灰字副标题更一目了然
            val statusActive = supported && notificationsEnabled && promotedEnabled
            val statusWarn = supported && !notificationsEnabled
            val coui = LocalCouiStyle.current
            val stateColor = if (coui) {
                val c = CouiTheme.colorScheme
                when {
                    statusWarn -> c.error
                    statusActive -> c.onPrimary
                    else -> c.labelSecondary
                }
            } else {
                when {
                    statusWarn -> MaterialTheme.colorScheme.error
                    statusActive -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
            }
            val stateContainer = if (coui) {
                val c = CouiTheme.colorScheme
                when {
                    statusWarn -> c.errorTextBg
                    statusActive -> c.primary
                    else -> c.cardPressed
                }
            } else {
                when {
                    statusWarn -> MaterialTheme.colorScheme.errorContainer
                    statusActive -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surfaceContainerHighest
                }
            }
            val stateText = when {
                !supported -> stringResource(R.string.notification_unsupported)
                !notificationsEnabled -> stringResource(R.string.notification_blocked)
                promotedEnabled -> stringResource(R.string.notification_on)
                else -> stringResource(R.string.notification_off)
            }
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
            ) {
                Column(Modifier.fillMaxWidth().padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            modifier = Modifier.size(44.dp),
                            color = stateContainer,
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                AppIcon(
                                    if (statusActive) Icons.Rounded.NotificationsActive else Icons.Rounded.Notifications,
                                    null,
                                    tint = stateColor,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                stringResource(R.string.notification_live_title),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(4.dp))
                            // 状态徒标：开启/关闭一目了然，不依赖读完一整句描述
                            Surface(
                                color = stateContainer,
                                shape = MaterialTheme.shapes.small
                            ) {
                                Text(
                                    stateText,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = stateColor,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                    if (supported) {
                        Spacer(Modifier.height(14.dp))
                        // 已开启也保留入口：用户可能想关掉，不替系统做决定
                        AppButton(
                            onClick = { PromotedNotification.openSettings(context) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                stringResource(
                                    if (promotedEnabled) R.string.notification_manage else R.string.notification_enable
                                )
                            )
                        }
                    }
                }
            }
        }
        if (supported && !notificationsEnabled) {
            item {
                SettingsInfoCard(
                    title = stringResource(R.string.notification_need_permission_title),
                    subtitle = stringResource(R.string.notification_need_permission_body),
                    icon = Icons.Rounded.Block,
                    colorIndex = 1
                )
            }
        }
        item {
            SettingsInfoCard(
                title = stringResource(R.string.s364),
                subtitle = stringResource(R.string.notification_how_it_works),
                icon = Icons.Rounded.GppGood,
                colorIndex = 2
            )
        }
        item {
            SettingsInfoCard(
                title = stringResource(R.string.notification_tip_title),
                subtitle = stringResource(R.string.notification_tip),
                icon = Icons.Rounded.Policy,
                colorIndex = 3
            )
        }
    }
}

/** 一个防护模式选项：整行可点，选中态用勾选图标与主色标出 */
@Composable
private fun SecurityModeOption(
    title: String,
    summary: String,
    detail: String,
    selected: Boolean,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val contentColor = when {
        !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
        selected -> MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.onSurface
    }
    val cardBrush = if (enabled) expressiveCardBrush(selected = selected) else {
        Brush.linearGradient(listOf(MaterialTheme.colorScheme.surfaceContainerHigh, MaterialTheme.colorScheme.surfaceContainerHigh))
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 3.dp)
            // Card 没有 enabled 参数（不同 M3 版本签名不一），
            // 禁用态改用 clickable 的 enabled 控制，不依赖卡片自身是否支持
            .clickable(enabled = enabled, onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent,
            contentColor = contentColor
        )
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush).padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppIcon(
                if (selected) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                contentDescription = if (selected) stringResource(R.string.s382) else null,
                tint = when {
                    !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
                    selected -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier.size(20.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(2.dp))
                Text(summary, style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(2.dp))
                Text(
                    detail,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/** 网页权限管理：剪贴板 / 跳转至外部 APP / 麦克风 */
@Composable
private fun WebPermissionsScreen(
    settings: BrowserSettings,
    onClipboard: () -> Unit,
    onExternalApp: () -> Unit,
    onMic: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    SelectionScreen(stringResource(R.string.s250), onBack) {
        item { SettingsNavCard(stringResource(R.string.s249), clipboardPolicyLabel(context, settings.clipboardReadPolicy), Icons.Rounded.ContentPaste, onClipboard, colorIndex = 0) }
        item { SettingsNavCard(stringResource(R.string.s053), policyLabel(context, settings.externalAppPolicy), Icons.Default.OpenInNew, onExternalApp, colorIndex = 1) }
        item { SettingsNavCard(stringResource(R.string.s259), policyLabel(context, settings.micPolicy), Icons.Rounded.Mic, onMic, colorIndex = 2) }
        item { Text(stringResource(R.string.s383), style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) }
    }
}

private fun policyLabel(context: Context, policy: String) = when (policy) {
    "allow" -> context.getString(R.string.policy_allow)
    "deny" -> context.getString(R.string.policy_deny)
    else -> context.getString(R.string.policy_ask)
}

private fun clipboardPolicyLabel(context: Context, policy: String) = when (policy) {
    "allow" -> context.getString(R.string.policy_allow)
    "deny" -> context.getString(R.string.policy_deny)
    else -> context.getString(R.string.policy_ask)
}

private fun siteHost(uri: String): String = runCatching { java.net.URI(uri).host }.getOrNull()?.takeIf { it.isNotBlank() } ?: uri

/**
 * 把用户选中的 content:// URI 复制到应用缓存下的真实文件，返回 file:// URI。
 *
 * 为什么必须这么做：GeckoView 的 `FilePrompt.confirm` 内部 `getFile()` 只接受两种 URI：
 * 1. `file://` 路径；
 * 2. 带 "_data" 列（绝对路径）的 content://。
 * 而 `ActivityResultContracts.OpenDocument()` 返回的是 SAF 文档 URI
 * （如 content://com.android.externalstorage.documents/...），这类 URI 没有 _data 列，
 * `getFile()` 直接返回 null → 网页收到空文件路径，表现为“选了文件但上传不上去、也没有 MIME”。
 *
 * 复制到本地后转 file:// 回传，绕开这个限制；同时保留原名与扩展名，
 * 便于 Gecko 根据扩展名推断 MIME 类型。
 */
private fun copyUriToCacheForUpload(context: Context, uri: Uri): Uri? = runCatching {
    // 1) 读取真实文件名（含扩展名），用于 Gecko 推断 MIME
    var fileName = "upload_${System.currentTimeMillis()}"
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) {
            val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (idx >= 0) cursor.getString(idx)?.takeIf { it.isNotBlank() }?.let { fileName = it }
        }
    }
    // 去掉非法路径字符，避免创建文件失败
    val safeName = fileName.replace(Regex("[\\\\/:*?\"<>|]"), "_").ifBlank { "upload" }
    val dir = File(context.cacheDir, "web-uploads").apply { if (!exists()) mkdirs() }
    // 顺手清理一天前的旧上传文件，避免缓存无限增长（网页可能在提交时才读，所以不能立即删）
    val cutoff = System.currentTimeMillis() - 24L * 60 * 60 * 1000
    dir.listFiles()?.forEach { if (it.lastModified() < cutoff) runCatching { it.delete() } }
    val target = File(dir, "${System.currentTimeMillis()}_$safeName")
    // 3) 打开输入流写入真实文件
    context.contentResolver.openInputStream(uri)?.use { input ->
        target.outputStream().use { output -> input.copyTo(output) }
    } ?: return null
    if (!target.exists() || target.length() <= 0L) { target.delete(); return null }
    Uri.fromFile(target)
}.getOrNull()


private fun hasRecordAudioPermission(context: Context): Boolean =
    androidx.core.content.ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == android.content.pm.PackageManager.PERMISSION_GRANTED

/**
 * 撤销系统录音授权，使 Android 设置同步为「不允许」。
 * 系统会在合适时机异步执行撤销，届时应用进程会被结束。
 */
private fun revokeRecordAudioPermission(context: Context) {
    if (hasRecordAudioPermission(context)) {
        runCatching { context.revokeSelfPermissionOnKill(Manifest.permission.RECORD_AUDIO) }
    }
}

/**
 * 麦克风权限设置页。
 *
 * 三档策略直接作用于网页请求；同时把授权状态同步到系统：选「始终允许」时申请一次系统录音权限，
 * 选「始终拒绝」时撤销已授予的系统录音权限。
 */
@Composable
private fun MicPermissionScreen(
    settings: BrowserSettings,
    onSelect: (String) -> Unit,
    onClear: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    // 用户可能去系统设置里改动授权，回到本页时重新读取
    var osGranted by remember { mutableStateOf(hasRecordAudioPermission(context)) }
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event -> if (event == Lifecycle.Event.ON_RESUME) osGranted = hasRecordAudioPermission(context) }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    SelectionScreen(stringResource(R.string.s259), onBack) {
        item { ChoiceItem(stringResource(R.string.s338), settings.micPolicy == "ask") { onSelect("ask") } }
        item { ChoiceItem(stringResource(R.string.s047), settings.micPolicy == "allow") { onSelect("allow") } }
        item { ChoiceItem(stringResource(R.string.s056), settings.micPolicy == "deny") { onSelect("deny") } }
        item { Text(stringResource(R.string.s384), style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) }
        item { Spacer(Modifier.height(8.dp)) }
        item {
            val (micBg, micFg) = cardIconColors(LocalVibrantTheme.current, 0)
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(36.dp),
                        color = micBg,
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            AppIcon(Icons.Rounded.Mic, null, tint = micFg, modifier = Modifier.size(20.dp))
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.s385), style = MaterialTheme.typography.titleSmall)
                        Spacer(Modifier.height(2.dp))
                        Text(
                            stringResource(if (osGranted) R.string.s386 else R.string.s387),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    AppTextButton(onClick = {
                        runCatching { context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
                            .onFailure { Toast.makeText(context, context.getString(R.string.s388), Toast.LENGTH_SHORT).show() }
                    }) { Text(stringResource(R.string.s389)) }
                }
            }
        }
        item { Spacer(Modifier.height(8.dp)) }
        item { AppOutlinedButton(onClick = onClear, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) { Text(stringResource(R.string.s340)) } }
    }
}

@Composable
private fun SelectionScreen(
    title: String,
    onBack: () -> Unit,
    actions: @Composable RowScope.() -> Unit = {},
    content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit
) {
    AppScaffold(topBar = { AppTopAppBar(title = title, navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }, actions = actions) }) { padding -> LazyColumn(Modifier.fillMaxSize(), contentPadding = padding, content = content) }
}

@Composable
private fun ChoiceItem(title: String, selected: Boolean, onClick: () -> Unit) {
    if (LocalCouiStyle.current) {
        CouiPreferenceCard() {
            CouiBasicComponent(
                title = title,
                selected = selected,
                onClick = onClick,
                endIcon = if (selected) {
                    { AppIcon(Icons.Default.Check, null) }
                } else null
            )
        }
        return
    }
    // 卡片式单选：此前是裸 ListItem，在一堆卡片页面里显得扁平。
    // 选中时用 primaryContainer 强调，未选中用 surfaceContainerHigh，
    // 右侧勾只在选中时出现，减少视觉噪音
    val content = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.onSurface
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 3.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent, contentColor = content)
    ) {
        Row(
            Modifier.fillMaxWidth().background(expressiveCardBrush(selected = selected)).padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )
            if (selected) {
                Box(
                    modifier = Modifier.size(22.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(Icons.Default.Check, null, modifier = Modifier.size(14.dp))
                }
            }
        }
    }
}

/**
 * 语言选择：从底部向上弹出的底部面板。
 *
 * 之前是整页跳转，选择一次要点进再退出，路径长。
 * 改成底部弹窗后：面板按内容自适应高度（不占满屏）、顶部有可拖拽的小横条、
 * 上两角为圆角，点遮罩可收起——与系统及主流 App 的选择器一致。
 * 选项本身也改成卡片 + 图标，选中态有勾。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LanguageSheet(
    language: String,
    setLanguage: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    // 先播收回动画再回调上关：否则面板会瞬间从组合中消失，看不到收起过程
    val scope = rememberCoroutineScope()
    val animateDismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    val options = listOf(
        Triple(AppLocale.SYSTEM, stringResource(R.string.settings_language_follow_system), Icons.Rounded.Language),
        Triple(AppLocale.ZH_CN, stringResource(R.string.settings_language_zh_cn), Icons.Rounded.Language),
        Triple(AppLocale.ZH_TW, stringResource(R.string.settings_language_zh_tw), Icons.Rounded.Language),
        Triple(AppLocale.EN, stringResource(R.string.settings_language_en), Icons.Rounded.Language)
    )

    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        // 只圆角上两角：面板从底边升起、底边贴屏幕，底部不需要圆角
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        // 拖拽手柄（小横条）：告诉用户面板可以下拉关闭
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                stringResource(R.string.s173),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 4.dp, bottom = 4.dp)
            )
            options.forEach { (value, label, icon) ->
                LanguageCard(
                    label = label,
                    icon = icon,
                    selected = language == value,
                    onClick = { setLanguage(value); animateDismiss() }
                )
            }
            Spacer(Modifier.height(4.dp))
            Text(
                stringResource(R.string.s390),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 4.dp)
            )
        }
    }
}

/** 语言选项卡片：图标 + 名称 + 选中勾 */
@Composable
private fun LanguageCard(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    val content = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
        else MaterialTheme.colorScheme.onSurface
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent, contentColor = content)
    ) {
        Row(
            Modifier.fillMaxWidth().background(expressiveCardBrush(selected = selected)).padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(28.dp).clip(RoundedCornerShape(10.dp)).background(
                    if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceContainerHighest
                ),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(icon, null, modifier = Modifier.size(16.dp))
            }
            Spacer(Modifier.width(10.dp))
            Text(
                label,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                modifier = Modifier.weight(1f)
            )
            if (selected) AppIcon(Icons.Default.Check, null, modifier = Modifier.size(18.dp))
        }
    }
}

/**
 * 高级设置页。
 *
 * 本页只在已连点解锁时才可达，因此卡片本身就是入口，不再需要额外开关。
 * 目前提供「调试模式」与「外链诊断」两项：都属于排查工具，
 * 放在日常设置里会让普通用户困惑，收进这里更合适。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AdvancedSettingsScreen(onDebug: () -> Unit, onErrorLogs: () -> Unit, onBack: () -> Unit) {
    var showLinkDiagnostics by remember { mutableStateOf(false) }
    val coui = LocalCouiStyle.current
    SelectionScreen(stringResource(R.string.debug_section_advanced), onBack) {
        if (coui) {
            item {
                CouiCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp)) {
                    CouiCardListGroup {
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.debug_title),
                                summary = stringResource(R.string.debug_sub),
                                onClick = onDebug,
                                startAction = { AppIcon(Icons.Rounded.BugReport, null, tint = couiOptionColor("debug_mode"), modifier = Modifier.size(24.dp)) }
                            )
                        }
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.error_log_title),
                                summary = stringResource(R.string.error_log_sub),
                                onClick = onErrorLogs,
                                startAction = { AppIcon(Icons.Rounded.Article, null, tint = couiOptionColor("error_logs"), modifier = Modifier.size(24.dp)) }
                            )
                        }
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.s277),
                                summary = stringResource(R.string.s299),
                                onClick = { showLinkDiagnostics = true },
                                startAction = { AppIcon(Icons.Default.Language, null, tint = couiOptionColor("link_diag"), modifier = Modifier.size(24.dp)) }
                            )
                        }
                    }
                }
            }
        } else {
            item {
                SettingsEntry(
                    title = stringResource(R.string.debug_title),
                    subtitle = stringResource(R.string.debug_sub),
                    icon = Icons.Rounded.BugReport,
                    onClick = onDebug,
                    colorIndex = 0
                )
            }
            item {
                SettingsEntry(
                    title = stringResource(R.string.error_log_title),
                    subtitle = stringResource(R.string.error_log_sub),
                    icon = Icons.Rounded.Article,
                    onClick = onErrorLogs,
                    colorIndex = 1
                )
            }
            item {
                SettingsEntry(
                    title = stringResource(R.string.s277),
                    subtitle = stringResource(R.string.s299),
                    icon = Icons.Default.Language,
                    onClick = { showLinkDiagnostics = true },
                    colorIndex = 2
                )
            }
        }
    }

    if (showLinkDiagnostics) {
        val info by ExternalLinkDiagnostics.last.collectAsState()
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val scope = rememberCoroutineScope()
        val animateDismiss: () -> Unit = {
            scope.launch {
                runCatching { sheetState.hide() }
                showLinkDiagnostics = false
            }
        }
        AppBottomSheet(
            onDismissRequest = { showLinkDiagnostics = false },
            sheetState = sheetState,
            shape = appSheetShape(),
            scrimColor = appSheetScrimColor(),
            containerColor = appSheetContainerColor(),
            dragHandle = { AppSheetDragHandle() }
        ) {
            Column(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    stringResource(R.string.s277),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                ) {
                    Text(
                        if (info.isBlank()) stringResource(R.string.s304) else info,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 320.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(14.dp)
                    )
                }
                AppOutlinedButton(onClick = animateDismiss, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.s079))
                }
            }
        }
    }
}

/**
 * 调试模式页。
 *
 * 所有条目均基于真实装置与运行环境数据，不做任何模拟：
 * - 设备与内核信息：报告、内核、UA、渲染后端等实际参数；
 * - 运行环境自检：逐项核对开关与内核状态是否能对上；
 * - 安装来源与签名：确认装的是自建包还是被重签的包；
 * - 崩溃日志：读取真实捕获到的上一次崩溃栈。
 */
@Composable
private fun DebugScreen(
    settings: BrowserSettings,
    onBack: () -> Unit,
    onExitDebug: () -> Unit
) {
    val context = LocalContext.current

    val snapshot = remember(
        settings.userAgentMode, settings.hardwareAcceleration, settings.httpsOnlyEnabled,
        settings.httpsOnlyMode, settings.securityMode, settings.adBlockEnabled, settings.darkMode
    ) {
        DebugSettingsSnapshot(
            userAgentMode = settings.userAgentMode,
            hardwareAcceleration = settings.hardwareAcceleration,
            httpsOnlyEnabled = settings.httpsOnlyEnabled,
            httpsOnlyMode = settings.httpsOnlyMode,
            securityMode = settings.securityMode,
            adBlockEnabled = settings.adBlockEnabled,
            darkMode = settings.darkMode
        )
    }

    // 诊断信息只在进入时读一次：UA 读取会跨 JNI，每次重组都读没有意义
    val items = remember(snapshot) {
        DebugInfo.build(context, snapshot)
    }
    val installer = remember { DebugInfo.installerSummary(context) }
    val signature = remember { DebugInfo.signatureSummary(context) }

    val coui = LocalCouiStyle.current
    SelectionScreen(stringResource(R.string.debug_title), onBack) {
        item { DebugSectionHeader(stringResource(R.string.debug_info_title)) }
        items.forEach { item ->
            item {
                DebugInfoCard(label = item.label, value = item.value)
            }
        }

        item { DebugSectionHeader(stringResource(R.string.debug_signature_title)) }
        item { DebugInfoCard(label = "安装来源", value = installer) }
        item { DebugInfoCard(label = "签名摘要 (SHA-256)", value = signature) }

        item {
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)) {
                AppTextButton(onClick = {
                    val text = items.joinToString("\n") { "${it.label}: ${it.value}" }
                    val clipboard = context.getSystemService(android.content.ClipboardManager::class.java)
                    clipboard.setPrimaryClip(android.content.ClipData.newPlainText("debug", text))
                    Toast.makeText(context, context.getString(R.string.debug_copied), Toast.LENGTH_SHORT).show()
                }) { Text(stringResource(R.string.debug_copy)) }
            }
        }

        if (!coui) item { HorizontalDivider() }
        item {
            ListItem(
                headlineContent = { Text(stringResource(R.string.debug_exit_title)) },
                supportingContent = { Text(stringResource(R.string.debug_sub), style = MaterialTheme.typography.bodySmall) },
                leadingContent = { AppIcon(Icons.Rounded.BugReport, null) },
                modifier = Modifier.clickable {
                    // 锁定只清内存标志：设置页入口立即消失，重新打开需再连点
                    DebugUnlock.lock()
                    Toast.makeText(context, context.getString(R.string.debug_locked), Toast.LENGTH_SHORT).show()
                    onExitDebug()
                }
            )
        }
    }

}

private enum class ErrorLogDetailKind { CRASH, EXIT, START }

private data class ErrorLogDetailData(
    val kind: ErrorLogDetailKind,
    val title: String,
    val subtitle: String,
    val description: String,
    val detailText: String
)

private fun crashLogTitle(context: Context, content: String): String {
    val line = content.lineSequence().map { it.trim() }.firstOrNull {
        it.contains("Exception") || it.contains("Error") || it.startsWith("at ")
    }
    return line?.take(72) ?: context.getString(R.string.error_log_crash_item_title)
}

private fun crashLogTime(timestamp: Long): String =
    ProcessDiagnostics.formatTime(timestamp)

/**
 * 错误日志页：崩溃日志与系统诊断两个标签页，右上角菜单提供刷新、复制系统诊断摘要、清空崩溃日志。
 * 系统诊断展示进程退出记录与进程启动记录；设备与内核信息已在调试模式页展示，这里不再重复。
 * 点击条目按风格打开详情面板。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ErrorLogScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val coui = LocalCouiStyle.current

    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var crashEntries by remember { mutableStateOf(CrashReporter.readAll(context).getOrDefault(emptyList())) }
    var exitRecords by remember { mutableStateOf(ProcessDiagnostics.exitRecords(context)) }
    var startRecords by remember { mutableStateOf(ProcessDiagnostics.startRecords(context)) }
    var detail by remember { mutableStateOf<ErrorLogDetailData?>(null) }
    var menuExpanded by remember { mutableStateOf(false) }

    fun toast(res: Int) {
        Toast.makeText(context, context.getString(res), Toast.LENGTH_SHORT).show()
    }
    fun buildDiagnosticsSummary(): String = buildString {
        appendLine(context.getString(R.string.error_log_summary_title))
        appendLine()
        appendLine(context.getString(R.string.error_log_process_exit_title, exitRecords.size))
        exitRecords.take(20).forEach { record ->
            appendLine("${ProcessDiagnostics.formatTime(record.timestamp)} · PID ${record.pid} · ${ProcessDiagnostics.exitReasonLabel(context, record.reason)} (${record.reason}) · ${record.description.ifBlank { "-" }}")
        }
        appendLine()
        appendLine(context.getString(R.string.error_log_process_start_title, startRecords.size))
        startRecords.take(20).forEach { record ->
            appendLine("${ProcessDiagnostics.formatStartTimestamp(context, record.monotonicTimestampNanos)} · ${ProcessDiagnostics.startTypeLabel(context, record.startType)} · ${ProcessDiagnostics.startReasonLabel(context, record.reason)}")
        }
    }
    fun refreshLogs() {
        val result = runCatching {
            val nextCrash = CrashReporter.readAll(context).getOrThrow()
            val nextExit = ProcessDiagnostics.exitRecords(context)
            val nextStart = ProcessDiagnostics.startRecords(context)
            crashEntries = nextCrash
            exitRecords = nextExit
            startRecords = nextStart
        }
        toast(if (result.isSuccess) R.string.error_log_refreshed else R.string.error_log_refresh_failed)
    }
    fun copyDiagnostics() {
        val result = runCatching {
            val clipboard = context.getSystemService(android.content.ClipboardManager::class.java)
                ?: error("clipboard unavailable")
            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("diagnostics", buildDiagnosticsSummary()))
        }
        toast(if (result.isSuccess) R.string.error_log_copied else R.string.error_log_copy_failed)
    }
    fun clearCrashLogs() {
        val result = runCatching {
            check(CrashReporter.clearAll(context)) { "clear failed" }
            crashEntries = emptyList()
        }
        toast(if (result.isSuccess) R.string.error_log_cleared else R.string.error_log_clear_failed)
    }

    if (coui) {
        val colors = CouiTheme.colorScheme
        AppScaffold(
            topBar = {
                val scrollBehavior = LocalCouiScrollBehavior.current
                CouiSmallTopAppBar(
                    title = stringResource(R.string.error_log_view_title),
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            AppIcon(appBackIcon(), stringResource(R.string.s063), tint = colors.labelPrimary)
                        }
                    },
                    actions = {
                        Box {
                            IconButton(onClick = { menuExpanded = true }) {
                                AppIcon(appMoreIcon(), stringResource(R.string.home_menu_title), tint = colors.labelPrimary)
                            }
                            CouiNavigationPopupMenu(
                                show = menuExpanded,
                                items = listOf(
                                    CouiDropdownItem(
                                        text = stringResource(R.string.error_log_menu_refresh),
                                        icon = { modifier -> AppIcon(Icons.Default.Refresh, null, modifier, tint = couiOptionColor("log_refresh")) },
                                        onClick = { menuExpanded = false; refreshLogs() }
                                    ),
                                    CouiDropdownItem(
                                        text = stringResource(R.string.error_log_menu_copy_diag),
                                        icon = { modifier -> AppIcon(Icons.Default.ContentCopy, null, modifier, tint = couiOptionColor("log_copy")) },
                                        onClick = { menuExpanded = false; copyDiagnostics() }
                                    ),
                                    CouiDropdownItem(
                                        text = stringResource(R.string.error_log_menu_clear_crash),
                                        icon = { modifier -> AppIcon(appDeleteIcon(), null, modifier, tint = couiOptionColor("log_clear")) },
                                        onClick = { menuExpanded = false; clearCrashLogs() }
                                    )
                                ),
                                onDismissRequest = { menuExpanded = false }
                            )
                        }
                    },
                    color = colors.backgroundWithCard,
                    scrollBehavior = scrollBehavior,
                    showDivider = false
                )
            }
        ) { padding ->
            ErrorLogBody(
                padding = padding,
                coui = true,
                selectedTab = selectedTab,
                onTabChange = { selectedTab = it },
                crashEntries = crashEntries,
                exitRecords = exitRecords,
                startRecords = startRecords,
                onSelectDetail = { detail = it }
            )
        }
    } else {
        AppScaffold(
            topBar = {
                AppTopAppBar(
                    title = stringResource(R.string.error_log_view_title),
                    navigationIcon = {
                        AppIconButton(onClick = onBack) {
                            AppIcon(appBackIcon(), stringResource(R.string.s063))
                        }
                    },
                    actions = {
                        Box {
                            AppIconButton(onClick = { menuExpanded = true }) {
                                AppIcon(appMoreIcon(), stringResource(R.string.home_menu_title))
                            }
                            DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.error_log_menu_refresh)) },
                                    leadingIcon = { AppIcon(Icons.Default.Refresh, null) },
                                    onClick = { menuExpanded = false; refreshLogs() }
                                )
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.error_log_menu_copy_diag)) },
                                    leadingIcon = { AppIcon(Icons.Default.ContentCopy, null) },
                                    onClick = { menuExpanded = false; copyDiagnostics() }
                                )
                                DropdownMenuItem(
                                    text = { Text(stringResource(R.string.error_log_menu_clear_crash)) },
                                    leadingIcon = { AppIcon(appDeleteIcon(), null) },
                                    onClick = { menuExpanded = false; clearCrashLogs() }
                                )
                            }
                        }
                    }
                )
            }
        ) { padding ->
            ErrorLogBody(
                padding = padding,
                coui = false,
                selectedTab = selectedTab,
                onTabChange = { selectedTab = it },
                crashEntries = crashEntries,
                exitRecords = exitRecords,
                startRecords = startRecords,
                onSelectDetail = { detail = it }
            )
        }
    }

    detail?.let { current ->
        ErrorLogDetailSheet(
            detail = current,
            coui = coui,
            diagnosticsSummary = buildDiagnosticsSummary(),
            onDismiss = { detail = null }
        )
    }
}

@Composable
private fun ErrorLogBody(
    padding: PaddingValues,
    coui: Boolean,
    selectedTab: Int,
    onTabChange: (Int) -> Unit,
    crashEntries: List<CrashReporter.CrashEntry>,
    exitRecords: List<ProcessDiagnostics.ExitRecord>,
    startRecords: List<ProcessDiagnostics.StartRecord>,
    onSelectDetail: (ErrorLogDetailData) -> Unit
) {
    val context = LocalContext.current
    Column(
        Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())
    ) {
        if (coui) {
            CouiSegmentButton(
                items = listOf(
                    stringResource(R.string.error_log_tab_crash),
                    stringResource(R.string.error_log_tab_diag)
                ),
                selectedIndex = selectedTab,
                onSelectedIndexChange = onTabChange,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp)
            )
        } else {
            TabRow(
                selectedTabIndex = selectedTab,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { onTabChange(0) },
                    text = { Text(stringResource(R.string.error_log_tab_crash)) }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { onTabChange(1) },
                    text = { Text(stringResource(R.string.error_log_tab_diag)) }
                )
            }
        }
        if (selectedTab == 0) {
            if (crashEntries.isEmpty()) {
                if (coui) {
                    CouiEmptyState(
                        stringResource(R.string.error_log_empty_title),
                        Modifier.fillMaxWidth().padding(top = 72.dp),
                        stringResource(R.string.error_log_empty_body)
                    )
                } else {
                    Column(
                        Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 72.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            modifier = Modifier.size(56.dp),
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                AppIcon(
                                    Icons.Rounded.CheckCircle,
                                    null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                        Text(
                            stringResource(R.string.error_log_empty_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            stringResource(R.string.error_log_empty_body),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                val crashItems = crashEntries.map { entry ->
                    ErrorLogDetailData(
                        kind = ErrorLogDetailKind.CRASH,
                        title = crashLogTitle(context, entry.content),
                        subtitle = crashLogTime(entry.timestamp),
                        description = entry.content.lineSequence().map { it.trim() }.firstOrNull { it.isNotBlank() }.orEmpty(),
                        detailText = entry.content
                    )
                }
                if (coui) {
                    CouiCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 24.dp)) {
                        CouiCardListGroup {
                            crashItems.forEach { item ->
                                item {
                                    CouiArrowPreference(
                                        title = item.title,
                                        summary = item.subtitle,
                                        onClick = { onSelectDetail(item) },
                                        startAction = { AppIcon(Icons.Rounded.BugReport, null, tint = couiOptionColor("crash_log"), modifier = Modifier.size(24.dp)) }
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Column(
                        Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        crashItems.forEach { item ->
                            ErrorLogRecordCard(
                                title = item.title,
                                subtitle = item.subtitle,
                                description = item.description,
                                icon = Icons.Rounded.BugReport,
                                tint = MaterialTheme.colorScheme.error,
                                onClick = { onSelectDetail(item) }
                            )
                        }
                    }
                }
            }
        } else {
            // 进程退出记录
            val exitItems = exitRecords.map { record ->
                ErrorLogDetailData(
                    kind = ErrorLogDetailKind.EXIT,
                    title = "${ProcessDiagnostics.exitReasonLabel(context, record.reason)} (${record.reason})",
                    subtitle = "${ProcessDiagnostics.formatTime(record.timestamp)} · PID ${record.pid}",
                    description = record.description.ifBlank { record.processName },
                    detailText = ProcessDiagnostics.buildExitDetail(context, record)
                )
            }
            if (coui) {
                ErrorLogSectionTitle(stringResource(R.string.error_log_process_exit_title, exitItems.size))
                if (exitItems.isEmpty()) {
                    ErrorLogEmptyHint(stringResource(R.string.error_log_no_exit_records))
                } else {
                    CouiCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp)) {
                        CouiCardListGroup {
                            exitItems.forEach { item ->
                                item {
                                    CouiArrowPreference(
                                        title = item.title,
                                        summary = listOf(item.subtitle, item.description).filter { it.isNotBlank() }.joinToString("\n"),
                                        onClick = { onSelectDetail(item) },
                                        startAction = { AppIcon(Icons.Rounded.Info, null, tint = couiOptionColor("process_exit"), modifier = Modifier.size(24.dp)) }
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                ErrorLogSectionTitle(stringResource(R.string.error_log_process_exit_title, exitItems.size))
                if (exitItems.isEmpty()) {
                    ErrorLogEmptyHint(stringResource(R.string.error_log_no_exit_records))
                } else {
                    Column(
                        Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        exitItems.forEach { item ->
                            ErrorLogRecordCard(
                                title = item.title,
                                subtitle = item.subtitle,
                                description = item.description,
                                icon = Icons.Rounded.Info,
                                tint = MaterialTheme.colorScheme.primary,
                                onClick = { onSelectDetail(item) }
                            )
                        }
                    }
                }
            }

            // 进程启动记录
            val startItems = startRecords.map { record ->
                ErrorLogDetailData(
                    kind = ErrorLogDetailKind.START,
                    title = "${ProcessDiagnostics.startTypeLabel(context, record.startType)} · ${ProcessDiagnostics.startReasonLabel(context, record.reason)}",
                    subtitle = listOf(
                        ProcessDiagnostics.formatStartTimestamp(context, record.monotonicTimestampNanos),
                        ProcessDiagnostics.formatDuration(context, record.durationMs),
                        ProcessDiagnostics.startDispositionLabel(context, record.forceStopped)
                    ).joinToString(" · "),
                    description = listOf(record.component, record.intentSummary).filter { it.isNotBlank() }.joinToString(" · ").ifBlank { record.processName },
                    detailText = ProcessDiagnostics.buildStartDetail(context, record)
                )
            }
            if (coui) {
                ErrorLogSectionTitle(stringResource(R.string.error_log_process_start_title, startItems.size))
                if (startItems.isEmpty()) {
                    ErrorLogEmptyHint(stringResource(R.string.error_log_no_start_records))
                } else {
                    CouiCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp)) {
                        CouiCardListGroup {
                            startItems.forEach { item ->
                                item {
                                    CouiArrowPreference(
                                        title = item.title,
                                        summary = listOf(item.subtitle, item.description).filter { it.isNotBlank() }.joinToString("\n"),
                                        onClick = { onSelectDetail(item) },
                                        startAction = { AppIcon(Icons.Rounded.PlayArrow, null, tint = couiOptionColor("process_start"), modifier = Modifier.size(24.dp)) }
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                ErrorLogSectionTitle(stringResource(R.string.error_log_process_start_title, startItems.size))
                if (startItems.isEmpty()) {
                    ErrorLogEmptyHint(stringResource(R.string.error_log_no_start_records))
                } else {
                    Column(
                        Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        startItems.forEach { item ->
                            ErrorLogRecordCard(
                                title = item.title,
                                subtitle = item.subtitle,
                                description = item.description,
                                icon = Icons.Rounded.PlayArrow,
                                tint = MaterialTheme.colorScheme.tertiary,
                                onClick = { onSelectDetail(item) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ErrorLogSectionTitle(title: String) {
    Text(
        title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        color = if (LocalCouiStyle.current) CouiTheme.colorScheme.labelSecondary else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
    )
}

@Composable
private fun ErrorLogEmptyHint(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.bodySmall,
        color = if (LocalCouiStyle.current) CouiTheme.colorScheme.labelSecondary else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp)
    )
}

@Composable
private fun ErrorLogRecordCard(
    title: String,
    subtitle: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(expressiveCardBrush()).padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppIcon(icon, null, tint = tint, modifier = Modifier.size(22.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (description.isNotBlank()) {
                    Text(
                        description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2
                    )
                }
            }
            Spacer(Modifier.width(6.dp))
            Box(
                modifier = Modifier.size(24.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(Icons.Default.KeyboardArrowRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(15.dp))
            }
        }
    }
}

@Composable
private fun ErrorLogDetailSheet(
    detail: ErrorLogDetailData,
    coui: Boolean,
    diagnosticsSummary: String,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    fun toast(res: Int) {
        Toast.makeText(context, context.getString(res), Toast.LENGTH_SHORT).show()
    }
    fun copyText(text: String, successRes: Int = R.string.error_log_copied_generic) {
        val ok = runCatching {
            val clipboard = context.getSystemService(android.content.ClipboardManager::class.java)
                ?: error("clipboard unavailable")
            clipboard.setPrimaryClip(android.content.ClipData.newPlainText("error_log", text))
        }.isSuccess
        toast(if (ok) successRes else R.string.error_log_copy_failed)
    }
    fun shareText(text: String) {
        val ok = runCatching {
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, text)
            }
            context.startActivity(Intent.createChooser(send, context.getString(R.string.error_log_share_log)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
        }.isSuccess
        if (!ok) toast(R.string.error_log_share_failed)
    }
    val copyRecord: () -> Unit = {
        if (detail.kind == ErrorLogDetailKind.CRASH) {
            copyText("${detail.detailText}\n\n$diagnosticsSummary", R.string.error_log_copied_record)
        } else {
            copyText(detail.detailText)
        }
    }
    val icon = when (detail.kind) {
        ErrorLogDetailKind.CRASH -> Icons.Rounded.BugReport
        ErrorLogDetailKind.EXIT -> Icons.Rounded.Info
        ErrorLogDetailKind.START -> Icons.Rounded.PlayArrow
    }
    val accent = when (detail.kind) {
        ErrorLogDetailKind.CRASH -> MaterialTheme.colorScheme.error
        ErrorLogDetailKind.EXIT -> MaterialTheme.colorScheme.primary
        ErrorLogDetailKind.START -> MaterialTheme.colorScheme.tertiary
    }
    if (coui) {
        val colors = CouiTheme.colorScheme
        CouiOverlayDialog(
            show = true,
            title = detail.title,
            summary = detail.subtitle,
            onDismissRequest = onDismiss,
            materialBlur = !LocalCouiOpaqueOverlay.current,
            customContent = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = colors.cardPressed,
                    contentColor = colors.labelPrimary
                ) {
                    SelectionContainer {
                        Text(
                            detail.detailText,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.fillMaxWidth().heightIn(max = 360.dp).verticalScroll(rememberScrollState()).padding(14.dp)
                        )
                    }
                }
            },
            content = {
                if (detail.kind == ErrorLogDetailKind.CRASH) {
                    CouiDialogButtonBar(
                        negative = CouiDialogButtonBarAction(
                            text = stringResource(R.string.error_log_share_log),
                            onClick = { shareText(detail.detailText) }
                        ),
                        neutral = CouiDialogButtonBarAction(
                            text = stringResource(R.string.error_log_diag_record),
                            onClick = {
                                copyText("${detail.detailText}\n\n$diagnosticsSummary", R.string.error_log_copied_record)
                            }
                        ),
                        positive = CouiDialogButtonBarAction(
                            text = stringResource(R.string.error_log_copy),
                            recommended = true,
                            onClick = copyRecord
                        )
                    )
                } else {
                    CouiDialogButtonBar(
                        negative = CouiDialogButtonBarAction(
                            text = stringResource(R.string.error_log_share_diag),
                            onClick = { shareText(detail.detailText) }
                        ),
                        positive = CouiDialogButtonBarAction(
                            text = stringResource(R.string.error_log_copy),
                            recommended = true,
                            onClick = copyRecord
                        )
                    )
                }
            }
        )
        return
    }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = accent.copy(alpha = 0.16f),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(icon, null, tint = accent, modifier = Modifier.size(22.dp))
                    }
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(detail.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(detail.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                SelectionContainer {
                    Text(
                        detail.detailText,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.fillMaxWidth().heightIn(max = 360.dp).verticalScroll(rememberScrollState()).padding(14.dp)
                    )
                }
            }
            // 三枚并排按钮在窄屏/大字体下容易截断文字：按可用宽度自动缩小字号
            val detailButtonAutoSize = remember { TextAutoSize.StepBased(minFontSize = 9.sp, maxFontSize = 14.sp, stepSize = 1.sp) }
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (detail.kind == ErrorLogDetailKind.CRASH) {
                    AppOutlinedButton(
                        onClick = { shareText(detail.detailText) },
                        modifier = Modifier.weight(1f)
                    ) { Text(stringResource(R.string.error_log_share_log), maxLines = 1, autoSize = detailButtonAutoSize) }
                    AppOutlinedButton(
                        onClick = { copyText("${detail.detailText}\n\n$diagnosticsSummary", R.string.error_log_copied_record) },
                        modifier = Modifier.weight(1f)
                    ) { Text(stringResource(R.string.error_log_diag_record), maxLines = 1, autoSize = detailButtonAutoSize) }
                } else {
                    AppOutlinedButton(
                        onClick = { shareText(detail.detailText) },
                        modifier = Modifier.weight(1f)
                    ) { Text(stringResource(R.string.error_log_share_diag), maxLines = 1, autoSize = detailButtonAutoSize) }
                }
                AppButton(onClick = copyRecord, modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.error_log_copy), maxLines = 1, autoSize = detailButtonAutoSize)
                }
            }
        }
    }
}

/**
 * 网络诊断页。
 *
 * 每项结果都来自真实测量（ConnectivityManager / DNS 解析 / TCP 握手 / HTTP 请求），
 * 页面只负责把结果排得能看懂：先给一个总体健康度，再逐项展开细节。
 */
@Composable
private fun NetworkDiagnosticsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var running by remember { mutableStateOf(false) }
    var report by remember { mutableStateOf<NetworkDiagnostics.Report?>(null) }

    val start: () -> Unit = {
        if (!running) {
            running = true
            report = null
            scope.launch {
                // runAll 内部已切到 IO 并在失败时抛 CancellationException，
                // 这里只负责把结果回填并复位 running
                report = NetworkDiagnostics.runAll(context)
                running = false
            }
        }
    }

    // 进页自动跑一次：用户点进来就是想知道现在通不通
    LaunchedEffect(Unit) { start() }

    AppScaffold(
        topBar = {
            AppTopAppBar(
                title = stringResource(R.string.netdiag_title),
                navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } },
                actions = {
                    if (!running) {
                        AppTextButton(onClick = { start() }) { Text(stringResource(R.string.netdiag_rerun)) }
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 顶部总览卡片：健康度 + 结论，一眼看完
            item {
                NetworkDiagnosticsSummary(report = report, running = running)
            }

            if (report != null) {
                item {
                    Text(
                        stringResource(R.string.netdiag_section),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 4.dp, top = 8.dp)
                    )
                }
                items(report!!.results) { result ->
                    NetworkDiagnosticsRow(result)
                }
                item {
                    Text(
                        stringResource(R.string.netdiag_tip),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(start = 4.dp, top = 8.dp, end = 4.dp)
                    )
                }
            }
        }
    }
}

/** 总体健康度：根据四项结论算百分比，并按结果换色 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun NetworkDiagnosticsSummary(report: NetworkDiagnostics.Report?, running: Boolean) {
    val results = report?.results.orEmpty()
    val total = results.count { it.state != NetworkDiagnostics.CheckState.SKIPPED }
    val passed = results.count { it.state == NetworkDiagnostics.CheckState.OK }
    val failed = results.count { it.state == NetworkDiagnostics.CheckState.FAIL }
    val warned = results.count { it.state == NetworkDiagnostics.CheckState.WARN }
    val score = if (total == 0) 0 else passed * 100 / total

    val (container, onContainer) = when {
        running -> MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurfaceVariant
        failed > 0 -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
        warned > 0 -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        else -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = container,
        contentColor = onContainer,
        shape = MaterialTheme.shapes.extraLarge
    ) {
        Column(Modifier.fillMaxWidth().padding(20.dp)) {
            if (running) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AppLoadingSpinner(size = 36.dp)
                    Spacer(Modifier.width(14.dp))
                    Text(stringResource(R.string.netdiag_running), style = MaterialTheme.typography.titleMedium)
                }
            } else {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        "$score",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "%",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 6.dp, start = 2.dp)
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        stringResource(
                            when {
                                report == null -> R.string.netdiag_running
                                failed > 0 -> R.string.netdiag_has_fail
                                warned > 0 -> R.string.netdiag_has_warn
                                else -> R.string.netdiag_all_ok
                            }
                        ),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    stringResource(R.string.netdiag_score),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

/** 单项结果行：左侧状态图标，右侧标题 + 结论 + 细节 */
@Composable
private fun NetworkDiagnosticsRow(result: NetworkDiagnostics.CheckResult) {
    val (icon, tint) = when (result.state) {
        NetworkDiagnostics.CheckState.OK -> Icons.Rounded.CheckCircle to MaterialTheme.colorScheme.primary
        NetworkDiagnostics.CheckState.WARN -> Icons.Rounded.WarningAmber to MaterialTheme.colorScheme.tertiary
        NetworkDiagnostics.CheckState.FAIL -> Icons.Rounded.GppBad to MaterialTheme.colorScheme.error
        NetworkDiagnostics.CheckState.SKIPPED -> Icons.Rounded.RadioButtonUnchecked to MaterialTheme.colorScheme.outline
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = MaterialTheme.shapes.large
    ) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp)) {
            AppIcon(icon, null, modifier = Modifier.size(22.dp), tint = tint)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(result.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(2.dp))
                Text(result.summary, style = MaterialTheme.typography.bodyMedium)
                if (result.detail.isNotBlank()) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        result.detail,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun DebugSectionHeader(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp)
    )
}

@Composable
private fun ThemeSettingCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    current: String,
    options: List<Pair<String, String>>,
    onSelect: (String) -> Unit,
    colorIndex: Int = 0
) {
    if (LocalCouiStyle.current) {
        val selectedIndex = options.indexOfFirst { it.first == current }.coerceAtLeast(0)
        CouiPreferenceCard() {
            CouiOverlayDropdownPreference(
                items = options.map { it.second },
                selectedIndex = selectedIndex,
                title = title,
                summary = subtitle,
                startAction = { AppIcon(icon, null, tint = couiOptionColor(title), modifier = Modifier.size(24.dp)) },
                onSelectedIndexChange = { index -> options.getOrNull(index)?.let { onSelect(it.first) } }
            )
        }
        return
    }
    var expanded by remember { mutableStateOf(false) }
    val scheme = MaterialTheme.colorScheme
    val coui = LocalCouiStyle.current
    val (iconBg, iconFg) = cardIconColors(LocalVibrantTheme.current, colorIndex)
    val currentLabel = options.firstOrNull { it.first == current }?.second ?: options.firstOrNull()?.second.orEmpty()
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = if (coui) 16.dp else 10.dp, vertical = 4.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(expressiveCardBrush())
                .heightIn(min = if (coui) 48.dp else 0.dp)
                .padding(horizontal = if (coui) 16.dp else 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (coui) {
                AppIcon(icon, null, tint = scheme.onSurface, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
            } else {
                Box(
                    modifier = Modifier.size(38.dp).clip(RoundedCornerShape(12.dp)).background(
                        Brush.linearGradient(listOf(iconBg, iconBg.copy(alpha = 0.62f)))
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(icon, null, tint = iconFg, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = if (coui) FontWeight.Medium else FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = scheme.onSurfaceVariant, maxLines = 2)
            }
            Spacer(Modifier.width(8.dp))
            Box {
                AppTextButton(
                    onClick = { expanded = true },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(currentLabel, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Spacer(Modifier.width(2.dp))
                    AppIcon(Icons.Default.ExpandMore, null, modifier = Modifier.size(18.dp))
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    options.forEach { (optionValue, label) ->
                        val trailing: (@Composable () -> Unit)? = if (optionValue == current) {
                            { AppIcon(Icons.Default.Check, null, tint = scheme.primary, modifier = Modifier.size(18.dp)) }
                        } else null
                        DropdownMenuItem(
                            text = { Text(label) },
                            trailingIcon = trailing,
                            onClick = { onSelect(optionValue); expanded = false }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ColorThemeCard(
    settings: BrowserSettings,
    onPick: (ColorTheme) -> Unit,
    onEditCustom: () -> Unit,
    colorIndex: Int = 0
) {
    val scheme = MaterialTheme.colorScheme
    val coui = LocalCouiStyle.current
    val (iconBg, iconFg) = cardIconColors(LocalVibrantTheme.current, colorIndex)
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = if (coui) 16.dp else 10.dp, vertical = 4.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Column(
            Modifier.fillMaxWidth().background(expressiveCardBrush())
                .padding(horizontal = if (coui) 16.dp else 14.dp, vertical = 10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (coui) {
                    AppIcon(Icons.Rounded.Palette, null, tint = couiOptionColor("theme_color"), modifier = Modifier.size(24.dp))
                    Spacer(Modifier.width(16.dp))
                } else {
                    Box(
                        modifier = Modifier.size(38.dp).clip(RoundedCornerShape(12.dp)).background(
                            Brush.linearGradient(listOf(iconBg, iconBg.copy(alpha = 0.62f)))
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        AppIcon(Icons.Rounded.Palette, null, tint = iconFg, modifier = Modifier.size(20.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.color_theme_section), style = MaterialTheme.typography.titleSmall, fontWeight = if (coui) FontWeight.Medium else FontWeight.SemiBold)
                    Text(
                        stringResource(R.string.color_theme_section_desc),
                        style = MaterialTheme.typography.bodySmall,
                        color = scheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            ColorThemeGrid(
                current = settings.colorTheme,
                customHex = settings.customColor,
                onPick = onPick,
                onEditCustom = onEditCustom
            )
        }
    }
}

@Composable
private fun UserAgentSelector(mode: String, labels: Map<String, String>, setMode: (String) -> Unit) {
    if (LocalCouiStyle.current) {
        val values = labels.keys.toList()
        val items = values.map { labels[it] ?: it }
        val selectedIndex = values.indexOf(mode).coerceAtLeast(0)
        CouiPreferenceCard {
            CouiOverlayDropdownPreference(
                items = items,
                selectedIndex = selectedIndex,
                title = stringResource(R.string.s219),
                summary = stringResource(R.string.s392),
                onSelectedIndexChange = { index -> values.getOrNull(index)?.let(setMode) }
            )
        }
        return
    }
    var expanded by remember { mutableStateOf(false) }
    ListItem(
        headlineContent = { Text(stringResource(R.string.s219)) },
        supportingContent = { Text(stringResource(R.string.s392)) },
        trailingContent = {
            Box {
                AppTextButton(onClick = { expanded = true }) { Text(labels[mode] ?: stringResource(R.string.theme_follow_system)) }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    labels.forEach { (value, label) -> DropdownMenuItem(text = { Text(label) }, onClick = { setMode(value); expanded = false }) }
                }
            }
        }
    )
}

/**
 * 调试页的信息行卡片：左标值、右内容，纯展示不可点击。
 */
@Composable
private fun DebugInfoCard(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 3.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
    ) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp)) {
            Text(label, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(2.dp))
            Text(
                value,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * 信息卡：只有图标 + 标题 + 说明，不可点击。
 *
 * 用于替换原先裸写的 ListItem 说明行，让功能页的纯文字说明也统一成卡片。
 */
@Composable
private fun SettingsInfoCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    colorIndex: Int = 0
) {
    if (LocalCouiStyle.current) {
        CouiPreferenceCard() {
            CouiBasicComponent(
                title = title,
                summary = subtitle,
                startAction = { AppIcon(icon, null, tint = couiOptionColor(title), modifier = Modifier.size(24.dp)) }
            )
        }
        return
    }
    val (iconBg, iconFg) = cardIconColors(LocalVibrantTheme.current, colorIndex)
    val scheme = MaterialTheme.colorScheme
    val coui = LocalCouiStyle.current
    val cardBrush = expressiveCardBrush()
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = if (coui) 16.dp else 10.dp, vertical = 3.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush)
                .heightIn(min = if (coui) 48.dp else 0.dp)
                .padding(horizontal = if (coui) 16.dp else 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (coui) {
                AppIcon(icon, null, tint = scheme.onSurface, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
            } else {
                Box(
                    modifier = Modifier.size(34.dp).clip(RoundedCornerShape(11.dp)).background(
                        Brush.linearGradient(listOf(iconBg, iconBg.copy(alpha = 0.62f)))
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(icon, null, tint = iconFg, modifier = Modifier.size(18.dp))
                }
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(2.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * 功能页里的可点击入口卡片（带箭头）。
 *
 * 用于替换原先裸用 ListItem + clickable + ArrowForward 的写法，
 * 让各功能页与设置主页的卡片风格统一。
 */
@Composable
private fun SettingsNavCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    colorIndex: Int = 0
) {
    if (LocalCouiStyle.current) {
        CouiPreferenceCard() {
            CouiArrowPreference(
                title = title,
                summary = subtitle,
                onClick = onClick,
                startAction = { AppIcon(icon, null, tint = couiOptionColor(title), modifier = Modifier.size(24.dp)) }
            )
        }
        return
    }
    val (iconBg, iconFg) = cardIconColors(LocalVibrantTheme.current, colorIndex)
    val scheme = MaterialTheme.colorScheme
    val coui = LocalCouiStyle.current
    val cardBrush = expressiveCardBrush()
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(horizontal = if (coui) 16.dp else 10.dp, vertical = 3.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush)
                .heightIn(min = if (coui) 48.dp else 0.dp)
                .padding(horizontal = if (coui) 16.dp else 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (coui) {
                AppIcon(icon, null, tint = scheme.onSurface, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
            } else {
                Box(
                    modifier = Modifier.size(34.dp).clip(RoundedCornerShape(11.dp)).background(
                        Brush.linearGradient(listOf(iconBg, iconBg.copy(alpha = 0.62f)))
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(icon, null, tint = iconFg, modifier = Modifier.size(18.dp))
                }
                Spacer(Modifier.width(12.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = if (coui) FontWeight.Medium else FontWeight.SemiBold)
                Spacer(Modifier.height(2.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurfaceVariant,
                    maxLines = 2
                )
            }
            Spacer(Modifier.width(6.dp))
            if (coui) {
                AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.onSurface.copy(alpha = 0.5f), modifier = Modifier.size(20.dp))
            } else {
                Box(
                    modifier = Modifier.size(24.dp).clip(CircleShape).background(scheme.surfaceContainerHighest.copy(alpha = 0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(Icons.Default.KeyboardArrowRight, null, tint = scheme.onSurfaceVariant, modifier = Modifier.size(14.dp))
                }
            }
        }
    }
}

@Composable
private fun SwitchRow(title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, leading: androidx.compose.ui.graphics.vector.ImageVector? = null) {
    if (LocalCouiStyle.current) {
        CouiPreferenceCard() {
            CouiSwitchPreference(
                checked = checked,
                onCheckedChange = onCheckedChange,
                title = title,
                summary = subtitle,
                startAction = if (leading != null) {
                    { AppIcon(leading, null, tint = couiOptionColor(title), modifier = Modifier.size(24.dp)) }
                } else null
            )
        }
        return
    }
    // 卡片式开关行：与设置页入口卡片保持一致的圆角与留白，
    // 不再用裸 ListItem（在卡片页面里显得扁平且分隔不清）
    val (iconBg, iconFg) = cardIconColors(LocalVibrantTheme.current, title.hashCode())
    val scheme = MaterialTheme.colorScheme
    val coui = LocalCouiStyle.current
    val cardBrush = expressiveCardBrush()
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = if (coui) 16.dp else 10.dp, vertical = 3.dp),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            Modifier.fillMaxWidth().background(cardBrush)
                .heightIn(min = if (coui) 48.dp else 0.dp)
                .padding(horizontal = if (coui) 16.dp else 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (leading != null) {
                if (coui) {
                    AppIcon(leading, null, tint = scheme.onSurface, modifier = Modifier.size(24.dp))
                    Spacer(Modifier.width(16.dp))
                } else {
                    Box(
                        modifier = Modifier.size(34.dp).clip(RoundedCornerShape(11.dp)).background(
                            Brush.linearGradient(listOf(iconBg, iconBg.copy(alpha = 0.62f)))
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        AppIcon(leading, null, tint = iconFg, modifier = Modifier.size(18.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                }
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = if (coui) FontWeight.Medium else FontWeight.Normal)
                Spacer(Modifier.height(2.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.width(8.dp))
            AppSwitch(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}

@Composable
private fun DownloadDialog(url: String, onDownload: (String) -> Unit, onDismiss: () -> Unit) {
    val context = LocalContext.current
    // 初始名称取 URL 末段；末段常是百分号编码或乱码，先还原再展示，
    // 若它是 download.aspx 这类通用入口，则异步探测真实文件名
    val encodedName = url.substringAfterLast('/').substringBefore('?')
    val decodedName = runCatching { URLDecoder.decode(encodedName.replace("+", "%2B"), "UTF-8") }
        .getOrDefault(encodedName)
    val initialName = DownloadFileName.readable(decodedName).ifBlank { "download" }
    var fileName by remember(url) { mutableStateOf(initialName) }
    var userEdited by remember(url) { mutableStateOf(false) }
    var editingFileName by remember(url) { mutableStateOf(false) }
    var fileNameFieldFocused by remember(url) { mutableStateOf(false) }
    val fileNameFocusRequester = remember { FocusRequester() }
    LaunchedEffect(editingFileName) {
        if (editingFileName) runCatching { fileNameFocusRequester.requestFocus() }
    }
    var resolving by remember(url) { mutableStateOf(DownloadFileName.isGeneric(initialName)) }
    LaunchedEffect(url) {
        if (!DownloadFileName.isGeneric(initialName)) return@LaunchedEffect
        val resolved = DownloadFileName.resolve(url)
        if (resolved != null && !userEdited) fileName = resolved
        resolving = false
    }
    // 文件大小：下载前先探一次，让用户知道要占多少空间。
    // 拿不到（网盘入口页、服务器不给 Content-Length）就保持 0，不显示这一行。
    var sizeBytes by remember(url) { mutableStateOf(0L) }
    LaunchedEffect(url) { sizeBytes = DownloadFileName.resolveSize(url) }
    if (LocalCouiStyle.current) {
        val c = CouiTheme.colorScheme
        CouiOverlayDialog(
            show = true,
            title = stringResource(R.string.s393),
            onDismissRequest = onDismiss,
            materialBlur = !LocalCouiOpaqueOverlay.current,
            customContent = {
                CompositionLocalProvider(LocalContentColor provides c.labelPrimary) {
                    Column(
                        Modifier.fillMaxWidth()
                            .heightIn(max = 420.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp)
                            .padding(top = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (editingFileName) {
                            AppTextField(
                                value = fileName,
                                onValueChange = { fileName = it; userEdited = true },
                                label = stringResource(R.string.s395),
                                singleLine = true,
                                isError = !DownloadTarget.isValidName(fileName),
                                supportingText = if (!DownloadTarget.isValidName(fileName)) stringResource(R.string.dl_err_invalid_name) else null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .focusRequester(fileNameFocusRequester)
                                    .onFocusChanged { state ->
                                        if (state.isFocused) {
                                            fileNameFieldFocused = true
                                        } else if (fileNameFieldFocused && editingFileName) {
                                            fileNameFieldFocused = false
                                            editingFileName = false
                                        }
                                    }
                            )
                        } else {
                            Surface(
                                onClick = {
                                    fileNameFieldFocused = false
                                    editingFileName = true
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                color = c.cardPressed
                            ) {
                                Row(
                                    Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(Modifier.weight(1f)) {
                                        Text(
                                            stringResource(R.string.s395),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = c.labelSecondary
                                        )
                                        Spacer(Modifier.height(2.dp))
                                        Text(
                                            fileName,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = c.labelPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Clip,
                                            modifier = Modifier.fillMaxWidth().basicMarquee()
                                        )
                                    }
                                    Spacer(Modifier.width(10.dp))
                                    AppIcon(Icons.Default.Edit, null, tint = c.labelSecondary, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                        if (resolving) {
                            Text(
                                stringResource(R.string.s394),
                                style = MaterialTheme.typography.bodySmall,
                                color = c.labelSecondary,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        CouiCard(modifier = Modifier.fillMaxWidth()) {
                            CouiCardListGroup {
                                if (sizeBytes > 0L) {
                                    item {
                                        CouiBasicComponent(
                                            title = stringResource(R.string.dl_file_size, formatBytes(context, sizeBytes)),
                                            startAction = {
                                                AppIcon(Icons.Default.Storage, null, tint = couiOptionColor("download_size"), modifier = Modifier.size(22.dp))
                                            }
                                        )
                                    }
                                }
                                item {
                                    CouiBasicComponent(
                                        title = stringResource(R.string.s397),
                                        onClick = {
                                            copyDownloadLink(context, url)
                                            Toast.makeText(context, context.getString(R.string.toast_link_copied), Toast.LENGTH_SHORT).show()
                                        },
                                        startAction = {
                                            AppIcon(Icons.Default.ContentCopy, null, tint = couiOptionColor("copy_download_link"), modifier = Modifier.size(22.dp))
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            },
            content = {
                CouiDialogButtonBar(
                    negative = CouiDialogButtonBarAction(text = stringResource(R.string.s071), onClick = onDismiss),
                    positive = CouiDialogButtonBarAction(
                        text = stringResource(R.string.s069),
                        enabled = !resolving && DownloadTarget.isValidName(fileName),
                        recommended = true,
                        onClick = { onDownload(fileName) }
                    )
                )
            }
        )
        return
    }
    AppDialog(
        onDismissRequest = onDismiss,
        icon = Icons.Default.Download,
        title = { Text(stringResource(R.string.s393)) },
        text = {
            Column(Modifier.heightIn(max = 420.dp).verticalScroll(rememberScrollState())) {
                if (resolving) {
                    Spacer(Modifier.height(6.dp))
                    Text(stringResource(R.string.s394), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Spacer(Modifier.height(12.dp))
                // 文件名可编辑：部分站点（网盘跳转、需登录的下载入口）拿不到真实文件名，
                // 此时用户可手动修正，避免落盘成 download.aspx 这类无意义名字。
                AppTextField(
                    value = fileName,
                    onValueChange = { fileName = it; userEdited = true },
                    label = stringResource(R.string.s395),
                    singleLine = true,
                    isError = !DownloadTarget.isValidName(fileName),
                    supportingText = if (!DownloadTarget.isValidName(fileName)) stringResource(R.string.dl_err_invalid_name) else null,
                    modifier = Modifier.fillMaxWidth()
                )
                if (sizeBytes > 0L) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        stringResource(R.string.dl_file_size, formatBytes(context, sizeBytes)),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(8.dp))
                AppOutlinedButton(onClick = { copyDownloadLink(context, url); Toast.makeText(context, context.getString(R.string.toast_link_copied), Toast.LENGTH_SHORT).show() }) { Text(stringResource(R.string.s397)) }
            }
        },
        confirmButton = {
            // 解析中禁用：否则会把 download.aspx 作为文件名入队，用户看到的与实际落盘不一致
            AppTextButton(enabled = !resolving && DownloadTarget.isValidName(fileName), onClick = { onDownload(fileName) }) {
                AppIcon(Icons.Default.Download, null); Spacer(Modifier.width(6.dp)); Text(stringResource(R.string.s069))
            }
        },
        dismissButton = { dismiss -> AppTextButton(onClick = dismiss) { Text(stringResource(R.string.s071)) } }
    )
}

/**
 * 加载进度条（波形）。
 *
 * 波浪必须给足竖向空间：容器高度就是振幅上限（amplitude 为 1 时波形占满整高）。
 * 容器高度与线体粗细取 M3 默认比例（10dp 容器 / 4dp 线），也就是系统里普通
 * 进度条的粗细，不会显得纤弱；波长用 30dp，一个屏幕宽度上只铺少量波峰，
 * 波形看得清，不会因为波纹过密而糊成一条毛边。
 *
 * @param color 可选的波浪颜色；无痕页传专属紫，其余页面为 null（跟随主题 primary）
 * @param height 容器总高，同时是振幅上限
 * @param strokeWidth 线体粗细；要明显小于 [height]，波形才有摆动余地
 * @param wavelength 波浪长度；越短波纹越密，过密就看不出起伏
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun WavyProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color? = null,
    height: Dp = 10.dp,
    strokeWidth: Dp = 4.dp,
    wavelength: Dp = 30.dp
) {
    if (LocalCouiStyle.current) {
        AppProgressBar(progress = progress, modifier = modifier, color = color)
        return
    }
    val animated by animateFloatAsState(
        targetValue = progress,
        animationSpec = WavyProgressIndicatorDefaults.ProgressAnimationSpec,
        label = "wavyProgress"
    )
    // 未指定颜色时沿用它自己的默认 token；指定时同色用于轨道，靠透明度避免抢眼
    val barColor = color ?: WavyProgressIndicatorDefaults.indicatorColor
    val barTrackColor = color?.copy(alpha = 0.24f) ?: WavyProgressIndicatorDefaults.trackColor
    val density = LocalDensity.current
    val stroke = remember(strokeWidth, density) {
        with(density) { Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round) }
    }
    LinearWavyProgressIndicator(
        progress = { animated },
        modifier = modifier.height(height),
        stroke = stroke,
        trackStroke = stroke,
        // 用 M3 默认振幅策略：≤ 10% 与 ≥ 95% 收为直线，中间才是完整波形。
        // 不写死成常量振幅，否则开头结尾都会是一条粗直线，没有「展开—收缩」过程。
        wavelength = wavelength,
        color = barColor,
        trackColor = barTrackColor
    )
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterial3Api::class)
@Composable
private fun AboutScreen(
    settings: BrowserSettings,
    setAutoCheckUpdates: (Boolean) -> Unit,
    setUpdateChannel: (String) -> Unit,
    onSponsor: () -> Unit,
    onStartUpgrade: (ReleaseInfo) -> Unit,
    pendingUpgrade: ReleaseInfo?,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val currentUpdateChannel by rememberUpdatedState(settings.updateChannel)
    var checking by remember { mutableStateOf(false) }
    var update by remember { mutableStateOf<ReleaseInfo?>(null) }
    var message by remember { mutableStateOf<String?>(null) }
    var contributors by remember { mutableStateOf<List<com.zex.zexbrowse.data.Contributor>?>(null) }
    var contributorsLoading by remember { mutableStateOf(false) }
    // 加载请求令牌：用于丢弃被用户提前关闭弹窗后的过期结果，避免弹窗被加载结果重新弹回
    var contributorsRequest by remember { mutableStateOf(0) }
    // 更新设置面板：把自动检查开关与手动检查按钮收进一个底部面板
    var showUpdateSheet by remember { mutableStateOf(false) }
    // 赞助者面板：null 表示还没加载，isFailure 区分「加载失败」与「确实没人赞助」
    var showSponsors by remember { mutableStateOf(false) }
    var sponsors by remember { mutableStateOf<List<com.zex.zexbrowse.data.Sponsor>?>(null) }
    var sponsorsFailed by remember { mutableStateOf(false) }
    var sponsorsLoading by remember { mutableStateOf(false) }
    // 是否已经跑过一次加载：首次加载用大号形变指示器，之后的刷新只让按钮转圈。
    // 失败后重试也走后者——否则每点一次刷新都会再闪一遍整块加载态。
    var sponsorsAttempted by remember { mutableStateOf(false) }
    // 首次打开与手动刷新共用同一条加载链路
    val loadSponsors: () -> Unit = {
        if (!sponsorsLoading) {
            sponsorsLoading = true
            // 这里不清 sponsorsFailed：重试期间保留失败提示，按钮转圈即可，
            // 清掉会让面板在「失败提示 → 空列表」之间跳一下
            scope.launch {
                val result = runCatching { AfdianSponsor.sponsors() }
                sponsors = result.getOrNull()?.getOrNull()
                sponsorsFailed = result.isFailure || result.getOrNull()?.isFailure == true
                sponsorsAttempted = true
                sponsorsLoading = false
            }
        }
    }

    AppScaffold(topBar = { AppTopAppBar(title = stringResource(R.string.s282), navigationIcon = { AppIconButton(onClick = onBack) { AppIcon(appBackIcon(), stringResource(R.string.s063)) } }) }) { padding ->
        // 条目较多，在窄屏/横屏/大字体下会超出一屏，必须可滚动，否则底部内容点不到
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(padding).padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // 版本信息卡：应用名、版本号与一句话介绍收进一张卡，
            // 比原先散落的几行文字更有层次
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
            ) {
                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(R.drawable.app_icon),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(42.dp)
                                .clip(MaterialTheme.shapes.medium)
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Browsia", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(
                                stringResource(R.string.s401, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                // 连点版本号 7 次解锁调试入口（每次点击间隔需在 1.5 秒内）。
                                // 解锁只存在内存：进程结束或重装后自动失效，需重新连点。
                                modifier = Modifier.clickable {
                                    val remaining = DebugUnlock.tap()
                                    if (remaining == 0 && DebugUnlock.unlocked) {
                                        Toast.makeText(context, context.getString(R.string.debug_unlocked), Toast.LENGTH_SHORT).show()
                                    }
                                }
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        stringResource(R.string.s402),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (LocalCouiStyle.current) {
                val scheme = CouiTheme.colorScheme
                CouiCard(modifier = Modifier.fillMaxWidth()) {
                    CouiCardListGroup {
                        pendingUpgrade?.let { release ->
                            item {
                                CouiArrowPreference(
                                    title = stringResource(R.string.upgrade_completed_title),
                                    summary = stringResource(R.string.upgrade_version, release.version),
                                    onClick = { onStartUpgrade(release) },
                                    startAction = { AppIcon(Icons.Default.SystemUpdate, null, tint = couiOptionColor("upgrade"), modifier = Modifier.size(24.dp)) }
                                )
                            }
                        }
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.s403),
                                summary = stringResource(R.string.about_github_sub),
                                onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/BaiXiaoTao520/Browsia"))) },
                                startAction = { AppIcon(painterResource(R.drawable.ic_github), null, modifier = Modifier.size(24.dp)) }
                            )
                        }
                        if (MirrorChyan.isAvailable) {
                            item {
                                CouiArrowPreference(
                                    title = stringResource(R.string.mirrorchyan_download),
                                    summary = stringResource(R.string.mirrorchyan_download_sub),
                                    onClick = { openInBrowser(context, MirrorChyan.projectUrl()) },
                                    startAction = { AppIcon(Icons.Rounded.Speed, null, tint = couiOptionColor("mirror"), modifier = Modifier.size(24.dp)) }
                                )
                            }
                        }
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.s285),
                                summary = stringResource(R.string.about_contributors_sub),
                                onClick = {
                                    val request = ++contributorsRequest
                                    contributors = null
                                    contributorsLoading = true
                                    scope.launch {
                                        val result = runCatching { UpdateChecker().contributors() }.getOrElse { emptyList() }
                                        if (contributorsRequest == request) {
                                            contributors = result
                                            contributorsLoading = false
                                        }
                                    }
                                },
                                startAction = { AppIcon(Icons.Rounded.Groups, null, tint = couiOptionColor("contributors"), modifier = Modifier.size(24.dp)) }
                            )
                        }
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.about_sponsors),
                                summary = stringResource(R.string.about_sponsors_sub),
                                onClick = {
                                    showSponsors = true
                                    if (sponsors == null) loadSponsors()
                                },
                                startAction = { AppIcon(Icons.Rounded.Favorite, null, tint = couiOptionColor("sponsors"), modifier = Modifier.size(24.dp)) }
                            )
                        }
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.s406),
                                summary = stringResource(R.string.s407),
                                onClick = onSponsor,
                                startAction = { AppIcon(Icons.Rounded.VolunteerActivism, null, tint = couiOptionColor("support"), modifier = Modifier.size(24.dp)) }
                            )
                        }
                        item {
                            CouiArrowPreference(
                                title = stringResource(R.string.update_settings_title),
                                summary = stringResource(R.string.update_settings_sub),
                                onClick = { showUpdateSheet = true },
                                startAction = { AppIcon(Icons.Default.SystemUpdate, null, tint = couiOptionColor("update"), modifier = Modifier.size(24.dp)) }
                            )
                        }
                    }
                }
            } else {
            pendingUpgrade?.let { release ->
                SettingsEntry(
                    title = stringResource(R.string.upgrade_completed_title),
                    subtitle = stringResource(R.string.upgrade_version, release.version),
                    icon = Icons.Default.SystemUpdate,
                    onClick = { onStartUpgrade(release) },
                    horizontalPadding = 0.dp,
                    colorIndex = 4
                )
            }

            // 入口列表：统一为带图标的卡片，与设置主页一致
            SettingsEntryWithPainter(
                title = stringResource(R.string.s403),
                // 不把仓库地址当作副标题：地址对用户没有意义，只告诉他点进去能做什么
                subtitle = stringResource(R.string.about_github_sub),
                painterRes = R.drawable.ic_github,
                onClick = { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/BaiXiaoTao520/Browsia"))) },
                horizontalPadding = 0.dp,
                colorIndex = 0
            )
            // Mirror酱高速下载：放在 GitHub 入口之后，属于同一类「获取安装包」的辅助入口，
            // 点击跳转网页，应用内不参与分发。
            // rid 未注入时整体不展示，避免跳到 ?rid= 空参数页
            if (MirrorChyan.isAvailable) {
                SettingsEntry(
                    title = stringResource(R.string.mirrorchyan_download),
                    subtitle = stringResource(R.string.mirrorchyan_download_sub),
                    icon = Icons.Rounded.Speed,
                    onClick = { openInBrowser(context, MirrorChyan.projectUrl()) },
                    horizontalPadding = 0.dp,
                    colorIndex = 1
                )
            }
            SettingsEntry(
                title = stringResource(R.string.s285),
                subtitle = stringResource(R.string.about_contributors_sub),
                // 贡献者是「一群人」的列表，Groups 比单个客服头像更贴切
                icon = Icons.Rounded.Groups,
                onClick = {
                    val request = ++contributorsRequest
                    contributors = null
                    contributorsLoading = true
                    scope.launch {
                        val result = runCatching { UpdateChecker().contributors() }.getOrElse { emptyList() }
                        if (contributorsRequest == request) {
                            contributors = result
                            contributorsLoading = false
                        }
                    }
                },
                horizontalPadding = 0.dp,
                colorIndex = 2
            )
            // Browsia 赞助者：只列爱发电上的赞助记录，点开底部面板查看
            SettingsEntry(
                title = stringResource(R.string.about_sponsors),
                subtitle = stringResource(R.string.about_sponsors_sub),
                icon = Icons.Rounded.Favorite,
                onClick = {
                    showSponsors = true
                    if (sponsors == null) loadSponsors()
                },
                horizontalPadding = 0.dp,
                colorIndex = 3
            )
            // 赞助与支持：自愿原则，点开说明面板后再决定是否前往
            SettingsEntry(
                title = stringResource(R.string.s406),
                subtitle = stringResource(R.string.s407),
                icon = Icons.Rounded.VolunteerActivism,
                onClick = onSponsor,
                horizontalPadding = 0.dp,
                colorIndex = 4
            )
            // 自动检查与手动检查合并为一个入口，点开底部面板后再分别操作：
            // 页面上并排两个与「更新」相关的卡片会显得重复
            SettingsEntry(
                title = stringResource(R.string.update_settings_title),
                subtitle = stringResource(R.string.update_settings_sub),
                icon = Icons.Default.SystemUpdate,
                onClick = { showUpdateSheet = true },
                horizontalPadding = 0.dp,
                colorIndex = 5
            )
            }
        }
    }

    // 更新设置面板：自动检查开关 + 立即检查按钮，挂在当前页之上
    if (showUpdateSheet) {
        UpdateSettingsSheet(
            autoCheck = settings.autoCheckUpdates,
            onAutoCheckChange = setAutoCheckUpdates,
            channel = settings.updateChannel,
            onChannelChange = setUpdateChannel,
            checking = checking,
            onCheck = {
                if (!checking) {
                    val requestedChannel = currentUpdateChannel
                    checking = true
                    scope.launch {
                        val checker = UpdateChecker()
                        // 按当前通道检查：正式版只认 Release，Beta 才把 Pre-release 算进来
                        val outcome = runCatching { checker.check(includePrerelease = requestedChannel == "beta") }.getOrNull()
                        checking = false
                        if (currentUpdateChannel != requestedChannel) return@launch
                        when {
                            // 有新版本：直接弹更新弹窗
                            outcome?.release != null -> update = outcome.release
                            // 所有源都不可达：这是网络问题，不能报「已是最新」
                            outcome == null || outcome.isUnreachable ->
                                Toast.makeText(context, context.getString(R.string.update_network_failed), Toast.LENGTH_SHORT).show()
                            // 确实是最新
                            else -> Toast.makeText(context, context.getString(R.string.s408), Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            onDismiss = { showUpdateSheet = false }
        )
    }

    val dismissContributors = { contributorsRequest++; contributors = null; contributorsLoading = false }
    if (contributors != null || contributorsLoading) {
        if (LocalCouiStyle.current) {
            val list = contributors
            CouiAlertDialog(
                title = stringResource(R.string.s285),
                summary = stringResource(R.string.about_contributors_sub),
                confirmText = stringResource(R.string.s127),
                onConfirm = dismissContributors,
                onDismiss = dismissContributors,
                body = {
                    when {
                        list == null -> Box(Modifier.fillMaxWidth().padding(vertical = 16.dp), contentAlignment = Alignment.Center) {
                            AppLoadingSpinner(size = 40.dp)
                        }
                        list.isEmpty() -> Text(stringResource(R.string.s412), style = MaterialTheme.typography.bodyMedium)
                        else -> Column(
                            Modifier.fillMaxWidth().heightIn(max = 320.dp).verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            list.forEach { contributor ->
                                val homepage = "https://github.com/${contributor.name}"
                                Row(
                                    Modifier.fillMaxWidth().clip(MaterialTheme.shapes.small)
                                        .clickable { openInBrowser(context, homepage) }
                                        .padding(vertical = 6.dp, horizontal = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    AsyncImage(model = contributor.avatarUrl, contentDescription = contributor.name, modifier = Modifier.size(40.dp).clip(MaterialTheme.shapes.small), contentScale = ContentScale.Crop)
                                    Spacer(Modifier.width(12.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(contributor.name)
                                        Text(stringResource(R.string.s413, contributor.contributions), style = MaterialTheme.typography.bodySmall, color = CouiTheme.colorScheme.labelSecondary)
                                    }
                                    AppIcon(Icons.Default.OpenInNew, null, modifier = Modifier.size(18.dp), tint = CouiTheme.colorScheme.labelSecondary)
                                }
                            }
                        }
                    }
                }
            )
        } else {
        // 与推荐、更新说明等其他面板保持同一种形式：上两角圆角、拖拽横条、
        // 点遮罩收起；名单较长时列表内部自己滚，不会把面板撑满屏幕。
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        val sheetScope = rememberCoroutineScope()
        val animateDismissContributors: () -> Unit = {
            sheetScope.launch {
                runCatching { sheetState.hide() }
                dismissContributors()
            }
        }
        AppBottomSheet(
            onDismissRequest = dismissContributors,
            sheetState = sheetState,
            shape = appSheetShape(),
            scrimColor = appSheetScrimColor(),
            containerColor = appSheetContainerColor(),
            dragHandle = { AppSheetDragHandle() }
        ) {
            Column(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    stringResource(R.string.s285),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                val list = contributors
                if (list == null) {
                    Box(Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
                        // ContainedLoadingIndicator：形状形变在官方容器背景（圆形色块）内进行，
                        // 不传 polygons 即使用官方默认的 7 种形状序列。
                        AppLoadingSpinner(size = 48.dp)
                    }
                } else if (list.isEmpty()) {
                    Text(stringResource(R.string.s412), style = MaterialTheme.typography.bodyMedium)
                } else {
                    // 名单限高：贡献者再多也只占这么多，内部自行滚动
                    LazyColumn(Modifier.fillMaxWidth().weight(1f, fill = false).heightIn(max = 360.dp)) {
                        items(list) { contributor ->
                            val homepage = "https://github.com/${contributor.name}"
                            Row(
                                Modifier.fillMaxWidth().clip(MaterialTheme.shapes.small)
                                    .clickable { openInBrowser(context, homepage) }
                                    .padding(vertical = 6.dp, horizontal = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AsyncImage(model = contributor.avatarUrl, contentDescription = contributor.name, modifier = Modifier.size(40.dp).clip(MaterialTheme.shapes.small), contentScale = ContentScale.Crop)
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(contributor.name)
                                    Text(stringResource(R.string.s413, contributor.contributions), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                AppIcon(Icons.Default.OpenInNew, null, modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
                AppOutlinedButton(onClick = animateDismissContributors, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.s127))
                }
            }
        }
        }
    }

    if (showSponsors) {
        SponsorSheet(
            sponsors = sponsors,
            loading = sponsorsLoading,
            failed = sponsorsFailed,
            attempted = sponsorsAttempted,
            onRefresh = loadSponsors,
            onDismiss = { showSponsors = false }
        )
    }

    update?.let { release ->
        UpdateDialog(
            release = release,
            onDismiss = { update = null },
            onStartUpgrade = { target ->
                update = null
                onStartUpgrade(target)
            }
        )
    }
    message?.let { content ->
        AppDialog(
            onDismissRequest = { message = null },
            icon = Icons.Rounded.Info,
            title = { Text(stringResource(R.string.s287)) },
            text = { Text(content) },
            confirmButton = { AppTextButton(onClick = { message = null }) { Text(stringResource(R.string.s127)) } }
        )
    }
}

/**
 * 网页选择框：<select> 下拉、单选框、复选框组。
 *
 * 用底部面板而不是系统对话框：选项可能很多，面板内可以滚动，视觉上也和
 * 应用里其它选择入口一致。单选点一下就生效，复选需要再点「确定」。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ChoicePromptSheet(
    data: ChoicePromptData,
    onResult: (Set<Int>?) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    var picked by remember(data) { mutableStateOf(data.selected) }
    // 先播完收起动画再回调，否则面板会瞬间消失
    val finish: (Set<Int>?) -> Unit = { result ->
        scope.launch {
            runCatching { sheetState.hide() }
            onResult(result)
        }
    }
    AppBottomSheet(
        onDismissRequest = { finish(null) },
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                stringResource(R.string.prompt_choice_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            if (data.labels.isEmpty()) {
                Text(
                    stringResource(R.string.prompt_choice_empty),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LazyColumn(
                    Modifier.fillMaxWidth().weight(1f, fill = false).heightIn(max = 380.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    itemsIndexed(data.labels) { index, label ->
                        val isPicked = index in picked
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .clip(MaterialTheme.shapes.medium)
                                .background(
                                    if (isPicked) MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                                    else Color.Transparent
                                )
                                .clickable {
                                    if (data.multiple) {
                                        picked = if (isPicked) picked - index else picked + index
                                    } else {
                                        finish(setOf(index))
                                    }
                                }
                                .padding(horizontal = 12.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                label,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.weight(1f),
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (isPicked) {
                                AppIcon(
                                    Icons.Rounded.CheckCircle,
                                    null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
            if (data.multiple) {
                Row(
                    Modifier.fillMaxWidth().padding(top = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AppOutlinedButton(onClick = { finish(null) }, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.s071))
                    }
                    AppButton(onClick = { finish(picked) }, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.s127))
                    }
                }
            }
        }
    }
}

/**
 * 网页对话框：alert / confirm / prompt。
 *
 * 同样走底部面板。纯提示只有一个「确定」；confirm 给取消 + 确定；
 * prompt 多一个输入框，默认值来自网页。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AlertPromptSheet(
    data: AlertPromptData,
    onResult: (Boolean, String?) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val isText = data.kind == com.zex.zexbrowse.browser.AlertPromptKind.TEXT
    val needsConfirm = data.kind != com.zex.zexbrowse.browser.AlertPromptKind.ALERT
    var input by remember(data) { mutableStateOf(data.inputDefault.orEmpty()) }
    val finish: (Boolean, String?) -> Unit = { ok, text ->
        scope.launch {
            runCatching { sheetState.hide() }
            onResult(ok, text)
        }
    }
    AppBottomSheet(
        onDismissRequest = { finish(false, null) },
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(
                            Icons.Rounded.Info,
                            null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(Modifier.width(14.dp))
                Text(
                    stringResource(R.string.prompt_alert_title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Column(
                    Modifier.fillMaxWidth().heightIn(max = 320.dp).verticalScroll(rememberScrollState()).padding(14.dp)
                ) {
                    Text(data.message, style = MaterialTheme.typography.bodyMedium)
                }
            }
            if (isText) {
                AppTextField(
                    value = input,
                    onValueChange = { input = it },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Row(
                Modifier.fillMaxWidth().padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (needsConfirm) {
                    AppOutlinedButton(onClick = { finish(false, null) }, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.s071))
                    }
                }
                AppButton(
                    onClick = { finish(true, if (isText) input else null) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(stringResource(R.string.s127))
                }
            }
        }
    }
}

/**
 * Browsia 赞助者面板：列出爱发电上的赞助记录。
 *
 * 与其它面板保持同一套外观（上两角圆角、拖拽横条、点遮罩收起、先播收起动画再回调）。
 * 条目用卡片横条：头像 + 昵称 + 累计金额，比纯文字列表更容易扫读。
 * 底部只有两个动作：刷新在左、关闭在右。
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SponsorSheet(
    sponsors: List<com.zex.zexbrowse.data.Sponsor>?,
    loading: Boolean,
    failed: Boolean,
    attempted: Boolean,
    onRefresh: () -> Unit,
    onDismiss: () -> Unit
) {
    if (LocalCouiStyle.current) {
        CouiAlertDialog(
            title = stringResource(R.string.about_sponsors),
            summary = stringResource(R.string.about_sponsors_sub),
            confirmText = if (attempted) stringResource(R.string.s112) else null,
            confirmEnabled = !loading,
            onConfirm = onRefresh,
            dismissText = if (attempted) stringResource(R.string.s079) else null,
            onDismiss = onDismiss,
            body = {
                when {
                    !attempted -> Column(
                        Modifier.fillMaxWidth().padding(vertical = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AppLoadingSpinner(size = 40.dp)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            stringResource(R.string.sponsors_loading),
                            style = MaterialTheme.typography.bodySmall,
                            color = CouiTheme.colorScheme.labelSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                    !AfdianSponsor.isAvailable -> Text(
                        stringResource(R.string.sponsors_unavailable),
                        style = MaterialTheme.typography.bodyMedium,
                        color = CouiTheme.colorScheme.labelSecondary
                    )
                    failed -> Text(
                        stringResource(R.string.sponsors_failed),
                        style = MaterialTheme.typography.bodyMedium,
                        color = CouiTheme.colorScheme.error
                    )
                    sponsors.isNullOrEmpty() -> Text(
                        stringResource(R.string.sponsors_empty),
                        style = MaterialTheme.typography.bodyMedium,
                        color = CouiTheme.colorScheme.labelSecondary
                    )
                    else -> Column(
                        Modifier.fillMaxWidth().heightIn(max = 320.dp).verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        sponsors.orEmpty().forEach { sponsor -> SponsorRow(sponsor) }
                    }
                }
            }
        )
        return
    }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val dismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    AppBottomSheet(
        onDismissRequest = dismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(
                            Icons.Rounded.Favorite,
                            null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        stringResource(R.string.about_sponsors),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        stringResource(R.string.about_sponsors_sub),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            when {
                // 首次加载：形变指示器 + 一句说明，避免只转个圈让人不知道在等什么。
                // 只认「还没跑过任何一次加载」——重试时 attempted 已经是 true，
                // 会落到下面的 failed 分支，靠按钮里的转圈表达进度，不再整块闪一下。
                !attempted -> Column(
                    Modifier.fillMaxWidth().padding(vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    AppLoadingSpinner(size = 48.dp)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        stringResource(R.string.sponsors_loading),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
                !AfdianSponsor.isAvailable -> Text(
                    stringResource(R.string.sponsors_unavailable),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                failed -> Text(
                    stringResource(R.string.sponsors_failed),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error
                )
                sponsors.isNullOrEmpty() -> Text(
                    stringResource(R.string.sponsors_empty),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                else -> LazyColumn(
                    Modifier.fillMaxWidth().weight(1f, fill = false).heightIn(max = 380.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(sponsors.orEmpty()) { sponsor -> SponsorRow(sponsor) }
                }
            }
            // 首次加载期间不渲染按钮：这时还没有任何结果可操作，
            // 让用户点到「刷新 / 关闭」容易误触
            if (attempted) {
                Row(
                    Modifier.fillMaxWidth().padding(top = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // 刷新时按钮原地换成转圈，不再整块面板切回加载态，避免闪一下
                    AppOutlinedButton(onClick = onRefresh, modifier = Modifier.weight(1f)) {
                        if (loading) {
                            AppButtonSpinner(size = 18.dp, color = MaterialTheme.colorScheme.primary)
                        } else {
                            Text(stringResource(R.string.s112))
                        }
                    }
                    AppButton(onClick = dismiss, modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.s079))
                    }
                }
            }
        }
    }
}

/** 单条赞助记录：头像 + 昵称 + 累计金额 */
@Composable
private fun SponsorRow(sponsor: com.zex.zexbrowse.data.Sponsor) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (sponsor.avatarUrl.isNotBlank()) {
                AsyncImage(
                    model = sponsor.avatarUrl,
                    contentDescription = sponsor.name,
                    modifier = Modifier.size(40.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            } else {
                Surface(
                    modifier = Modifier.size(40.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    shape = CircleShape
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(
                            Icons.Rounded.Person,
                            null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(sponsor.name, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (sponsor.amount.isNotBlank() && sponsor.amount.toDoubleOrNull() != null) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        stringResource(R.string.sponsors_amount, sponsor.amount),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

/**
 * 更新设置：从底部弹出，包含自动检查开关与手动检查入口。
 *
 * 与语言选择、版本更新面板保持完全相同的交互：
 * 上两角圆角、顶部拖拽小横条、高度按内容自适应、点遮罩收起。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun UpdateSettingsSheet(
    autoCheck: Boolean,
    onAutoCheckChange: (Boolean) -> Unit,
    channel: String,
    onChannelChange: (String) -> Unit,
    checking: Boolean,
    onCheck: () -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                stringResource(R.string.update_settings_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
            )
            // 自动检查开关
            val (autoBg, autoFg) = cardIconColors(LocalVibrantTheme.current, 0)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
            ) {
                Row(
                    Modifier.fillMaxWidth().toggleable(
                        value = autoCheck,
                        role = Role.Switch,
                        onValueChange = onAutoCheckChange
                    ).padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(32.dp),
                        color = autoBg,
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            AppIcon(Icons.Default.SystemUpdate, null, tint = autoFg, modifier = Modifier.size(18.dp))
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.s404), style = MaterialTheme.typography.titleSmall)
                        Spacer(Modifier.height(2.dp))
                        Text(
                            stringResource(R.string.s405),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    AppSwitch(checked = autoCheck, onCheckedChange = null)
                }
            }
            // 更新通道：收起时只显示当前选择，点开才列出两个选项。
            // 放在自动检查下面，因为它是「检查什么」的细化，不是另一个独立开关。
            var channelExpanded by remember { mutableStateOf(false) }
            val betaChannel = channel == "beta"
            val (channelBg, channelFg) = cardIconColors(LocalVibrantTheme.current, 1)
            val channelStateDescription = stringResource(
                if (channelExpanded) R.string.update_channel_expanded else R.string.update_channel_collapsed
            )
            val channelClickLabel = stringResource(
                if (channelExpanded) R.string.update_channel_collapse else R.string.update_channel_expand
            )
            // 点击面放在整张卡片上：只给标题行加 clickable 的话，
            // 水波纹只铺到卡片上半截，展开后看着像被切了一刀。
            Card(
                onClick = { channelExpanded = !channelExpanded },
                modifier = Modifier.fillMaxWidth().semantics {
                    stateDescription = channelStateDescription
                    onClick(label = channelClickLabel, action = null)
                },
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
            ) {
                Column(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            modifier = Modifier.size(32.dp),
                            color = channelBg,
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                AppIcon(Icons.Default.NewReleases, null, tint = channelFg, modifier = Modifier.size(18.dp))
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(stringResource(R.string.update_channel_title), style = MaterialTheme.typography.titleSmall)
                            Spacer(Modifier.height(2.dp))
                            // 固定描述，不随选择变化：说明的是「这个设置管什么」
                            Text(
                                stringResource(R.string.update_channel_desc),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        // 收起时把当前选择显示在右侧，不用展开也能看到
                        Text(
                            stringResource(if (betaChannel) R.string.update_channel_beta else R.string.update_channel_stable),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        AppIcon(
                            if (channelExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    AnimatedVisibility(visible = channelExpanded) {
                        Column(Modifier.fillMaxWidth().selectableGroup()) {
                            listOf(
                                "stable" to R.string.update_channel_stable,
                                "beta" to R.string.update_channel_beta
                            ).forEach { (value, label) ->
                                Row(
                                    Modifier.fillMaxWidth()
                                        .selectable(selected = channel == value, role = Role.RadioButton) {
                                            onChannelChange(value)
                                            channelExpanded = false
                                        }
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        stringResource(label),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (channel == value) {
                                        AppIcon(
                                            Icons.Default.Check,
                                            null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            // 手动检查按钮：检查中禁用并改文案，避免重复请求
            AppButton(
                onClick = onCheck,
                enabled = !checking,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (checking) {
                    // 检查中按钮同时是 disabled：底色会从 primary 变成禁用色，
                    // 而禁用色在深色模式下很暗，深色的 onPrimary 转圈根本看不见。
                    // 用 onSurface 而不是 onPrimary：它在两种主题下都与禁用底色有足够对比。
                    AppButtonSpinner(size = 18.dp, color = MaterialTheme.colorScheme.onSurface)
                    Spacer(Modifier.width(8.dp))
                }
                Text(stringResource(if (checking) R.string.s410 else R.string.s411))
            }
        }
    }
}

/**
 * 赞助与支持：底部面板形式，与语言选择、更新设置、版本更新保持同一套交互。
 *
 * 正文较长，面板内正文块限高并在内部滚动，
 * 避免小屏上「前往赞助」按钮被顶出屏幕。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SponsorDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    // 「前往赞助」跳转后需连带关闭面板：先播完收回动画再销毁
    val scope = rememberCoroutineScope()
    val animateDismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(44.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        AppIcon(
                            Icons.Rounded.VolunteerActivism,
                            null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Spacer(Modifier.width(14.dp))
                Text(
                    stringResource(R.string.s406),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth().weight(1f, fill = false).heightIn(max = 320.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(stringResource(R.string.s414), style = MaterialTheme.typography.bodyMedium)
                Text(stringResource(R.string.s415), style = MaterialTheme.typography.bodyMedium)
                Text(stringResource(R.string.s416), style = MaterialTheme.typography.bodyMedium)
                Text(stringResource(R.string.s417), style = MaterialTheme.typography.titleSmall)
                Text(stringResource(R.string.s418), style = MaterialTheme.typography.bodyMedium)
                Text(stringResource(R.string.s419), style = MaterialTheme.typography.bodyMedium)
                Text(stringResource(R.string.s420), style = MaterialTheme.typography.bodyMedium)
                Text(stringResource(R.string.s421), style = MaterialTheme.typography.bodyMedium)
            }
            // 主操作按钮右对齐，不拉满整行：
            // 赞助是自愿行为，按钮不占满宽度也和「非强制」的语气一致；
            // Button（实心主色）保留为视觉重心，与上方正文区分开
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                AppButton(onClick = { openInBrowser(context, SPONSOR_PAGE_URL); animateDismiss() }) {
                    AppIcon(Icons.Rounded.VolunteerActivism, null, Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.s422))
                }
            }
        }
    }
}

@Composable
private fun UpdateDialog(release: ReleaseInfo, onDismiss: () -> Unit, onStartUpgrade: (ReleaseInfo) -> Unit) {
    // 预发布走独立面板：没有稳定的应用内下载直链，还要额外提示风险
    if (release.prerelease) {
        UpdateBetaIntroDialog(release = release, onDismiss = onDismiss)
        return
    }
    UpdateIntroDialog(
        release = release,
        onStartDownload = { onStartUpgrade(release) },
        onDismiss = onDismiss
    )
}


/**
 * Mirror酱高速下载卡片（关于页与发现新版本弹窗共用）。
 *
 * Mirror酱不支持应用内下载，点击直接跳转浏览器项目页。
 * CDK 只用于构建期的版本与日志查询，不参与下载：分发由网页侧完成。
 */
@Composable
private fun MirrorChyanChannelCard(onClick: () -> Unit) {
    ChannelCard(
        title = stringResource(R.string.mirrorchyan_download),
        subtitle = stringResource(R.string.mirrorchyan_download_sub),
        icon = Icons.Rounded.Speed,
        tintContainer = MaterialTheme.colorScheme.primaryContainer,
        tintContent = MaterialTheme.colorScheme.onPrimaryContainer,
        onClick = onClick
    )
}

/**
 * 枫源镜像下载卡片（发现新版本弹窗内）。
 *
 * 只在枫源已同步当前版本时渲染。点击用本应用浏览器打开站点验证页，
 * 验证、授权与节点选择全部由站点完成，应用侧不参与挑战计算。
 */
@Composable
private fun FyHubChannelCard(onClick: () -> Unit) {
    ChannelCard(
        title = stringResource(R.string.fyhub_channel),
        subtitle = stringResource(R.string.fyhub_channel_sub),
        icon = Icons.Rounded.CloudDownload,
        tintContainer = MaterialTheme.colorScheme.tertiaryContainer,
        tintContent = MaterialTheme.colorScheme.onTertiaryContainer,
        onClick = onClick
    )
}

/** GitHub 直链浏览器下载卡片：与「下载」同源，只是改由浏览器接管 */
@Composable
private fun BrowserDownloadChannelCard(onClick: () -> Unit) {
    ChannelCard(
        title = stringResource(R.string.browser_download),
        subtitle = stringResource(R.string.browser_download_sub),
        icon = Icons.Rounded.Public,
        tintContainer = MaterialTheme.colorScheme.secondaryContainer,
        tintContent = MaterialTheme.colorScheme.onSecondaryContainer,
        onClick = onClick
    )
}

/** 弹窗内的通道卡片：图标 + 标题 + 副标题 + 箭头，三者视觉一致 */
@Composable
private fun ChannelCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tintContainer: androidx.compose.ui.graphics.Color,
    tintContent: androidx.compose.ui.graphics.Color,
    onClick: () -> Unit
) {
    if (LocalCouiStyle.current) {
        CouiPreferenceCard {
            CouiArrowPreference(
                title = title,
                summary = subtitle,
                onClick = onClick,
                startAction = {
                    AppIcon(icon, null, tint = couiOptionColor(title), modifier = Modifier.size(24.dp))
                }
            )
        }
        return
    }
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large
    ) {
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(34.dp),
                color = tintContainer,
                shape = MaterialTheme.shapes.medium
            ) {
                Box(contentAlignment = Alignment.Center) {
                    AppIcon(icon, null, tint = tintContent, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            AppIcon(Icons.Default.ArrowForward, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
        }
    }
}

/**
 * 预发布版本的更新面板。
 *
 * 与正式版分开的原因：Pre-release 没有稳定的应用内下载直链
 * （`releases/latest` 永远指向正式版），而且必须先提醒用户风险。
 * 因此下载通道只保留「浏览器下载」一个，按钮也只保留它与「稍后更新」。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun UpdateBetaIntroDialog(release: ReleaseInfo, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val animateDismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    // 预发布常常没上传 assets 直链，退到该版本的 tag 页面，至少让用户能自己点开
    val target = release.downloadUrl.ifBlank { "https://github.com/BaiXiaoTao520/Browsia/releases/tag/v${release.version}" }
    if (LocalCouiStyle.current) {
        CouiAlertDialog(
            title = stringResource(R.string.s426, release.version),
            confirmText = stringResource(R.string.update_beta_download),
            onConfirm = {
                openInBrowser(context, target)
                onDismiss()
            },
            dismissText = stringResource(R.string.update_later),
            onDismiss = onDismiss,
            compact = true,
            body = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                ) {
                    Text(
                        stringResource(R.string.update_beta_warning),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.fillMaxWidth().padding(12.dp)
                    )
                }
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = CouiTheme.colorScheme.cardPressed,
                    contentColor = CouiTheme.colorScheme.labelPrimary
                ) {
                    Text(
                        release.notes.ifBlank { stringResource(R.string.s427) },
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 160.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(12.dp)
                    )
                }
            }
        )
        return
    }
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AppIcon(
                    Icons.Default.NewReleases,
                    null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.s426, release.version),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            // 风险提示放在更新日志之前：先让用户知道这是测试版，再决定要不要看日志
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Text(
                    stringResource(R.string.update_beta_warning),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.fillMaxWidth().padding(14.dp)
                )
            }
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Text(
                    release.notes.ifBlank { stringResource(R.string.s427) },
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 200.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(14.dp)
                )
            }
            Spacer(Modifier.height(4.dp))
            AppButton(
                onClick = {
                    openInBrowser(context, target)
                    animateDismiss()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                AppIcon(Icons.Default.OpenInNew, null)
                Spacer(Modifier.width(6.dp))
                Text(stringResource(R.string.update_beta_download))
            }
            // 与正式版面板一致：更新是不可逆动作，给一个明确的暂缓出口
            AppTextButton(onClick = animateDismiss, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.update_later))
            }
        }
    }
}

private data class CouiChannelRow(
    val title: String,
    val subtitle: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val onClick: () -> Unit
)

/** 发现新版本的简介窗口：底部面板形式，展示更新说明并提供下载入口 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun UpdateIntroDialog(
    release: ReleaseInfo,
    onStartDownload: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val effectiveUrl = release.downloadUrl
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    // 「稍后更新」需要主动收起面板：必须先播完隐藏动画再销毁，
    // 否则 ModalBottomSheet 会被立刻从组合中摘下，看不到收回过程
    val scope = rememberCoroutineScope()
    val animateDismiss: () -> Unit = {
        scope.launch {
            runCatching { sheetState.hide() }
            onDismiss()
        }
    }
    if (LocalCouiStyle.current) {
        CouiAlertDialog(
            title = stringResource(R.string.s426, release.version),
            confirmText = stringResource(R.string.s069),
            confirmEnabled = effectiveUrl.isNotBlank(),
            onConfirm = onStartDownload,
            dismissText = stringResource(R.string.update_later),
            onDismiss = onDismiss,
            compact = true,
            body = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    color = CouiTheme.colorScheme.cardPressed,
                    contentColor = CouiTheme.colorScheme.labelPrimary
                ) {
                    Text(
                        release.notes.ifBlank { stringResource(R.string.s427) },
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 160.dp)
                            .verticalScroll(rememberScrollState())
                            .padding(12.dp)
                    )
                }
                if (effectiveUrl.isBlank() && !MirrorChyan.isAvailable && release.fyhubPath.isBlank()) {
                    Text(stringResource(R.string.s428), style = MaterialTheme.typography.bodySmall, color = CouiTheme.colorScheme.error)
                }
                val channels = buildList {
                    if (release.fyhubPath.isNotBlank()) {
                        add(
                            CouiChannelRow(
                                title = stringResource(R.string.fyhub_channel),
                                subtitle = stringResource(R.string.fyhub_channel_sub),
                                icon = Icons.Rounded.CloudDownload,
                                onClick = {
                                    openSelfBrowser(context, FyHubMirror.verifyPageUrl(release.fyhubPath))
                                    onDismiss()
                                }
                            )
                        )
                    }
                    if (MirrorChyan.isAvailable) {
                        add(
                            CouiChannelRow(
                                title = stringResource(R.string.mirrorchyan_download),
                                subtitle = stringResource(R.string.mirrorchyan_download_sub),
                                icon = Icons.Rounded.Speed,
                                onClick = {
                                    openInBrowser(context, MirrorChyan.projectUrl())
                                    onDismiss()
                                }
                            )
                        )
                    }
                    if (effectiveUrl.isNotBlank()) {
                        add(
                            CouiChannelRow(
                                title = stringResource(R.string.browser_download),
                                subtitle = stringResource(R.string.browser_download_sub),
                                icon = Icons.Rounded.Public,
                                onClick = {
                                    openInBrowser(context, effectiveUrl)
                                    onDismiss()
                                }
                            )
                        )
                    }
                }
                if (channels.isNotEmpty()) {
                    CouiCard(modifier = Modifier.fillMaxWidth()) {
                        CouiCardListGroup {
                            channels.forEachIndexed { index, row ->
                                item {
                                    CouiArrowPreference(
                                        title = row.title,
                                        summary = row.subtitle,
                                        onClick = row.onClick,
                                        startAction = {
                                            AppIcon(
                                                row.icon,
                                                null,
                                                tint = couiOptionColor(row.title),
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        )
        return
    }
    // 改为底部面板：与语言选择保持一致，四角圆角、带拖拽小横条、
    // 高度按内容自适应（更新日志限高、内部可滚动），不再弹一个满屏对话框。
    AppBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        // 只圆角上两角，底边贴屏幕不加圆角
        shape = appSheetShape(),
        scrimColor = appSheetScrimColor(),
        containerColor = appSheetContainerColor(),
        dragHandle = { AppSheetDragHandle() }
    ) {
        Column(
            // 整块可滚动，确保小屏幕上渠道和按钮仍可访问；日志保留独立滚动。
            Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp).padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 标题：小火箭向上，语义比手机更新图标更贴合「升到新版本」
            Row(verticalAlignment = Alignment.CenterVertically) {
                AppIcon(
                    Icons.Rounded.RocketLaunch,
                    null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    stringResource(R.string.s426, release.version),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // 更新日志：单独的圆角方块，内部可滑动，长日志也不会把面板撑满
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Text(
                    release.notes.ifBlank { stringResource(R.string.s427) },
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        // 固定上限 200dp：日志再长也只占这个高度，内部自行滚动，
                        // 不会把下面的渠道卡片与按钮挤出面板
                        .heightIn(max = 200.dp)
                        .verticalScroll(rememberScrollState())
                        .padding(14.dp)
                )
            }

            // 既没有直链也没有 Mirror酱 渠道时才提示错误
            if (effectiveUrl.isBlank() && !MirrorChyan.isAvailable && release.fyhubPath.isBlank()) {
                Text(stringResource(R.string.s428), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
            }
            // 枫源镜像：站点已完成同步时给出验证页入口，验证与下载都由站点页面完成
            if (release.fyhubPath.isNotBlank()) {
                FyHubChannelCard(
                    onClick = {
                        openSelfBrowser(context, FyHubMirror.verifyPageUrl(release.fyhubPath))
                        onDismiss()
                    }
                )
            }
            // Mirror酱高速下载：不支持应用内下载，点击直接跳转项目页，由网页侧完成分发。
            // rid 未注入时整体不展示：否则会跳到 ?rid= 空参数页，等于死链
            if (MirrorChyan.isAvailable) {
                MirrorChyanChannelCard(
                    onClick = {
                        openInBrowser(context, MirrorChyan.projectUrl())
                        onDismiss()
                    }
                )
            }
            // GitHub 直链浏览器下载：与上面的应用内下载同一源，
            // 只是把系统下载管理器让给浏览器，适合想手动指定保存位置或使用下载工具的用户
            if (effectiveUrl.isNotBlank()) {
                BrowserDownloadChannelCard(
                    onClick = {
                        openInBrowser(context, effectiveUrl)
                        onDismiss()
                    }
                )
            }

            // 按钮顺序：主操作（下载）在上、稍后更新在下。
            // 更符合「先看到主要动作、再决定是否暂缓」的阅读顺序。
            Spacer(Modifier.height(4.dp))
            AppButton(
                enabled = effectiveUrl.isNotBlank(),
                onClick = onStartDownload,
                modifier = Modifier.fillMaxWidth()
            ) {
                AppIcon(Icons.Default.Download, null)
                Spacer(Modifier.width(6.dp))
                Text(stringResource(R.string.s069))
            }
            // 更新是重要的不可逆动作转换（进入下载），提供一个明确的暂缓出口；
            // 文案用「稍后更新」而非「取消」，语义上更贴近用户实际意图
            AppTextButton(onClick = animateDismiss, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.update_later))
            }
        }
    }
}

private data class PendingUpgrade(val release: ReleaseInfo, val apkPath: String)

private enum class UpgradePhase { CONNECTING, DOWNLOADING, PAUSED, FAILED, COMPLETED, INSTALLING }

private data class UpgradeProgress(val downloadedBytes: Long = 0L, val totalBytes: Long = 0L) : java.io.Serializable {
    val fraction: Float
        get() = if (totalBytes > 0L) (downloadedBytes.toFloat() / totalBytes).coerceIn(0f, 1f) else 0f
    val percent: Int
        get() = (fraction * 100).toInt()
}

private val UpgradePhraseIds = listOf(
    R.string.upgrade_phrase_1,
    R.string.upgrade_phrase_2,
    R.string.upgrade_phrase_3,
    R.string.upgrade_phrase_4
)

/**
 * 升级专属页：全屏沉浸式下载与安装更新。
 *
 * 背景为缓慢流动的柔和光斑；文案轮播带左进左出的渐隐动画。
 * 下载中只保留「暂停/继续」与「放弃更新」两个动作，放弃时同步删除安装包与临时文件。
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun UpgradeScreen(
    release: ReleaseInfo,
    pendingApkPath: String?,
    rootSilentInstall: Boolean,
    onExit: (String?) -> Unit,
    onBackHandlerChange: ((() -> Unit)?) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val fileName = "Browsia-${release.version}.apk"
    val effectiveUrl = release.downloadUrl
    val manager = remember(context) { DownloadManager(context) }

    val exit by rememberUpdatedState(onExit)
    var phase by rememberSaveable(release) {
        mutableStateOf(if (pendingApkPath == null) UpgradePhase.CONNECTING else UpgradePhase.COMPLETED)
    }
    var downloadedPath by rememberSaveable(release) { mutableStateOf(pendingApkPath) }
    var progress by rememberSaveable(release) { mutableStateOf(UpgradeProgress()) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var downloadedFile by remember { mutableStateOf<File?>(null) }
    var activeJob by remember { mutableStateOf<Job?>(null) }
    var runToken by remember { mutableIntStateOf(0) }
    var lastActivityAt by remember { mutableStateOf(SystemClock.elapsedRealtime()) }

    fun beginDownload() {
        if (effectiveUrl.isBlank()) {
            errorMessage = context.getString(R.string.s430)
            phase = UpgradePhase.FAILED
            return
        }
        val previousJob = activeJob
        previousJob?.cancel()
        val token = ++runToken
        errorMessage = null
        downloadedFile = null
        downloadedPath = null
        lastActivityAt = SystemClock.elapsedRealtime()
        phase = if (progress.downloadedBytes > 0L) UpgradePhase.DOWNLOADING else UpgradePhase.CONNECTING
        activeJob = scope.launch {
            try {
                previousJob?.join()
                lastActivityAt = SystemClock.elapsedRealtime()
                val result = manager.downloadUpdateApk(
                    url = effectiveUrl,
                    fileName = fileName,
                    onProgress = { value ->
                        if (runToken == token) {
                            progress = UpgradeProgress(value.downloadedBytes, value.totalBytes)
                            lastActivityAt = SystemClock.elapsedRealtime()
                            if (phase != UpgradePhase.DOWNLOADING) phase = UpgradePhase.DOWNLOADING
                        }
                    }
                )
                if (runToken == token) {
                    downloadedFile = result.file
                    downloadedPath = result.file.absolutePath
                    progress = UpgradeProgress(result.file.length(), result.file.length())
                    phase = UpgradePhase.COMPLETED
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (throwable: Throwable) {
                if (runToken == token) {
                    errorMessage = throwable.message ?: context.getString(R.string.s431)
                    phase = UpgradePhase.FAILED
                }
            }
        }
    }

    fun pauseDownload() {
        if (phase == UpgradePhase.DOWNLOADING || phase == UpgradePhase.CONNECTING) {
            runToken += 1
            activeJob?.cancel()
            phase = UpgradePhase.PAUSED
        }
    }

    fun abandonDownload() {
        runToken += 1
        activeJob?.cancel()
        // Queue cleanup before exiting, even if the screen's scope is then cancelled.
        scope.launch(start = CoroutineStart.UNDISPATCHED) {
            withContext(NonCancellable) { manager.deleteUpdateApk(fileName) }
        }
        exit(null)
    }

    fun installDownloaded() {
        val file = downloadedFile ?: return
        if (!file.isFile) {
            downloadedFile = null
            downloadedPath = null
            errorMessage = context.getString(R.string.dl_err_invalid_update)
            phase = UpgradePhase.FAILED
            return
        }
        if (rootSilentInstall) {
            phase = UpgradePhase.INSTALLING
            scope.launch {
                installLocalApkWithRoot(context, file, "Browsia-${release.version}")
                exit(null)
            }
        } else {
            openUpdateApk(context, file)
            exit(null)
        }
    }

    LaunchedEffect(release) {
        when (phase) {
            UpgradePhase.CONNECTING, UpgradePhase.DOWNLOADING -> beginDownload()
            UpgradePhase.COMPLETED, UpgradePhase.INSTALLING -> {
                val file = downloadedPath?.let { path ->
                    try {
                        manager.recoverUpdateApk(fileName, path)
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (_: Exception) {
                        null
                    }
                }
                downloadedFile = file
                if (file != null) {
                    progress = UpgradeProgress(file.length(), file.length())
                    phase = UpgradePhase.COMPLETED
                } else {
                    downloadedPath = null
                    errorMessage = context.getString(R.string.dl_err_invalid_update)
                    phase = UpgradePhase.FAILED
                }
            }
            UpgradePhase.PAUSED, UpgradePhase.FAILED -> Unit
        }
    }

    // 超时看门狗：连接或下载超过 25 秒没有任何字节进展，判定超时并停止任务
    LaunchedEffect(activeJob) {
        val job = activeJob ?: return@LaunchedEffect
        while (job.isActive) {
            delay(1000)
            if (SystemClock.elapsedRealtime() - lastActivityAt > 25_000L) {
                runToken += 1
                job.cancel()
                errorMessage = context.getString(R.string.upgrade_timeout)
                phase = UpgradePhase.FAILED
                break
            }
        }
    }

    // 侧滑/返回键退出：完成态保留安装包并退出，其余状态按「放弃更新」清理后退出
    val backAction = rememberUpdatedState<() -> Unit> {
        if (phase == UpgradePhase.COMPLETED) {
            exit(downloadedPath ?: downloadedFile?.absolutePath)
        } else {
            abandonDownload()
        }
    }
    DisposableEffect(onBackHandlerChange) {
        onBackHandlerChange { backAction.value() }
        onDispose { onBackHandlerChange(null) }
    }

    val stateTitle = when (phase) {
        UpgradePhase.CONNECTING -> stringResource(R.string.s076)
        UpgradePhase.DOWNLOADING -> stringResource(R.string.upgrade_downloading_title)
        UpgradePhase.PAUSED -> stringResource(R.string.upgrade_paused_title)
        UpgradePhase.FAILED -> stringResource(R.string.upgrade_failed_title)
        UpgradePhase.COMPLETED -> stringResource(R.string.upgrade_completed_title)
        UpgradePhase.INSTALLING -> stringResource(R.string.upgrade_installing)
    }
    val stateSubtitle = when (phase) {
        UpgradePhase.PAUSED -> stringResource(R.string.upgrade_paused_sub)
        UpgradePhase.COMPLETED -> stringResource(R.string.upgrade_completed_sub)
        UpgradePhase.FAILED -> errorMessage ?: stringResource(R.string.s431)
        else -> null
    }

    Box(Modifier.fillMaxSize().clipToBounds()) {
        UpgradeBackdrop()
        Column(
            Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(46.dp).clip(RoundedCornerShape(16.dp)).background(
                        Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary))
                    ),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(Icons.Rounded.RocketLaunch, null, tint = Color.White, modifier = Modifier.size(24.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        stringResource(R.string.upgrade_title),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                    Text(
                        stringResource(R.string.upgrade_version, release.version),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.68f)
                    )
                }
            }

            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                UpgradePhraseCarousel()
                Spacer(Modifier.height(28.dp))
                Text(
                    stateTitle,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                if (stateSubtitle != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        stateSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (phase == UpgradePhase.FAILED) Color(0xFFFFB4AB) else Color.White.copy(alpha = 0.72f),
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(Modifier.height(24.dp))
                if (phase == UpgradePhase.INSTALLING || (phase == UpgradePhase.CONNECTING && progress.downloadedBytes == 0L)) {
                    AppLoadingBar(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        trackColor = Color.White.copy(alpha = 0.2f)
                    )
                } else {
                    WavyProgressBar(
                        progress = progress.fraction,
                        color = Color.White,
                        modifier = Modifier.fillMaxWidth(),
                        height = 12.dp,
                        strokeWidth = 5.dp
                    )
                }
                if (phase != UpgradePhase.INSTALLING) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(
                            R.string.dl_log_progress,
                            progress.percent.toString(),
                            formatBytes(context, progress.downloadedBytes),
                            formatBytes(context, if (progress.totalBytes > 0L) progress.totalBytes else progress.downloadedBytes)
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }

            when (phase) {
                UpgradePhase.CONNECTING, UpgradePhase.DOWNLOADING, UpgradePhase.PAUSED -> Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AppButton(
                        onClick = { if (phase == UpgradePhase.PAUSED) beginDownload() else pauseDownload() },
                        modifier = Modifier.weight(1f).height(52.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFF0B1226)
                        )
                    ) {
                        AppIcon(
                            if (phase == UpgradePhase.PAUSED) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                            null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(if (phase == UpgradePhase.PAUSED) R.string.upgrade_resume else R.string.upgrade_pause))
                    }
                    AppOutlinedButton(
                        onClick = { abandonDownload() },
                        modifier = Modifier.weight(1f).height(52.dp),
                        border = if (LocalCouiStyle.current) null else BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                        colors = if (LocalCouiStyle.current) {
                            ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.White.copy(alpha = 0.16f),
                                contentColor = Color.White,
                                disabledContainerColor = Color.White.copy(alpha = 0.08f),
                                disabledContentColor = Color.White.copy(alpha = 0.38f)
                            )
                        } else {
                            ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                        }
                    ) {
                        AppIcon(appDeleteIcon(), null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.upgrade_abandon))
                    }
                }

                UpgradePhase.FAILED -> Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AppButton(
                        onClick = { beginDownload() },
                        modifier = Modifier.weight(1f).height(52.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFF0B1226)
                        )
                    ) {
                        AppIcon(Icons.Default.Refresh, null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.s437))
                    }
                    AppOutlinedButton(
                        onClick = { abandonDownload() },
                        modifier = Modifier.weight(1f).height(52.dp),
                        border = if (LocalCouiStyle.current) null else BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                        colors = if (LocalCouiStyle.current) {
                            ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.White.copy(alpha = 0.16f),
                                contentColor = Color.White,
                                disabledContainerColor = Color.White.copy(alpha = 0.08f),
                                disabledContentColor = Color.White.copy(alpha = 0.38f)
                            )
                        } else {
                            ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                        }
                    ) {
                        AppIcon(appDeleteIcon(), null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.upgrade_abandon))
                    }
                }

                UpgradePhase.COMPLETED -> Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AppButton(
                        onClick = { installDownloaded() },
                        enabled = downloadedFile != null,
                        modifier = Modifier.weight(1f).height(52.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White,
                            contentColor = Color(0xFF0B1226)
                        )
                    ) {
                        AppIcon(Icons.Default.OpenInNew, null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.s077))
                    }
                    AppOutlinedButton(
                        onClick = { downloadedFile?.let { exit(it.absolutePath) } },
                        enabled = downloadedFile != null,
                        modifier = Modifier.weight(1f).height(52.dp),
                        border = if (LocalCouiStyle.current) null else BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                        colors = if (LocalCouiStyle.current) {
                            ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.White.copy(alpha = 0.16f),
                                contentColor = Color.White,
                                disabledContainerColor = Color.White.copy(alpha = 0.08f),
                                disabledContentColor = Color.White.copy(alpha = 0.38f)
                            )
                        } else {
                            ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                        }
                    ) {
                        AppIcon(appCloseIcon(), null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(stringResource(R.string.upgrade_install_later))
                    }
                }

                UpgradePhase.INSTALLING -> AppButton(
                    onClick = {},
                    enabled = false,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        disabledContainerColor = Color.White.copy(alpha = 0.16f),
                        disabledContentColor = Color.White
                    )
                ) {
                    AppButtonSpinner(size = 18.dp, color = Color.White)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.upgrade_installing), color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun UpgradeBackdrop() {
    val scheme = MaterialTheme.colorScheme
    val transition = rememberInfiniteTransition(label = "upgradeBackdrop")
    val shift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(16000, easing = LinearEasing), RepeatMode.Reverse),
        label = "upgradeShift"
    )
    val shift2 by transition.animateFloat(
        initialValue = 1f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(22000, easing = LinearEasing), RepeatMode.Reverse),
        label = "upgradeShift2"
    )
    Box(
        Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF0D1226), Color(0xFF070B18)))
        )
    ) {
        UpgradeBlob(scheme.primary, 380.dp, (-130).dp + 190.dp * shift, (-150).dp + 120.dp * shift2)
        UpgradeBlob(scheme.secondary, 320.dp, 190.dp - 150.dp * shift, 220.dp + 150.dp * shift)
        UpgradeBlob(scheme.tertiary, 280.dp, 40.dp + 170.dp * shift2, 520.dp - 110.dp * shift)
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Color.Transparent, Color(0x66070B18)))
            )
        )
    }
}

@Composable
private fun UpgradeBlob(color: Color, size: Dp, x: Dp, y: Dp) {
    Box(
        Modifier.offset(x = x, y = y).size(size).background(
            Brush.radialGradient(
                colors = listOf(color.copy(alpha = 0.55f), color.copy(alpha = 0.18f), Color.Transparent)
            )
        )
    )
}

@Composable
private fun UpgradePhraseCarousel() {
    val phrases = UpgradePhraseIds.map { stringResource(it) }
    var index by remember { mutableStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(2800)
            index = (index + 1) % phrases.size
        }
    }
    AnimatedContent(
        targetState = index,
        transitionSpec = {
            (slideInHorizontally(tween(520)) { -it / 3 } + fadeIn(tween(520)))
                .togetherWith(slideOutHorizontally(tween(420)) { -it / 3 } + fadeOut(tween(420)))
        },
        label = "upgradePhrase"
    ) { i ->
        Text(
            phrases[i],
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
