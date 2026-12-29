# Download Glow LED

**Current downloads:** use [the latest stable GitHub release](https://github.com/ankitchanki/LED/releases/latest) and its [GlowLED-latest.apk asset](https://github.com/ankitchanki/LED/releases/latest/download/GlowLED-latest.apk). Each stable release includes its versioned APK and SHA-256 checksums.

The APKs stored in this repository folder are **historical v2.10.1 files**, not the current release:

| Historical file | Description |
|---|---|
| [`GlowLED-latest.apk`](GlowLED-latest.apk) | Historical v2.10.1 APK; despite its filename, it is not the latest stable release. |
| [`GlowLED-v2.10.1.apk`](GlowLED-v2.10.1.apk) | Historical versioned APK. |
| [`SHA256SUMS.txt`](SHA256SUMS.txt) | Checksums for these historical files only. |

The older files are signed with the pre-migration certificate:

```
SHA-256: 5D:04:DE:1A:96:A8:01:07:EC:87:65:83:82:B0:63:F1:5C:53:CF:EA:80:43:F5:54:A3:39:F2:85:FE:0C:50:23
```

From v2.10.2, stable releases use this certificate:

```
SHA-256: 6E:79:A0:BC:79:61:8C:70:68:FC:6A:29:56:20:E2:18:80:EF:52:6F:2A:55:D8:84:86:A8:EB:9B:53:B3:8A:37
```

## Install or update

1. Download the APK from the [latest stable GitHub release](https://github.com/ankitchanki/LED/releases/latest), not the files above.
2. Open it and tap **Install** (or **Update**). Allow installation from your browser or file manager if needed.
3. Open Glow LED and follow the **Setup** tab.

For installs already on v2.10.2 or a later release signed with the same key, **Settings → Updates** can install newer versions while preserving settings.

## Upgrading from v2.10.1 or earlier

The signing certificate changed in v2.10.2. Android cannot install current releases over the old signing key. Follow the one-time migration:

1. In the old app, open **Settings → Back up** and save the JSON outside the app. Verify the backup exists before proceeding.
2. Uninstall the old app only after confirming the backup. Uninstalling deletes its local app data.
3. Install the latest stable APK from GitHub manually.
4. In the new app, open **Settings → Restore** and select the saved backup. Regrant Notification access, overlay, battery/autostart and Accessibility (if used).

See the [v2.10.2 release notes](https://github.com/ankitchanki/LED/releases/tag/v2.10.2) for the original migration instructions.

## Android 13+ "Restricted setting"

Apps installed from an APK file can't turn on Notification access / Accessibility until you allow
it: *App info → ⋮ (top right) → Allow restricted settings*.

## "App blocked to protect your device"

Play Protect's fraud protection (India and some other countries) blocks apps installed from a
browser or file manager when they ask for Notification access, which Glow LED needs. Install with
`adb install /path/to/GlowLED-latest.apk` from a computer, or pause *Play Store → profile → Play Protect →
⚙ → Scan apps with Play Protect*, install, and turn it back on right away.
