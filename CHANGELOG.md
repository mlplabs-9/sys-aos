# Changelog — Sys AOS

## [0.1.0] - 2026-12-11
### Added
- Initial modular pure-Kotlin Android project (`com.sys.aos`, minSdk 30, targetSdk 35, zero permissions).
- 3-layer plug-and-play architecture (`core/`, `tools/`, `ui/`) with `ToolRegistry`.
- First built-in system tool module: `NotificationHistoryTool` with multi-level OEM fallback ladder.
- Home screen shortcut pinning via native Android `ShortcutManager` and zero-flash translucent `ShortcutLaunchActivity`.
- Pure Android 15/16 AOSP Expressive `MainActivity` and Option B `FallbackActivity` (phone + tablet two-pane, Dynamic Monet on Android 12–16, AOSP Teal on Android 11).
- Custom vector adaptive icons for `Sys AOS` (Option 1) and `Notification History` shortcut (Option A) with monochrome themed icon layers.
- GitHub Actions automated Debug APK build workflow.
