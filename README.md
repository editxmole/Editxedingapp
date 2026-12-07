# EDIT X WORKSPACE: Create Beyond Limits.

Native Android video editor. Kotlin, Jetpack Compose, OpenGL ES 3.0, MediaCodec.

## Status: Phase 1 (UI and architecture)

Not yet compiled or run. Open in Android Studio (Koala or newer), sync Gradle, and run on a device or emulator (minSdk 26).
Gradle wrapper files are not included: Android Studio generates them on first sync.

### Implemented (Phase 1)
- Gradle project, Compose, Navigation
- Gold/charcoal theme, original logo composable
- Home screen with New Project and the other section cards
- Navigation between all 7 sections
- Effects Library screen listing the full effect catalog by category (names only)

### Not implemented (placeholders say so on screen)
- New Project, Recent Projects, Templates, Asset Store, Settings: placeholder screens
- All effects: every entry is marked Planned. No shaders exist yet.
- Timeline, playback, rendering, keyframes, matting, audio, text, export: later phases

## Planned module split
`app`, `core-model`, `core-render`, `core-media`, `feature-effects`, `feature-matting`, `feature-audio`, `feature-text`, `feature-assets`, `feature-export`.
Phase 1 keeps everything in `:app` under `core/` and `ui/` packages; split into modules when Phase 2 and 3 code lands.

## Phases
1. UI and architecture (this)
2. Timeline and project management
3. Video playback and rendering
4. Transform and keyframe animation
5. Effects engine
6. AI Smart Matting
7. Audio and text editing
8. Asset Store and export
