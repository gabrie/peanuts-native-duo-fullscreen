<p align="center">
  <img src="app/images/logo.svg" alt="Peanuts Native" width="128">
</p>

<h1 align="center">Peanuts Native — Duo Fullscreen Fork</h1>

<p align="center">
  Nintendo Switch games running natively on Android dual-screen handhelds, with a live companion on the second screen.
</p>

<p align="center">
  <img alt="status" src="https://img.shields.io/badge/release-0.2.2.14-brightgreen">
  <img alt="license" src="https://img.shields.io/badge/license-GPL--3.0--or--later-blue">
  <img alt="platform" src="https://img.shields.io/badge/platform-Android%2013%2B-green">
</p>

> [中文](README.md) | **English**

> [!NOTE]
> This is a fork of Peanuts Native, tuned for the Retroid Pocket Duo series (developed and verified on the Duo Lite Plus, whose second screen is a 4:3 1280×960 panel). It is not affiliated with Nintendo. For everything the original does — how it works, what you need, getting started, settings, companions, FAQ — see the original README linked at the end of this page. This page covers only what this fork adds on top.

## What this fork adds

### 4:3 second-screen fullscreen companion

Upstream shows the companion in a dialog-themed window, which leaves insets around it on the second display. This fork makes the companion fill the whole second screen:

- The companion presentation uses a fullscreen theme (`Theme_DeviceDefault_NoActionBar_Fullscreen`) instead of the default dialog theme, so there are no dialog insets.
- The window is laid out `MATCH_PARENT` × `MATCH_PARENT` with `setDecorFitsSystemWindows(false)`, so the companion page reaches every edge of the panel.
- `layoutInDisplayCutoutMode` is set to `LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS`, so the companion also draws into the display cutout area instead of being letterboxed away from it.

On the Duo Lite Plus this means a companion adapted to 1280×960 covers the entire 4:3 lower screen edge to edge, with no black bars or inset frame. The 4:3 screens of the Duo and Duo Lite are supported as well.

### Retroid Duo rumble support

The Duo's built-in controls report themselves as an external USB device ("Retroid Pocket Controller"), so upstream treats them as an external pad and rumble does not reach the handheld's motors properly. This fork:

- Recognizes Retroid's own controls by name (`retroidOwn`) and classifies them as the handheld's built-in pad, the same way upstream already special-cases AYN's "Odin Controller".
- Raises the rumble strength factors to suit the Duo's motors: Weak / Normal / Strong are **1.5× / 2× / 2.5×** the game's rumble, where upstream uses 0.5× / 1× / 1.5×. The Off setting is unchanged. Rumble is supported on all three Duo machines (Duo, Duo Lite and Duo Lite Plus).

### Games with Chinese-localized / adapted companions

All games whose second-screen companion has been localized into Chinese and/or adapted here (adapted fullscreen to the Duo Lite Plus 1280×960 panel; terms follow each game's official Chinese text). "Supported upstream" says whether upstream igawa6/peanuts-native supports this version / regional release of the game:

| Game | Title ID | Ver. | Upstream | Adaptation / localization |
| --- | --- | --- | --- | --- |
| [Final Fantasy Resonance (Asia)](https://github.com/gabrie/Peanuts-Native-Companion-FF-Resonance-CN) | `0100B8A026F14000` | 1.0.1 | Yes | Full Chinese second-screen UI (map / party / items / quests / compendium / log), text and font read from the player's game files at runtime; Asian-release ID and Lite layout adaptation. |
| [Super Mario Bros. Wonder](https://github.com/gabrie/Peanuts-Native-Companion-Mario-Wonder-CN) | `010015100B514000` | 1.2.1 | Yes | All UI labels localized; course and world names read from the game's official Chinese text; 1280×960 fullscreen adaptation. |
| [Zelda: Echoes of Wisdom](https://github.com/gabrie/Peanuts-Native-Companion-Echoes-of-Wisdom-CN) | `01008CF01BAAC000` | 1.1.0 | Yes | Official companion canvas and layout adapted to 1280×960; text follows the game's localization, so it shows Chinese when the game does. |
| [Zelda: Breath of the Wild](https://github.com/gabrie/Peanuts-Native-Companion-Breath-of-the-Wild-CN) | `01007EF00011E000` | 1.9.0 | Yes | Chinese second screen, terms matched to the game's official Simplified Chinese, bundled Chinese font atlas, 1280×960 adaptation. |
| [Zelda: Tears of the Kingdom](https://github.com/gabrie/Peanuts-Native-Companion-Tears-of-the-Kingdom-Wild-CN) | `0100F2C0115B6000` | 1.4.3 | Yes | Chinese second screen with the Chinese art pack (item names / icons) merged into the same zip, 1280×960 adaptation. |
| [Persona 5 Royal (Asia)](https://github.com/gabrie/Peanuts-Native-Companion-P5R-CN) | `01004B10157F2000` | 1.0.2 | No | This fork adds the Asian release to the release game list (198 → 200 titles) for out-of-the-box support; companion adapted to the Asian ID and fully localized (UI, places, dates, item / skill / Persona names). |
| [Dragon Quest Builders 2 (HK)](https://github.com/gabrie/Peanuts-Native-Companion-DQB2-CN) | `01001C500E72E000` | 1.7.3 | No | This fork adds a brand-new Hong Kong game profile, brought up and verified (including capturing 6 missing runtime GLSLC shaders); companion adapted from the official European one and localized. |
| [Dragon Quest XI S](https://github.com/gabrie/Peanuts-Native-Companion-DQ11S-CN) | `01006C300E9F0000` | 1.0.3 | No | This fork registers 1.0.3 as well (modules identical to 1.0.4; without it the game is rejected as "wrong version"); companion map fills the width and scrolls following the protagonist. Current state only: not localized yet, unfinished. |
| [Pokémon Legends: Arceus](https://github.com/gabrie/Peanuts-Native-Companion-Pokemon-Arceus-CN) | `01001F5010DFA000` | 1.1.1 | Yes | Fullscreen Chinese second screen: Pokémon / item / move names etc. from the game's official Simplified Chinese tables, hardcoded UI strings translated with official terms. |
| [Kirby and the Forgotten Land](https://github.com/gabrie/Peanuts-Native-Companion-Kirby-FL-CN) | `01004D300C5AE000` | 1.1.0 | Yes | Fullscreen Chinese second screen: stage / mission / copy-ability text from the game's official Simplified Chinese tables; fixes the original companion's no-follow bug (holder in a thread stack/TLS mapping refused by the host read, pipe fallback read) and three font bugs. |

### Unreal Engine 4.18 boot-crash fix

Dragon Quest XI S crashed at boot with the game's own assertion `PSO CommandMemory OOM Event`. The cause was in the host: the whole program snapshot was stored inline in each BindProgram record (~280 bytes written into the game's own command memory), and UE4.18's PSO command pool is sized for the native 24-byte record, so recording pipeline binds overflowed it. This fork moves the snapshot into a deduplicated host-side slab and keeps the record at 24 bytes, as NVN's own BindProgram command. This fixes the crash for UE4.18 games generally, not just Dragon Quest XI S.

### Second-screen bottom black bar fix (0.2.2.15)

Problem: every game had a black bar at the very bottom of the second screen, most visible on light backgrounds (Arceus, Kirby). The window frame itself measured a full 1280×960; the bar was the 48px system navigation bar (NavigationBar2) on the second display. Root cause in `CompanionPresentation`: `layoutInDisplayCutoutMode=ALWAYS` only mutated the object returned by `getAttributes()` and never called `setAttributes()`, so the change never reached WindowManager — `dumpsys window` on the Lite+ showed no `layoutInDisplayCutoutMode=always` on this window. Present in code, absent at runtime.

Fix: `setAttributes(a)` as in `CompanionScreen.edgeToEdge`; plus `FLAG_LAYOUT_NO_LIMITS` (whole screen, under a navigation bar if the display has one, as `BottomScreen`), transparent navigation/status bar colors, and the root layout consuming window insets with no bottom padding. Still forbidden: `insetsController.hide(systemBars)` (tried in 0.2.2.3, the second-screen companion disappeared).

Note: the four changes above (`setAttributes`, `FLAG_LAYOUT_NO_LIMITS`, transparent system bars, root consuming insets) landed together on 2026-12-23 and Gabrie confirmed on device that the bar is gone, but which one is decisive has **not been isolated** — none was toggled individually. Do not remove any of them on a guess; isolate-test first.

### Renamed package, coexists with upstream (0.2.2.16)

Problem: this fork shared upstream Peanut's package name (`dev.nxnative.android.peanuts`) with a different signing key, so installing it conflicted with upstream and required uninstalling the other first.

Fix: build with `-PnxAppId=duo -PnxLabel="Peanuts Duo"`, giving package `dev.nxnative.android.duo` and label **Peanuts Duo**, installed side by side with upstream. Full build flags: `-PnxApp=peanuts -PnxAppId=duo -PnxLabel="Peanuts Duo" -PnxVersion=0.2.2.16 -PnxKits=remote -PnxKitsBundled=01004B10157F2000 -PnxPackStage=<stage>`. No companion is bundled in the APK.

Note: a new package name is a fresh app; old data does not migrate automatically. On first launch of Peanuts Duo, re-import keys/firmware, re-add games, and re-Install companions. Game packs on the TF card (`Peanut Roms`) are external files and need no recompiling. Manually copying the old data directory is untested.

### DQXI crash regressed in 0.2.2.16 (fixed in 0.2.2.17)

Problem: Dragon Quest XI S 1.0.3 crashed at boot on 0.2.2.16 with `NVNPipeline.cpp:21 PSO CommandMemory OOM Event` — the same assertion fixed for 0.2.2.14.

Root cause: not the renamed package, data directory, or shader pack. 0.2.2.15/0.2.2.16 were built from the local Ubuntu `dm/`-layout shared tree, which lacked this repository's BindProgram snapshot slab fix in `engine/gfx/nvn/nvn_record.c` (commit `c4746e4ff`): the snapshot was still inline in the record in game command memory (~280 bytes), overflowing UE4.18's PSO command pool. The fix had landed in the repository but was never synced to the local build tree, and the local-vs-GitHub comparison only spot-checked key files.

Fix: ported the slab fix verbatim into local `dm/gfx/nvn/hle_nvn.c` (same 47 insertions / 3 deletions as `c4746e4ff`), restoring the 24-byte record, and built 0.2.2.17 (same package, label, and build flags as 0.2.2.16; pack stage via the `NX_PACK_STAGE=<stage dir>` environment variable). Lesson: before a local build, verify every host fix in the repository is present in the local tree — do not spot-check.

### Persona 5 Royal Asian kit bundled into the APK, landed in main (0.2.2.18)

Problem: no release publishes a build kit for the Asian release of Persona 5 Royal, so the APK must carry it itself (build flag `-PnxKitsBundled=01004B10157F2000`); but the code implementing that (the `-PnxKitsBundled` switch in `app/build.gradle` and `bakedKit()` in `Kits.java`) lived only in the old local Ubuntu tree and never landed in this repository's main. Building from main silently ignored the flag, the kit was not bundled, and the Asian release could not be built.

Fix: ported both pieces into main (`app/build.gradle` +18 lines, `Kits.java` +30/-2 lines), built 0.2.2.18 from the local main checkout on Ubuntu (package `dev.nxnative.android.duo`, label Peanuts Duo, no companion bundled, P5R kit under `assets/kits/bundled/`), and committed after Gabrie verified it on device (DQXI no longer crashes, P5R kit works). Rule from here on: exactly one peanutduo source tree on Ubuntu, always matching GitHub's current main; sync main on Ubuntu first, change and build there, Gabrie verifies, then commit to GitHub — never let the local tree and the repository drift apart.

### Base and version

This fork is based on upstream's dev line (0.2.2.12 dev base) rather than the last upstream release, and its current build is **0.2.2.18**. No companion is bundled in the APK, as upstream: companions are installed separately as `.dsmod.zip` files.

## Supported games

The full list of supported games is in [supported-games.md](peanuts-docs/players/supported-games.md).

## Save syncing note

When syncing the saves folder with a sync tool, leave out these temporary files: `*.lock`, `*.work`, `*.new`, `*.pend1`, `.*.copying`.

## Credits and license

Contributors are listed in [CONTRIBUTORS.md](peanuts-docs/project/CONTRIBUTORS.md), with the features table at [CONTRIBUTORS.md#features](peanuts-docs/project/CONTRIBUTORS.md#features). The project is licensed GPL-3.0-or-later.

### peanuts workflow Tests failure fix (2026-12-26)

Problem: the peanuts workflow on main failed continuously from 2026-12-23, at the Tests (tests) step, unrelated to the 0.2.3 merge. Reproduced locally the CI way (Python 3.14, PN_TABLES_REQUIRED=1, 243 tests/test_*.py files): 10 failures, two root causes:

1. This fork trimmed the README to the fork notes and dropped content upstream tests require the README to carry: the Supported games heading and table link, the contributors page links, the license sentence, and the temporary filenames a save sync leaves out. Fix: both READMEs carry those sections again (above), without restoring the full upstream text.
2. The CI runner JDK 21 turns the `new URL(String)` deprecation warning into an error under the tests `-Werror`, so 6 JVM tests did not compile. Fix: 15 app call sites changed from `new URL(x)` to `URI.create(x).toURL()`.

### game-lane / protected-files startup_failure (diagnosed 2026-12-26, not a code problem)

Problem: on PR #2 (merge-upstream-023) the game-lane and protected-files workflows failed with startup_failure and zero jobs, while the same files' pull_request runs were fine (protected-files success; game-lane's Game rules skipped because the base is not dev). Both workflow files are byte-identical to upstream igawa6, and upstream's pull_request_target runs of the same two workflows fail the same way.

Root cause: since 2026-12-02 GitHub blocks the pull_request_target event by default in public repositories (workflow execution protections); a blocked run ends before starting, conclusion startup_failure, zero jobs. These two workflows use pull_request_target precisely to get a write token to label, comment on and close pull requests, so they are hit; nothing to do with this fork's code or the 0.2.3 merge.

Fix (repository settings, not code): in Settings -> Actions -> Policies, create an Active event policy targeting these two workflow files and allowing pull_request_target (list every other event the files use too; policies are allowlists, a missing event gets blocked). Not fixed in code because switching to pull_request makes the token read-only for fork PRs, breaking labeling/commenting/closing, and diverges from upstream into merge conflicts; upstream is hit the same way. Until the policy exists, these two red checks can be ignored; they do not affect merging or builds.

### Game-page companion local install and remove restored (0.2.3.2 / 0.2.3.3)

Problem: upstream 0.2.3 dropped the "Install from file" row from each game page's Companion section, leaving only online companion downloads there; removing the current game's companion also left the game page, remaining only in the delete mode behind the trash icon on Settings > App > Companions. A local `.dsmod.zip` (such as a Chinese-localized adapted package) could not be installed or removed from the game page.

Fix: keeping upstream's online download and the Settings entries, restore two rows in the game page's Companion section -- "Install from file" uses the existing KitFile picker, limited to this game, to install a `.dsmod.zip` (0.2.3.2, entry confirmed by Gabrie on device); "Remove companion" shows only when one is installed, asks with the original confirmation, deletes this game's companion, then hides itself and refreshes the companion row (0.2.3.3). Three files changed: `CompanionSection.java` adds the two rows, `KitImportUi.java` adds `pickCompanion()` / `removeCompanion()`, and `KitRows.java` returns the instance from `companion()` with a `reload()` for refreshing after install/remove.

## Original project

Everything else — the full feature list, supported games table, setup, settings, companion system, FAQ, credits and license — is upstream's. Read the original README here:

**[igawa6/peanuts-native — original README](https://github.com/igawa6/peanuts-native#readme)**
