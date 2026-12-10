package dev.senda.launcher.ui

import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.DisposableEffect

import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionOnScreen

import dev.senda.launcher.widgets.WidgetController
import dev.senda.launcher.widgets.WidgetPickerDialog
import dev.senda.launcher.widgets.WidgetShelf
import dev.senda.launcher.HomeUiState
import dev.senda.launcher.audio.LocalSoundFeedback
import dev.senda.launcher.data.SoundEvent
import dev.senda.launcher.data.BlockAnchor
import dev.senda.launcher.data.sectionStartIndices
import dev.senda.launcher.data.loadLocalImage
import androidx.core.net.toUri
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import android.graphics.drawable.Drawable
import android.graphics.BitmapFactory
import android.content.Intent
import android.content.Context
import android.provider.AlarmClock
import android.provider.CalendarContract
import android.net.Uri
import android.util.LruCache
import androidx.compose.foundation.border
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material3.Card
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import dev.senda.launcher.LauncherViewModel
import dev.senda.launcher.data.LaunchableApp
import dev.senda.launcher.data.LauncherTheme
import dev.senda.launcher.data.GestureDirection
import dev.senda.launcher.NotificationShadeService
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import dev.senda.launcher.data.LocalAppearance
import dev.senda.launcher.data.LocalIconPack
import dev.senda.launcher.data.VisualSettings
import dev.senda.launcher.data.activePs4ListProfile
import dev.senda.launcher.data.moveListItem
import dev.senda.launcher.data.normalizeSearchText
import dev.senda.launcher.data.normalizedAppLabels
import dev.senda.launcher.data.sectionLetterFor
import androidx.compose.foundation.layout.widthIn
import dev.senda.launcher.ui.theme.LocalRetroStyle
import dev.senda.launcher.ui.theme.LocalPs4Palette
import dev.senda.launcher.ui.theme.LocalIconTreatment
import dev.senda.launcher.ui.theme.RetroClock
import dev.senda.launcher.ui.theme.themeReveal
import dev.senda.launcher.ui.theme.icons.renderFamilyAppIcon
import dev.senda.launcher.ui.theme.LocalIndustrialStyle
import dev.senda.launcher.ui.theme.IndustrialTokens
import dev.senda.launcher.ui.theme.DotClock
import dev.senda.launcher.ui.theme.IconHolder
import dev.senda.launcher.ui.theme.LocalSkinStyle
import dev.senda.launcher.ui.theme.WallpaperPattern
import dev.senda.launcher.ui.theme.wallpaper
import dev.senda.launcher.ui.theme.skinPattern
import androidx.compose.ui.draw.drawBehind
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.Collator
import java.text.Normalizer
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun HomeScreen(
    viewModel: LauncherViewModel,
    isDefaultHome: Boolean,
    onChooseHome: () -> Unit,
    widgetController: WidgetController,
    onExportSettings: () -> Unit,
    onImportSettings: () -> Unit,
    onRequestCalendar: () -> Unit,
    onAppPermissions: () -> Unit,
    onNotificationSettings: () -> Unit,
) {
    val storedState by viewModel.uiState.collectAsStateWithLifecycle()
    val state = storedState.withLightMode(LocalLightMode.current || (LocalAdaptiveMotion.current && LocalSystemPowerSaving.current))
    val soundFeedback = LocalSoundFeedback.current
    val locale = LocalConfiguration.current.locales[0]
    val focusManager = androidx.compose.ui.platform.LocalFocusManager.current
    val keyboard = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current
    var searchInput by rememberSaveable(stateSaver = androidx.compose.ui.text.input.TextFieldValue.Saver) {
        mutableStateOf(androidx.compose.ui.text.input.TextFieldValue())
    }
    val query = searchInput.text
    var searchOpen by rememberSaveable { mutableStateOf(false) }
    var browsingApps by rememberSaveable { mutableStateOf(false) }
    var gamesOnly by rememberSaveable { mutableStateOf(false) }
    val favoritesListState = rememberLazyListState()
    val catalogueListState = rememberLazyListState()
    val listState = if (browsingApps) catalogueListState else favoritesListState
    val alphabetViewport = remember { mutableStateOf<androidx.compose.ui.geometry.Rect?>(null) }
    var listCapacityPx by remember { androidx.compose.runtime.mutableIntStateOf(0) }
    val searchListState = rememberLazyListState()
    val sonyTheme = state.theme == LauncherTheme.PS4 || state.theme == LauncherTheme.XPERIA
    val sonyMotionReduced = state.visualSettings.reduceMotion || state.appearance.highContrast ||
        LocalSystemPowerSaving.current || !android.animation.ValueAnimator.areAnimatorsEnabled()
    val themeReveal = dev.senda.launcher.ui.theme.rememberClockChange(
        "${state.theme.name}:${state.themeFinishes[state.theme.name]}", state.theme,
        sonyMotionReduced, durationMs = 520, ready = !state.isLoading)
    var letterArrival by remember { mutableStateOf("" to 0) }
    val railOrigins = remember { mutableMapOf<String, androidx.compose.ui.layout.LayoutCoordinates>() }
    val letterHeadings = remember { mutableMapOf<String, androidx.compose.ui.layout.LayoutCoordinates>() }
    var letterFlight by remember { mutableStateOf<LetterFlight?>(null) }
    val flyLetter = sonyTheme && !sonyMotionReduced && state.visualSettings.railEffect != "NONE"
    val scope = rememberCoroutineScope()
    val listSettings = if (state.theme == LauncherTheme.PS4) {
        state.visualSettings.copy(motion = state.visualSettings.activePs4ListProfile().name)
    } else state.visualSettings
    val reducedList = listMotionReduced(listSettings)
    val landingFocus = listSettings.motion == "LANDING_FOCUS"
    val observeGesture = listSettings.motion == "DOT_PULSE" ||
        (state.theme == LauncherTheme.PS4 && state.visualSettings.activePs4ListProfile().let { it.usesScrollInk || it.usesRowMotion })
    val animateRows = state.theme != LauncherTheme.PS4 &&
        state.visualSettings.motion != "NONE" && modernListProfiles.none { it.first == state.visualSettings.motion }
    val motionController = if (!reducedList && (animateRows || observeGesture)) {
        rememberAuraMotion(listState, listSettings)
    } else null
    val ps4InputFocus = remember { mutableStateOf<String?>(null) }
    val ps4FocusedKey = rememberPs4FocusedKey(listState, (state.theme == LauncherTheme.PS4 || landingFocus && !reducedList) && !state.appearance.highContrast, ps4InputFocus)
    var themeSaved by remember { mutableIntStateOf(0) }
    var alphabetJob by remember { mutableStateOf<kotlinx.coroutines.Job?>(null) }
    var previousWidgetCount by remember { mutableStateOf(widgetController.widgets.size) }
    LaunchedEffect(widgetController.widgets.size) {
        if (widgetController.widgets.size > previousWidgetCount) listState.scrollToItem(0)
        previousWidgetCount = widgetController.widgets.size
    }
    var showFavoritesEditor by rememberSaveable { mutableStateOf(false) }
    var popupApp by remember { mutableStateOf<LaunchableApp?>(null) }
    var showLauncherButtonSettings by rememberSaveable { mutableStateOf(false) }
    var showForecast by rememberSaveable { mutableStateOf(false) }
    var forecastOrigin by remember { mutableStateOf<androidx.compose.ui.geometry.Rect?>(null) }
    var showHiddenApps by rememberSaveable { mutableStateOf(false) }
    var showLetterJump by rememberSaveable { mutableStateOf(false) }
    var showThemePicker by rememberSaveable { mutableStateOf(false) }
    var showVisualSettings by rememberSaveable { mutableStateOf(false) }
    var showAlphabetSettings by rememberSaveable { mutableStateOf(false) }
    var showSoundSettings by rememberSaveable { mutableStateOf(false) }
    var showPersonalization by rememberSaveable { mutableStateOf(false) }
    var showWidgetPicker by rememberSaveable { mutableStateOf(false) }
    var showWeatherPicker by rememberSaveable { mutableStateOf(false) }
    var showHomeSettings by rememberSaveable { mutableStateOf(false) }
    var mediaArtworkOrigin by remember { mutableStateOf<androidx.compose.ui.geometry.Rect?>(null) }
    var showMediaControls by remember(state.theme, state.audioInfo.sessionId, state.headerSettings.showAudioWidget) { mutableStateOf(false) }
    var showStatusCenter by rememberSaveable { mutableStateOf(false) }
    var showQuickCenter by rememberSaveable { mutableStateOf(false) }
    var showDeviceShortcuts by rememberSaveable { mutableStateOf(false) }
    var quickTarget by rememberSaveable { mutableStateOf(QuickCenterTarget.PANEL) }
    var quickCenterOrigin by remember { mutableStateOf<androidx.compose.ui.geometry.Rect?>(null) }
    var quickArtworkOrigin by remember { mutableStateOf<MediaArtworkOrigin?>(null) }
    var miniArtworkBounds by remember { mutableStateOf<androidx.compose.ui.geometry.Rect?>(null) }
    var showStatusDiagnostics by rememberSaveable { mutableStateOf(false) }
    var showAvatar by rememberSaveable { mutableStateOf(false) }
    var showWeatherConnection by rememberSaveable { mutableStateOf(false) }
    var showDashboard by rememberSaveable { mutableStateOf(false) }
    var showNotificationHelp by rememberSaveable { mutableStateOf(false) }
    var iconTargetPackage by rememberSaveable { mutableStateOf<String?>(null) }
    var iconTargetTheme by rememberSaveable { mutableStateOf(state.theme.name) }
    var showIconSource by rememberSaveable { mutableStateOf(false) }
    var showFamilyIconPicker by rememberSaveable { mutableStateOf(false) }
    val searchFocus = remember { FocusRequester() }
    val compact = LocalConfiguration.current.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE
    val skin = LocalSkinStyle.current
    val context = LocalContext.current
    var clockTime by remember(locale) { mutableStateOf(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm", locale))) }
    val quickPrefs = remember(context) { context.getSharedPreferences("quick_center_shortcuts", 0) }
    var launcherButtonConfig by remember(quickPrefs) { mutableStateOf(loadLauncherButtonConfig(quickPrefs)) }
    DisposableEffect(quickPrefs) {
        val listener = android.content.SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == null || key == "launcher_button_tap" || key == "launcher_button_swipe_up") {
                launcherButtonConfig = loadLauncherButtonConfig(quickPrefs)
            }
        }
        quickPrefs.registerOnSharedPreferenceChangeListener(listener)
        onDispose { quickPrefs.unregisterOnSharedPreferenceChangeListener(listener) }
    }
    var miniTarget by remember(quickPrefs) {
        mutableStateOf(QuickCenterTarget.entries.firstOrNull {
            it.name == quickPrefs.getString("miniature", null)
        } ?: QuickCenterTarget.PANEL)
    }
    LaunchedEffect(miniTarget) {
        if (miniTarget == QuickCenterTarget.MEDIA) {
            miniTarget = QuickCenterTarget.PANEL
            quickPrefs.edit().putString("miniature", QuickCenterTarget.PANEL.name).apply()
        }
    }
    var pinnedQuickNote by remember(quickPrefs) { mutableStateOf(quickPrefs.getString("pinned_note", "").orEmpty()) }
    val timerStore = remember(context) { dev.senda.launcher.data.QuickTimers.get(context) }
    val quickTimers by timerStore.timers.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current
    androidx.compose.runtime.DisposableEffect(lifecycleOwner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE) {
                focusManager.clearFocus(force = true)
                keyboard?.hide()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }
    LaunchedEffect(locale, lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
          while (true) {
            clockTime = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm", locale))
            viewModel.refreshHeader()
            delay(60_000 - System.currentTimeMillis() % 60_000)
          }
        }
    }
    val searchInteractions = remember { MutableInteractionSource() }
    val searchFocused by searchInteractions.collectIsFocusedAsState()
    val searchActive = searchOpen || searchFocused || query.isNotBlank()
    LaunchedEffect(searchOpen) {
        if (searchOpen) {
            androidx.compose.runtime.withFrameNanos { }
            runCatching { searchFocus.requestFocus() }
            keyboard?.show()
        }
    }
    val lens = androidx.compose.animation.core.animateFloatAsState(
        if (sonyTheme && !sonyMotionReduced && searchActive) 1f else 0f,
        tween(if (sonyMotionReduced) 0 else 260, easing = Ps4Motion.easing), label = "search-lens",
    )
    val glowAlpha by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (searchFocused && state.visualSettings.glowEnabled) state.visualSettings.glowStrength / 100f else 0f,
        animationSpec = tween(if (state.visualSettings.reduceMotion) 100 else state.visualSettings.durationMs),
        label = "searchGlow",
    )
    val wallpaperUri = state.skinWallpapers[state.theme.name] ?: dev.senda.launcher.data.LocalRetroAssets.current?.wallpapers?.firstOrNull()?.uri
    val wallpaperBitmap = rememberLocalImage(wallpaperUri, 1920)
    val wallpaperPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(uri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            iconTargetPackage?.let { name -> viewModel.setSkinIconPackage(LauncherTheme.valueOf(iconTargetTheme), name, uri.toString()) }
        }
        iconTargetPackage = null
    }
    val onChooseIcon: (LaunchableApp) -> Unit = { app ->
        iconTargetPackage = app.packageName
        iconTargetTheme = state.theme.name
        showIconSource = true
    }

    var handledHomeRequest by remember { androidx.compose.runtime.mutableIntStateOf(state.homeRequest) }
    LaunchedEffect(state.homeRequest) {
        if (state.homeRequest != handledHomeRequest) {
            handledHomeRequest = state.homeRequest
            searchInput = androidx.compose.ui.text.input.TextFieldValue()
            searchOpen = false
            alphabetJob?.cancel()
            letterFlight = null
            browsingApps = false
            scope.launch { favoritesListState.scrollToItem(0) }
            showFavoritesEditor = false
            popupApp = null
            showLauncherButtonSettings = false
            showHiddenApps = false
            showLetterJump = false
            showThemePicker = false
            showVisualSettings = false; showAlphabetSettings = false; showSoundSettings = false
            showPersonalization = false
            showWeatherPicker = false
            showWidgetPicker = false
            showHomeSettings = false; showStatusCenter = false; showStatusDiagnostics = false
            showQuickCenter = false
            showMediaControls = false
            showDeviceShortcuts = false
            showAvatar = false; showWeatherConnection = false; showDashboard = false; showForecast = false
            showNotificationHelp = false
            showIconSource = false
            showFamilyIconPicker = false
            iconTargetPackage = null
            keyboard?.hide()
            focusManager.clearFocus()
            listState.scrollToItem(0)
        }
    }

    val visibleApps = remember(state.apps, state.hiddenPackages) {
        state.apps.filterNot { it.packageName in state.hiddenPackages }
    }
    val searchLabels = remember(visibleApps, locale) {
        normalizedAppLabels(visibleApps, locale)
    }
    val filteredApps = remember(visibleApps, searchLabels, query, locale, gamesOnly, browsingApps) {
        val normalized = normalizeSearchText(query, locale)
        val games = if (gamesOnly && browsingApps) visibleApps.filter { it.category == android.content.pm.ApplicationInfo.CATEGORY_GAME } else visibleApps
        if (normalized.isBlank()) games
        else games.filter { searchLabels[it.packageName].orEmpty().contains(normalized) }
    }
    val favoriteApps = remember(visibleApps, state.favoritePackages) {
        val appsByPackage = visibleApps.associateBy(LaunchableApp::packageName)
        state.favoritePackages.mapNotNull(appsByPackage::get)
    }
    val groups = remember(filteredApps, query, locale) {
        if (query.isNotBlank()) emptyMap()
        else filteredApps.groupBy { sectionLetterFor(it.label, locale) }
    }
    val groupLetters = remember(groups) {
        val collator = Collator.getInstance(locale)
        groups.keys.sortedWith { first, second -> collator.compare(first, second) }
    }
    BackHandler(enabled = true) {
        if (query.isNotEmpty() || searchFocused || searchOpen) {
            searchInput = androidx.compose.ui.text.input.TextFieldValue()
            searchOpen = false
        }
        else if (browsingApps) {
            alphabetJob?.cancel()
            letterFlight = null
            browsingApps = false
        }
        else scope.launch { favoritesListState.animateScrollToItem(0) }
        focusManager.clearFocus(force = true)
        keyboard?.hide()
    }

    val executeGesture: (GestureDirection) -> Unit = { direction ->
        val action = state.gestures[direction]
        when (action) {
            "SEARCH" -> { searchInput = androidx.compose.ui.text.input.TextFieldValue(); searchOpen = true }
            "NOTIFICATIONS" -> if (!NotificationShadeService.open()) showNotificationHelp = true
            "QUICK_MENU" -> {
                soundFeedback.play(SoundEvent.MENU)
                if (state.theme == LauncherTheme.PS4) showQuickCenter = true else showStatusCenter = true
            }
            "MEDIA_PANEL" -> { soundFeedback.play(SoundEvent.MENU); showMediaControls = true }
            "STATUS_CENTER" -> { soundFeedback.play(SoundEvent.MENU); showStatusCenter = true }
            "NONE" -> Unit
            else -> {
                val app = state.apps.firstOrNull { it.packageName == action.removePrefix("APP:") }
                if (app == null) android.widget.Toast.makeText(context, "La app del gesto no está disponible. Elige otra en Inicio y gestos.", android.widget.Toast.LENGTH_LONG).show()
                else { keyboard?.hide(); viewModel.launch(app) }
            }
        }
    }
    val lockDevice: () -> Unit = {
        if (!NotificationShadeService.lock()) showNotificationHelp = true
    }
    val recentApp = if (state.theme == LauncherTheme.PS4) visibleApps.firstOrNull {
        it.component.flattenToString() == state.lastLaunchedComponent
    } else null
    val mediaAvailable = state.headerSettings.showAudioWidget && state.audioInfo.isPlaying
    val hasPs4Session = state.theme == LauncherTheme.PS4 && state.audioInfo.sessionId != null && !state.audioInfo.generic
    val mediaControlsAvailable = mediaAvailable || (state.headerSettings.showAudioWidget && state.audioInfo.sessionId != null && !state.audioInfo.generic)
    LaunchedEffect(mediaControlsAvailable) {
        if (!mediaControlsAvailable) showMediaControls = false
    }
    val starts = remember(groupLetters, groups) {
        sectionStartIndices(groupLetters, groups.mapValues { it.value.size }, 0, false)
    }
    val activeLetter by remember(listState, starts) {
        derivedStateOf { starts.entries.lastOrNull { it.value <= listState.firstVisibleItemIndex }?.key ?: groupLetters.firstOrNull() }
    }
    val targetIndexFor: (String) -> Int = { letter -> starts[letter] ?: 0 }
    val rtl = androidx.compose.ui.platform.LocalLayoutDirection.current == androidx.compose.ui.unit.LayoutDirection.Rtl
    suspend fun arriveAtLetter(letter: String, origin: androidx.compose.ui.geometry.Offset?) {
        if (!query.isBlank()) return
        if (flyLetter && origin != null) {
            androidx.compose.runtime.withFrameNanos { }
            val destination = letterHeadings[letter]?.takeIf { it.isAttached }?.boundsInRoot()
            if (destination != null && !destination.isEmpty) {
                val inset = destination.height * .48f
                val x = if (rtl) destination.right - inset else destination.left + inset
                letterFlight = LetterFlight(letter, origin, androidx.compose.ui.geometry.Offset(x, destination.center.y))
                return
            }
        }
        letterArrival = letter to (letterArrival.second + 1)
    }
    val onSelectLetter: (String) -> Unit = { letter ->
        alphabetJob?.cancel()
        letterFlight = null
        val origin = railOrigins[letter]?.takeIf { it.isAttached }?.boundsInRoot()?.center
        browsingApps = true
        focusManager.clearFocus(force = true)
        keyboard?.hide()
        alphabetJob = scope.launch {
            catalogueListState.animateScrollToItem(targetIndexFor(letter))
            arriveAtLetter(letter, origin)
        }
    }
    val onScrubLetter: (String) -> Unit = { letter ->
        alphabetJob?.cancel()
        letterFlight = null
        browsingApps = true
        focusManager.clearFocus(force = true)
        keyboard?.hide()
        alphabetJob = scope.launch { catalogueListState.scrollToItem(targetIndexFor(letter)) }
    }
    val onReleaseLetter: (String) -> Unit = { letter ->
        val jump = alphabetJob
        val origin = railOrigins[letter]?.takeIf { it.isAttached }?.boundsInRoot()?.center
        alphabetJob = scope.launch {
            jump?.join()
            if (query.isBlank()) arriveAtLetter(letter, origin)
        }
    }

    val contextualAccent = state.theme == LauncherTheme.PS4 && !state.appearance.highContrast &&
        !searchActive
    val selectionTint = rememberPs4HeaderSelection(contextualAccent,
        sonyMotionReduced || state.visualSettings.menuEffect == "NONE", listState,
        ps4FocusedKey, visibleApps, recentApp, state.skinIcons, viewModel::icon)
    val ps4HeaderFold = if (state.theme == LauncherTheme.PS4) rememberPs4HeaderFold(listState, reducedList, searchActive || browsingApps) else null
    val decorationQuality = rememberDecorationQuality()
    val mediaAtmosphere = rememberMediaAtmosphere(state.audioInfo, state.visualSettings.reduceMotion,
        state.theme == LauncherTheme.PS4 && state.headerSettings.showAudioWidget)
    val wallpaperMotion = rememberPs4WallpaperMotion(state.theme == LauncherTheme.PS4,
        state.visualSettings, listState, ps4FocusedKey, searchActive)
    LaunchedEffect(wallpaperMotion, state.audioInfo.isPlaying, state.audioInfo.speed, mediaAtmosphere.color.value) {
        wallpaperMotion.applyMusicState(state.audioInfo.isPlaying, state.audioInfo.speed, mediaAtmosphere.color.value)
    }
    androidx.compose.runtime.CompositionLocalProvider(LocalPs4WallpaperMotion provides wallpaperMotion, LocalMediaAtmosphere provides mediaAtmosphere, LocalDecorationConstrained provides decorationQuality) {
    androidx.compose.runtime.CompositionLocalProvider(LocalMotionController provides motionController, LocalPs4FocusedKey provides ps4FocusedKey, LocalPs4InputFocus provides ps4InputFocus,
        LocalAppPopupRequest provides { app: LaunchableApp -> popupApp = app }) {
    Box(Modifier.fillMaxSize().nestedScroll(wallpaperMotion.connection)
        .then(if (state.theme == LauncherTheme.PS4) Modifier.ps4WallpaperTap(wallpaperMotion) else Modifier).semantics { testTagsAsResourceId = true }.then(if (!state.isLoading) Modifier.testTag("aura-home-ready") else Modifier).homeGestures { direction ->
        executeGesture(direction)
    }.pointerInput(state.lockGesture) {
        detectTapGestures(onLongPress = { showPersonalization = true }, onDoubleTap = if (state.lockGesture.onBackground) { { lockDevice() } } else null)
    }) {
        if (wallpaperBitmap != null && !state.appearance.highContrast) {
            Image(
                bitmap = wallpaperBitmap!!,
                contentDescription = null,
                modifier = if (state.theme == LauncherTheme.PS4) Modifier.fillMaxSize().ps4PersonalWallpaper(wallpaperMotion) else Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        }
        if (wallpaperBitmap != null && state.theme == LauncherTheme.PS4 && !state.appearance.highContrast)
            Ps4WallpaperFeedback(wallpaperMotion, Modifier.matchParentSize())
        val consoleBackground = state.theme == LauncherTheme.PS4 && wallpaperBitmap == null && !state.appearance.highContrast
        if (consoleBackground) Ps4Wallpaper(state.visualSettings.reduceMotion, Modifier.matchParentSize(), listState, strength = (100 - (state.themeFinishes[state.theme.name]?.wallpaperDim ?: 64)) / 40f)
        Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (consoleBackground) Brush.verticalGradient(listOf(androidx.compose.ui.graphics.Color.Transparent, androidx.compose.ui.graphics.Color.Transparent)) else if (wallpaperBitmap == null || state.appearance.highContrast) skin.wallpaper else wallpaperReadabilityScrim(state.themeFinishes[state.theme.name]?.wallpaperDim ?: 64, MaterialTheme.colorScheme.onBackground))
            .then(if (wallpaperBitmap == null && !state.appearance.highContrast && !consoleBackground) Modifier.skinPattern(skin) else Modifier)
            .then(Modifier.sonyThemeReveal(skin.accent, MaterialTheme.colorScheme.surface) { themeReveal.value })
            .imePadding()
            .padding(WindowInsets.statusBars.union(WindowInsets.navigationBars).asPaddingValues())
            .padding(horizontal = 22.dp),
    ) {
        val homeDensity = LocalDensity.current
        val minimumRow = if (state.theme == LauncherTheme.PS4)
            maxOf(state.appearance.rowHeight, state.appearance.iconSize + 18) else state.appearance.rowHeight
        val homeWindowHeight = LocalWindowInfo.current.containerSize.height
        val homePosition = state.headerSettings.homePositionPercent.coerceIn(0, 40)
        val allowHomeOffset = !browsingApps && !searchActive && !compact
        val homeOffset by remember(homeDensity, homeWindowHeight, homePosition, minimumRow, allowHomeOffset) {
            derivedStateOf {
                if (!allowHomeOffset || homePosition == 0) 0.dp else with(homeDensity) {
                    val requested = homeWindowHeight * homePosition / 100
                    val capacity = (listCapacityPx - (minimumRow * 2).dp.roundToPx()).coerceAtLeast(0)
                    minOf(requested, capacity).toDp()
                }
            }
        }
        Spacer(Modifier.height(homeOffset + if (compact) 4.dp else 14.dp))
        Header(
            theme = state.theme,
            selectionTint = selectionTint.animated.takeIf { contextualAccent },
            clockTime = clockTime,
            avatarUri = state.avatarUri,
            widgetController = widgetController,
            weatherPackage = state.weatherPackage ?: "hr.dtakac.prognoza",
            reduceMotion = state.visualSettings.reduceMotion,
            weatherMotion = state.headerSettings.weatherMotion,
            clockMotion = state.headerSettings.ps4ClockMotion,
            headerDialogueEnabled = state.visualSettings.headerDialogueEnabled,
            confirmation = themeSaved,
            onAvatar = { showAvatar = true },
            onWeatherConnection = { showWeatherConnection = true },
            onDashboard = { showDashboard = true },
            weatherAppLabel = state.apps.firstOrNull { it.packageName == state.weatherPackage }?.label,
            onOpenAlarms = { openAlarms(context) },
            onOpenCalendar = { openCalendar(context) },
            onOpenWeather = {
                val weatherApp = state.apps.firstOrNull { it.packageName == (state.weatherPackage ?: "hr.dtakac.prognoza") }
                if (weatherApp != null) viewModel.launch(weatherApp) else showWeatherPicker = true
            },
            onEditFavorites = { showFavoritesEditor = true },
            onManageHiddenApps = { showHiddenApps = true },
            onChooseTheme = { viewModel.clearThemeError(); showThemePicker = true },
            onLetterJump = { showLetterJump = true },
            letterJumpEnabled = query.isBlank() && groupLetters.isNotEmpty(),
            onVisualSettings = { showVisualSettings = true },
            onAlphabetSettings = { showAlphabetSettings = true },
            onSoundSettings = { showSoundSettings = true },
            onPersonalization = { showPersonalization = true },
            onHomeSettings = { showHomeSettings = true },
            onStatusCenter = { showStatusCenter = true },
            onGesture = executeGesture,
            onDoubleTap = if (state.lockGesture.onLogo) lockDevice else null,
            onChooseWeatherApp = { showWeatherPicker = true },
            onChooseWidgets = { showWidgetPicker = true },
            showMotivationalHeader = state.headerSettings.showMotivationalHeader,
            clockSize = state.headerSettings.clockSize,
            headerHeight = state.headerSettings.headerHeight,
            foldProgress = ps4HeaderFold,
            onDeviceShortcuts = { showDeviceShortcuts = true },
            onWeatherPanel = { forecastOrigin = it; showForecast = true },
            onOpenMediaControls = if (mediaControlsAvailable) ({ mediaArtworkOrigin = null; showMediaControls = true }) else null,
            ps4Activity = state.ps4Activity,
        )
        if (dashboardBlocks(state,widgetController,BlockAnchor.HEADER).isNotEmpty()) {
            val dashboardLimit = with(LocalDensity.current) { (LocalWindowInfo.current.containerSize.height * .28f).toDp() }.coerceIn(120.dp,300.dp)
            Column(Modifier.fillMaxWidth().heightIn(max = dashboardLimit).verticalScroll(rememberScrollState())) {
                DashboardGroup(state,widgetController,BlockAnchor.HEADER) { showHomeSettings = true }
            }
        }
        Spacer(Modifier.height(if (compact) 4.dp else 10.dp))

        if (!isDefaultHome) {
            DefaultHomeNotice(state.theme, onChooseHome)
            Spacer(Modifier.height(6.dp))
        }

        AnimatedVisibility(
            visible = searchActive,
            enter = if (sonyMotionReduced) fadeIn(tween(0)) else fadeIn(tween(180, easing = Ps4Motion.easing)) + expandVertically(tween(220, easing = Ps4Motion.easing)),
            exit = if (sonyMotionReduced) fadeOut(tween(0)) else fadeOut(tween(140, easing = Ps4Motion.easing)) + shrinkVertically(tween(180, easing = Ps4Motion.easing)),
        ) {
            Column(Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                ThemedSearchField(
                    theme = state.theme, query = searchInput, onQuery = { searchInput = it },
                    onClear = {
                        searchInput = androidx.compose.ui.text.input.TextFieldValue()
                        searchOpen = false
                        focusManager.clearFocus(force = true)
                        keyboard?.hide()
                    },
                    onSearch = { focusManager.clearFocus(force = true); keyboard?.hide() }, focus = searchFocus,
                    interactions = searchInteractions, glow = { glowAlpha },
                    heightDp = state.headerSettings.searchHeight, expansion = lens,
                )
            }
        }

        if (state.errorMessage != null) {
            Spacer(Modifier.height(10.dp))
            ErrorBanner(state.errorMessage.orEmpty(), viewModel::refreshApps)
        }

        AnimatedVisibility(
            visible = browsingApps && !searchActive,
            enter = if (sonyMotionReduced) fadeIn(tween(0)) else fadeIn(tween(180, easing = Ps4Motion.easing)) + expandVertically(tween(200, easing = Ps4Motion.easing)),
            exit = if (sonyMotionReduced) fadeOut(tween(0)) else fadeOut(tween(140, easing = Ps4Motion.easing)) + shrinkVertically(tween(160, easing = Ps4Motion.easing)),
        ) {
            Row(
                Modifier.fillMaxWidth().padding(bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                TextButton(
                    onClick = {
                        alphabetJob?.cancel()
                        letterFlight = null
                        gamesOnly = false
                        browsingApps = false
                    },
                    modifier = Modifier.heightIn(min = 48.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                ) {
                    Text("← Inicio", style = MaterialTheme.typography.labelLarge)
                }
                if (state.theme == LauncherTheme.PS4) {
                    val activePill = gamesOnly
                    TextButton(
                        onClick = { gamesOnly = !gamesOnly },
                        modifier = Modifier.heightIn(min = 48.dp),
                        colors = ButtonDefaults.textButtonColors(
                            contentColor = if (activePill) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        ),
                    ) {
                        Text(
                            if (activePill) "Juegos · Activo" else "Juegos",
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.semantics {
                                stateDescription = if (activePill) "Filtro de juegos activo" else "Sin filtro de juegos"
                            },
                        )
                    }
                }
            }
        }
        Box(Modifier.fillMaxWidth().weight(1f).onGloballyPositioned {
            val bounds = it.boundsInRoot()
            if (alphabetViewport.value != bounds) alphabetViewport.value = bounds
            val capacity = it.size.height + with(homeDensity) { homeOffset.roundToPx() }
            if (listCapacityPx != capacity) listCapacityPx = capacity
        }.then(
            if (sonyTheme && !sonyMotionReduced) Modifier.sonySearchLens(skin.accent) { lens.value }
            else Modifier
        )) {
        when {
            state.isLoading && state.apps.isEmpty() -> LoadingState()
            state.apps.isEmpty() -> EmptyState(
                title = "No encontramos apps lanzables",
                detail = "Cuando haya apps disponibles, aparecerán aquí.",
                onRefresh = viewModel::refreshApps,
            )
            filteredApps.isEmpty() -> EmptyState(
                title = when {
                    gamesOnly -> "No hay juegos instalados"
                    query.isBlank() -> "Todas las apps están ocultas"
                    else -> "Sin coincidencias"
                },
                detail = when {
                    gamesOnly -> "El filtro usa la categoría de juego que declara Android. Toca Juegos para ver todas las apps."
                    query.isBlank() -> "Puedes volver a mostrarlas desde la gestión de apps."
                    else -> "Prueba con otra parte del nombre."
                },
                onRefresh = {
                    when {
                        gamesOnly -> gamesOnly = false
                        query.isBlank() -> showHiddenApps = true
                        else -> { searchInput = androidx.compose.ui.text.input.TextFieldValue(); searchOpen = false }
                    }
                },
                actionLabel = when {
                    gamesOnly -> "Ver todas"
                    query.isBlank() -> "Gestionar apps"
                    else -> "Limpiar búsqueda"
                },
            )
            query.isNotBlank() -> {
                val searchKey = rememberPs4FocusedKey(searchListState,
                    state.theme == LauncherTheme.PS4 || landingFocus && !reducedList, ps4InputFocus)
                val searchMotion = if (!reducedList && (animateRows || observeGesture)) {
                    rememberAuraMotion(searchListState, listSettings)
                } else null
                androidx.compose.runtime.CompositionLocalProvider(LocalPs4FocusedKey provides searchKey,
                    LocalMotionController provides searchMotion) {
                SearchResults(
                apps = filteredApps,
                favoritePackages = state.favoritePackages.toSet(),
                skinName = state.theme.name,
                skinTitle = state.theme.title,
                skinIcons = state.skinIcons,
                listState = searchListState,
                visualSettings = listSettings,
                onLaunch = { soundFeedback.play(SoundEvent.LAUNCH); keyboard?.hide(); viewModel.launch(it) },
                onToggleFavorite = { app -> viewModel.toggleFavorite(app) { soundFeedback.play(SoundEvent.FAVORITE) } },
                onLoadIcon = viewModel::icon,
                onHide = viewModel::toggleHidden,
                onChooseIcon = onChooseIcon,
                onResetIcon = { viewModel.setSkinIcon(state.theme, it, null) },
                )
                }
            }
            else -> {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AnimatedContent(
                        targetState = browsingApps,
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        transitionSpec = {
                            if (sonyMotionReduced) {
                                fadeIn(tween(0)) togetherWith fadeOut(tween(0))
                            } else if (targetState) {
                                (fadeIn(tween(220, easing = Ps4Motion.easing)) + slideInVertically(tween(240, easing = Ps4Motion.easing)) { it / 16 }) togetherWith
                                    (fadeOut(tween(150, easing = Ps4Motion.easing)) + slideOutVertically(tween(160, easing = Ps4Motion.easing)) { -it / 24 })
                            } else {
                                (fadeIn(tween(200, easing = Ps4Motion.easing)) + slideInVertically(tween(220, easing = Ps4Motion.easing)) { -it / 20 }) togetherWith
                                    (fadeOut(tween(140, easing = Ps4Motion.easing)) + slideOutVertically(tween(150, easing = Ps4Motion.easing)) { it / 20 })
                            }
                        },
                        label = "home-catalogue-switch",
                    ) { showCatalogue ->
                        AppSections(
                            modifier = Modifier.fillMaxSize(),
                            widgetController = widgetController,
                            dashboardState = state,
                            onCalendarPermission = { showHomeSettings = true },
                            favoriteApps = favoriteApps,
                            allApps = filteredApps,
                            groups = groups,
                            groupLetters = groupLetters,
                            favoritePackages = state.favoritePackages.toSet(),
                            skinName = state.theme.name,
                            skinTitle = state.theme.title,
                            skinIcons = state.skinIcons,
                            visualSettings = listSettings,
                            listState = if (showCatalogue) catalogueListState else favoritesListState,
                            onLaunch = { soundFeedback.play(SoundEvent.LAUNCH); keyboard?.hide(); viewModel.launch(it) },
                            onToggleFavorite = { app -> viewModel.toggleFavorite(app) { soundFeedback.play(SoundEvent.FAVORITE) } },
                            onLoadIcon = viewModel::icon,
                            onHide = viewModel::toggleHidden,
                            onChooseIcon = onChooseIcon,
                            onResetIcon = { viewModel.setSkinIcon(state.theme, it, null) },
                            letterArrival = letterArrival,
                            selectionTint = selectionTint.animated.takeIf { contextualAccent },
                            onHeadingPositioned = if (flyLetter) ({ letter, coordinates -> letterHeadings[letter] = coordinates }) else null,
                            catalogue = showCatalogue,
                            onManageFavorites = { showFavoritesEditor = true },
                            onBrowseAll = {
                                alphabetJob?.cancel()
                                letterFlight = null
                                browsingApps = true
                            },
                        )
                    }
                    AlphabetRail(
                        theme = state.theme,
                        letters = groupLetters,
                        modifier = Modifier.testTag("aura-alphabet-rail").width(if (compact || LocalDensity.current.fontScale >= 1.4f) MotionTokens.railLandscape else MotionTokens.railPortrait).fillMaxHeight(),
                        selectedLetter = activeLetter,
                        visualSettings = state.visualSettings,
                        onClick = onSelectLetter,
                        onScrub = onScrubLetter,
                        onRelease = onReleaseLetter,
                        onLetterPositioned = if (flyLetter) ({ letter, coordinates -> railOrigins[letter] = coordinates }) else null,
                        idle = !browsingApps,
                    )
                }
            }
        }
        }
        if (!searchActive) {
            fun openQuickCenter(origin: androidx.compose.ui.geometry.Rect?, target: QuickCenterTarget) {
                quickCenterOrigin = origin
                quickArtworkOrigin = miniArtworkBounds?.takeIf { target == QuickCenterTarget.MEDIA && miniTarget == QuickCenterTarget.MEDIA }
                    ?.let { MediaArtworkOrigin(it, mediaArtworkKey(state.audioInfo)) }
                quickTarget = target
                soundFeedback.play(SoundEvent.MENU)
                viewModel.refreshHeader()
                timerStore.expire()
                showQuickCenter = true
                viewModel.recordQuickCenterOpen()
            }
            ThemedQuickCenter {
                if (miniTarget != QuickCenterTarget.PANEL && miniTarget != QuickCenterTarget.MEDIA) {
                    QuickCenterMiniature(miniTarget,
                        state.audioInfo.takeIf { mediaControlsAvailable } ?: dev.senda.launcher.data.ActiveAudioInfo(),
                        pinnedQuickNote, quickTimers, timerStore,
                        hideArtwork = showQuickCenter && quickTarget == QuickCenterTarget.MEDIA && !sonyMotionReduced && !LocalThemePreview.current &&
                            state.visualSettings.menuEffect != "NONE" && state.visualSettings.mediaDetailsMotionEnabled,
                        onArtworkPositioned = { miniArtworkBounds = it }) { openQuickCenter(it, miniTarget) }
                }
                fun runButtonAction(action: String, origin: androidx.compose.ui.geometry.Rect?) {
                    when (action) {
                        "QUICK_CENTER" -> openQuickCenter(origin, QuickCenterTarget.PANEL)
                        "SEARCH" -> {
                            searchOpen = true
                        }
                        else -> {
                            val app = launcherButtonApp(action, state.apps)
                            if (app != null) viewModel.launch(app)
                            else android.widget.Toast.makeText(context, "La aplicación elegida no está disponible", android.widget.Toast.LENGTH_SHORT).show()
                        }
                    }
                }
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    QuickCenterButton(selectionTint.animated.takeIf { contextualAccent },
                        label = launcherButtonActionLabel(launcherButtonConfig.tapAction, state.apps),
                        icon = if (launcherButtonConfig.tapAction == "SEARCH") "search" else "layers",
                        swipeUpLabel = launcherButtonActionLabel(launcherButtonConfig.swipeUpAction, state.apps),
                        onSwipeUp = { runButtonAction(launcherButtonConfig.swipeUpAction, it) },
                        onConfigure = { showLauncherButtonSettings = true },
                        compact = true,
                    ) { runButtonAction(launcherButtonConfig.tapAction, it) }
                }
            }
        }
        }
        if (flyLetter && !searchActive) {
            letterFlight?.let { flight ->
                LetterTravel(flight, Modifier.align(androidx.compose.ui.AbsoluteAlignment.TopLeft)) {
                    if (letterFlight == flight) {
                        letterFlight = null
                        letterArrival = flight.letter to (letterArrival.second + 1)
                    }
                }
            }
        }
        if (!searchActive && !LocalThemePreview.current) {
            NiagaraAlphabetEdge(groupLetters, alphabetViewport, onScrubLetter) { letter ->
                val pending = alphabetJob
                alphabetJob = scope.launch {
                    pending?.join()
                    letterFlight = null
                    letterArrival = letter to (letterArrival.second + 1)
                }
            }
        }
    }

    } // Motion controller provider

    if (showLauncherButtonSettings) LauncherButtonSettings(launcherButtonConfig, visibleApps,
        onChange = { launcherButtonConfig = it; saveLauncherButtonConfig(quickPrefs, it) },
        onDismiss = { showLauncherButtonSettings = false })
    popupApp?.let { app ->
        AppPopup(app, visibleApps, state.theme,
            onLaunch = { popupApp = null; viewModel.launch(it) },
            onDismiss = { popupApp = null }, onAddWidget = widgetController::add,
            onLoadIcon = viewModel::icon, customIcons = state.skinIcons)
    }
    if (showQuickCenter) {
        val audio = state.audioInfo
        ThemedQuickCenter {
            QuickCenter(
                audio = audio.takeIf { mediaControlsAvailable },
                alarmAt = state.headerInfo.alarmAt,
                event = state.headerInfo.event.takeIf { state.headerSettings.showCalendar && state.headerInfo.calendarPermission },
                reduced = sonyMotionReduced,
                origin = quickCenterOrigin,
                artworkOrigin = quickArtworkOrigin,
                appAccent = selectionTint.settled.value.takeIf { contextualAccent },
                target = quickTarget,
                miniTarget = miniTarget,
                onMiniTargetChange = {
                    miniTarget = it
                    quickPrefs.edit().putString("miniature", it.name).apply()
                },
                pinnedNote = pinnedQuickNote,
                onSavePinnedNote = {
                    pinnedQuickNote = it
                    quickPrefs.edit().putString("pinned_note", it).apply()
                },
                timers = quickTimers,
                timerStore = timerStore,
                onDismiss = { showQuickCenter = false },
                showMusic = state.headerSettings.showAudioWidget,
                decorationConstrained = decorationQuality,
                onOpenMediaDetails = if (hasPs4Session) ({ origin ->
                    mediaArtworkOrigin = origin
                    showMediaControls = true
                }) else null,
                onPrevious = { viewModel.previousAudio(audio.sessionId) },
                onSeek = { viewModel.seekAudio(audio.sessionId, it) },
                onPlayback = {
                    if (audio.isPlaying) viewModel.pauseAudio(audio.sessionId)
                    else viewModel.resumeAudio(audio.sessionId)
                },
                onNext = { viewModel.nextAudio(audio.sessionId) },
                onOpenMediaSource = {
                    showQuickCenter = false
                    viewModel.openAudioApp(audio.sessionId)
                },
                onAlarm = { showQuickCenter = false; openNextAlarm(context) },
                onEvent = { showQuickCenter = false; openAgenda(context, it) },
                onCalendar = { showQuickCenter = false; openCalendar(context) },
                onOpenPlayer = {
                    showQuickCenter = false
                    if (audio.sessionId != null) viewModel.openAudioApp(audio.sessionId)
                    else {
                        searchInput = androidx.compose.ui.text.input.TextFieldValue("música")
                        searchOpen = true
                    }
                },
            )
        } // ThemedQuickCenter
    }

    if (showDeviceShortcuts && dev.senda.launcher.ui.theme.historicalProfile(state.theme) != null) {
        AuraAlertDialog(
            onDismissRequest = { showDeviceShortcuts = false },
            title = { Text("Accesos del dispositivo") },
            text = {
                QuickCenterActions(
                    onSearch = {
                        showDeviceShortcuts = false
                        searchOpen = true
                    },
                    onSettings = { action -> showDeviceShortcuts = false; action() },
                )
            },
            confirmButton = { TextButton(onClick = { showDeviceShortcuts = false }) { Text("Cerrar") } },
        )
    }

    if (showIconSource) AuraAlertDialog(onDismissRequest = { showIconSource = false; iconTargetPackage = null },
        title = { Text("Elegir icono") }, text = {
            Column(Modifier.heightIn(max = 300.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Se guarda solo para esta app y este tema. Normales conserva el símbolo de Android.", style = MaterialTheme.typography.bodySmall)
                TextButton(onClick = { showIconSource = false; showFamilyIconPicker = true }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Dibujos de las familias Aura") }
                TextButton(onClick = { showIconSource = false; wallpaperPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Imagen de mi galería") }
            }
        }, confirmButton = { TextButton(onClick = { showIconSource = false; iconTargetPackage = null }) { Text("Cancelar") } })
    if (showFamilyIconPicker) IconFamilyDialog(LauncherTheme.valueOf(iconTargetTheme), onUse = {}, onDismiss = { showFamilyIconPicker = false; iconTargetPackage = null }, onPick = { icon, artworkTheme ->
        iconTargetPackage?.let { name -> viewModel.setFamilyIcon(LauncherTheme.valueOf(iconTargetTheme), name, artworkTheme, icon) }
        showFamilyIconPicker = false; iconTargetPackage = null
    })
    if (showLetterJump) LetterJumpDialog(groupLetters, onSelect = { showLetterJump = false; onSelectLetter(it) }, onDismiss = { showLetterJump = false })
    if (showSoundSettings) SoundSettingsDialog(state.soundSettings, state.theme, viewModel::setSoundSettings) { showSoundSettings = false }
    if (showAvatar) AvatarDialog(state,viewModel) { showAvatar = false }
    if (showWeatherConnection) WeatherConnectionDialog(state,widgetController,onSettings=viewModel::setHeaderSettings,
        onOpen = { val app = state.apps.firstOrNull { it.packageName == (state.weatherPackage ?: "hr.dtakac.prognoza") }; if(app != null) viewModel.launch(app) else showWeatherPicker = true },
        onChooseApp = { showWeatherConnection = false; showWeatherPicker = true }, onDismiss = { showWeatherConnection = false })
    if (showMediaControls && mediaControlsAvailable) {
        val closeMedia = { showMediaControls = false }
        val reduced = state.visualSettings.reduceMotion || state.appearance.highContrast ||
            LocalSystemPowerSaving.current || !android.animation.ValueAnimator.areAnimatorsEnabled()
        val openAudio: (String?) -> Unit = { sessionId ->
            closeMedia()
            viewModel.openAudioApp(sessionId)
        }
        if (hasPs4Session) {
            MediaDetails(
                info = state.audioInfo,
                origin = mediaArtworkOrigin,
                reduced = reduced,
                onDismiss = closeMedia,
                onSeek = viewModel::seekAudio,
                onPause = viewModel::pauseAudio,
                onResume = viewModel::resumeAudio,
                onOpen = openAudio,
                onPrevious = viewModel::previousAudio,
                onNext = viewModel::nextAudio,
            )
        } else {
            AuraAlertDialog(
                onDismissRequest = closeMedia,
                title = { Text("Reproductor") },
                text = {
                    ThemedAudioWidget(
                        audioInfo = state.audioInfo,
                        theme = state.theme,
                        reduceMotion = reduced,
                        onOpenAudio = openAudio,
                        onPause = viewModel::pauseAudio,
                        onPrevious = viewModel::previousAudio,
                        onNext = viewModel::nextAudio,
                        onEnableAccess = { closeMedia(); showHomeSettings = true },
                    )
                },
                confirmButton = { TextButton(onClick = closeMedia) { Text("Cerrar") } },
            )
        }
    }
    if (showDashboard && state.dashboardLoaded) DashboardEditorDialog(state,viewModel,widgetController,onAddWidget = { showDashboard = false; showWidgetPicker = true }) { showDashboard = false }
    if (showPersonalization) PersonalizationDialog(state, viewModel, onExportSettings, onImportSettings) { showPersonalization = false }
    if (state.restoreSummary != null) AuraAlertDialog(
        onDismissRequest = { if (!state.backupBusy) viewModel.cancelRestore() },
        title = { Text("Restaurar configuración") },
        text = { Text(state.restoreSummary!!) },
        confirmButton = { TextButton(onClick = viewModel::confirmRestore, enabled = !state.backupBusy) { Text("Restaurar ajustes") } },
        dismissButton = { TextButton(onClick = viewModel::cancelRestore, enabled = !state.backupBusy) { Text("Cancelar") } },
    )
    if (showWidgetPicker) WidgetPickerDialog(widgetController) { showWidgetPicker = false }
    if (showFavoritesEditor) {
        FavoritesReorderDialog(
            favorites = favoriteApps,
            onSave = viewModel::setFavorites,
            onDismiss = { showFavoritesEditor = false },
        )
    }
    if (showHiddenApps) {
        HiddenAppsDialog(
            hiddenApps = state.apps.filter { it.packageName in state.hiddenPackages },
            onShowApp = viewModel::toggleHidden,
            onDismiss = { showHiddenApps = false },
        )
    }
    if (showThemePicker) ThemeEditorDialog(state, viewModel, widgetController, onSaved = { themeSaved++ }) { showThemePicker = false }
    if (showStatusCenter) {
        val saving = LocalSystemPowerSaving.current
        val battery = context.getSystemService(android.os.BatteryManager::class.java)
            ?.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_CAPACITY)
        val batteryStatus = battery?.takeIf { it in 0..100 }?.let { "Batería $it%" } ?: "Batería no disponible"
        val playbackStatus = if (state.audioInfo.isPlaying) state.audioInfo.title ?: "Reproducción activa" else "Sin reproducción activa"
        fun statusAction(action: () -> Unit): () -> Unit = { showStatusCenter = false; action() }
        StatusCenter(
            theme = state.theme,
            items = listOf(
                StatusItem("Inicio", if (isDefaultHome) "Aura es el inicio predeterminado" else "Otro inicio está seleccionado",
                    "Elegir inicio", statusAction(onChooseHome)),
                StatusItem("Reproductor", if (state.audioInfo.mediaAccess) "Acceso multimedia habilitado" else "Modo básico",
                    "Configurar reproductor", statusAction { dev.senda.launcher.MediaAccessService.openSettings(context) }),
                StatusItem("Clima", if (widgetController.manager.getAppWidgetInfo(widgetController.weatherWidgetId) != null) "Widget conectado" else "Widget pendiente de conexión",
                    "Conectar clima", statusAction { showWeatherConnection = true }),
                StatusItem("Widgets", "${widgetController.widgets.size} configurados",
                    "Organizar widgets", statusAction { showDashboard = true }),
                StatusItem("Agenda", if (state.headerInfo.calendarPermission) "Permiso concedido" else "Permiso pendiente",
                    "Configurar agenda", statusAction { showHomeSettings = true }),
                StatusItem("Respaldo", state.backupMessage ?: "Exporta una copia para conservar tu configuración",
                    "Abrir respaldo", statusAction { showPersonalization = true }),
                StatusItem("Movimiento", if (LocalLightMode.current) "Modo ligero activo" else if (saving) "Ahorro del sistema activo" else "Preferencias visuales activas",
                    "Movimiento y efectos", statusAction { showVisualSettings = true }, group = "Rendimiento"),
                StatusItem("Fluidez", "Muestra local de hasta 60 segundos",
                    "Abrir diagnóstico", statusAction { showStatusDiagnostics = true }, group = "Rendimiento"),
            ),
            movementStatus = "Conexiones y configuración de Aura",
            onDismiss = { showStatusCenter = false },
        )
    }
    if (showStatusDiagnostics) FrameDiagnosticsDialog(LocalLightMode.current, LocalSetLightMode.current) { showStatusDiagnostics = false }
    if (showHomeSettings) HomeSettingsDialog(state, viewModel, onRequestCalendar, onAppPermissions, { showNotificationHelp = true }) { showHomeSettings = false }
    if (showNotificationHelp) AuraAlertDialog(
        onDismissRequest = { showNotificationHelp = false }, title = { Text("Gestos del dispositivo") },
        text = { Text("Para bloquear con doble toque o abrir notificaciones, activa Aura · Gestos del dispositivo en Accesibilidad. Android mostrará una autorización amplia. Aura usa estas dos acciones solo cuando ejecutas el gesto; no recupera el contenido de las pantallas. Puedes desactivar el acceso cuando quieras. Una instalación por APK puede requerir permitir ajustes restringidos.") },
        confirmButton = { TextButton(onClick = { showNotificationHelp = false; onNotificationSettings() }) { Text("Abrir accesibilidad") } },
        dismissButton = { TextButton(onClick = { showNotificationHelp = false }) { Text("Ahora no") } },
    )
    if (showVisualSettings) VisualSettingsDialog(
        current = storedState.visualSettings,
        onChange = viewModel::setVisualSettings,
        onDismiss = { showVisualSettings = false },
        onAlphabetSettings = { showVisualSettings = false; showAlphabetSettings = true },
        ps4 = state.theme == LauncherTheme.PS4,
    )
    if (showForecast) WeatherForecastPanel(
        widgetController.weatherReading?.takeIf {
            widgetController.manager.getAppWidgetInfo(widgetController.weatherWidgetId)?.provider?.packageName ==
                (state.weatherPackage ?: "hr.dtakac.prognoza")
        }, state.headerSettings.weatherMotion,
        state.visualSettings.reduceMotion || state.appearance.highContrast,
        forecastOrigin,
        onOpenProvider = {
            showForecast = false
            val app = state.apps.firstOrNull { it.packageName == (state.weatherPackage ?: "hr.dtakac.prognoza") }
            if (app != null) viewModel.launch(app) else showWeatherPicker = true
        },
        onConfigure = { showForecast = false; showWeatherConnection = true },
        onDismiss = { showForecast = false },
    )
    if (showAlphabetSettings) AlphabetSettingsDialog(state.theme,storedState.visualSettings,viewModel::setVisualSettings){showAlphabetSettings=false}
    if (showWeatherPicker) WeatherAppDialog(
        apps = state.apps,
        selectedPackage = state.weatherPackage,
        onSelect = { packageName -> viewModel.setWeatherPackage(packageName); showWeatherPicker = false },
        onDismiss = { showWeatherPicker = false },
    )
    } // Wallpaper coordination also covers modal panels.
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun Header(
    theme: LauncherTheme,
    clockTime: String,
    avatarUri: String?,
    widgetController: WidgetController,
    weatherPackage: String,
    reduceMotion: Boolean,
    weatherMotion: dev.senda.launcher.data.WeatherMotionSettings,
    onAvatar: () -> Unit,
    onWeatherConnection: () -> Unit,
    onDashboard: () -> Unit,
    weatherAppLabel: String?,
    onOpenAlarms: () -> Unit,
    onOpenCalendar: () -> Unit,
    onOpenWeather: () -> Unit,
    onEditFavorites: () -> Unit,
    onManageHiddenApps: () -> Unit,
    onChooseTheme: () -> Unit,
    onLetterJump: () -> Unit,
    letterJumpEnabled: Boolean,
    onVisualSettings: () -> Unit,
    onAlphabetSettings: () -> Unit,
    onSoundSettings: () -> Unit,
    onPersonalization: () -> Unit,
    onHomeSettings: () -> Unit,
    onStatusCenter: () -> Unit = {},
    onGesture: (GestureDirection) -> Unit,
    onDoubleTap: (() -> Unit)?,
    onChooseWeatherApp: () -> Unit,
    onChooseWidgets: () -> Unit,
    showMotivationalHeader: Boolean = true,
    onOpenMediaControls: (() -> Unit)? = null,
    foldProgress: androidx.compose.runtime.State<Float>? = null,
    onDeviceShortcuts: () -> Unit = {},
    clockMotion: dev.senda.launcher.data.Ps4ClockMotion = dev.senda.launcher.data.Ps4ClockMotion.MARKED,
    confirmation: Int = 0,
    clockSize: Int = 48,
    headerHeight: Int = 120,
    onWeatherPanel: ((androidx.compose.ui.geometry.Rect?) -> Unit)? = null,
    headerDialogueEnabled: Boolean = true,
    selectionTint: androidx.compose.runtime.State<androidx.compose.ui.graphics.Color>? = null,
    ps4Activity: dev.senda.launcher.data.Ps4Activity = dev.senda.launcher.data.Ps4Activity(),
) {
    val locale = LocalConfiguration.current.locales[0]
    val preview = LocalThemePreview.current
    var themeMenuExpanded by remember { mutableStateOf(false) }
    var unlockSettings by remember { mutableStateOf(false) }
    var diagnosticsShown by remember { mutableStateOf(false) }
    var trophiesShown by remember { mutableStateOf(false) }
    if (!preview && trophiesShown) Ps4TrophyRoom(ps4Activity) { trophiesShown = false }
    if (!preview && diagnosticsShown) FrameDiagnosticsDialog(LocalLightMode.current, LocalSetLightMode.current) { diagnosticsShown = false }
    if (!preview && unlockSettings) UnlockSettingsDialog(theme) { unlockSettings = false }
    val soundFeedback = LocalSoundFeedback.current
    val today = LocalDate.now().format(DateTimeFormatter.ofPattern("d MMM", locale))
        .replaceFirstChar { if (it.isLowerCase()) it.titlecase(locale) else it.toString() }
    if (theme == LauncherTheme.PS4) {
        val window = LocalWindowInfo.current.containerSize
        val compactHeader = with(LocalDensity.current) {
            window.height.toDp() < 530.dp || window.width.toDp() < 350.dp || fontScale > 1.35f
        }
        val motionReduced = reduceMotion || LocalAppearance.current.highContrast || LocalThemePreview.current || LocalSystemPowerSaving.current
        val compactOnScroll by remember(foldProgress) { derivedStateOf { (foldProgress?.value ?: 0f) >= PS4_HEADER_COMPACT_PHASE } }
        val fullyOpen by remember(foldProgress) { derivedStateOf { (foldProgress?.value ?: 0f) == 0f } }
        val entry = LocalPs4EntryProgress.current
        val entryIntensity = LocalPs4EntryIntensity.current
        val commit = dev.senda.launcher.ui.theme.rememberClockChange(confirmation.toString(), theme, motionReduced, durationMs = 320)
        val accent = MaterialTheme.colorScheme.primary
        val signal = if (motionReduced) Modifier else Modifier.ps4HeaderSweep(commit, accent, .6f)
        val weatherConnected = remember(widgetController.weatherWidgetId, widgetController.providerRevision, weatherPackage) {
            widgetController.manager.getAppWidgetInfo(widgetController.weatherWidgetId)?.provider?.packageName == weatherPackage
        }
        val reading = widgetController.weatherReading.takeIf { weatherConnected }
        val weatherCondition = reading?.let {
            dev.senda.launcher.data.providerWeatherCondition(it.conditionText)
                .takeUnless { condition -> condition == dev.senda.launcher.data.WeatherCondition.AMBIENT }
                ?: it.symbolCondition
        } ?: dev.senda.launcher.data.WeatherCondition.AMBIENT
        val sceneCondition = weatherMotion.condition.takeUnless { it == dev.senda.launcher.data.WeatherCondition.AUTO }
            ?: weatherCondition
        val scenePhase = rememberPs4WeatherPhase("${sceneCondition.name}:${weatherCondition.name}:${reading?.place}:${reading?.temperature}",
            weatherMotion, motionReduced || !fullyOpen, ready = reading != null || weatherMotion.condition != dev.senda.launcher.data.WeatherCondition.AUTO)
        // Only scene boundaries recompose the header; animation frames stay in drawing.
        val weatherSceneActive by remember(scenePhase) { derivedStateOf { scenePhase.value < 1f } }
        val headerDialogueActive = headerDialogueEnabled && !compactHeader && fullyOpen
        val clockReduced = motionReduced || (headerDialogueActive && weatherSceneActive)
        val clockToWeather = dev.senda.launcher.ui.theme.rememberClockChange(
            clockTime, theme, clockReduced || !headerDialogueActive ||
                weatherMotion.mode == dev.senda.launcher.data.WeatherMotionMode.OFF,
            durationMs = 620,
            ready = reading != null || weatherMotion.condition != dev.senda.launcher.data.WeatherCondition.AUTO,
            easing = androidx.compose.animation.core.LinearEasing,
        )
        val fittedClock = with(LocalDensity.current) {
            minOf(clockSize.coerceIn(36, 68) * .88f,
                (window.width.toDp().value * .46f - 8f) / (2.9f * fontScale))
        }.coerceAtLeast(22f)
        Ps4FoldingHeader(
            progress = foldProgress,
            modifier = Modifier
                .then(if (selectionTint != null) Modifier.ps4SelectionGlow(selectionTint) else Modifier)
                .then(signal)
                .then(if (entry != null) Modifier.ps4HeaderSweep(entry, accent, entryIntensity, beamAlpha = .42f) else Modifier),
            top = {
                Row(Modifier.fillMaxWidth().heightIn(min = 48.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(48.dp).homeGestures(onGesture)
                        .combinedClickable(onClick = onAvatar, onLongClickLabel = "Abrir ajustes de Aura",
                            onLongClick = { soundFeedback.play(SoundEvent.MENU); if (!preview) themeMenuExpanded = true }, onDoubleClick = onDoubleTap)
                        .semantics { contentDescription = "Cambiar avatar de Aura"; role = Role.Button
                            customActions = if (onDoubleTap == null) emptyList() else listOf(androidx.compose.ui.semantics.CustomAccessibilityAction("Bloquear pantalla") { onDoubleTap(); true })
                        }, contentAlignment = Alignment.Center) {
                        val avatar = rememberLocalImage(avatarUri, 256)
                        if (avatar != null) Image(avatar, null, Modifier.size(32.dp).clip(CircleShape), contentScale = ContentScale.Crop)
                        else Ps4Mark()
                    }
                    Column(Modifier.weight(1f).heightIn(min = 48.dp)
                        .graphicsLayer { alpha = (1f - (foldProgress?.value ?: 0f) / .32f).coerceIn(0f, 1f) }
                        .then(if (compactOnScroll) Modifier.clearAndSetSemantics {} else Modifier)
                        .padding(start = 6.dp, top = 2.dp, bottom = 2.dp),
                        verticalArrangement = Arrangement.Center) {
                        if (LocalPs4Palette.current != dev.senda.launcher.data.Ps4Palette.MIDNIGHT && showMotivationalHeader) {
                            val message = remember(theme, today, clockTime) {
                                dev.senda.launcher.data.MotivationalCatalog.phraseFor(theme)
                            }
                            ThemedHeaderCaption(theme, message, motionReduced || !android.animation.ValueAnimator.areAnimatorsEnabled())
                        }
                    }
                    IconButton(onClick = { soundFeedback.play(SoundEvent.MENU); if (!preview) themeMenuExpanded = true },
                        modifier = Modifier.size(48.dp).semantics { contentDescription = "Abrir ajustes de Aura" }) {
                        Ps4ChromeIcon("settings", Modifier.size(22.dp))
                    }
                }
            },
            panel = {
                Box(Modifier.fillMaxWidth().heightIn(min = (headerHeight.coerceIn(112, 200) - 48).dp)
                    .then(if (compactOnScroll) Modifier.clearAndSetSemantics {} else Modifier)) {
                    if (headerDialogueActive) {
                        Ps4WeatherRibbon(sceneCondition, weatherMotion, scenePhase, Modifier.matchParentSize())
                        Ps4WeatherRibbon(sceneCondition, weatherMotion, clockToWeather, Modifier.matchParentSize(),
                            fromRight = false, showWeatherScene = false, suppressedBy = scenePhase)
                    }
                }
            },
            clock = {
                Ps4HeaderClock(clockTime, fittedClock.sp, clockReduced || !fullyOpen, clockMotion,
                    onOpenAlarms, fold = foldProgress)
            },
            weather = {
                HeaderWeather(widgetController, weatherPackage, weatherAppLabel ?: "Prognoza", motionReduced || !fullyOpen,
                    onOpenWeather, onWeatherConnection, modifier = Modifier.fillMaxWidth(),
                    ps4Motion = weatherMotion, onOpenPanel = onWeatherPanel,
                    scenePhase = scenePhase, foldProgress = foldProgress)
            },
            calendar = {
                HeaderShortcut("calendar", today, "Abrir calendario · $today", onOpenCalendar, theme = theme,
                    modifier = if (!fullyOpen) Modifier.clearAndSetSemantics {} else Modifier, enabled = fullyOpen)
            },
        )
        if (!preview && themeMenuExpanded) {
            fun action(label: String, enabled: Boolean = true, callback: () -> Unit) =
                Ps4QuickAction(label, enabled) { themeMenuExpanded = false; callback() }
            Ps4QuickMenu(listOf(
                action("Sala de trofeos · Nv. ${ps4Activity.tier}", callback = { trophiesShown = true }),
                action("Tema visual", callback = onChooseTheme),                action("Saltar a una letra · A–Z", letterJumpEnabled, onLetterJump),
                action("Organizar inicio", callback = onDashboard),
                action("Añadir widget", callback = onChooseWidgets),
                action("Editar favoritas", callback = onEditFavorites),
                action("Clima en el reloj", callback = onWeatherConnection),
                action("Elegir app del clima", callback = onChooseWeatherApp),
                action("Cambiar avatar", callback = onAvatar),
                action("Inicio y gestos", callback = onHomeSettings),
                action("Accesos del dispositivo", callback = onDeviceShortcuts),
                action("Personalización y respaldo", callback = onPersonalization),
                action("Sonidos y respuesta", callback = onSoundSettings),
                action("Barra A–Z", callback = onAlphabetSettings),
                action("Movimiento y efectos", callback = onVisualSettings),
                action("Entrada tras desbloquear", callback = { unlockSettings = true }),
                action("Centro de estado", callback = onStatusCenter),
                action("Diagnóstico de fluidez", callback = { diagnosticsShown = true }),
                action("Apps ocultas", callback = onManageHiddenApps),
            ), onDismiss = { themeMenuExpanded = false })
        }
        return
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.homeGestures(onGesture).combinedClickable(onClick = onAvatar, onLongClick = onPersonalization, onDoubleClick = onDoubleTap)
                .semantics { contentDescription = "Avatar de Aura: cambiar imagen y gestos"; role = Role.Button
                    customActions = if (onDoubleTap == null) emptyList() else listOf(androidx.compose.ui.semantics.CustomAccessibilityAction("Bloquear pantalla") { onDoubleTap(); true })
                }) { if (!renderAvatarImage(avatarUri,Modifier.size(42.dp))) { if (theme == LauncherTheme.PS4) Ps4Mark() else AuraMark() } }
            Column(Modifier.weight(1f).padding(start = 12.dp)) {
                val motivational = remember(theme, today, clockTime) { dev.senda.launcher.data.MotivationalCatalog.phraseFor(theme) }
                val captionText = if (showMotivationalHeader) motivational else if (LocalRetroStyle.current.enabled) LocalRetroStyle.current.caption else "AURA / LAUNCHER"
                ThemedHeaderCaption(theme, captionText, reduceMotion)
                Box(Modifier.fillMaxWidth().padding(end=8.dp)) {
                val matches=remember(widgetController.weatherWidgetId,widgetController.providerRevision,weatherPackage) {
                    widgetController.manager.getAppWidgetInfo(widgetController.weatherWidgetId)?.provider?.packageName==weatherPackage
                }
                WeatherSweep(theme,widgetController.weatherReading?.takeIf{matches},weatherMotion,reduceMotion||LocalAppearance.current.highContrast,Modifier.matchParentSize())
                Row(Modifier.fillMaxWidth(),verticalAlignment = Alignment.CenterVertically,horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Box(Modifier.weight(1f)) {
                        if (LocalIndustrialStyle.current.enabled) BoxWithConstraints(Modifier.fillMaxWidth()) {
                            val clockWidth = minOf(maxWidth,62.dp*(27f/7f))
                            DotClock(clockTime,Modifier.width(clockWidth).height(62.dp).clickable(onClick=onOpenAlarms).semantics { contentDescription="Abrir alarmas · $clockTime";role=Role.Button })
                        } else if(theme == LauncherTheme.PS4) Text(clockTime,Modifier.heightIn(min=48.dp).themeReveal(theme,clockTime,reduceMotion).clickable(onClick=onOpenAlarms).semantics { contentDescription="Abrir alarmas · $clockTime";role=Role.Button },fontSize=22.sp,fontWeight=FontWeight.Light)
                        else if(LocalRetroStyle.current.enabled) RetroClock(clockTime,Modifier.clickable(onClick=onOpenAlarms).semantics { contentDescription="Abrir alarmas · $clockTime";role=Role.Button })
                        else Text(clockTime,Modifier.heightIn(min=48.dp).clickable(onClick=onOpenAlarms).semantics { contentDescription="Abrir alarmas · $clockTime";role=Role.Button },style=MaterialTheme.typography.headlineLarge)
                    }
                    HeaderWeather(widgetController,weatherPackage,weatherAppLabel ?: "Prognoza",reduceMotion,onOpenWeather,onWeatherConnection,weatherMotion=weatherMotion)
                }
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(9.dp),
                    modifier = Modifier.fillMaxWidth().padding(top = 3.dp),
                ) {
                    HeaderShortcut("calendar", today, "Abrir calendario · $today", onOpenCalendar, theme = theme)
                }
            }
        }
        Box {
            IconButton(
                onClick = { soundFeedback.play(SoundEvent.MENU); if (!preview) themeMenuExpanded = true },
                modifier = Modifier.size(48.dp).semantics { contentDescription = "Personalizar tema. Actual: ${theme.title}" },
            ) {
                ThemeSystemIcon("settings", theme)
            }
            DropdownMenu(expanded = !preview && themeMenuExpanded, onDismissRequest = { themeMenuExpanded = false }, modifier = Modifier.animateContentSize(tween(240))) {
                if (onOpenMediaControls != null) {
                    DropdownMenuItem(text = { Text("Reproductor") }, onClick = {
                        themeMenuExpanded = false
                        onOpenMediaControls()
                    })
                }
                DropdownMenuItem(text = { Text("Tema visual · ${theme.title}") }, onClick = { themeMenuExpanded = false; onChooseTheme() })
                DropdownMenuItem(text = { Text("Saltar a una letra · A–Z") }, enabled = letterJumpEnabled, onClick = { themeMenuExpanded = false; onLetterJump() })
                DropdownMenuItem(text = { Text("Clima en el reloj") }, onClick = { themeMenuExpanded = false; onWeatherConnection() })
                DropdownMenuItem(text = { Text("Cambiar avatar") }, onClick = { themeMenuExpanded = false; onAvatar() })
                DropdownMenuItem(text = { Text("Organizar inicio") }, onClick = { themeMenuExpanded = false; onDashboard() })
                DropdownMenuItem(text = { Text("Inicio y gestos") }, onClick = { themeMenuExpanded = false; onHomeSettings() })
                DropdownMenuItem(text = { Text("Personalización y respaldo") }, onClick = { themeMenuExpanded = false; onPersonalization() })
                DropdownMenuItem(text = { Text("Sonidos y respuesta") }, onClick = { themeMenuExpanded = false; onSoundSettings() })
                DropdownMenuItem(text = { Text("Barra A–Z · efectos y respuesta") }, onClick = { themeMenuExpanded = false; onAlphabetSettings() })
                DropdownMenuItem(text = { Text("Entrada tras desbloquear") }, onClick = { themeMenuExpanded = false; unlockSettings = true })
                DropdownMenuItem(text = { Text("Centro de estado") }, onClick = { themeMenuExpanded = false; onStatusCenter() })
                DropdownMenuItem(text = { Text("Diagnóstico de fluidez") }, onClick = { themeMenuExpanded = false; diagnosticsShown = true })
                DropdownMenuItem(text = { Text("Movimiento y efectos") }, onClick = { themeMenuExpanded = false; onVisualSettings() })
                DropdownMenuItem(text = { Text(if (weatherAppLabel == null) "Elegir app del clima" else "App del clima · $weatherAppLabel") }, onClick = { themeMenuExpanded = false; onChooseWeatherApp() })
                DropdownMenuItem(text = { Text("Añadir widget") }, onClick = { themeMenuExpanded = false; onChooseWidgets() })
                HorizontalDivider()
                DropdownMenuItem(
                    text = { Text("Editar favoritas") },
                    onClick = { themeMenuExpanded = false; onEditFavorites() },
                )
                DropdownMenuItem(
                    text = { Text("Apps ocultas") },
                    onClick = { themeMenuExpanded = false; onManageHiddenApps() },
                )
            }
        }
    }
}

@Composable
private fun HeaderShortcut(glyph: String, label: String, description: String, onClick: () -> Unit,
    modifier: Modifier = Modifier, theme: LauncherTheme, enabled: Boolean = true) {
    val iconTint = MaterialTheme.colorScheme.onSurfaceVariant
    Row(
        modifier = modifier.widthIn(min = 48.dp).heightIn(min = 48.dp).clickable(enabled = enabled, onClick = onClick)
            .semantics { contentDescription = description; role = Role.Button },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        ThemeSystemIcon(glyph, theme, Modifier.size(18.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
private fun WeatherAppDialog(
    apps: List<LaunchableApp>,
    selectedPackage: String?,
    onSelect: (String?) -> Unit,
    onDismiss: () -> Unit,
) {
    AuraAlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Aplicación del clima") },
        text = {
            Column {
                Text("Elige qué aplicación abrir desde el icono del clima.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                LazyColumn(Modifier.heightIn(max = 430.dp).padding(top = 8.dp)) {
                    item(key = "weather-none") {
                        DropdownMenuItem(
                            text = { Text("Preguntar al tocar Clima") },
                            onClick = { onSelect(null) },
                        )
                    }
                    items(apps.sortedBy { it.label.lowercase() }, key = { it.packageName }) { app ->
                        DropdownMenuItem(
                            text = { Text(if (app.packageName == selectedPackage) "✓  ${app.label}" else app.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            onClick = { onSelect(app.packageName) },
                        )
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Listo") } },
    )
}

private fun openAlarms(context: Context) {
    val showAlarms = Intent(AlarmClock.ACTION_SHOW_ALARMS)
    runCatching { context.startActivity(showAlarms) }.onFailure {
        runCatching { context.startActivity(Intent(AlarmClock.ACTION_SET_ALARM)) }
    }
}

private fun openCalendar(context: Context) {
    val calendar = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_CALENDAR)
    runCatching { context.startActivity(calendar) }.onFailure {
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, CalendarContract.CONTENT_URI)) }
    }
}

@Composable
private fun AuraMark() {
    val skin = LocalSkinStyle.current
    if (skin.pattern == WallpaperPattern.DOTS || LocalIndustrialStyle.current.enabled) {
        Box(Modifier.size(42.dp).background(androidx.compose.ui.graphics.Color(0xFF111216), RoundedCornerShape(13.dp)), contentAlignment = Alignment.Center) {
            Canvas(Modifier.size(28.dp)) {
                val grid = listOf("00100", "01110", "11011", "10001", "10001")
                val pitch = size.width / 5f
                grid.forEachIndexed { row, marks -> marks.forEachIndexed { col, mark ->
                    drawCircle(
                        color = if (mark == '1') skin.accent else androidx.compose.ui.graphics.Color.White.copy(alpha = .17f),
                        radius = if (mark == '1') pitch * .25f else pitch * .12f,
                        center = androidx.compose.ui.geometry.Offset((col + .5f) * pitch, (row + .5f) * pitch),
                    )
                } }
            }
        }
    } else {
        Box(Modifier.size(42.dp).background(MaterialTheme.colorScheme.primary, CircleShape), contentAlignment = Alignment.Center) {
            Text("a", color = MaterialTheme.colorScheme.onPrimary, fontSize = 25.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun HiddenAppsDialog(
    hiddenApps: List<LaunchableApp>,
    onShowApp: (LaunchableApp) -> Unit,
    onDismiss: () -> Unit,
) {
    AuraAlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Apps ocultas") },
        text = {
            if (hiddenApps.isEmpty()) {
                Text("No hay apps ocultas. Mantén pulsada una app y elige Ocultar app para quitarla de la lista y de la búsqueda.")
            } else {
                LazyColumn(Modifier.heightIn(max = 480.dp)) {
                    items(hiddenApps, key = LaunchableApp::packageName) { app ->
                        Row(
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(app.label, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                            TextButton(onClick = { onShowApp(app) }, modifier = Modifier.semantics { contentDescription = "Mostrar ${app.label}" }) { Text("Mostrar") }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Listo") } },
    )
}

@Composable
private fun DefaultHomeNotice(theme: LauncherTheme, onChooseHome: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 44.dp).clip(MaterialTheme.shapes.small)
            .clickable(role = Role.Button, onClickLabel = "Elegir Aura como inicio", onClick = onChooseHome)
            .semantics { contentDescription = "Aura no es el inicio predeterminado. Elegir Aura como inicio" }
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ThemeSystemIcon("home", theme, Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text("Aura no es el inicio predeterminado", Modifier.weight(1f),
            style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1, overflow = TextOverflow.Ellipsis)
        Spacer(Modifier.width(8.dp))
        Text("Elegir", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
internal fun AppSections(
    modifier: Modifier = Modifier,
    widgetController: WidgetController,
    dashboardState: HomeUiState,
    onCalendarPermission: () -> Unit,
    favoriteApps: List<LaunchableApp>,
    allApps: List<LaunchableApp>,
    groups: Map<String, List<LaunchableApp>>,
    groupLetters: List<String>,
    favoritePackages: Set<String>,
    skinName: String,
    skinTitle: String,
    skinIcons: Map<String, String>,
    visualSettings: VisualSettings,
    listState: LazyListState,
    onLaunch: (LaunchableApp) -> Unit,
    onToggleFavorite: (LaunchableApp) -> Unit,
    onHide: (LaunchableApp) -> Unit,
    onLoadIcon: (LaunchableApp) -> Drawable,
    onChooseIcon: (LaunchableApp) -> Unit,
    onResetIcon: (LaunchableApp) -> Unit,
    letterArrival: Pair<String, Int> = "" to 0,
    selectionTint: androidx.compose.runtime.State<androidx.compose.ui.graphics.Color>? = null,
    onHeadingPositioned: ((String, androidx.compose.ui.layout.LayoutCoordinates) -> Unit)? = null,
    catalogue: Boolean = true,
    onManageFavorites: () -> Unit = {},
    onBrowseAll: (() -> Unit)? = null,
) {
    val locale = LocalConfiguration.current.locales[0]
    val theme = LauncherTheme.valueOf(skinName)
    // Section lists depend only on app data and locale; do not sort every group on each screen recomposition.
    val sortedGroups = remember(groups, locale) {
        val collator = Collator.getInstance(locale)
        groups.mapValues { (_, apps) -> apps.sortedWith { first, second -> collator.compare(first.label, second.label) } }
    }
    val arrival = dev.senda.launcher.ui.theme.rememberClockChange(letterArrival.second.toString(), theme,
        visualSettings.reduceMotion || LocalAppearance.current.highContrast || LocalSystemPowerSaving.current ||
            (theme != LauncherTheme.PS4 && theme != LauncherTheme.XPERIA), durationMs = 400)
    val listReduced = listMotionReduced(visualSettings)
    val console = theme == LauncherTheme.PS4
    LazyColumn(
        modifier = modifier.fillMaxSize().testTag("aura-app-list")
            .listDotPulse(listState, visualSettings, console)
            .ps4ScrollDecoration(listState, visualSettings, console, selectionTint)
            .then(LocalMotionController.current?.let { Modifier.nestedScroll(it.connection) } ?: Modifier),
        state = listState,
        flingBehavior = rememberListFling(visualSettings),
        overscrollEffect = if (listReduced || visualSettings.motion == "NONE") null else androidx.compose.foundation.rememberOverscrollEffect(),
        contentPadding = PaddingValues(top = 6.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(if (console) 4.dp else 2.dp),
    ) {
        if (!catalogue && dashboardBlocks(dashboardState,widgetController,BlockAnchor.BEFORE_FAVORITES).isNotEmpty()) item(key="dashboard-before", contentType="dashboard") { DashboardGroup(dashboardState,widgetController,BlockAnchor.BEFORE_FAVORITES,onCalendarPermission) }
        if (!catalogue && skinName == LauncherTheme.PS4.name) {
            allApps.firstOrNull {
                it.component.flattenToString() == dashboardState.lastLaunchedComponent && it.packageName !in favoritePackages
            }?.let { app ->
                item(key = "recent-heading", contentType = "heading") { SectionHeading("Continuar", 1, LauncherTheme.PS4) }
                item(key = "recent-app", contentType = "app") {
                    AppRow(app, isFavorite = app.packageName in favoritePackages, skinName = skinName,
                        skinTitle = skinTitle, customIconUri = skinIcons["${skinName}_${app.packageName}"],
                        listState = listState, visualSettings = visualSettings, rowKey = "recent-app", compact = true,
                        onLaunch = { onLaunch(app) }, onToggleFavorite = { onToggleFavorite(app) },
                        onHide = { onHide(app) }, onChooseIcon = { onChooseIcon(app) },
                        onResetIcon = { onResetIcon(app) }, onLoadIcon = onLoadIcon)
                }
            }
        }
        if (!catalogue && favoriteApps.isNotEmpty()) {
            items(favoriteApps, key = { "favorite-${it.packageName}" }, contentType = { "app" }) { app ->
                AppRow(app, isFavorite = true, skinName = skinName, skinTitle = skinTitle, customIconUri = skinIcons["${skinName}_${app.packageName}"], listState = listState, visualSettings = visualSettings, rowKey = "favorite-${app.packageName}", modifier = Modifier.animateItem(fadeInSpec = if (visualSettings.reduceMotion) null else tween(160), placementSpec = if (visualSettings.reduceMotion) null else spring(stiffness = 700f, dampingRatio = .9f), fadeOutSpec = if (visualSettings.reduceMotion) null else tween(100)), onLaunch = { onLaunch(app) }, onToggleFavorite = { onToggleFavorite(app) }, onHide = { onHide(app) }, onChooseIcon = { onChooseIcon(app) }, onResetIcon = { onResetIcon(app) }, onLoadIcon = onLoadIcon)
            }
        }
        if (!catalogue && dashboardBlocks(dashboardState,widgetController,BlockAnchor.AFTER_FAVORITES).isNotEmpty()) item(key="dashboard-after", contentType="dashboard") { DashboardGroup(dashboardState,widgetController,BlockAnchor.AFTER_FAVORITES,onCalendarPermission) }
        if (!catalogue && favoriteApps.isEmpty()) item(key = "choose-favorites") {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    "Añade tus favoritas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                TextButton(
                    onClick = onManageFavorites,
                    modifier = Modifier.heightIn(min = 48.dp),
                ) { Text("Elegir") }
            }
        }
        if (!catalogue && onBrowseAll != null && allApps.isNotEmpty()) item(key = "browse-all-footer", contentType = "footer") {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp)
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable(role = Role.Button, onClickLabel = "Ver todas las apps", onClick = onBrowseAll)
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    "Todas las apps",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = .78f),
                )
                Text(
                    "→",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = .82f),
                )
            }
        }
        if (catalogue) {
        item(key = "all-heading", contentType = "heading") { SectionHeading("Todas las apps", allApps.size, LauncherTheme.valueOf(skinName)) }
        groupLetters.forEach { letter ->
            item(key = "section-$letter", contentType = "letter") {
                Text(
                    letter,
                    modifier = Modifier.fillMaxWidth().then(if (letterArrival.first == letter)
                        Modifier.ps4HeaderSweep(arrival, MaterialTheme.colorScheme.primary, .85f)
                    else Modifier).padding(start = 4.dp, top = 12.dp, bottom = 2.dp)
                        .then(if (onHeadingPositioned == null) Modifier else Modifier.onGloballyPositioned {
                            onHeadingPositioned(letter, it)
                        }),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                )
            }
            val sectionApps = sortedGroups[letter].orEmpty()
            items(sectionApps, key = { "all-${it.packageName}" }, contentType = { "app" }) { app ->
                AppRow(
                    app,
                    isFavorite = app.packageName in favoritePackages,
                    skinName = skinName,
                    skinTitle = skinTitle,
                    customIconUri = skinIcons["${skinName}_${app.packageName}"],
                    listState = listState,
                    visualSettings = visualSettings,
                    rowKey = "all-${app.packageName}",
                    modifier = Modifier.animateItem(fadeInSpec = if (visualSettings.reduceMotion) null else tween(160), placementSpec = if (visualSettings.reduceMotion) null else spring(stiffness = 700f, dampingRatio = .9f), fadeOutSpec = if (visualSettings.reduceMotion) null else tween(100)),
                    onLaunch = { onLaunch(app) },
                    onToggleFavorite = { onToggleFavorite(app) },
                    onHide = { onHide(app) },
                    onChooseIcon = { onChooseIcon(app) },
                    onResetIcon = { onResetIcon(app) },
                    onLoadIcon = onLoadIcon,
                )
            }
        }
        }
        if (!catalogue && dashboardBlocks(dashboardState,widgetController,BlockAnchor.END).isNotEmpty()) item(key="dashboard-end", contentType="dashboard") { DashboardGroup(dashboardState,widgetController,BlockAnchor.END,onCalendarPermission) }
    }
}

@Composable
private fun SearchResults(
    apps: List<LaunchableApp>,
    favoritePackages: Set<String>,
    skinName: String,
    skinTitle: String,
    skinIcons: Map<String, String>,
    listState: LazyListState,
    visualSettings: VisualSettings,
    onLaunch: (LaunchableApp) -> Unit,
    onToggleFavorite: (LaunchableApp) -> Unit,
    onHide: (LaunchableApp) -> Unit,
    onLoadIcon: (LaunchableApp) -> Drawable,
    onChooseIcon: (LaunchableApp) -> Unit,
    onResetIcon: (LaunchableApp) -> Unit,
) {
    val console = skinName == LauncherTheme.PS4.name
    val listReduced = listMotionReduced(visualSettings)
    LazyColumn(
        modifier = Modifier.fillMaxSize().listDotPulse(listState, visualSettings, console)
            .ps4ScrollDecoration(listState, visualSettings, console)
            .then(LocalMotionController.current?.let { Modifier.nestedScroll(it.connection) } ?: Modifier),
        state = listState,
        flingBehavior = rememberListFling(visualSettings),
        overscrollEffect = if (listReduced || visualSettings.motion == "NONE") null else androidx.compose.foundation.rememberOverscrollEffect(),
        contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        item(key = "search-count", contentType = "count") {
            Text(
                if (apps.size == 1) "1 resultado" else "${apps.size} resultados",
                modifier = Modifier.padding(start = 4.dp, bottom = 8.dp),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        items(apps, key = { "result-${it.packageName}" }, contentType = { "app" }) { app ->
            AppRow(
                app,
                isFavorite = app.packageName in favoritePackages,
                skinName = skinName,
                skinTitle = skinTitle,
                customIconUri = skinIcons["${skinName}_${app.packageName}"],
                listState = listState,
                visualSettings = visualSettings,
                rowKey = "result-${app.packageName}",
                modifier = Modifier.animateItem(fadeInSpec = if (visualSettings.reduceMotion) null else tween(160), placementSpec = if (visualSettings.reduceMotion) null else spring(stiffness = 700f, dampingRatio = .9f), fadeOutSpec = if (visualSettings.reduceMotion) null else tween(100)),
                onLaunch = { onLaunch(app) },
                onToggleFavorite = { onToggleFavorite(app) },
                onHide = { onHide(app) },
                onChooseIcon = { onChooseIcon(app) },
                onResetIcon = { onResetIcon(app) },
                onLoadIcon = onLoadIcon,
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun AppRow(
    app: LaunchableApp,
    isFavorite: Boolean,
    skinName: String,
    skinTitle: String,
    customIconUri: String?,
    modifier: Modifier = Modifier,
    listState: LazyListState? = null,
    visualSettings: VisualSettings = VisualSettings(),
    rowKey: String? = null,
    compact: Boolean = false,
    onLaunch: () -> Unit,
    onToggleFavorite: () -> Unit,
    onHide: () -> Unit,
    onChooseIcon: () -> Unit,
    onResetIcon: () -> Unit,
    onLoadIcon: (LaunchableApp) -> Drawable,
) {
    val preview = LocalThemePreview.current
    var actionsExpanded by remember(app.packageName) { mutableStateOf(false) }
    var detailsShown by remember(app.packageName) { mutableStateOf(false) }
    val appearance = LocalAppearance.current
    val console = skinName == LauncherTheme.PS4.name && !appearance.highContrast
    val rowInteractions = remember(app.packageName) { MutableInteractionSource() }
    val pressed by rowInteractions.collectIsPressedAsState()
    val inputFocus = LocalPs4InputFocus.current
    val focusedKey = LocalPs4FocusedKey.current
    val centered by remember(focusedKey, rowKey, console) {
        derivedStateOf { console && rowKey != null && focusedKey.value == rowKey }
    }
    val category = if (console) rememberPs4AppCategory(app, centered, listState?.isScrollInProgress == true) else ""
    var plateCoordinates by remember { mutableStateOf<LayoutCoordinates?>(null) }
    var plateBounds by remember { mutableStateOf<androidx.compose.ui.geometry.Rect?>(null) }
    val openDetails = {
        plateBounds = plateCoordinates?.takeIf { it.isAttached }?.let { coordinates ->
            val position = coordinates.positionOnScreen()
            if (position.x.isFinite() && position.y.isFinite()) androidx.compose.ui.geometry.Rect(position,
                androidx.compose.ui.geometry.Size(coordinates.size.width.toFloat(), coordinates.size.height.toFloat())) else null
        }
        detailsShown = true
    }
    if (detailsShown) Ps4AppDetails(app, customIconUri, onLoadIcon, origin = plateBounds,
        isFavorite = isFavorite, onToggleFavorite = onToggleFavorite,
        onChooseIcon = { detailsShown = false; onChooseIcon() },
        onMoreOptions = { detailsShown = false; actionsExpanded = true },
        onLaunch = { detailsShown = false; onLaunch() }, onDismiss = { detailsShown = false })
    val still = visualSettings.reduceMotion || appearance.highContrast || LocalThemePreview.current ||
        LocalSystemPowerSaving.current || !android.animation.ValueAnimator.areAnimatorsEnabled()
    val wallpaperScene = LocalPs4WallpaperMotion.current
    val windowHeight = androidx.compose.ui.platform.LocalWindowInfo.current.containerSize.height.toFloat()
    androidx.compose.runtime.DisposableEffect(pressed, console, still, wallpaperScene) {
        if (pressed && console && !still) {
            val coordinates = plateCoordinates?.takeIf { it.isAttached }
            val y = coordinates?.let { (it.positionOnScreen().y + it.size.height * .5f) / windowHeight.coerceAtLeast(1f) } ?: .4f
            wallpaperScene?.press(true, y)
        }
        onDispose { if (pressed && console) wallpaperScene?.press(false) }
    }
    val pressScale = animateFloatAsState(
        targetValue = if (console && !still && pressed) .975f else 1f,
        animationSpec = if (still) tween(0) else spring(dampingRatio = .72f, stiffness = 900f),
        label = "ps4-press",
    )
    val favoriteCue = if (console) remember { androidx.compose.animation.core.Animatable(1f) } else null
    if (favoriteCue != null) {
        var previous by remember { mutableStateOf(isFavorite) }
        LaunchedEffect(isFavorite, still) {
            favoriteCue.snapTo(1f)
            if (previous != isFavorite && !still) {
                previous = isFavorite
                wallpaperScene?.confirm()
                favoriteCue.snapTo(0f)
                favoriteCue.animateTo(1f, tween(300))
            } else previous = isFavorite
        }
    }
    val rowAccent = MaterialTheme.colorScheme.primary
    val feedback = LocalSoundFeedback.current
    val popup = LocalAppPopupRequest.current
    Row(
        modifier = modifier.fillMaxWidth()
            .appPopupGesture(enabled = !preview && popup != null) { popup?.invoke(app) }
            .heightIn(min = if (console && compact) 52.dp else if (console) maxOf(appearance.rowHeight, appearance.iconSize + 18).dp else appearance.rowHeight.dp)
            .then(if (console) Modifier.ps4ListRowMotion(listState, rowKey, visualSettings) else Modifier.auraListMotion(listState, rowKey, visualSettings)),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                .then(if (console) Modifier.graphicsLayer { scaleX = pressScale.value; scaleY = pressScale.value } else Modifier)
                .then(
                    if (console && pressed && !still) Modifier.ps4PressChrome(rowAccent, LocalDecorationConstrained.current)
                    else Modifier
                )
                .then(if (console || visualSettings.motion == "LANDING_FOCUS") Modifier.onFocusChanged { focus ->
                    if (focus.hasFocus) inputFocus?.value = rowKey
                    else if (inputFocus?.value == rowKey) inputFocus?.value = null
                } else Modifier)
                .then(if (favoriteCue != null && !still) Modifier.ps4HeaderSweep(favoriteCue.asState(), rowAccent, .65f) else Modifier)
                .semantics(mergeDescendants = true) {
                    stateDescription = if (isFavorite) "Favorita" else "No favorita"
                    if (!preview) customActions = listOf(androidx.compose.ui.semantics.CustomAccessibilityAction(
                        if (isFavorite) "Quitar de favoritas" else "Añadir a favoritas"
                    ) { onToggleFavorite(); true })
                }
                .combinedClickable(interactionSource=rowInteractions,indication=androidx.compose.foundation.LocalIndication.current,
                    onClick = onLaunch, onLongClickLabel = if (preview) null else "Opciones de ${app.label}", onLongClick = if (preview) null else ({
                        if (skinName == LauncherTheme.PS4.name) { feedback.play(SoundEvent.MENU); openDetails() }
                        else actionsExpanded = true
                    }))
                .padding(start = if(console) 10.dp else 4.dp, top=if(console && !compact) 5.dp else 0.dp, bottom=if(console && !compact) 5.dp else 0.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (console) {
                Box(Modifier.size((if (compact) appearance.iconSize.coerceAtMost(40) else appearance.iconSize + 6).dp)
                    .onGloballyPositioned { plateCoordinates = it }
                    .ps4TilePlate(),contentAlignment=Alignment.Center) {
                    AppIcon(app, customIconUri, onLoadIcon)
                }
            } else AppIcon(app, customIconUri, onLoadIcon)
            Column(Modifier.weight(1f).padding(start = 14.dp, end = 4.dp)) {
            Text(
                text = app.label,
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.bodyLarge,
                fontSize = (if(console) appearance.textSize + if (compact) 1 else 2 else appearance.textSize).sp,
                fontWeight = if(console) FontWeight.Normal else null,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
                if (console && !compact && centered && category.isNotBlank()) Text(
                    text = category,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = .78f),
                )
            }
        }
        }
        DropdownMenu(expanded = actionsExpanded, onDismissRequest = { actionsExpanded = false }) {
            DropdownMenuItem(
                text = { Text("Elegir icono para $skinTitle") },
                onClick = { actionsExpanded = false; onChooseIcon() },
            )
            if (customIconUri != null) DropdownMenuItem(
                text = { Text("Restablecer icono") },
                onClick = { actionsExpanded = false; onResetIcon() },
            )
            DropdownMenuItem(
                text = { Text(if (isFavorite) "Quitar de favoritas" else "Añadir a favoritas") },
                onClick = { actionsExpanded = false; onToggleFavorite() },
            )
            DropdownMenuItem(
                text = { Text("Ocultar app") },
                onClick = { actionsExpanded = false; onHide() },
            )
        }
    }
}

@Composable
internal fun AppIcon(app: LaunchableApp, customIconUri: String?, onLoadIcon: (LaunchableApp) -> Drawable) {
    val style = LocalSkinStyle.current
    val treatment = LocalIconTreatment.current
    val normal = treatment == dev.senda.launcher.data.IconTreatment.ORIGINAL
    val retro = LocalRetroStyle.current
    val importedUri = if (retro.enabled && treatment == dev.senda.launcher.data.IconTreatment.AUTO && customIconUri == null && LocalIconPack.current == null)
        dev.senda.launcher.data.LocalRetroAssets.current?.icon(app.packageName, dev.senda.launcher.ui.theme.glyphFor(app.packageName)?.name) else null
    val familyTheme = if (LocalIndustrialStyle.current.enabled) dev.senda.launcher.data.LauncherTheme.NOTHING else retro.theme
    // PS4 reference uses recognizable full-colour app identities. Explicit packs/replacements win.
    val consoleColour = familyTheme == LauncherTheme.PS4 && treatment == dev.senda.launcher.data.IconTreatment.AUTO && importedUri == null && customIconUri == null && LocalIconPack.current == null
    val bareConsole = consoleColour && !retro.customHolder
    if (!consoleColour && importedUri == null && familyTheme != null && !LocalAppearance.current.highContrast && treatment == dev.senda.launcher.data.IconTreatment.AUTO && customIconUri == null && LocalIconPack.current == null && renderFamilyAppIcon(app, familyTheme, retro.customHolder)) return
    val holderShape = dev.senda.launcher.ui.theme.animatedIconHolderShape(style.iconHolder, style.motionMillis)
    val monochrome = LocalIndustrialStyle.current.monochromeIcons
    val bareNothing = familyTheme == dev.senda.launcher.data.LauncherTheme.NOTHING && !normal && !retro.customHolder
    val context = LocalContext.current
    val appearance = LocalAppearance.current
    val monoInk = if (bareNothing) MaterialTheme.colorScheme.onSurface.toArgb() else android.graphics.Color.rgb(20, 20, 20)
    val pack = if (normal) null else LocalIconPack.current
    val sourceUri = if (normal) null else customIconUri ?: importedUri
    val preserveArtwork = sourceUri != null && !retro.customHolder
    val iconKey = "${app.component.flattenToString()}:${app.revision}:${pack?.pack?.packageName}:${pack?.pack?.revision}:$monochrome:$sourceUri:${if (monochrome) monoInk else 0}"
    val cached = remember(iconKey) { AppIconCache.get(iconKey) }
    val bitmap by key(iconKey, sourceUri) { produceState<ImageBitmap?>(initialValue = cached) {
        // Cache hits already have their final image; avoid dispatching another IO job.
        if (cached != null) return@produceState
        value = withContext(Dispatchers.IO) {
            val custom = sourceUri?.takeIf { cached == null }?.let { uri ->
                loadLocalImage(context, uri.toUri(), 128)
            }
            custom?.also { AppIconCache.put(iconKey, it) } ?: cached ?: runCatching {
                val drawable = pack?.drawable(app) ?: onLoadIcon(app)
                val nativeMono = if (monochrome && android.os.Build.VERSION.SDK_INT >= 33 && drawable is android.graphics.drawable.AdaptiveIconDrawable) drawable.monochrome else null
                (nativeMono?.mutate()?.apply { setTint(monoInk) } ?: drawable).toBitmap(width = 128, height = 128).asImageBitmap()
            }
                .getOrNull()?.also { AppIconCache.put(iconKey, it) }
        }
    }
    }
    Box(
        modifier = Modifier.size(appearance.iconSize.dp)
            .background(if (normal || preserveArtwork || bareNothing || bareConsole) androidx.compose.ui.graphics.Color.Transparent else if (monochrome) IndustrialTokens.iconBackground else MaterialTheme.colorScheme.surfaceVariant, holderShape)
            .then(if (retro.enabled && !normal && !monochrome && !preserveArtwork && !bareConsole) Modifier.background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.surface)), holderShape).border(.8.dp, MaterialTheme.colorScheme.outline, holderShape) else Modifier),
        contentAlignment = Alignment.Center,
    ) {
        bitmap?.let { loadedBitmap ->
            androidx.compose.foundation.Image(loadedBitmap, contentDescription = null, modifier = Modifier.size((appearance.iconSize * if (normal || preserveArtwork || bareNothing || bareConsole) 1f else 30f / 42f).dp), contentScale = ContentScale.Fit,
                colorFilter = if (monochrome) androidx.compose.ui.graphics.ColorFilter.colorMatrix(androidx.compose.ui.graphics.ColorMatrix().apply { setToSaturation(0f) }) else null)
        } ?: Text(app.label.take(1).uppercase(LocalConfiguration.current.locales[0]), color = if (bareNothing) MaterialTheme.colorScheme.onSurface else if (monochrome) IndustrialTokens.iconInk else MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
    }
}

private object AppIconCache {
    private val bitmaps = object : LruCache<String, ImageBitmap>(6 * 1024 * 1024) {
        override fun sizeOf(key: String, value: ImageBitmap): Int = value.width * value.height * 4
    }

    fun get(packageName: String): ImageBitmap? = bitmaps.get(packageName)

    fun put(packageName: String, bitmap: ImageBitmap) {
        bitmaps.put(packageName, bitmap)
    }
}

@Composable
private fun SectionHeading(title: String, count: Int, theme: LauncherTheme) {
    dev.senda.launcher.ui.theme.ThemedSectionHeading(title, count, theme)
}

@Composable
private fun LoadingState() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun EmptyState(title: String, detail: String, onRefresh: () -> Unit, actionLabel: String = "Actualizar") {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(6.dp))
        Text(detail, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(10.dp))
        TextButton(onClick = onRefresh) { Text(actionLabel) }
    }
}

@Composable
private fun ErrorBanner(message: String, onRetry: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 14.dp, end = 6.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(message, modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onErrorContainer, maxLines = 2, overflow = TextOverflow.Ellipsis)
            TextButton(onClick = onRetry) { Text("Reintentar") }
        }
    }
}
