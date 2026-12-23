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

### Additional supported games

On top of upstream's supported list, this fork adds:

| Game | Title ID | Version | What was added |
| --- | --- | --- | --- |
| Dragon Quest Builders 2 (Hong Kong) | `01001C500E72E000` | 1.7.3 | A brand-new game profile: neither the Hong Kong release nor the western one (`010042000A986000`) had a profile upstream. Brought up and verified on the Duo Lite Plus, including capturing 6 runtime GLSLC shaders that were missing from the shader library on first boot. |
| Persona 5 Royal (Asia) | `01004B10157F2000` | 1.0.2 | Included in this fork's release game list (`nxGames` / `release/release-titles.txt`, 198 → 200 titles) with its first kit version record, so the Asian release is supported out of the box in fork builds. |
| Dragon Quest XI S: Echoes of an Elusive Age – Definitive Edition | `01006C300E9F0000` | 1.0.3 | Update 1.0.3 (v196608) registered alongside upstream's 1.0.4. The 1.0.3 modules are identical to 1.0.4's, so the same profile and the 1.0.3 companion both work; without this, the game was rejected as "wrong version". |

### Unreal Engine 4.18 boot-crash fix

Dragon Quest XI S crashed at boot with the game's own assertion `PSO CommandMemory OOM Event`. The cause was in the host: the whole program snapshot was stored inline in each BindProgram record (~280 bytes written into the game's own command memory), and UE4.18's PSO command pool is sized for the native 24-byte record, so recording pipeline binds overflowed it. This fork moves the snapshot into a deduplicated host-side slab and keeps the record at 24 bytes, as NVN's own BindProgram command. This fixes the crash for UE4.18 games generally, not just Dragon Quest XI S.

### Base and version

This fork is based on upstream's dev line (0.2.2.12 dev base) rather than the last upstream release, and its current build is **0.2.2.14**. No companion is bundled in the APK, as upstream: companions are installed separately as `.dsmod.zip` files.

## Original project

Everything else — the full feature list, supported games table, setup, settings, companion system, FAQ, credits and license — is upstream's. Read the original README here:

**[igawa6/peanuts-native — original README](https://github.com/igawa6/peanuts-native#readme)**
