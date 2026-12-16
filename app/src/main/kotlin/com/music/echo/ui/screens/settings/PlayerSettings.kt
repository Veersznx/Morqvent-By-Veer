package com.morqvent.app.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.morqvent.app.BuildConfig
import com.morqvent.app.LocalPlayerAwareWindowInsets
import com.morqvent.app.R
import com.morqvent.app.constants.AudioNormalizationKey
import com.morqvent.app.constants.AudioOffload
import com.morqvent.app.constants.AudioQuality
import com.morqvent.app.constants.AudioQualityKey
import com.morqvent.app.constants.AutoDownloadOnListenKey
import com.morqvent.app.constants.AutoDownloadOnLikeKey
import com.morqvent.app.constants.AutoDownloadLimitKey
import com.morqvent.app.constants.AutoLoadMoreKey
import com.morqvent.app.constants.AutoSkipNextOnErrorKey
import com.morqvent.app.constants.AutomixCrossfadeKey
import com.morqvent.app.constants.AutomixDebugOverlayKey
import com.morqvent.app.constants.AutoplayOnAutomotiveConnectKey
import com.morqvent.app.constants.CrossfadeDurationKey
import com.morqvent.app.constants.CrossfadeEnabledKey
import com.morqvent.app.constants.CrossfadeGaplessKey
import com.morqvent.app.constants.CrossfadeManualSkipKey
import com.morqvent.app.constants.CrossmixLengthKey
import com.morqvent.app.constants.CrossmixStuntsKey
import com.morqvent.app.constants.CrossmixStyleKey
import com.morqvent.app.playback.smart.CrossmixLength
import com.morqvent.app.playback.smart.CrossmixStyle
import com.morqvent.app.constants.DisableLoadMoreWhenRepeatAllKey
import com.morqvent.app.constants.DownloadOnWifiOnlyKey
import com.morqvent.app.constants.DownloadWithMetadataKey
import com.morqvent.app.constants.EnableBitPerfectUsbDacKey
import com.morqvent.app.constants.EnableExportAsMp3Key
import com.morqvent.app.constants.EnableGoogleCastKey
import com.morqvent.app.constants.HistoryDuration
import com.morqvent.app.constants.KeepScreenOn
import com.morqvent.app.constants.PauseOnMute
import com.morqvent.app.constants.PersistentQueueKey
import com.morqvent.app.constants.PersistentShuffleAcrossQueuesKey
import com.morqvent.app.constants.PreloadLyricsEnabledKey
import com.morqvent.app.constants.PreloadNextSongEnabledKey
import com.morqvent.app.constants.PreloadNextSongLimitKey
import com.morqvent.app.constants.PreventDuplicateTracksInQueueKey
import com.morqvent.app.constants.RememberShuffleAndRepeatKey
import com.morqvent.app.constants.ScreenOffVolumeKeyControlsKey
import com.morqvent.app.constants.ResumeOnBluetoothConnectKey
import com.morqvent.app.constants.SeekExtraSeconds
import com.morqvent.app.constants.ShufflePlaylistFirstKey
import com.morqvent.app.constants.SimilarContent
import com.morqvent.app.constants.SkipSilenceInstantKey
import com.morqvent.app.constants.SkipSilenceKey
import com.morqvent.app.constants.StopMusicOnTaskClearKey
import com.morqvent.app.constants.UsbDacVolumeModeKey
import com.morqvent.app.constants.VarispeedKey
import com.morqvent.app.ui.component.DefaultDialog
import com.morqvent.app.ui.component.EnumDialog
import com.morqvent.app.ui.component.IconButton
import com.morqvent.app.ui.component.Material3SettingsGroup
import com.morqvent.app.ui.component.Material3SettingsItem
import com.morqvent.app.ui.utils.backToMain
import com.morqvent.app.utils.rememberEnumPreference
import com.morqvent.app.utils.rememberPreference
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayerSettings(
  navController: NavController,
  scrollBehavior: TopAppBarScrollBehavior,
  highlightKey: String? = null,
) {
  val scrollState = androidx.compose.foundation.rememberScrollState()

  val (audioQuality, onAudioQualityChange) =
    rememberEnumPreference(AudioQualityKey, defaultValue = AudioQuality.OPUS)
  val (audioQualityWifi, onAudioQualityWifiChange) =
    rememberEnumPreference(
      com.morqvent.app.constants.AudioQualityWifiKey,
      defaultValue = AudioQuality.LOSSLESS,
    )
  val (audioQualityCellular, onAudioQualityCellularChange) =
    rememberEnumPreference(
      com.morqvent.app.constants.AudioQualityCellularKey,
      defaultValue = AudioQuality.MEDIUM,
    )

  val (crossfadeEnabled, onCrossfadeEnabledChange) =
    rememberPreference(CrossfadeEnabledKey, defaultValue = false)
  val (crossfadeDuration, onCrossfadeDurationChange) =
    rememberPreference(CrossfadeDurationKey, defaultValue = 5f)
  val (automixCrossfade, onAutomixCrossfadeChange) =
    rememberPreference(AutomixCrossfadeKey, defaultValue = false)
  val (automixDebugOverlay, onAutomixDebugOverlayChange) =
    rememberPreference(AutomixDebugOverlayKey, defaultValue = false)
  val (crossfadeGapless, onCrossfadeGaplessChange) =
    rememberPreference(CrossfadeGaplessKey, defaultValue = true)
  val (crossfadeManualSkip, onCrossfadeManualSkipChange) =
    rememberPreference(CrossfadeManualSkipKey, defaultValue = false)
  val (crossmixStyleName, onCrossmixStyleChange) =
    rememberPreference(CrossmixStyleKey, defaultValue = CrossmixStyle.AUTO.name)
  val (crossmixLengthName, onCrossmixLengthChange) =
    rememberPreference(CrossmixLengthKey, defaultValue = CrossmixLength.MEDIUM.name)
  val (crossmixStunts, onCrossmixStuntsChange) =
    rememberPreference(CrossmixStuntsKey, defaultValue = true)
  val crossmixStyle =
    runCatching { CrossmixStyle.valueOf(crossmixStyleName) }.getOrDefault(CrossmixStyle.AUTO)
  val crossmixLength =
    runCatching { CrossmixLength.valueOf(crossmixLengthName) }.getOrDefault(CrossmixLength.MEDIUM)
  val (persistentQueue, onPersistentQueueChange) =
    rememberPreference(PersistentQueueKey, defaultValue = true)
  val (skipSilence, onSkipSilenceChange) = rememberPreference(SkipSilenceKey, defaultValue = false)
  val (skipSilenceInstant, onSkipSilenceInstantChange) =
    rememberPreference(SkipSilenceInstantKey, defaultValue = false)
  val (varispeed, onVarispeedChange) = rememberPreference(VarispeedKey, defaultValue = false)
  val (audioNormalization, onAudioNormalizationChange) =
    rememberPreference(AudioNormalizationKey, defaultValue = true)
  val (audioLoudnessPreset, onAudioLoudnessPresetChange) =
    rememberEnumPreference(
      com.morqvent.app.constants.AudioLoudnessPresetKey,
      defaultValue = com.morqvent.app.constants.AudioLoudnessPreset.NORMAL,
    )
  var showLoudnessPresetDialog by remember { mutableStateOf(false) }

  val (spatialAudio, onSpatialAudioChange) =
    rememberPreference(com.morqvent.app.constants.SpatialAudioKey, defaultValue = false)

  val (audioOffload, onAudioOffloadChange) =
    rememberPreference(key = AudioOffload, defaultValue = false)

  val (enableBitPerfectUsbDac, onEnableBitPerfectUsbDacChange) =
    rememberPreference(key = EnableBitPerfectUsbDacKey, defaultValue = false)

  val (usbDacVolumeMode, onUsbDacVolumeModeChange) =
    rememberPreference(key = UsbDacVolumeModeKey, defaultValue = "PURE_BIT_PERFECT")

  val (preloadNextSongEnabled, onPreloadNextSongEnabledChange) =
    rememberPreference(key = PreloadNextSongEnabledKey, defaultValue = true)

  val (preloadNextSongLimit, onPreloadNextSongLimitChange) =
    rememberPreference(key = PreloadNextSongLimitKey, defaultValue = 10)

  val (preloadLyricsEnabled, onPreloadLyricsEnabledChange) =
    rememberPreference(key = PreloadLyricsEnabledKey, defaultValue = true)

  val (dataSaverEnabled, onDataSaverEnabledChange) =
    rememberPreference(key = com.morqvent.app.constants.DataSaverEnabledKey, defaultValue = false)

  val (enableExportAsMp3, onEnableExportAsMp3Change) =
    rememberPreference(key = EnableExportAsMp3Key, defaultValue = false)

  val context = androidx.compose.ui.platform.LocalContext.current

  val (enableGoogleCast, onEnableGoogleCastChange) =
    rememberPreference(key = EnableGoogleCastKey, defaultValue = true)

  val (showSeekButtons, onShowSeekButtonsChange) =
    rememberPreference(com.morqvent.app.constants.ShowSeekButtonsKey, defaultValue = false)

  val (seekExtraSeconds, onSeekExtraSeconds) =
    rememberPreference(SeekExtraSeconds, defaultValue = false)

  val (autoLoadMore, onAutoLoadMoreChange) =
    rememberPreference(AutoLoadMoreKey, defaultValue = true)
  val (disableLoadMoreWhenRepeatAll, onDisableLoadMoreWhenRepeatAllChange) =
    rememberPreference(DisableLoadMoreWhenRepeatAllKey, defaultValue = false)
  val (autoDownloadOnLike, onAutoDownloadOnLikeChange) =
    rememberPreference(AutoDownloadOnLikeKey, defaultValue = false)
  val (autoDownloadOnListen, onAutoDownloadOnListenChange) =
    rememberPreference(AutoDownloadOnListenKey, defaultValue = false)
  val (autoDownloadLimit, onAutoDownloadLimitChange) =
    rememberPreference(AutoDownloadLimitKey, defaultValue = 25)
  val (downloadOnWifiOnly, onDownloadOnWifiOnlyChange) =
    rememberPreference(DownloadOnWifiOnlyKey, defaultValue = false)
  val (downloadWithMetadata, onDownloadWithMetadataChange) =
    rememberPreference(DownloadWithMetadataKey, defaultValue = true)
  val (similarContentEnabled, similarContentEnabledChange) =
    rememberPreference(key = SimilarContent, defaultValue = true)
  val (autoSkipNextOnError, onAutoSkipNextOnErrorChange) =
    rememberPreference(AutoSkipNextOnErrorKey, defaultValue = false)
  val (persistentShuffleAcrossQueues, onPersistentShuffleAcrossQueuesChange) =
    rememberPreference(PersistentShuffleAcrossQueuesKey, defaultValue = false)
  val (rememberShuffleAndRepeat, onRememberShuffleAndRepeatChange) =
    rememberPreference(RememberShuffleAndRepeatKey, defaultValue = true)
  val (shufflePlaylistFirst, onShufflePlaylistFirstChange) =
    rememberPreference(ShufflePlaylistFirstKey, defaultValue = false)
  val (preventDuplicateTracksInQueue, onPreventDuplicateTracksInQueueChange) =
    rememberPreference(PreventDuplicateTracksInQueueKey, defaultValue = false)
  val (stopMusicOnTaskClear, onStopMusicOnTaskClearChange) =
    rememberPreference(StopMusicOnTaskClearKey, defaultValue = true)
  val (lanSyncEnabled, onLanSyncEnabledChange) =
    rememberPreference(com.morqvent.app.constants.LanSyncEnabledKey, defaultValue = true)
  val (pauseOnMute, onPauseOnMuteChange) = rememberPreference(PauseOnMute, defaultValue = false)
  val (screenOffVolumeKeyControls, onScreenOffVolumeKeyControlsChange) =
    rememberPreference(ScreenOffVolumeKeyControlsKey, defaultValue = true)
  val (resumeOnBluetoothConnect, onResumeOnBluetoothConnectChange) =
    rememberPreference(ResumeOnBluetoothConnectKey, defaultValue = false)
  val (autoplayOnAutomotiveConnect, onAutoplayOnAutomotiveConnectChange) =
    rememberPreference(AutoplayOnAutomotiveConnectKey, defaultValue = false)
  val (keepScreenOn, onKeepScreenOnChange) = rememberPreference(KeepScreenOn, defaultValue = false)
  val (historyDuration, onHistoryDurationChange) =
    rememberPreference(HistoryDuration, defaultValue = 1f)

  var showAudioQualityWifiDialog by remember { mutableStateOf(false) }
  var showAudioQualityCellularDialog by remember { mutableStateOf(false) }
  var showDownloadQualityDialog by remember { mutableStateOf(false) }
  var showAutoDownloadLimitDialog by remember { mutableStateOf(false) }
  var showPlaybackEngineDialog by remember { mutableStateOf(false) }

  val (playbackEngine, onPlaybackEngineChange) =
    rememberEnumPreference(
      com.morqvent.app.constants.PlaybackEngineKey,
      defaultValue = com.morqvent.app.constants.PlaybackEngine.AUTO,
    )

  val (downloadQuality, onDownloadQualityChange) =
    rememberEnumPreference(
      com.morqvent.app.constants.DownloadQualityKey,
      defaultValue = com.morqvent.app.constants.DownloadQuality.YOUTUBE,
    )

  if (showAutoDownloadLimitDialog) {
    EnumDialog(
      onDismiss = { showAutoDownloadLimitDialog = false },
      onSelect = {
        onAutoDownloadLimitChange(it)
        showAutoDownloadLimitDialog = false
      },
      title = stringResource(R.string.auto_download_limit),
      current = autoDownloadLimit,
      values = listOf(10, 25, 50, 100, 0),
      valueText = {
        if (it == 0) stringResource(R.string.auto_download_limit_unlimited)
        else pluralStringResource(R.plurals.auto_download_limit_songs, it, it)
      },
      valueDescription = {
        if (it == 0) stringResource(R.string.auto_download_limit_unlimited_desc)
        else stringResource(R.string.auto_download_limit_finite_desc, it)
      }
    )
  }

  if (showAudioQualityWifiDialog) {
    EnumDialog(
      onDismiss = { showAudioQualityWifiDialog = false },
      onSelect = {
        onAudioQualityWifiChange(it)
        showAudioQualityWifiDialog = false
      },
      title = stringResource(R.string.audio_quality_wifi),
      current = audioQualityWifi,
      values =
        listOf(
          AudioQuality.LOSSLESS,
          AudioQuality.HIGH,
          AudioQuality.MEDIUM,
          AudioQuality.LOW,
        ),
      valueText = { it.label },
      valueDescription = { "${it.detail} (${it.hourly})" },
    )
  }

  if (showAudioQualityCellularDialog) {
    EnumDialog(
      onDismiss = { showAudioQualityCellularDialog = false },
      onSelect = {
        onAudioQualityCellularChange(it)
        showAudioQualityCellularDialog = false
      },
      title = stringResource(R.string.audio_quality_cellular),
      current = audioQualityCellular,
      values =
        listOf(
          AudioQuality.MEDIUM,
          AudioQuality.LOW,
          AudioQuality.HIGH,
          AudioQuality.LOSSLESS,
        ),
      valueText = { it.label },
      valueDescription = { "${it.detail} (${it.hourly})" },
    )
  }

  if (showDownloadQualityDialog) {
    EnumDialog(
      onDismiss = { showDownloadQualityDialog = false },
      onSelect = {
        onDownloadQualityChange(it)
        showDownloadQualityDialog = false
      },
      title = stringResource(R.string.download_quality_title),
      current = downloadQuality,
      values = listOf(com.morqvent.app.constants.DownloadQuality.YOUTUBE),
      valueText = {
        when (it) {
          com.morqvent.app.constants.DownloadQuality.YOUTUBE -> "YouTube Music (AAC/Default)"
          else -> ""
        }
      },
    )
  }

  if (showLoudnessPresetDialog) {
    EnumDialog(
      onDismiss = { showLoudnessPresetDialog = false },
      onSelect = {
        onAudioLoudnessPresetChange(it)
        showLoudnessPresetDialog = false
      },
      title = stringResource(R.string.audio_loudness_preset),
      current = audioLoudnessPreset,
      values =
        listOf(
          com.morqvent.app.constants.AudioLoudnessPreset.QUIET,
          com.morqvent.app.constants.AudioLoudnessPreset.NORMAL,
          com.morqvent.app.constants.AudioLoudnessPreset.LOUD,
          com.morqvent.app.constants.AudioLoudnessPreset.AGGRESSIVE,
        ),
      valueText = {
        when (it) {
          com.morqvent.app.constants.AudioLoudnessPreset.QUIET ->
            stringResource(R.string.loudness_preset_quiet)
          com.morqvent.app.constants.AudioLoudnessPreset.NORMAL ->
            stringResource(R.string.loudness_preset_normal)
          com.morqvent.app.constants.AudioLoudnessPreset.LOUD ->
            stringResource(R.string.loudness_preset_loud)
          com.morqvent.app.constants.AudioLoudnessPreset.AGGRESSIVE ->
            stringResource(R.string.loudness_preset_aggressive)
        }
      },
    )
  }

  if (showPlaybackEngineDialog) {
    EnumDialog(
      onDismiss = { showPlaybackEngineDialog = false },
      onSelect = {
        onPlaybackEngineChange(it)
        com.morqvent.app.utils.YTPlayerUtils.playbackEngine = it
        showPlaybackEngineDialog = false
      },
      title = "Playback Engine",
      current = playbackEngine,
      values =
        listOf(
          com.morqvent.app.constants.PlaybackEngine.POTOKEN,
          com.morqvent.app.constants.PlaybackEngine.BRAVEPIPE,
          com.morqvent.app.constants.PlaybackEngine.AUTO,
        ),
      valueText = {
        when (it) {
          com.morqvent.app.constants.PlaybackEngine.POTOKEN -> "eXtended InnerTube"
          com.morqvent.app.constants.PlaybackEngine.BRAVEPIPE -> "BravePipe (NewPipe)"
          com.morqvent.app.constants.PlaybackEngine.AUTO -> "Auto (Try Both)"
        }
      },
      valueDescription = {
        when (it) {
          com.morqvent.app.constants.PlaybackEngine.POTOKEN ->
            "Uses WebView PoToken + CipherDeobfuscator. Most reliable and future-proof."
          com.morqvent.app.constants.PlaybackEngine.BRAVEPIPE ->
            "Uses NewPipe extractor for stream resolution. Lightweight but may break with YouTube updates."
          com.morqvent.app.constants.PlaybackEngine.AUTO ->
            "Tries PoToken first, falls back to BravePipe if it fails."
        }
      },
    )
  }

  Column(
    Modifier.windowInsetsPadding(
        LocalPlayerAwareWindowInsets.current.only(WindowInsetsSides.Horizontal),
      )
      .verticalScroll(scrollState)
      .padding(horizontal = 16.dp),
  ) {
    var showCrossfadeBetaDialog by remember { mutableStateOf(false) }
    var showCrossmixStyleDialog by remember { mutableStateOf(false) }
    var showCrossmixLengthDialog by remember { mutableStateOf(false) }

    if (showCrossmixStyleDialog) {
      EnumDialog(
        onDismiss = { showCrossmixStyleDialog = false },
        onSelect = {
          onCrossmixStyleChange(it.name)
          showCrossmixStyleDialog = false
        },
        title = "Crossmix Transition Style",
        current = crossmixStyle,
        values = CrossmixStyle.entries,
        valueText = { "${it.title} — ${it.subtitle}" },
      )
    }

    if (showCrossmixLengthDialog) {
      EnumDialog(
        onDismiss = { showCrossmixLengthDialog = false },
        onSelect = {
          onCrossmixLengthChange(it.name)
          showCrossmixLengthDialog = false
        },
        title = "Crossmix Length",
        current = crossmixLength,
        values = CrossmixLength.entries,
        valueText = { "${it.label} (${it.defaultSeconds.toInt()}s base)" },
      )
    }

    if (showCrossfadeBetaDialog) {
      DefaultDialog(
        onDismiss = { showCrossfadeBetaDialog = false },
        title = { Text(stringResource(R.string.crossfade_beta_title)) },
        buttons = {
          TextButton(onClick = { showCrossfadeBetaDialog = false }) {
            Text(stringResource(R.string.cancel))
          }
          TextButton(
            onClick = {
              showCrossfadeBetaDialog = false
              onCrossfadeEnabledChange(true)
            },
          ) {
            Text(stringResource(R.string.enable))
          }
        },
      ) {
        Text(stringResource(R.string.crossfade_beta_message))
      }
    }

    Spacer(
      Modifier.windowInsetsPadding(
        LocalPlayerAwareWindowInsets.current.only(WindowInsetsSides.Top),
      ),
    )

    Spacer(modifier = Modifier.height(16.dp))

    Material3SettingsGroup(
      scrollState = scrollState,
      title = "Data Saver",
      items =
        buildList {
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == "Data Saver Mode (Beta)"),
              icon = painterResource(R.drawable.offline),
              title = { Text("Data Saver Mode (Beta)") },
              description = {
                Text(
                  "Disable lyrics, videos, preloading, background syncs, and force Opus audio to save data.",
                )
              },
              trailingContent = {
                Switch(
                  checked = dataSaverEnabled,
                  onCheckedChange = onDataSaverEnabledChange,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (dataSaverEnabled) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onDataSaverEnabledChange(!dataSaverEnabled) },
            ),
          )
        },
    )

    Spacer(modifier = Modifier.height(16.dp))

    Material3SettingsGroup(
      scrollState = scrollState,
      title = stringResource(R.string.player),
      items =
        buildList {
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.show_seek_buttons)),
              icon = painterResource(R.drawable.fast_forward),
              title = { Text(stringResource(R.string.show_seek_buttons)) },
              description = { Text(stringResource(R.string.show_seek_buttons_desc)) },
              trailingContent = {
                Switch(checked = showSeekButtons, onCheckedChange = onShowSeekButtonsChange)
              },
              onClick = { onShowSeekButtonsChange(!showSeekButtons) },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.audio_quality_wifi)),
              icon = painterResource(R.drawable.wifi_proxy),
              title = { Text(stringResource(R.string.audio_quality_wifi)) },
              description = {
                Text("${audioQualityWifi.label} · ${audioQualityWifi.detail}")
              },
              onClick = { showAudioQualityWifiDialog = true },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.audio_quality_cellular)),
              icon = painterResource(R.drawable.network_node),
              title = { Text(stringResource(R.string.audio_quality_cellular)) },
              description = {
                Text(
                  "${audioQualityCellular.label} · ${audioQualityCellular.detail} (${audioQualityCellular.hourly})",
                )
              },
              onClick = { showAudioQualityCellularDialog = true },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.download_quality_title)),
              icon = painterResource(R.drawable.download),
              title = { Text(stringResource(R.string.download_quality_title)) },
              description = {
                Text(
                  when (downloadQuality) {
                    com.morqvent.app.constants.DownloadQuality.YOUTUBE ->
                      "YouTube Music (AAC/Default)"
                    else -> "YouTube Music (AAC/Default)"
                  },
                )
              },
              onClick = { showDownloadQualityDialog = true },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == "Download with metadata"),
              icon = painterResource(R.drawable.download),
              title = { Text("Download with metadata") },
              description = { Text("Downloads lyrics when downloading a song") },
              trailingContent = {
                Switch(
                  checked = downloadWithMetadata,
                  onCheckedChange = onDownloadWithMetadataChange,
                  thumbContent = {
                    if (downloadWithMetadata) {
                      Icon(
                        painter = painterResource(id = R.drawable.check),
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize),
                      )
                    } else {
                      Icon(
                        painter = painterResource(id = R.drawable.close),
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize),
                      )
                    }
                  },
                )
              },
              onClick = { onDownloadWithMetadataChange(!downloadWithMetadata) },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.download_on_wifi_only)),
              icon = painterResource(R.drawable.download),
              title = { Text(stringResource(R.string.download_on_wifi_only)) },
              description = { Text(stringResource(R.string.download_on_wifi_only_desc)) },
              trailingContent = {
                Switch(
                  checked = downloadOnWifiOnly,
                  onCheckedChange = onDownloadOnWifiOnlyChange,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (downloadOnWifiOnly) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onDownloadOnWifiOnlyChange(!downloadOnWifiOnly) },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = false,
              icon = painterResource(R.drawable.tune),
              title = { Text("Playback Engine") },
              description = {
                Text(
                  when (playbackEngine) {
                    com.morqvent.app.constants.PlaybackEngine.POTOKEN -> "eXtended InnerTube"
                    com.morqvent.app.constants.PlaybackEngine.BRAVEPIPE -> "BravePipe (NewPipe)"
                    com.morqvent.app.constants.PlaybackEngine.AUTO -> "Auto (Try Both)"
                  },
                )
              },
              onClick = { showPlaybackEngineDialog = true },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.crossfade)),
              icon = painterResource(R.drawable.linear_scale),
              title = { Text(stringResource(R.string.crossfade)) },
              description = { Text(stringResource(R.string.crossfade_desc)) },
              showBadge = true,
              trailingContent = {
                Switch(
                  checked = crossfadeEnabled,
                  onCheckedChange = {
                    if (!crossfadeEnabled) {
                      showCrossfadeBetaDialog = true
                    } else {
                      onCrossfadeEnabledChange(false)
                      onAutomixCrossfadeChange(false)
                    }
                  },
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (crossfadeEnabled) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = {
                if (!crossfadeEnabled) {
                  showCrossfadeBetaDialog = true
                } else {
                  onCrossfadeEnabledChange(false)
                  onAutomixCrossfadeChange(false)
                }
              },
            ),
          )
          if (crossfadeEnabled) {
            add(
              Material3SettingsItem(
                isHighlighted = (highlightKey == stringResource(R.string.crossfade_duration)),
                icon = painterResource(R.drawable.timer),
                title = { Text(stringResource(R.string.crossfade_duration)) },
                description = {
                  Column {
                    Text(
                      pluralStringResource(
                        R.plurals.seconds,
                        crossfadeDuration.toInt(),
                        crossfadeDuration.toInt(),
                      ),
                    )
                    Slider(
                      value = crossfadeDuration,
                      onValueChange = onCrossfadeDurationChange,
                      valueRange = 1f..15f,
                      steps = 14,
                    )
                  }
                },
              ),
            )
            add(
              Material3SettingsItem(
                isHighlighted = (highlightKey == stringResource(R.string.crossfade_gapless)),
                icon = painterResource(R.drawable.album),
                title = { Text(stringResource(R.string.crossfade_gapless)) },
                description = { Text(stringResource(R.string.crossfade_gapless_desc)) },
                trailingContent = {
                  Switch(
                    checked = crossfadeGapless,
                    onCheckedChange = onCrossfadeGaplessChange,
                    thumbContent = {
                      Icon(
                        painter =
                          painterResource(
                            id = if (crossfadeGapless) R.drawable.check else R.drawable.close,
                          ),
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize),
                      )
                    },
                  )
                },
                onClick = { onCrossfadeGaplessChange(!crossfadeGapless) },
              ),
            )
          }
          // Shown (disabled) even with crossfade off so its settings-search result has a row to
          // land on.
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.crossfade_manual_skip)),
              icon = painterResource(R.drawable.skip_next),
              title = { Text(stringResource(R.string.crossfade_manual_skip)) },
              description = {
                Text(
                  stringResource(
                    if (crossfadeEnabled) R.string.crossfade_manual_skip_desc
                    else R.string.crossfade_manual_skip_requires_crossfade
                  )
                )
              },
              trailingContent = {
                Switch(
                  checked = crossfadeEnabled && crossfadeManualSkip,
                  onCheckedChange = onCrossfadeManualSkipChange,
                  enabled = crossfadeEnabled,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id =
                            if (crossfadeEnabled && crossfadeManualSkip) R.drawable.check
                            else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = {
                if (crossfadeEnabled) onCrossfadeManualSkipChange(!crossfadeManualSkip)
              },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = highlightKey == stringResource(R.string.automix),
              icon = painterResource(R.drawable.graphic_eq),
              title = { Text(stringResource(R.string.automix)) },
              description = { Text(stringResource(R.string.automix_desc)) },
              trailingContent = {
                Switch(
                  checked = automixCrossfade,
                  onCheckedChange = {
                    onAutomixCrossfadeChange(it)
                    if (it) {
                      onCrossfadeEnabledChange(true)
                    } else {
                      onCrossfadeEnabledChange(false)
                    }
                  },
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (automixCrossfade) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = {
                val newValue = !automixCrossfade
                onAutomixCrossfadeChange(newValue)
                if (newValue) {
                  onCrossfadeEnabledChange(true)
                } else {
                  onCrossfadeEnabledChange(false)
                }
              },
            ),
          )
          if (automixCrossfade) {
            add(
              Material3SettingsItem(
                isHighlighted = highlightKey == stringResource(R.string.automix_debug),
                icon = painterResource(R.drawable.bug_report),
                title = { Text(stringResource(R.string.automix_debug)) },
                description = { Text(stringResource(R.string.automix_debug_desc)) },
                trailingContent = {
                  Switch(
                    checked = automixDebugOverlay,
                    onCheckedChange = onAutomixDebugOverlayChange,
                    thumbContent = {
                      Icon(
                        painter =
                          painterResource(
                            id = if (automixDebugOverlay) R.drawable.check else R.drawable.close,
                          ),
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize),
                      )
                    },
                  )
                },
                onClick = { onAutomixDebugOverlayChange(!automixDebugOverlay) },
              ),
            )
          }
          if (crossfadeEnabled || automixCrossfade) {
            add(
              Material3SettingsItem(
                icon = painterResource(R.drawable.graphic_eq),
                title = { Text("Crossmix transition style") },
                description = { Text("${crossmixStyle.title} — ${crossmixStyle.subtitle}") },
                onClick = { showCrossmixStyleDialog = true },
              ),
            )
            add(
              Material3SettingsItem(
                icon = painterResource(R.drawable.timer),
                title = { Text("Crossmix length preset") },
                description = { Text(crossmixLength.label) },
                onClick = { showCrossmixLengthDialog = true },
              ),
            )
            add(
              Material3SettingsItem(
                icon = painterResource(R.drawable.graphic_eq),
                title = { Text("Crossmix DJ stunts") },
                description = { Text("Allow energy lifts, filter sweeps, and tape-stop transitions") },
                trailingContent = {
                  Switch(
                    checked = crossmixStunts,
                    onCheckedChange = onCrossmixStuntsChange,
                    thumbContent = {
                      Icon(
                        painter =
                          painterResource(
                            id = if (crossmixStunts) R.drawable.check else R.drawable.close,
                          ),
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize),
                      )
                    },
                  )
                },
                onClick = { onCrossmixStuntsChange(!crossmixStunts) },
              ),
            )
          }

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == "Bit-Perfect USB-DAC"),
              icon = painterResource(R.drawable.volume_up),
              title = { Text("Bit-Perfect USB-DAC Output") },
              description = { Text("Direct UAC1/UAC2 driver bypassing Android OS mixer") },
              trailingContent = {
                Switch(
                  checked = enableBitPerfectUsbDac,
                  onCheckedChange = onEnableBitPerfectUsbDacChange,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (enableBitPerfectUsbDac) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onEnableBitPerfectUsbDacChange(!enableBitPerfectUsbDac) },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.history_duration)),
              icon = painterResource(R.drawable.history),
              title = { Text(stringResource(R.string.history_duration)) },
              description = {
                Slider(
                  value = historyDuration,
                  onValueChange = { onHistoryDurationChange(it.roundToInt().toFloat()) },
                  valueRange = 1f..100f,
                  steps = 9,
                )
              },
              trailingContent = { Text(text = historyDuration.roundToInt().toString()) },
            ),
          )
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.skip_silence)),
              icon = painterResource(R.drawable.fast_forward),
              title = { Text(stringResource(R.string.skip_silence)) },
              description = { Text(stringResource(R.string.skip_silence_desc)) },
              trailingContent = {
                Switch(
                  checked = skipSilence,
                  onCheckedChange = onSkipSilenceChange,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (skipSilence) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onSkipSilenceChange(!skipSilence) },
            ),
          )
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.skip_silence_instant)),
              icon = painterResource(R.drawable.skip_next),
              title = { Text(stringResource(R.string.skip_silence_instant)) },
              description = { Text(stringResource(R.string.skip_silence_instant_desc)) },
              trailingContent = {
                Switch(
                  checked = skipSilenceInstant,
                  onCheckedChange = { onSkipSilenceInstantChange(it) },
                  enabled = skipSilence,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (skipSilenceInstant) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { if (skipSilence) onSkipSilenceInstantChange(!skipSilenceInstant) },
            ),
          )
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.audio_normalization)),
              icon = painterResource(R.drawable.volume_up),
              title = { Text(stringResource(R.string.audio_normalization)) },
              description = { Text(stringResource(R.string.audio_normalization_desc)) },
              trailingContent = {
                Switch(
                  checked = audioNormalization,
                  onCheckedChange = onAudioNormalizationChange,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (audioNormalization) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onAudioNormalizationChange(!audioNormalization) },
            ),
          )
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.varispeed)),
              icon = painterResource(R.drawable.speed),
              title = { Text(stringResource(R.string.varispeed)) },
              description = { Text(stringResource(R.string.varispeed_description)) },
              trailingContent = {
                Switch(
                  checked = varispeed,
                  onCheckedChange = onVarispeedChange,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(id = if (varispeed) R.drawable.check else R.drawable.close),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onVarispeedChange(!varispeed) },
            ),
          )
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.audio_loudness_preset)),
              icon = painterResource(R.drawable.volume_up),
              title = { Text(stringResource(R.string.audio_loudness_preset)) },
              description = {
                Text(
                  when (audioLoudnessPreset) {
                    com.morqvent.app.constants.AudioLoudnessPreset.QUIET ->
                      stringResource(R.string.loudness_preset_quiet)
                    com.morqvent.app.constants.AudioLoudnessPreset.NORMAL ->
                      stringResource(R.string.loudness_preset_normal)
                    com.morqvent.app.constants.AudioLoudnessPreset.LOUD ->
                      stringResource(R.string.loudness_preset_loud)
                    com.morqvent.app.constants.AudioLoudnessPreset.AGGRESSIVE ->
                      stringResource(R.string.loudness_preset_aggressive)
                  },
                )
              },
              onClick = { showLoudnessPresetDialog = true },
            ),
          )
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.spatial_audio)),
              icon = painterResource(R.drawable.graphic_eq),
              title = { Text(stringResource(R.string.spatial_audio)) },
              description = { Text(stringResource(R.string.spatial_audio_desc)) },
              trailingContent = {
                Switch(
                  checked = spatialAudio,
                  onCheckedChange = onSpatialAudioChange,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (spatialAudio) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onSpatialAudioChange(!spatialAudio) },
            ),
          )
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.audio_offload)),
              icon = painterResource(R.drawable.graphic_eq),
              title = { Text(stringResource(R.string.audio_offload)) },
              description = {
                Text(
                  if (crossfadeEnabled) stringResource(R.string.audio_offload_disabled_by_crossfade)
                  else stringResource(R.string.audio_offload_description),
                )
              },
              trailingContent = {
                Switch(
                  checked = if (crossfadeEnabled) false else audioOffload,
                  onCheckedChange = onAudioOffloadChange,
                  enabled = !crossfadeEnabled,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id =
                            if (!crossfadeEnabled && audioOffload) R.drawable.check
                            else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { if (!crossfadeEnabled) onAudioOffloadChange(!audioOffload) },
            ),
          )

          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == "Preload Next Song"),
              icon = painterResource(R.drawable.skip_next),
              title = { Text("Preload Next Song") },
              description = { Text("Cache the next song for gapless playback") },
              trailingContent = {
                Switch(
                  checked = preloadNextSongEnabled,
                  onCheckedChange = onPreloadNextSongEnabledChange,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (preloadNextSongEnabled) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onPreloadNextSongEnabledChange(!preloadNextSongEnabled) },
            ),
          )

          if (preloadNextSongEnabled) {
            add(
              Material3SettingsItem(
                isHighlighted = (highlightKey == "Preload Limit"),
                icon = painterResource(R.drawable.library_music),
                title = { Text("Preload Limit") },
                description = {
                  Slider(
                    value = preloadNextSongLimit.toFloat(),
                    onValueChange = { onPreloadNextSongLimitChange(it.roundToInt()) },
                    valueRange = 1f..10f,
                    steps = 9,
                  )
                },
                trailingContent = { Text(text = preloadNextSongLimit.toString()) },
              ),
            )

            add(
              Material3SettingsItem(
                isHighlighted = (highlightKey == "Preload Lyrics"),
                icon = painterResource(R.drawable.queue_music),
                title = { Text("Preload Lyrics") },
                description = { Text("Also cache lyrics for the preloaded songs") },
                trailingContent = {
                  Switch(
                    checked = preloadLyricsEnabled,
                    onCheckedChange = onPreloadLyricsEnabledChange,
                    thumbContent = {
                      Icon(
                        painter =
                          painterResource(
                            id = if (preloadLyricsEnabled) R.drawable.check else R.drawable.close,
                          ),
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize),
                      )
                    },
                  )
                },
                onClick = { onPreloadLyricsEnabledChange(!preloadLyricsEnabled) },
              ),
            )
          }

          if (BuildConfig.CAST_AVAILABLE) {
            add(
              Material3SettingsItem(
                isHighlighted = (highlightKey == stringResource(R.string.google_cast)),
                icon = painterResource(R.drawable.cast),
                title = { Text(stringResource(R.string.google_cast)) },
                description = { Text(stringResource(R.string.google_cast_description)) },
                trailingContent = {
                  Switch(
                    checked = enableGoogleCast,
                    onCheckedChange = onEnableGoogleCastChange,
                    thumbContent = {
                      Icon(
                        painter =
                          painterResource(
                            id = if (enableGoogleCast) R.drawable.check else R.drawable.close,
                          ),
                        contentDescription = null,
                        modifier = Modifier.size(SwitchDefaults.IconSize),
                      )
                    },
                  )
                },
                onClick = { onEnableGoogleCastChange(!enableGoogleCast) },
              ),
            )
          }
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.seek_seconds_addup)),
              icon = painterResource(R.drawable.arrow_forward),
              title = { Text(stringResource(R.string.seek_seconds_addup)) },
              description = { Text(stringResource(R.string.seek_seconds_addup_description)) },
              trailingContent = {
                Switch(
                  checked = seekExtraSeconds,
                  onCheckedChange = onSeekExtraSeconds,
                  thumbContent = {
                    Icon(
                      painter =
                        painterResource(
                          id = if (seekExtraSeconds) R.drawable.check else R.drawable.close,
                        ),
                      contentDescription = null,
                      modifier = Modifier.size(SwitchDefaults.IconSize),
                    )
                  },
                )
              },
              onClick = { onSeekExtraSeconds(!seekExtraSeconds) },
            ),
          )
          add(
            Material3SettingsItem(
              isHighlighted = (highlightKey == stringResource(R.string.morqvent_equalizer)),
              icon = painterResource(R.drawable.echoequlizer),
              title = { Text(stringResource(R.string.morqvent_equalizer)) },
              description = { Text(stringResource(R.string.morqvent_equalizer_desc)) },
              onClick = { navController.navigate("settings/equalizer") },
            ),
          )
          add(
            Material3SettingsItem(
              icon = painterResource(R.drawable.graphic_eq),
              title = { Text("Audio Lab & Signal Path") },
              description = { Text("Progenitor studio reverb, Spatial 8D orbit, and live DSP signal path") },
              onClick = { navController.navigate("settings/audio_lab") },
            ),
          )
        },
    )

    Spacer(modifier = Modifier.height(16.dp))

    Material3SettingsGroup(
      scrollState = scrollState,
      title = stringResource(R.string.queue),
      items =
        listOf(
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.persistent_queue)),
            icon = painterResource(R.drawable.queue_music),
            title = { Text(stringResource(R.string.persistent_queue)) },
            description = { Text(stringResource(R.string.persistent_queue_desc)) },
            trailingContent = {
              Switch(
                checked = persistentQueue,
                onCheckedChange = onPersistentQueueChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (persistentQueue) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onPersistentQueueChange(!persistentQueue) },
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.auto_load_more)),
            icon = painterResource(R.drawable.playlist_add),
            title = { Text(stringResource(R.string.auto_load_more)) },
            description = { Text(stringResource(R.string.auto_load_more_desc)) },
            trailingContent = {
              Switch(
                checked = autoLoadMore,
                onCheckedChange = onAutoLoadMoreChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (autoLoadMore) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onAutoLoadMoreChange(!autoLoadMore) },
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.auto_download_on_like)),
            icon = painterResource(R.drawable.download),
            title = { Text(stringResource(R.string.auto_download_on_like)) },
            description = { Text(stringResource(R.string.auto_download_on_like_desc)) },
            trailingContent = {
              Switch(
                checked = autoDownloadOnLike,
                onCheckedChange = onAutoDownloadOnLikeChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (autoDownloadOnLike) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onAutoDownloadOnLikeChange(!autoDownloadOnLike) },
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.auto_download_on_listen)),
            icon = painterResource(R.drawable.download),
            title = { Text(stringResource(R.string.auto_download_on_listen)) },
            description = { Text(stringResource(R.string.auto_download_on_listen_desc)) },
            trailingContent = {
              Switch(
                checked = autoDownloadOnListen,
                onCheckedChange = onAutoDownloadOnListenChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (autoDownloadOnListen) R.drawable.check else R.drawable.close
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize)
                  )
                }
              )
            },
            onClick = { onAutoDownloadOnListenChange(!autoDownloadOnListen) }
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.auto_download_limit)),
            icon = painterResource(R.drawable.download),
            title = { Text(stringResource(R.string.auto_download_limit)) },
            description = {
              Text(
                if (autoDownloadLimit == 0) stringResource(R.string.auto_download_limit_unlimited)
                else pluralStringResource(R.plurals.auto_download_limit_songs, autoDownloadLimit, autoDownloadLimit)
              )
            },
            onClick = { showAutoDownloadLimitDialog = true }
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.enable_similar_content)),
            icon = painterResource(R.drawable.similar),
            title = { Text(stringResource(R.string.enable_similar_content)) },
            description = { Text(stringResource(R.string.similar_content_desc)) },
            trailingContent = {
              Switch(
                checked = similarContentEnabled,
                onCheckedChange = similarContentEnabledChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (similarContentEnabled) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { similarContentEnabledChange(!similarContentEnabled) },
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.persistent_shuffle_title)),
            icon = painterResource(R.drawable.shuffle),
            title = { Text(stringResource(R.string.persistent_shuffle_title)) },
            description = { Text(stringResource(R.string.persistent_shuffle_desc)) },
            trailingContent = {
              Switch(
                checked = persistentShuffleAcrossQueues,
                onCheckedChange = onPersistentShuffleAcrossQueuesChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id =
                          if (persistentShuffleAcrossQueues) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onPersistentShuffleAcrossQueuesChange(!persistentShuffleAcrossQueues) },
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.remember_shuffle_and_repeat)),
            icon = painterResource(R.drawable.shuffle),
            title = { Text(stringResource(R.string.remember_shuffle_and_repeat)) },
            description = { Text(stringResource(R.string.remember_shuffle_and_repeat_desc)) },
            trailingContent = {
              Switch(
                checked = rememberShuffleAndRepeat,
                onCheckedChange = onRememberShuffleAndRepeatChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (rememberShuffleAndRepeat) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onRememberShuffleAndRepeatChange(!rememberShuffleAndRepeat) },
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.shuffle_playlist_first)),
            icon = painterResource(R.drawable.shuffle),
            title = { Text(stringResource(R.string.shuffle_playlist_first)) },
            description = { Text(stringResource(R.string.shuffle_playlist_first_desc)) },
            trailingContent = {
              Switch(
                checked = shufflePlaylistFirst,
                onCheckedChange = onShufflePlaylistFirstChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (shufflePlaylistFirst) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onShufflePlaylistFirstChange(!shufflePlaylistFirst) },
          ),
          Material3SettingsItem(
            isHighlighted =
              (highlightKey == stringResource(R.string.prevent_duplicate_tracks_in_queue)),
            icon = painterResource(R.drawable.queue_music),
            title = { Text(stringResource(R.string.prevent_duplicate_tracks_in_queue)) },
            description = { Text(stringResource(R.string.prevent_duplicate_tracks_in_queue_desc)) },
            trailingContent = {
              Switch(
                checked = preventDuplicateTracksInQueue,
                onCheckedChange = onPreventDuplicateTracksInQueueChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id =
                          if (preventDuplicateTracksInQueue) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onPreventDuplicateTracksInQueueChange(!preventDuplicateTracksInQueue) },
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.auto_skip_next_on_error)),
            icon = painterResource(R.drawable.skip_next),
            title = { Text(stringResource(R.string.auto_skip_next_on_error)) },
            description = { Text(stringResource(R.string.auto_skip_next_on_error_desc)) },
            trailingContent = {
              Switch(
                checked = autoSkipNextOnError,
                onCheckedChange = onAutoSkipNextOnErrorChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (autoSkipNextOnError) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onAutoSkipNextOnErrorChange(!autoSkipNextOnError) },
          ),
        ),
    )

    Spacer(modifier = Modifier.height(16.dp))

    Material3SettingsGroup(
      scrollState = scrollState,
      title = stringResource(R.string.misc),
      items =
        listOf(
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.stop_music_on_task_clear)),
            icon = painterResource(R.drawable.clear_all),
            title = { Text(stringResource(R.string.stop_music_on_task_clear)) },
            description = { Text(stringResource(R.string.stop_music_on_task_clear_desc)) },
            trailingContent = {
              Switch(
                checked = stopMusicOnTaskClear,
                onCheckedChange = onStopMusicOnTaskClearChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (stopMusicOnTaskClear) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onStopMusicOnTaskClearChange(!stopMusicOnTaskClear) },
          ),
          Material3SettingsItem(
            icon = painterResource(R.drawable.cast_tv),
            title = { Text("Morqvent Connect (LAN Sync)") },
            description = {
              Text(
                "Discover Morqvent Desktop on your Wi-Fi for playback handoff, remote control, and podcast sync",
              )
            },
            trailingContent = {
              Switch(
                checked = lanSyncEnabled,
                onCheckedChange = onLanSyncEnabledChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (lanSyncEnabled) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onLanSyncEnabledChange(!lanSyncEnabled) },
          ),
          Material3SettingsItem(
            isHighlighted =
              (highlightKey == stringResource(R.string.pause_music_when_media_is_muted)),
            icon = painterResource(R.drawable.volume_off_pause),
            title = { Text(stringResource(R.string.pause_music_when_media_is_muted)) },
            description = { Text(stringResource(R.string.pause_music_when_media_is_muted_desc)) },
            trailingContent = {
              Switch(
                checked = pauseOnMute,
                onCheckedChange = onPauseOnMuteChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(id = if (pauseOnMute) R.drawable.check else R.drawable.close),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onPauseOnMuteChange(!pauseOnMute) },
          ),
          Material3SettingsItem(
            isHighlighted =
              (highlightKey == stringResource(R.string.screen_off_volume_key_controls)),
            icon = painterResource(R.drawable.volume_up),
            title = { Text(stringResource(R.string.screen_off_volume_key_controls)) },
            description = { Text(stringResource(R.string.screen_off_volume_key_controls_desc)) },
            trailingContent = {
              Switch(
                checked = screenOffVolumeKeyControls,
                onCheckedChange = onScreenOffVolumeKeyControlsChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (screenOffVolumeKeyControls) R.drawable.check else R.drawable.close
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize)
                  )
                }
              )
            },
            onClick = { onScreenOffVolumeKeyControlsChange(!screenOffVolumeKeyControls) }
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.resume_on_bluetooth_connect)),
            icon = painterResource(R.drawable.bluetooth),
            title = { Text(stringResource(R.string.resume_on_bluetooth_connect)) },
            description = { Text(stringResource(R.string.resume_on_bluetooth_connect_desc)) },
            trailingContent = {
              Switch(
                checked = resumeOnBluetoothConnect,
                onCheckedChange = onResumeOnBluetoothConnectChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (resumeOnBluetoothConnect) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onResumeOnBluetoothConnectChange(!resumeOnBluetoothConnect) },
          ),
          Material3SettingsItem(
            isHighlighted =
              (highlightKey == stringResource(R.string.autoplay_on_automotive_connect)),
            icon = painterResource(R.drawable.auto_play),
            title = { Text(stringResource(R.string.autoplay_on_automotive_connect)) },
            description = { Text(stringResource(R.string.autoplay_on_automotive_connect_desc)) },
            trailingContent = {
              Switch(
                checked = autoplayOnAutomotiveConnect,
                onCheckedChange = onAutoplayOnAutomotiveConnectChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id =
                          if (autoplayOnAutomotiveConnect) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onAutoplayOnAutomotiveConnectChange(!autoplayOnAutomotiveConnect) },
          ),
          Material3SettingsItem(
            isHighlighted =
              (highlightKey == stringResource(R.string.keep_screen_on_when_player_is_expanded)),
            icon = painterResource(R.drawable.screenshot),
            title = { Text(stringResource(R.string.keep_screen_on_when_player_is_expanded)) },
            description = {
              Text(stringResource(R.string.keep_screen_on_when_player_is_expanded_desc))
            },
            trailingContent = {
              Switch(
                checked = keepScreenOn,
                onCheckedChange = onKeepScreenOnChange,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (keepScreenOn) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onKeepScreenOnChange(!keepScreenOn) },
          ),
          Material3SettingsItem(
            isHighlighted = (highlightKey == stringResource(R.string.export_desc)),
            icon = painterResource(R.drawable.file_export),
            title = { Text(stringResource(R.string.export_desc)) },
            description = { Text("Show 'Export as MP3' in menus") },
            trailingContent = {
              Switch(
                checked = enableExportAsMp3,
                onCheckedChange = onEnableExportAsMp3Change,
                thumbContent = {
                  Icon(
                    painter =
                      painterResource(
                        id = if (enableExportAsMp3) R.drawable.check else R.drawable.close,
                      ),
                    contentDescription = null,
                    modifier = Modifier.size(SwitchDefaults.IconSize),
                  )
                },
              )
            },
            onClick = { onEnableExportAsMp3Change(!enableExportAsMp3) },
          ),
        ),
    )
    Spacer(modifier = Modifier.height(16.dp))

    Spacer(
      Modifier.windowInsetsPadding(
        LocalPlayerAwareWindowInsets.current.only(WindowInsetsSides.Bottom),
      ),
    )
  }

  TopAppBar(
    title = { Text(stringResource(R.string.player_and_audio)) },
    navigationIcon = {
      IconButton(onClick = navController::navigateUp, onLongClick = navController::backToMain) {
        Icon(painterResource(R.drawable.arrow_back), contentDescription = null)
      }
    },
  )
}
