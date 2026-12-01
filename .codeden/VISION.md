# Vision

WalkTape is a native Android music player (Kotlin, Jetpack Compose, Media3) for people who run their own
Navidrome server. It streams and downloads that library to the phone and exposes it through Android Auto.
The phone player defaults to the Sony Walkman TPS-L2 look, with WM-2 and WM-F5 Sports also available.
Open source (MIT), no ads, no telemetry, no account of its own: the music stays on the user's server.

[v0.2.1 (versionCode 5)](https://github.com/rosariomoscato/walktape/releases/tag/v0.2.1) is the current stable
GitHub release. The tag points to `e05be745d71b6b5625d2fc6b306e23f9e62f537c`. It ships UX01: tap a song
row to play it in search results, genre pages, Overview favorites and listening history (when the song
is still in the library); play or shuffle an artist's tracks or all favorite songs.

UX01 acceptance is still partial. The owner confirmed the upgrade from v0.2.0 and the UX01-T03
Overview favorites flow on the phone: tapping the title plays the song, the heart works independently,
and existing queue entries are preserved. The accessible click action for UX01-T03 is unconfirmed;
the other five UX01 phone flows, TalkBack and the remaining hardware checks are still open. The
dedicated emulator did not finish booting. From here the job is to make the approved scope (`SPEC.md`)
pleasant to use every day, and to keep it trustworthy.

## Goals

- **P1 — Find and play music with few gestures.** Target: from any screen, a song by a given artist is
  playing within three taps. The next step is
  [UX02-T01: group library search by type](https://github.com/rosariomoscato/walktape/issues/17):
  show only nonempty groups in artist, album, song, genre and playlist order, with up to 10 results each
  and accessible type chips for paginated results that preserve the query and filters. Match across
  case and accents and require all query words in any order. Keep typing immediate, debounce searches
  by about 300 ms, and discard stale results. Preserve offline search on the active profile's local
  index, existing filters, tap-to-play without replacing the queue, and detail navigation. Verify stable
  pagination, performance around 10,000 songs, and accessible Italian and English layouts at 200% font
  scale on a 360 dp screen.
- **Later library and player improvements.** Artist/album cross-links and making the mini-player easier
  to open are separate follow-ups after grouped search. Queue actions from the album page, playing a
  whole genre, and keeping same-title, same-year albums contiguous in
  [artist playback (UX01-B01)](https://github.com/rosariomoscato/walktape/issues/16) also remain open.
- **P1 — Be honest about what is verified.** Close the open checks for v0.2.x one by one with a recorded
  result: Android Auto in a real car, TalkBack, large fonts, click and haptic feedback, battery,
  Bluetooth and route changes, backup on a clean device, the in-app update flow. Never close one by assumption.
- **P2 — Stay installable and updatable.** Same signing key, increasing versionCode, migrations that keep
  data, an in-app updater that refuses anything it cannot verify.
- **P2 — Keep the code ready for agent work.** Small changes, every behaviour covered by a test, and
  `WORKLOG.md` updated with each increment.
- **Later, owner's call — a wider audience.** The APK is already public on GitHub Releases. Friends and
  family remain the initial intended audience, as in `SPEC.md`; reaching a broader audience is a
  separate owner decision.

## Target users

- **The owner.** Runs Navidrome at home, reaches it over LAN or Tailscale, uses a Motorola G55 (Android 16)
  and Android Auto in the car. Wants fast search by artist or album, a predictable queue, real offline
  listening, sound effects off by default, diagnostics that tell the truth.
- **Family and friends** the owner invites onto the server. Less technical: they need a simple first run
  (profile, QR, "Verifica e salva"), obvious navigation, Italian or English, readability at large font
  sizes, and no surprises in mobile data use.
- **Tomorrow's public users**, once the owner decides: people who already run Navidrome and expect an honest
  README, a privacy policy that matches the manifest, and updates that never lose data.
- **All of them:** no telemetry, data isolated per profile, nothing ever deleted on the server, downloads
  kept until the user removes them, TalkBack and 48dp targets everywhere.

## Principles

- Small, well-tested changes: one issue is one behaviour; a PR can be reviewed in one sitting.
- Keep the public contracts stable. For WalkTape they are:
  - the installed app's data: Room schema (v13 today) with explicit migrations, backup format v1 readable
    forever, per-profile queue and settings;
  - the signing certificate (`60e9a71f…b178c`, the same since v0.1.0);
  - the server contract: documented OpenSubsonic/Navidrome endpoints only, never a delete on the server;
  - the Android Auto browse tree;
  - Italian and English strings, always updated together.
- `SPEC.md` is the scope. The factory implements and fixes it; it does not reinterpret it. New behaviour is
  proposed as an issue, never built unasked.
- Defaults are part of the product: downloads on Wi-Fi only, all sound effects off, key clicks off,
  automatic update check off.
- No fake data in the UI: no placeholder songs, covers or demo content; empty, error and offline states tell
  the truth.
- The identity is fixed in `DESIGN.md`: TPS-L2 by default, with WM-2 and WM-F5 Sports available for the
  player, sober Material 3 lists and forms, and no dynamic colours.
- Name the level of each verification: JVM test, emulator, real hardware. Emulator output is never reported
  as hardware verification, and every check not performed is listed.
- Docs are part of the change: the task ID in the PR title, an appended entry in `WORKLOG.md`.

## Out of scope

The factory must never propose:

- A WalkTape backend, account, cloud service, SaaS or sync between phones.
- Ads, telemetry, analytics, crash reporting or trackers of any kind.
- Google Play, store listings, payments, licensing.
- Support for servers other than Navidrome; Cast/DLNA; audiobooks; local files independent of the server;
  microSD storage.
- More player skins (WM-20 or new models), new palettes, fonts or app icon.
- Deleting or changing music, playlists or users on the server; automatic deletion of downloads to free space.
- Releases: version bumps, tags, GitHub Releases, APK publication, edits to release notes.
- New dependencies, or Kotlin, AGP, Gradle or SDK upgrades as a side effect of another task.
- Global tool or skill installs; changes to `.agents/`, `skills-lock.json`, `opencode.json`, `videos/`, `regia/`.
- Anything on the owner's phone or the owner's Navidrome (`localhost:4533`): tests use fixtures, MockWebServer
  or a throwaway server only.
- Pushes to `main`. Factory work stays on feature branches; the owner merges.

## Quality bar

- Every behaviour change comes with tests. JVM unit tests for logic (queue order, shuffle, sync, search SQL,
  backup codec, redaction). Instrumented tests (`app/src/androidTest`) for what only Android can prove:
  queue persistence, profile isolation, downloads, WorkManager, audio and DSP, migrations.
- A bug fix starts with a test that fails before the fix, or states why that is not possible.
- Before review, all applicable checks must be green on the branch. The
  [Android CI workflow](https://github.com/rosariomoscato/walktape/blob/main/.github/workflows/android-ci.yml)
  runs in GitHub Actions for pull requests
  targeting `main` and pushes to `main`. Its **Android debug** job runs `:app:testDebugUnitTest`,
  `:app:lintDebug` and `:app:assembleDebug`.
  [Run 46610512036](https://github.com/rosariomoscato/walktape/actions/runs/46610512036) passed on
  attempt 2 on the same `d3ffc65` commit. Whether CodeDen's **Require CI** gate recognizes the GitHub
  check remains unverified. Report GitHub checks, local verification and instrumented runs separately.
- Record the applicable local and instrumented results in the PR:
  - `.\gradlew.bat :app:testDebugUnitTest` (0 failures; the two real-server tests skip themselves without
    `local/test-server.env`);
  - `.\gradlew.bat :app:lintDebug` (0 errors);
  - `.\gradlew.bat :app:assembleDebug`;
  - for touched areas, `:app:assembleDebugAndroidTest` plus the related test class.
- Instrumented tests run only on an emulator that is already up and stable. A run that fails for environment
  reasons (ANR, boot timeout, decoder) is reported as "not verified": never retried in a loop, never counted
  as a pass.
- Builds take 8 to 40 minutes on this machine. Budget for it; never skip or weaken a test to save time.
  Quote Gradle arguments in PowerShell; use `npx.cmd`, not `npx.ps1`.
- Accessibility: touch targets of at least 48dp (56dp on the player), a `contentDescription` on every icon
  button, contrast of at least 4.5:1, sane at 200% font scale and with reduced motion.
- Strings in `values/` (Italian, default) and `values-en/` together; nothing hard-coded.
- UI changes come with captures at phone width, in Italian and English, and in both themes when colours
  are involved.
- No secrets in code, tests, logs, docs or PR text; nothing from `local/` is ever read into a test fixture.
- The PR says what changed for the user, how it was verified, what was not verified, and which docs were
  updated.

## Protected areas

Paths (globs) that always need a human. The factory never merges changes that touch them; they go to the
inbox.

- `app/build.gradle.kts`
- `build.gradle.kts`
- `settings.gradle.kts`
- `gradle/**`
- `gradle.properties`
- `**/*.jks`
- `**/*.keystore`
- `key.properties`
- `local/**`
- `**/local.properties`
- `app/schemas/**`
- `**/core/db/WalkTapeDatabase.kt`
- `**/core/db/*Entit*.kt`
- `**/core/profiles/CredentialVault.kt`
- `**/core/net/**`
- `**/core/settings/ProfileNetworkGate.kt`
- `**/core/backup/**`
- `**/core/diagnostics/Redactor.kt`
- `**/core/updates/**`
- `**/playback/ExternalSearchGate.kt`
- `**/playback/PlaybackService.kt`
- `**/playback/dsp/**`
- `**/playback/CrossfadeCoordinator.kt`
- `**/playback/AudioOutputMonitor.kt`
- `**/playback/LogicalAudioFocus.kt`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/res/xml/**`
- `app/proguard-rules.pro`
- `LICENSE`
- `SPEC.md`
- `DESIGN.md`
- `AGENTS.md`
- `docs/PRIVACY.md`
- `docs/RELEASING.md`
- `docs/RELEASE_NOTES.md`
- `.github/**`
- `.gitignore`
- `.codeden/**`
- `.agents/**`
- `skills-lock.json`
- `opencode.json`

Topics that always need a human:

- Anything that can delete user data (downloads, queue, profile) or write to the server (scrobbles,
  playlists, stars).
- Permissions, privacy, HTTP traffic, the biometric lock, isolation between profiles.
- The Android Auto browse tree and its search contract.
- Any claim of hardware verification in docs or release notes.
