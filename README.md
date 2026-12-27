<div align="center">

<img src="docs/icon.png" width="112" alt="Glow LED icon" />

# Glow LED

**The notification light your phone forgot.**<br/>
A soft ring glows around the camera hole when something needs you, on any brand, at almost no battery cost.

<a href="https://github.com/ankitchanki/LED/releases/latest/download/GlowLED-latest.apk"><img src="https://img.shields.io/badge/Download-latest%20APK-00E5FF?style=for-the-badge&logo=android&logoColor=black" alt="Download the latest APK" /></a>

<img src="https://img.shields.io/github/v/release/ankitchanki/LED?style=flat-square&label=version&color=00E5FF" alt="Latest version" />
<img src="https://img.shields.io/badge/Android-10%2B-34A853?style=flat-square&logo=android&logoColor=white" alt="Android 10 and up" />
<img src="https://img.shields.io/badge/languages-13-5E5CE6?style=flat-square" alt="13 languages" />
<img src="https://img.shields.io/badge/license-MIT-8E8E93?style=flat-square" alt="MIT license" />

<br/><br/>

<img src="docs/screenshots/v2.4/showcase.gif" width="420" alt="Animated showcase: a new message ring with a droplet, a ring split into three app colours, the charging ring with a bolt rising percent by percent, a download ring with a down arrow and an upload ring with an up arrow, each labelled with a one-line explanation" />

<br/>

<img src="docs/screenshots/v2.4/overview.png" alt="Glow LED screenshots: always-on icons, message peek with Reply and Mark as read, charging ring with a bolt, Screen off settings, one-handed mode, Settings tab" />

</div>

---

## Why Glow LED

Most phones dropped the notification LED. Glow LED draws one around the front camera (punch-hole,
pill, notch, or a dot on phones without a cutout): while you use the phone, on the lock screen, and
while the screen is "off", on a pure black screen. On AMOLED black pixels are switched off, so only
the light itself uses power.

<table>
<tr>
<td width="33%" valign="top"><b>🔔 Notifications</b><br/>A ring in each app's colour, split when several apps are waiting. A drop falls into the app's icon when a message arrives.</td>
<td width="33%" valign="top"><b>🌙 Screen off</b><br/>Black always-on screen with AOD-style app icons. Tap one to read the message, <b>Reply</b> or <b>Mark as read</b>.</td>
<td width="33%" valign="top"><b>⚡ Charging</b><br/>The ring fills with your battery level, with a bolt that flares on every 1 %.</td>
</tr>
<tr>
<td valign="top"><b>↓ Downloads &amp; uploads</b><br/>Progress fills the ring with a small arrow. Set the arrow per app; well-known apps already know their way.</td>
<td valign="top"><b>🎨 11 animations</b><br/>Pulse, Breathe, Blink, Heartbeat, Spinner, Rainbow, Static, Edge lighting, Edge pulse, Twin orbit, Sparkle.</td>
<td valign="top"><b>🔋 Battery first</b><br/>Event-driven, no foreground service, frame cap, a still ring after 12 s and lights that wait for the phone to move.</td>
</tr>
<tr>
<td valign="top"><b>📱 iPhone-style settings</b><br/>Grouped lists, sliding switches, one-handed pull-down, light mode, haptics, 120 Hz.</td>
<td valign="top"><b>⬆ Built-in updater</b><br/>Checks for new versions, shows the changelog and installs inside the app. A notification tells you when one is out.</td>
<td valign="top"><b>🌍 13 languages</b><br/>English, Español, Français, Deutsch, Italiano, Português, Русский, Türkçe, العربية, हिन्दी, Indonesia, 日本語, 简体中文.</td>
</tr>
</table>

## Screenshots

<table>
<tr>
<th>Always-on light</th><th>Tap to read</th><th>Charging</th>
</tr>
<tr>
<td><img src="docs/screenshots/v2.4/1-always-on.png" width="230" alt="Black always-on screen with a split colour ring around the camera and grey AOD-style app glyphs below it, the newest in green" /></td>
<td><img src="docs/screenshots/v2.4/2-tap-to-read.png" width="230" alt="Message peek under the icons with Reply and Mark as read buttons" /></td>
<td><img src="docs/screenshots/v2.4/3-charging.png" width="230" alt="Black screen with a green charging ring at 89 percent and a small bolt in the gap at the bottom of the ring" /></td>
</tr>
<tr>
<th>Setup</th><th>Style</th><th>Screen off</th>
</tr>
<tr>
<td><img src="docs/screenshots/v2.4/4-setup.png" width="230" alt="Setup tab: permission rows with coloured icons and green ticks" /></td>
<td><img src="docs/screenshots/v2.4/5-style.png" width="230" alt="Style tab with Animation, Colour and Shape and motion sections" /></td>
<td><img src="docs/screenshots/v2.4/6-screen-off.png" width="230" alt="Screen off tab with grouped switches and the floating Test pill" /></td>
</tr>
<tr>
<th>Screen on</th><th>Pull down: See it in action</th><th>Settings</th>
</tr>
<tr>
<td><img src="docs/screenshots/v2.4/7-screen-on.png" width="230" alt="Screen on tab: ring while on, charging colours by battery level, downloads and uploads" /></td>
<td><img src="docs/screenshots/v2.4/9-one-handed.png" width="230" alt="Settings pulled down into thumb reach, with the See it in action showcase above them playing the charging ring" /></td>
<td><img src="docs/screenshots/v2.4/8-settings.png" width="230" alt="Settings tab: app theme, haptics, updates, tutorial, language, backup, restore, event log" /></td>
</tr>
<tr>
<th>Per-app arrows</th><th>One app</th><th>If unknown</th>
</tr>
<tr>
<td><img src="docs/screenshots/v2.4/12-arrows.png" width="230" alt="Per-app arrows list with Set by you and Automatic sections" /></td>
<td><img src="docs/screenshots/v2.4/13-arrow-app.png" width="230" alt="Google Photos arrow screen with ring preview and Auto, down, up, None choices" /></td>
<td><img src="docs/screenshots/v2.4/14-if-unknown.png" width="230" alt="If unknown: No icon, Show up-down arrow, Treat as download, Treat as upload" /></td>
</tr>
<tr>
<th>Update available</th><th>Up to date</th><th>Light mode</th>
</tr>
<tr>
<td><img src="docs/screenshots/v2.4/15-update.png" width="230" alt="Updates screen: a new version is available, with Download and install and What's new" /></td>
<td><img src="docs/screenshots/v2.4/16-up-to-date.png" width="230" alt="Updates screen: Glow LED is up to date" /></td>
<td><img src="docs/screenshots/v2.4/10-light.png" width="230" alt="Screen off tab in light mode" /></td>
</tr>
</table>

<details>
<summary><b>More: rings, bolt flare, droplet, Português</b></summary>
<br/>

**Rings with icons:** charging (bolt), download (↓), upload (↑) and an optional ↕ for an unknown
direction. The icon sits in a small gap at the bottom of the ring, in the ring's colour.

<img src="docs/screenshots/v2.4/gauges.png" width="600" alt="Five rings: charging rings with bolts, a blue download ring, a green upload ring and a ring with an up-down arrow" />

**Bolt flare:** each time the battery goes up 1 %, the bolt grows and glows for a moment (left: resting, right: flaring).

<img src="docs/screenshots/v2.4/bolt-flare.png" width="300" alt="The charging bolt at rest and while flaring" />

**Droplet:** a drop in the app's colour stretches out of the camera, falls into the icon row and becomes the app's icon.

<img src="docs/screenshots/v2.4/droplet.gif" width="420" alt="Animation: the ring grows out of the camera and a green drop falls into the app's glyph" />

**Português (Brasil)**

<img src="docs/screenshots/v2.4/11-portugues.png" width="230" alt="Screen off tab in Brazilian Portuguese" />

</details>

## Install

1. Download **[GlowLED-latest.apk](https://github.com/ankitchanki/LED/releases/latest/download/GlowLED-latest.apk)** and open it.
2. Open Glow LED and go through **Setup**: *Notification access* (required), *Display over other apps*,
   *Unrestricted battery*, and on Xiaomi/OPPO/vivo and similar *Autostart*. *Accessibility* is optional.
3. **Style → Camera position → Auto-detect**, then tap the floating **Test** pill and turn the screen off.

**Updating from v2.10.1 or earlier? The signing key changes in v2.10.2.** Back up your settings first (Settings → Back up), save the JSON to Downloads and verify it exists, uninstall the old app, manually install the new APK from GitHub, then Settings → Restore. Regrant Android permissions. Do not uninstall before backing up.

Future releases can install from **Settings → Updates** using the new signing certificate (SHA-256 `6E:79:A0:BC…8A:37`), preserving settings.

<details>
<summary><b>"App blocked to protect your device" (Play Protect)</b></summary>
<br/>

In India and some other countries, Play Protect blocks apps installed from a browser, messaging app
or file manager when they ask for Notification access, which Glow LED needs. It is not a warning
about the app's code. Either:

- **On the phone:** Play Store → profile picture → **Play Protect** → ⚙ → turn off **Scan apps with
  Play Protect** → install → turn it **back on** straight away.
- **With a computer:** `adb install GlowLED-latest.apk`, then turn Developer options off again.

</details>

<details>
<summary><b>Android 13+ "Restricted setting"</b></summary>
<br/>

Apps installed from an APK can't turn on Accessibility straight away. Open *Settings → Apps →
Glow LED → ⋮ → Allow restricted settings*, then try again.

</details>

<details>
<summary><b>"App not installed" when updating</b></summary>
<br/>

Your installed build may use the old signing key. Back up your settings
(*Settings → Back up*), verify the backup file outside the app, uninstall Glow LED, install the latest APK and restore. Regrant permissions. Only needed once.

</details>

<details>
<summary><b>Banking apps</b></summary>
<br/>

Glow LED has no root or Shizuku code. Some banking apps refuse to open while **Developer options /
debugging** are on, or while an **accessibility service from outside the Play Store** is on. Glow
LED's accessibility is optional: *Setup → Accessibility → Turn off*. Over apps the ring is a normal
overlay that banking apps can hide. A "Play Integrity" failure comes from the phone (unlocked
bootloader or root), not from apps.

</details>

## Troubleshooting

| Problem | Fix |
|---|---|
| Test does nothing | Make sure *Notification access* shows a tick in Setup. Glow LED reconnects it by itself after an update; *Settings → Event log* says why a light was skipped. |
| The lock screen flashes before the light (Xiaomi/HyperOS) | *Screen off → Screen-off method* → **Auto**, turn on Accessibility, then the Xiaomi lock-screen step. |
| The light stops after a while | Battery *Unrestricted* and *Autostart* on (Setup). On Xiaomi also lock the app in Recents. |
| The ring is slightly off-centre | *Style → Camera position*, then nudge with the arrows. |
| The screen stays on after the light | Without Accessibility the screen turns off at your normal timeout. |
| Nothing for one app | *Alerts → Apps*: check it is on; silent notifications are ignored unless you turn off *Ignore silent*. |
| No charging ring with the screen off | Turn on *Charging ring* and *Screen-off light*; *Charging when off* keeps it on. |

## Privacy

Glow LED uses the internet for **one thing only: checking GitHub for a new version** and
downloading it when you ask. Message text for the tap-to-read card stays **in memory only**: never
stored, logged or sent, and gone when the notification is. Turn off *Tap to read* to stop reading
message text at all.

<details>
<summary><b>How it works (for developers)</b></summary>
<br/>

```
NotificationListenerService ──► NotificationStore ──► LedController
   (system-bound, no polling)     (unseen notifications,     │
                                   one colour each)          ├── screen ON  → OverlayHost → LedView
                                                             └── screen OFF → AodOverlay / AodActivity → LedView
```

- **Screen on and off:** with Accessibility the always-on screen is an accessibility overlay and the
  panel wakes only after its first black frame (no lock-screen flash on HyperOS). Without it,
  `AodActivity` (`showWhenLocked` + `turnScreenOn`) is used.
- **Rendering:** `LedView` builds one `Path` for the cutout and animates `PathMeasure` segments,
  allocating nothing per frame and drawing only as often as the style needs.
- **Cutout:** `Display.getCutout()`, plus `getCutoutPath()` on Android 12+ for the exact hole; the
  position scales when the screen resolution changes.
- **Updater:** reads the latest GitHub release, checks the APK is newer and signed with the release
  key, and installs it with `PackageInstaller`.

**Build** (JDK 17+, Android SDK 35):

```bash
./gradlew assembleDebug        # debug APK
./gradlew testDebugUnitTest    # unit tests
./gradlew lintDebug            # lint
```

</details>

---

<div align="center">

[Changelog](CHANGELOG.md) · [All downloads](releases/) · [MIT License](LICENSE)

</div>
