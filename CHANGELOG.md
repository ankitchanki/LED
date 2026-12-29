# Glow LED v2.10.3

## Notification handling and ColorOS
- Improve reconciliation after dismissing notifications through Android. Delayed callbacks and leftover group summaries should no longer keep dismissed notification bubbles visible.
- Release the screen-wake and lock-screen window flags promptly when leaving the notification display, allowing Android to resume its normal lock-screen behavior.
- Two optional settings under **Screen off → Gestures** (both off by default, for use without Accessibility):
  - **Single tap opens lock screen:** tap the blank area during an active notification to hand off to Android's native lock screen. Android controls the fingerprint icon and authentication.
  - **Stay dark after last notification:** after the last notification is cleared, keep the display dark while waiting for Android to sleep, for up to 20 seconds. A tap exits this temporary screen, and a new notification can restore the indicator.

## Interface improvements
- Smoother theme transitions, tutorial and tab navigation.
- More consistent camera-ring positioning through theme changes, and edge effects around the full display perimeter.
- Better placement of the Setup badge so it does not cover its label.

## Install or update
- Already on the new-key v2.10.2? This version uses the same production package and is intended to install over it without uninstalling.
- Upgrading from v2.10.1 or earlier? Follow the one-time signing-key migration instructions in the [v2.10.2 release notes](https://github.com/ankitchanki/LED/releases/tag/v2.10.2): back up settings first, verify the backup, uninstall the old app, install the new APK manually, then restore settings and regrant Android permissions.

---

# Glow LED v2.10.2

## Important: Back up first; uninstall and reinstall required
This release uses a new signing certificate. Android cannot install it over releases signed with the previous key, and the old in-app updater cannot install it. **Do not uninstall the old version until you have saved a backup.**

1. In the old Glow LED, open **Settings → Back up** and save `glowled-settings.json` to Downloads or another folder outside the app. Verify the file exists and keep a copy.
2. Uninstall the old Glow LED only after confirming the backup. This deletes its local app data.
3. Download and install the APK from this GitHub release manually.
4. Open **Settings → Restore**, select the backup file, and re-enable Notification access, overlay, battery/autostart, and Accessibility (if used). Android grants these permissions separately; a settings backup does not restore them.
5. Future updates signed with this new certificate can install normally.

New release certificate SHA-256: `6E79A0BC79618C7068FC6A295620E21880EF526F2A55D88486A8EB9B53B38A37`.

## Notification controls without Accessibility
- Added a horizontal swipe on a notification preview to dismiss a clearable notification through Android.
- Recheck active notifications while the screen-off preview is visible so notifications Android has cleared do not leave the light stuck, even if a removal event was missed.
- Reply and Mark as read use the original app’s notification actions. Failed or stale actions no longer silently mark a notification as seen, and actions still honor the phone’s lock.
- Setup now explains what Accessibility adds. Notification access is still required, and reading a message elsewhere only clears the light if the app updates or clears the Android notification.

---

# Glow LED v2.10.1

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Smoother one-handed mode, one preview
- **No more cut-off settings:** pulling the settings down or pushing them back up only slides them;
  the page keeps its full height the whole time, so nothing goes blank or gets cropped mid-motion.
- **"See it in action" lives in the pull-down space** (it replaces the older live preview there),
  and the separate card on the Setup tab is gone, so the same preview isn't shown twice. Tap it to
  skip to the next feature.

---

# Glow LED v2.10.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fixes
- **Test works again after an update:** HyperOS sometimes leaves notification access disconnected
  after Glow LED updates, so the test notification was never seen ("0 unread"). Glow LED now
  reconnects it properly (also right after an update and whenever you open the app), and if it is
  still disconnected, **Test** shows the light directly.

## New
- **See it in action:** a card at the top of *Setup* plays every feature in turn: a new message with
  the droplet, several apps, charging, a download and an upload. Each has a label and a short
  "What is it?" line; tap to skip ahead.
- **Update progress ring:** while an update downloads, a ring around the app icon fills with the
  progress and the icon gently pulses.
- **Test pill steps aside while you scroll** and comes back as soon as you stop.

## Project
- Fresh README with an animated showcase and a cleaner layout; the release-signing and CI notes
  are gone from it.

---

# Glow LED v2.9.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## 11 new languages
- Glow LED now speaks **13 languages**: English, Español, Français, Deutsch, Italiano,
  Português (Brasil), Русский, Türkçe, العربية, हिन्दी, Bahasa Indonesia, 日本語 and 简体中文.
- It follows the phone language, or pick one in *Settings → Language* (each name is written in its
  own language). Android 13+ also lists them under *Settings → Apps → Glow LED → Language*.
- Arabic is laid out right to left.
- Segmented choices wrap to a second line in longer languages instead of being cut off.

---

# Glow LED v2.8.1

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fixes
- **Settings cut off / not scrolling:** touching the screen while one-handed mode was sliding could
  leave the settings shifted up, with the lower part black and out of reach. The slide now always
  finishes fully open or fully closed.

## Cleaner
- **Updates** is now the first row in *Settings → Tools*; the separate *Official build* row and the
  signing-key line are gone (the updater only installs officially signed versions anyway).
- Removed leftover code: the settings clean-up for versions before 1.8, the old signature helper
  and unused resources.

---

# Glow LED v2.8.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Built-in updater
- **Settings → Updates** checks GitHub and says **Glow LED is up to date**, or shows the new version
  with its size and **what's new**.
- **Download and install** right there: a progress bar while it downloads, a check that the file is a
  newer Glow LED signed with the official key, then the system install screen. Your settings stay.
- The first time, Android asks you to allow **Install unknown apps** for Glow LED; after that the
  download starts by itself.
- **Update notification:** Glow LED checks every few hours (only with a connection) and notifies you
  with the changelog as soon as a new version is out. Tap it to update. *Check for updates* turns
  this off.
- Checking for updates is the only thing Glow LED uses the internet for.

---

# Glow LED v2.7.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Friendlier to banking apps
- **Root and Shizuku removed:** no su checks, no shell commands, no Shizuku library or its exported
  provider. Shizuku needed wireless debugging, which many banking apps refuse to run with: you can
  now keep Developer options off.
- **Accessibility can be turned off from the app:** *Setup → Accessibility → Turn off*. The dialog
  explains that some banking apps refuse to open while an accessibility service from outside the
  Play Store is on; Glow LED keeps working without it.
- **Screen-on ring over apps** now always uses the normal "display over other apps" window, which
  banking and payment apps can hide; the accessibility window is only used on the lock screen.

## "App blocked to protect your device"
Play Protect's fraud protection blocks apps installed from a browser or file manager when they ask
for Notification access, which Glow LED needs, so this can't be avoided in the app. The README and
`releases/README.md` explain how to install (adb, or pausing the Play Protect scan for the install).

---

# Glow LED v2.6.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Home screen, iPhone style
- Every tab is now a **grouped list** like iPhone Settings instead of two-column tiles: rounded
  groups, a small coloured icon on each row, grey capital section names and notes under groups.
- **Sliding on/off switches** with a white knob (also in *Apps & colours*), and a bigger header with
  the same switch for Glow LED itself.
- Short choices (several notifications, which apps, app theme, screen-off method…) are **segmented
  controls**; longer ones (how long the light stays on, reminders, frame rate) are a row showing
  the current value that opens a list.
- Sliders are full width with a white knob; colours by battery level sit in one row of swatches.
- **Setup:** each permission is a row with a green tick, or an orange **Allow** when it is still
  needed.
- **Settings → Tools** is a list with a subtitle on each row.
- Tabs are pills; the highlight slides to the chosen one.

---

# Glow LED v2.5.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Transfer arrows you can assign
*Screen on → Downloads & uploads → Arrows* opens two new screens, laid out like iPhone settings
(large title, grouped rows):
- **Per-app arrows:** apps that have shown a download/upload, plus well-known apps, split into
  *Set by you* and *Automatic*. Search finds any other app. Tap one for a live ring preview and
  **Auto | ↓ | ↑ | None**, its ring colour, and *Reset to Auto*.
- **If unknown:** what the ring shows when nothing tells the direction: **No icon** (new default),
  **Show ↕**, **Treat as download** or **Treat as upload**.
- **Known apps:** Play Store, browsers, the download manager and app stores/updaters count as ↓;
  Google Photos, Amazon Photos and Samsung Cloud backup as ↑, even when the notification says nothing.
- Order Glow LED follows: your choice for the app → words in the notification → known app →
  *If unknown*. The upload/download colour follows the same answer.

---

# Glow LED v2.4.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Charging and transfers
- **Charging bolt:** while charging, a small ⚡ sits in a gap at the bottom middle of the ring, so the
  charging ring can't be mistaken for a notification. Each time the battery gains a percent
  (e.g. 88 → 89 %) the bolt flares up - brighter, bigger, with a glow - for a moment.
- **Transfers show only the sign:** the app letter (W, I, G…) is gone; just ↑ upload, ↓ download or
  ↕ unknown sits on the ring itself (bottom middle, in the same small gap), so nothing hangs below the
  ring. *Screen on → Direction arrow* switches it off.

## Settings, organised
Every tab is grouped under clear headings:
- **Style:** Animation · Colour · Shape & motion
- **Screen off:** When to light up · On the black screen · Messages · Gestures & protection ·
  Timing & brightness
- **Screen on:** While you use the phone · Charging & battery · Downloads & uploads
- **Alerts:** Apps · Filters · **Battery:** Power saving · Quiet hours · **Settings:** Appearance · Tools

Battery % now appears in one place (*Screen on → Charging & battery*) instead of two.

---

# Glow LED v2.3.3

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

- **Charging ring when you plug in on the lock screen (fix):** the event log showed HyperOS switching the
  screen on by itself the moment a charger is connected (for its own charging animation). Glow LED then
  treated the phone as "in use" and only drew the screen-on ring - which Android hides behind the lock
  screen when Accessibility is off. Now, whenever the charger is plugged in while the phone is locked
  (screen off, or switched on by the system), the charging ring is shown on the black screen for a few
  seconds, which is allowed above the lock screen.
- Every charger connect / disconnect is now written to the event log, with the reason when the ring isn't
  shown.
- Tip: keep Glow LED's **Accessibility** switched on (Setup tab). HyperOS sometimes turns it off after an
  update; without it the lock screen can flash before the light and the screen-on ring can't show over the
  lock screen.

---

# Glow LED v2.3.2

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

- **Charging ring when the screen is off:** plugging in the charger while the screen is off now shows the
  charging ring on the black screen for a few seconds (like a phone's charging animation), then the screen
  goes off again. *Charging when off* still controls whether it also shows every time you lock while
  charging. No stray droplet on a charging-only screen.
- **One Settings tab:** "More" is now **Settings**, with App theme and Haptic feedback at the top and the
  tools (tutorial, updates, language, backup, restore, event log) below; the separate Settings tab is gone.
- **Setup matches the rest:** the setup steps are the same one-line tiles as Style and Screen off, with a
  tick (done), orange + (needed) or › (optional); tap one for the explanation and the button to open it.

---

# Glow LED v2.3.1

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

- **Floating Test pill:** small, see-through (iOS-style) and floating above the settings instead of
  taking a whole row at the bottom; pages scroll underneath it and end with room to scroll their last
  row clear of it.
- **No screen wake-ups while charging:** locking the phone on the charger turned the screen back on for
  the charging ring whenever the charging ring was enabled (the default). That is now a separate switch,
  *Screen off → Charging when off*, off by default.
- **Spinners don't wake the screen:** background tasks that show an endless spinner ("checking for
  updates", backups) could start the screen-off light on every lock. Only a transfer with real progress
  can now; spinners still show on the screen-on ring.
- **Smoother drawing:** the main, Apps and camera-position screens no longer paint a second full-screen
  background over the window's own (one less full-screen fill every frame).

---

# Glow LED v2.3.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

- **Swipe preview:** pull down from the top of any settings page for a live preview; swipe up or press Back to close. Removed the separate Preview button and made Test a floating pill.
- **Guided first launch:** an eight-step guide explains gestures, test-and-lock, permissions, styles, transfers, battery, message actions and power use. Reopen it in More → Tutorial.
- **Cleaner setup:** equal-size permission cards with status and details on tap. App theme and haptics now live in a dedicated Settings tab.
- **11 styles:** added Twin orbit and Sparkle; all existing style choices are preserved.
- **Transfers:** determinate progress and indeterminate spinners, an optional app initial and direction arrow, brand/per-app colours, and configurable upload/download colours. Unknown direction stays explicitly unknown. Apps must post a progress notification; no network traffic is inspected.
- **Battery on both views:** optional battery percentage on the screen-on overlay and screen-off AOD. Charging and transfer gauges also work on the black AOD screen; transfer updates do not wake it. Charging alone can light the screen-off view when you turn on *Screen off → Charging when off*.
- **Release updates:** the download button follows the latest GitHub release; CI publishes a stable GlowLED-latest.apk asset alongside the versioned APK and checksums.
- **Black AOD:** disabled Force Dark recolouring, window transparency and system contrast scrims. The black surface is shared by activity and accessibility-overlay modes. LCD backlights cannot achieve OLED pixel-off black.
- **Battery % is opt-in** (*Screen on* or *Screen off → Battery %*): when on, the screen-on window stays up and the battery level is watched on battery power too, so it is off by default to keep the background drain at zero.
- The first-run guide shows once, however it is closed (Done, Close or tapping outside).

---

# Glow LED v2.2.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Smoother (120 Hz)
- Glow LED now asks for the display's **fastest refresh rate** while it's open (HyperOS otherwise
  keeps many apps at 60 Hz).
- The ring previews in the app animate at the display's full rate; the battery frame-rate cap only
  applies to the screen-off and screen-on light.
- **One-handed mode** slides the settings without re-laying out the pages on every frame; the layout
  changes once, when the motion ends.
- Removed the full-screen colour glows behind the settings (they cost GPU time on every frame).

## Look
- **Pure black** again by default, keeping the see-through glass cards and frosted dialogs.
- New **light mode**: *Style → App theme* (Dark / Light / System). The camera-position screen and the
  always-on light always stay black.

## Haptics
- Sliders tick **stronger as the value goes up and softer as it goes down** (crisp haptic primitives on
  phones that support them). Switches click firmly when turned on and lightly when turned off; chips,
  tiles and buttons have a short click; the colour wheel ticks as you turn it.
- Follows the phone's *touch feedback* setting; switch off in *Style → Haptic feedback*.

## Droplet preview
- The one-handed preview shows **one** app icon, and the droplet drips from the camera into it when the
  preview opens and when you switch *Droplet* on (it also drips from your real camera).

---

# Glow LED v2.1.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## New
- **Frosted glass design:** see-through glass cards, tiles, chips and buttons over soft colour glows
  that follow your LED colour; dialogs are frosted and blur the app behind them (Android 12+). The
  always-on screen stays pure black, so it still costs almost nothing on AMOLED.
- **Colour wheel:** every colour picker (LED colour, per-app colours, charging and download ring) now
  has a ring of all colours: put your finger on it and turn. Saturation and brightness sliders,
  presets and the hex field are still there.
- **Live preview in one-handed mode:** the big "Glow LED" title is gone (it's already in the header).
  Instead the space shows a small black screen with your ring and app icons, drawn by the same code
  as the real light and updated as you change style, colours, speed or size. Test is still the way to
  check the real lock-screen flow.

## Note for Xiaomi / HyperOS
- Keep *Screen off → Screen-off method* on **Auto** (or Overlay). *Lock-screen window* sits under the
  HyperOS lock screen, which flashes for an instant before the light.

---

# Glow LED v2.0.3

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fix: bright flash before the light on HyperOS / MIUI
The event log from a Xiaomi phone showed the display turning on only once, but the light's lock-screen
window being covered at that moment: HyperOS draws its own lock screen on top for an instant when the
display wakes, and that was the flash before the black screen and the ring.

- On Xiaomi / Redmi / POCO, *Screen-off method: Auto* now uses the **overlay**, which is drawn above the
  lock screen (needs Accessibility, which is how it already works on these phones).
- The overlay now **wakes the screen only after its black frame is drawn**, so the first thing the display
  shows is black, not the lock screen (before, it woke after a fixed 60 ms).
- The event log notes when the lock-screen window is covered ("paused").

If you picked *Lock-screen window* by hand, switch *Screen off → Screen-off method* to **Auto** (or
**Overlay**).

---

# Glow LED v2.0.2 (diagnostic build)

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

Some phones (seen on HyperOS) flash the screen on for a moment right after you lock it, before the
light appears. This build helps find out why:

- **Detailed event log:** timestamps in milliseconds, and every step of the screen-off / wake sequence
  is recorded: screen ON / OFF (and who caused it), the display's power state (ON / OFF / DOZE),
  which method was used, when the light window was created, resumed and drew its first frame, every
  time Glow LED wakes the screen (and why) and every time it switches it off. Keeps the last 200
  events.
- **Share the log:** *More → Event log → Share* sends it to any app (WhatsApp, e-mail, …).
- **New option:** *Screen off → Start the light after screen off* (0.8 s / 1.5 s / 3 s). Waiting
  longer gives the system time to finish switching off before the light wakes it again.

---

# Glow LED v2.0.1

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fixes
- **Screen no longer wakes and goes straight back off when a notification arrives.** Pocket detection
  held a "proximity screen-off" lock: the hardware cut the panel the instant the proximity sensor said
  "near". Many Xiaomi/Redmi phones use a virtual proximity sensor that reports a false "near" right
  after the screen wakes, so the light died within milliseconds. Pocket detection now only reacts when
  the phone stays covered for over a second (then hides the light and ends after 10 s, as before).
- If the system itself switches the screen off a moment after the light woke it (some ROMs do after a
  notification wake), Glow LED wakes it again once instead of treating it as a power-button press.
  Both cases are written to the event log.

---

# Glow LED v2.0.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## New
- **Português (Brasil):** the whole app is translated. It follows the phone's language, or choose one
  in *More → Language* (also in Android 13+ *Settings → Apps → Glow LED → Language*).
- **Charging ring:** while charging, the ring around the camera fills with your battery level, clockwise
  from the top. Pick a colour for each level (0–19 %, 20–79 %, 80–100 %). It shows for a few seconds
  when you plug in, then whenever no notification is waiting; works with the screen on and on the lock
  screen. Switch: *Screen on → Charging ring*.
- **Download ring:** a download, upload or install with a progress bar shows its progress around the
  camera (app colour, or your own). Switch: *Screen on → Download ring*.
- **Reply and Mark as read** on the always-on screen: tap an app icon, then **Reply** (a small sheet
  opens, Android asks to unlock, the message is sent through the app's own reply button) or
  **Mark as read** (the app's own action; **Dismiss** if it has none). Switch: *Screen off → Reply buttons*.
- **One-handed mode:** pull the settings down and the tabs and tiles slide into thumb reach, like
  One UI. Swipe up or press back to return; it remembers your choice.
- **More tab without scrolling:** a grid of tiles side by side - build check, **Get latest** (downloads
  the newest signed APK directly), Language, Back up, Restore, Event log.

## Design
- Every switch tile has the **same size** and a **single line** of text.
- **Setup** lists the important steps first (Notification access, Display over other apps, …);
  Autostart and the Shizuku/root one-tap setup are now last.
- The message peek is **left-aligned** like a notification: app and time, sender, messages, media label,
  buttons - no more centred, scattered text.
- Removed the "Live preview on your camera" label (the preview is still on the camera), so the tabs
  get that space.
- *Camera position:* **Auto-detect**, Reset and Save stay on one line and line up.

## Under the hood
- The battery level is only watched while plugged in and the charging ring is on, so it costs nothing
  on battery.
- The screen-on window is only moved when its position really changes (gauge updates are drawn in place).

---

# Glow LED v1.10.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fixes
- **Test / notifications no longer show "0 unread".** With *Clear after I unlock* on, a notification
  that was posted again with the same ID stayed marked as read. That affected pressing Test twice, and
  a WhatsApp chat getting a new message. Every new alert now counts as unread again.

## AOD-style icons
- The icons under the camera are now monochrome glyphs, like Samsung's One UI always-on display:
  soft grey, using each notification's own status-bar icon (or the app's themed icon).
- The newest app's glyph is in **its notification colour**: the same colour as the droplet that turns
  into it and as its part of the ring.
- Prefer full-colour icons? *Screen off → AOD-style icons* off.

## Battery
- **Still ring after 12 s** (default on): the light animates when it appears, then holds still, so the
  screen isn't redrawn until something changes. A new notification animates again.
- **Dim older notifications** (default on): a new notification glows at full strength and fades to
  45 % over an hour. You can tell new from old at a glance, and fewer pixels are lit.
- **Light up when phone moves** (default on): after the light times out, Glow LED waits on the phone's
  significant-motion sensor. It is a hardware trigger, so the CPU and screen stay asleep while waiting.
  When you pick up or carry the phone, the light shows again for a few seconds (at most every 2 min).
  This replaces the need for timed reminders that wake the screen blindly.
- All three are in the **Battery** tab.

---

# Glow LED v1.9.1

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fixes
- **Preview no longer force-closes.** With no notifications waiting, the preview crashed while it was
  setting up the sample app icons. It now opens every time.
- **Test works every time:**
  - If the light was still shutting down from an earlier run, a new test was ignored. The new test now
    starts straight away.
  - Some phones still report the screen as on for a moment after you lock it, which made Glow LED skip
    the light. It now checks again a little later.
  - If the system had dropped Glow LED's notification access (for example after a crash), Test now
    reconnects it.
- The *More → event log* now says why a light was skipped ("already showing", "screen came back on").

---

# Glow LED v1.9.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Changes
- **Rotating colour ring:** the ring split into each app's colour now turns slowly around the camera
  (toggle: *Style → Rotate the colour ring*).
- **Newest app in the middle:** the newest notification's icon sits right under the camera, older ones
  alternate left and right - and the droplet falls straight down into it.
- **No greying:** icons stay at full brightness (no dimming when one is tapped, no grey circles, no
  focus square).
- **Icons, never text:** no letters and no "+N" label. If an app's icon can't be loaded, the
  notification's own status-bar icon is shown in the app's colour.

---

# Glow LED v1.8.2

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fixes
- **App icons now always sit below the camera, not on it.** The icons and message card were placed by
  shifting them down, and their own pop-in / fade animations reset that shift - so on a new notification
  they slid back onto the camera. They are now laid out at a fixed spot below the ring as part of the
  screen's layout pass; animations only move them slightly around that spot.
- **Droplet works end to end:** the drop now aims at the icon's real position, is bigger and slower
  (easier to see), and starts when the ring's entrance animation finishes instead of on a timer.
  Verified by rendering the real always-on code frame by frame (see the GIF in the README).
- Saving the camera position no longer chains editor calls (more robust).

---

# Glow LED v1.8.1

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fixes
- **Text and icons no longer land on the camera.** On some HyperOS lock screens the window starts below
  the camera, which pushed everything up. Glow LED now notices this straight away and, with Accessibility
  on, hands over to the overlay in the same session (not just next time). Without Accessibility, the ring
  moves just under the top edge so it stays visible.
- The app icons and the message peek always start **below the status bar / camera band** (read from the
  system's window insets), so nothing is cropped.
- Removed the coloured dot under each app icon - the split ring already shows each app's colour.
- **Preview** now shows messaging apps actually installed on your phone (WhatsApp, Telegram, Instagram…)
  instead of Glow LED's own icon.

## Clean-up
- Removed a test-only hook and settings keys that no version reads any more (cleared automatically).
- Status-bar height now comes from window insets instead of an internal Android resource.

---

# Glow LED v1.8.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Changes
- **Ring in every app's colour:** with WhatsApp, Telegram and Instagram notifications waiting, the ring
  now splits into green, blue and pink arcs (new default "Split ring by app"; the old "cycle colours"
  default is switched over once).
- **Droplet becomes the icon:** a new notification's drop falls from the camera onto that app's spot in the
  icon row and turns into the WhatsApp (or other) icon.
- **Icons only:** the app name / "N notifications" text under the icons is gone.
- **Samsung AOD-style message peek:** pitch black (no grey box), soft dimmed text, centred.

---

# Glow LED v1.7.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Fixes
- **Status bar no longer shows on the always-on screen, and the ring sits on the camera again.**
  On HyperOS the lock-screen window started below the status bar, which pushed the ring out of view
  and moved the app icon onto the camera. The window now uses the full-screen flags HyperOS respects;
  if a phone still keeps the status bar, Glow LED detects it and switches to the overlay automatically.
- App icons under the camera no longer have a circle around them: plain icons with a small dot in the
  app's LED colour, always below the ring.

## Tap an icon to read
- Tap an app icon on the always-on screen to see **who it's from and what they sent**: the latest
  messages, or a label for media (📷 Photo, 🎥 Video, 🎤 Voice message, 📄 Document).
- Tap the card to open the chat (Android asks you to unlock first). Tap the black area to close it.
- Message text is kept in memory only - never stored or sent. Turn it off with
  *Screen off → Tap icon to read message*. Notifications marked secret never show content.

## Droplet animation
- When a notification arrives, a liquid drop in the app's colour stretches out of the camera, breaks off,
  falls and splashes - and the app icons pop in where it lands.
- While you're using the phone, a smaller drop drips out of the camera and springs back.
- Toggle: *Screen off → Droplet animation*.

---

# Glow LED v1.6.0

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later and keeps your settings.

## Live preview on your real camera
- Open the app and the ring grows out of **your phone's actual camera hole** (auto-detected, or your
  saved Camera position) instead of a picture of a lens in the middle of the screen.
- Change the animation, colour or "several notifications" mode and the ring on the camera replays its
  entrance; sliders (speed, thickness, gap, intensity) update it live while you drag.
- Phones without a camera hole get the classic LED dot at the top.
- While the app is open, the screen-on ring is hidden so you never see two rings.
- The old preview box is gone, so the settings tabs get more room.

## Performance
- The ring no longer uses an offscreen GPU layer: about 10 MB less memory and one less composition
  pass per frame, on the always-on screen too.

---

# Glow LED v1.5.1

✅ **Signed build** (official Glow LED key, SHA-256 `5D:04:DE:1A…0C:50:23`). Installs over v1.3.0 and
later. If you see "App not installed" / "Invalid package", your phone has an early build with a
different key: back up settings (More tab), uninstall once, reinstall, restore. Updates install
normally after that.

## Easy updates
- Signed APKs now live in the repo's `releases/` folder (`GlowLED-latest.apk` is always the newest).
- **More** tab (was Log): shows whether you have the official signed build, **Check for updates**,
  **Back up settings** and **Restore settings** (all settings, per-app colours and the camera
  position, saved to a file you choose - no storage permission needed).

---

# Glow LED v1.5.0

**Install:** download `GlowLED-v1.5.0.apk` below, open it, then follow the in-app *Setup* tab.

## Smooth screen-off
- **No more flicker when you lock the phone.** The light now prefers a lock-screen window: Android
  waits for its first (black, dimmed) frame before turning the panel on, so the lock screen never
  flashes. If your ROM blocks that window, Glow LED notices within ~1 s, switches to the overlay and
  remembers the choice.
- New *Screen-off method* option (Auto / Lock-screen window / Overlay) in the Screen off tab.
- The ring now grows smoothly out of the camera instead of popping in at full size.

## App under the camera (One UI style)
- A strip of app icons drops in under the ring (up to 4 + "+N"), each in a ring of its LED colour,
  with the newest app's name and the notification count.
- Staggered pop-in motion; fades away after 8 s to protect the screen (option to keep it visible).
- Single tap brings it back; a new notification refreshes it.

## Gestures
- **Double-tap to wake** (shows the lock screen), with more reliable double-tap detection.

## Fixes
- Guard against a rare crash when the display isn't available yet.

---

# Glow LED v1.4.0

**Install:** download `GlowLED-v1.4.0.apk` below, open it, then follow the in-app *Setup* tab.

## Shizuku & root support (optional)
- **One-tap setup** in the Setup tab: with Shizuku (no root needed) or root, Glow LED grants its own
  permissions in one go - notification access, display over apps, notifications, battery
  unrestricted, accessibility, Android 14+ turn-screen-on / full-screen alerts, and on Xiaomi the
  lock-screen, background pop-up and autostart permissions. No Settings hunting and no
  "restricted settings" step. Every grant is approved by you in Shizuku / your root manager and only
  touches Glow LED itself.
- **Instant screen-off without Accessibility**: when the light times out (or you double-tap), Shizuku/root
  presses the power key for you.
- Get Shizuku: https://shizuku.rikka.app/download/

---

# Glow LED v1.3.0

**Install:** download `GlowLED-v1.3.0.apk` below, open it, then follow the in-app *Setup* tab.
From this version on, every GitHub release is signed with the same key, so updates install over the
previous version. (If you installed an older GitHub build, uninstall it once first.)

## New compact layout
- Everything fits on one screen: small header with the main switch, live preview, and swipeable tabs
  (Setup, Style, Screen off, Screen on, Alerts, Battery, Log) - swipe left/right instead of scrolling
- Switches are now a 2-column grid of tiles; sliders sit side by side
- Test and Preview buttons are identical and sit in a fixed bottom bar, so nothing overlaps
- Setup opens first (with a badge) until everything needed is granted

## Accessibility is optional
- "Display over other apps" alone is enough to show the screen-off light; Accessibility is now
  clearly marked optional (it adds instant screen-off and makes the light unblockable on HyperOS etc.)
- Clear explanation of Android 13+ "restricted settings" for APK installs

## Releases
- CI no longer publishes APKs signed with a throwaway key (the cause of "invalid package" on update)

---

# Glow LED v1.2.0

## Fixes
- **Screen-off light now works on HyperOS / MIUI** (and other ROMs that block background screens such as ColorOS, OriginOS, Funtouch): with Accessibility on, the light is drawn in an accessibility overlay instead of opening an activity, so the ROM can't block it
- New Setup step for Xiaomi: detects and opens "Show on lock screen" + "Display pop-up windows while running in background"
- Declares the Android 14+ "turn screen on" permission so the wake-up isn't ignored

## UI
- No separate Settings screen any more: every setting is on the home page in clear sections (Look, Screen off, Screen on, Notifications, Battery) with switches, sliders and chips
- Settings that don't apply are dimmed automatically
- New Diagnostics card: shows what the app did (notification received, screen off, light started/skipped and why) with a one-tap "Copy event log" for bug reports
- Smaller APK (removed the preference library)

---

# Glow LED v1.1.0

## New design
- Completely redesigned, one-hand friendly UI: big collapsing header with a live preview, main actions in a bottom dock within thumb reach
- Edge-to-edge: header and screens flow seamlessly under the status bar and navigation bar
- Tap-to-pick animation carousel with live mini previews, one-tap colour row, toggle tiles for screen-off / screen-on light
- Setup checklist with progress bar; finished steps tuck away
- Settings and Apps screens get the same large header; app search moved to the bottom
- Haptic feedback on taps

## Fixes
- Preview ring no longer slides into / gets cut off by the top bar while scrolling
- Buttons no longer show a stray purple tint

---

# Glow LED v1.0.0

First release. Works on Android 10 – 15+, any brand.

## Features
- Notification light around the camera punch-hole, pill cutout, notch, or a classic LED dot
- Auto-detects the camera cutout; fine-tune with drag, sliders and 1 px nudges
- 9 animations: Pulse, Breathe, Blink, Heartbeat, Spinner, Rainbow, Static ring, Edge lighting, Edge pulse
- Per-app colours (custom, the app's notification colour, or picked from the app icon) and per-app on/off
- Several notifications: cycle colours, split the ring into colour segments, or newest only
- Always-on black screen while the phone is "off" (AMOLED: only the light's pixels use power)
- Light also shown while the screen is on / on the lock screen
- Pocket detection, burn-in protection, tap / double-tap gestures, reminder pulses
- Battery: frame-rate cap, lowest refresh rate while off, minimum brightness, low-battery cut-off, quiet hours
- Respects Do Not Disturb, ignores silent / ongoing notifications
- Quick Settings tile
- Brand helpers for Xiaomi / Redmi / POCO, Samsung, OnePlus, OPPO, realme, vivo, Huawei, Honor, ASUS, Tecno / Infinix
