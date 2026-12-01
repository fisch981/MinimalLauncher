# MinimalLauncher

[Deutsch](#-deutsch) | [English](#-english)

[![Release](https://img.shields.io/github/v/release/fisch981/MinimalLauncher?style=flat-square)](https://github.com/fisch981/MinimalLauncher/releases/latest)
[![Platform](https://img.shields.io/badge/Platform-Android%208.0+-black.svg?style=flat-square)](https://android.com)

---

## 🇩🇪 Deutsch

Minimalistischer, ergonomischer Android-Launcher in kompromissloser **Schwarz-Weiß- / AMOLED-Optik** mit alphabetischem Wave-Scroller, nativer Unterstützung für das **Lines Icon-Pack** und automatischer Monochrom-Konvertierung für alle Apps.

### 📸 Screenshots

| Homescreen | Alphabet-Welle | App-Liste & Aktionen | Einstellungen |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/01-homescreen.png" width="210" alt="Homescreen" /> | <img src="screenshots/02-wave-scroller.png" width="210" alt="Alphabet-Welle" /> | <img src="screenshots/03-app-drawer-footer.png" width="210" alt="App-Liste & Aktionen" /> | <img src="screenshots/04-settings-overview.png" width="210" alt="Einstellungen" /> |
| Minimalistischer Homescreen mit Uhrzeit, Datum, Akku, nächstem Wecker, Favoriten & *Zuletzt benutzt* | Linke Alphabet-Welle mit Auswölbung, Buchstaben-Indikator und seitlich ausweichender App-Liste | Alphabetische App-Liste mit Schnellaktionen (*Suche*, *Favoriten bearbeiten*, *Einstellungen*) | Übersichtliche Einstellungen, logisch unterteilt in 7 eigene Kategorien |

| Homescreen & Gesten | Header & Widgets | Schriftarten & Größen |
| :---: | :---: | :---: |
| <img src="screenshots/05-settings-home-gestures.png" width="210" alt="Homescreen & Gesten" /> | <img src="screenshots/06-settings-header-widgets.png" width="210" alt="Header & Widgets" /> | <img src="screenshots/07-settings-typography.png" width="210" alt="Schriftarten & Größen" /> |
| Verwaltung von Favoriten, ausgeblendeten Apps, Haltezeit und Wisch-/Tipp-Gesten | Ein-/Ausblenden von Uhrzeit, Datum, Akku, Wecker, Medienplayer & Statusleiste | Live-Vorschau sowie getrennte Schriftarten, Größen und Abstände |

### ⚡ Funktionen

- **Alphabetischer Wave Scroller:** Vertikale Alphabet-Leiste (`★`, `A`–`Z`, `#`) mit Gaußscher Auswölbung, Buchstaben-Indikator und haptischem Feedback – konfigurierbar **links**, **rechts** oder **beidseitig** sowie mit **einstellbarer Ruhehelligkeit** (leuchtet beim Berühren sofort 100 % hell auf und fadet nach 1 Sekunde Verzögerung sanft aus).
- **Minimalistischer Homescreen:** Linksbündige Uhrzeit (Wecker-Shortcut, Größe 28–84 sp einstellbar & ausblendbar), optionales Datum & Akkustand (Kalender-Shortcut), optionales Medienplayer-Widget (inkl. Direktklick zur Musik-App) und alphabetisch sortierte **Favoriten**.
- **Kompromissloses Minimalkonzept:** App-Icons (reiner Text-Modus), System-Statusleiste, untere Aktionsleiste und Benachrichtigungstexte lassen sich einzeln ausblenden; Schriftarten, Schriftgrößen und Zeilenabstand sind in den Einstellungen getrennt für Apps, Uhrzeit/Datum und die Alphabet-Welle wählbar.
- **Zuletzt benutzte Apps (optional):** Einklappbare vertikale Liste der bis zu 5 zuletzt geöffneten Nicht-Favoriten-Apps unterhalb der Favoriten (schließt sich nach App-Start und Rückkehr automatisch wieder).
- **Lines Icon-Pack & Monochrom-Engine:** Lädt weiße Kontur-Icons aus *Lines* (`com.natewren.lines`, `linesfree`, `linesdark`) inkl. nativem Icon-Picker und wandelt alle übrigen App-Icons automatisch in kontraststarke Schwarz-Weiß-Icons um.
- **Pop-up-Menü, Ordner & Umbenennen:** Rechtswisch oder Gedrückthalten auf einer App öffnet Unter-Apps (Pop-up-Ordner), App-Shortcuts, eigene Namen und individuelle Icon-Auswahl.
- **Benachrichtigungsvorschau & Benachrichtigungs-Apps:** Zeigt aktive Benachrichtigungstexte direkt unter App-Namen und blendet optional alle Apps mit aktiven Benachrichtigungen dynamisch zwischen Datum und Favoriten ein (ideal bei ausgeblendeter Statusleiste).
- **Nutzungsstatistik in den Einstellungen:** Zeigt, welche Wellen-Seite (Links/Rechts) häufiger genutzt wird, sowie die meistgestarteten Apps mit direkter `+ Favorit`-Schaltfläche.
- **Nova-Backup-Import (in den Einstellungen):** Übernimmt benutzerdefinierte Icons, App-Namen und Favoriten direkt aus `.novabackup`-Archiven.
- **Eigenes JSON Backup & Restore (in den Einstellungen):** Exportiert und importiert sämtliche Launcher-Einstellungen, Favoriten, Pop-up-Ordner, App-Namen, Icons und Statistiken als portierbare `.json`-Datei.
- **Zweisprachig (Deutsch & Englisch):** Übernimmt standardmäßig die Systemsprache (mit englischem Fallback) oder lässt sich in den Einstellungen manuell umschalten.
- **Pure AMOLED Black Design:** Tiefschwarzer Hintergrund (`#000000`) mit monochromer Typografie und sofortigem Favoriten-Startup-Cache.

### 📥 Download & Installation

Die signierte Release-APK steht direkt über GitHub Releases bereit:

👉 **[Neueste Version herunterladen (GitHub Releases)](https://github.com/fisch981/MinimalLauncher/releases/latest)**

### 🛠️ Entwicklung & Build

#### Voraussetzungen
- Android SDK (API 35, Min SDK 26)
- JDK 17
- Gradle 8.5+

#### Build-Befehl
```bash
./gradlew assembleRelease
```
Die signierte APK wird unter `app/build/outputs/apk/release/MinimalLauncher-release.apk` erzeugt.

---

## 🇬🇧 English

Minimalist, ergonomic Android launcher with a strict **black-and-white / AMOLED aesthetic**, an alphabetical wave scroller, native **Lines icon pack** support, and automatic monochrome conversion for all apps.

### 📸 Screenshots

| Home Screen | Alphabet Wave | App List & Actions | Settings |
| :---: | :---: | :---: | :---: |
| <img src="screenshots/01-homescreen.png" width="210" alt="Home Screen" /> | <img src="screenshots/02-wave-scroller.png" width="210" alt="Alphabet Wave" /> | <img src="screenshots/03-app-drawer-footer.png" width="210" alt="App List & Actions" /> | <img src="screenshots/04-settings-overview.png" width="210" alt="Settings" /> |
| Minimalist Home Screen with clock, date, battery, next alarm, Favorites & *Recently used* | Left-side alphabet wave with Gaussian bulge, letter bubble, and shifting app list | Alphabetical app list with footer actions (*Search*, *Edit favorites*, *Launcher settings*) | Clean settings organized into 7 dedicated sub-pages |

| Home Screen & Gestures | Header & Widgets | Fonts & Sizes |
| :---: | :---: | :---: |
| <img src="screenshots/05-settings-home-gestures.png" width="210" alt="Home Screen & Gestures" /> | <img src="screenshots/06-settings-header-widgets.png" width="210" alt="Header & Widgets" /> | <img src="screenshots/07-settings-typography.png" width="210" alt="Fonts & Sizes" /> |
| Manage Favorites, hidden apps, long-press delay, and swipe/tap gestures | Toggle clock, date, battery, next alarm, media player & system status bar | Live preview with separate font families, sizes, and row spacing |

### ⚡ Features

- **Alphabetical Wave Scroller:** Vertical alphabet bar (`★`, `A`–`Z`, `#`) with Gaussian wave displacement, floating letter indicator, and haptic feedback — configurable on the **left**, **right**, or **both sides**, with **adjustable idle brightness** (snaps to 100% brightness immediately on touch and smoothly fades out after a 1-second hold).
- **Minimalist Home Screen:** Left-aligned clock (alarm shortcut, adjustable size 28–84 sp & optional), optional date & battery indicator (calendar shortcut), optional inline media controls (with tap-to-open player app), and alphabetically sorted **Favorites**.
- **Ultra-Minimalist Options:** App icons (pure text-only mode), system status bar, bottom action bar, and notification text previews can each be hidden individually; font families, sizes, and line spacing can be customized separately for apps, clock/date, and the alphabet wave in Settings.
- **Recently Used Apps (Optional):** Collapsible vertical list of up to 5 recently launched non-favorite apps below Favorites (automatically collapses on app launch or when returning to the launcher).
- **Lines Icon Pack & Monochrome Engine:** Loads white outline icons from *Lines* (`com.natewren.lines`, `linesfree`, `linesdark`) with native icon picker integration and converts all remaining app icons into high-contrast monochrome bitmaps.
- **Pop-up Menu, Folders & Renaming:** Swipe right or long-press an app to access sub-apps (pop-up folders), app shortcuts, custom display names, and per-app icon overrides.
- **Notification Previews & Active Notification List:** Displays active notification text directly beneath app names via `NotificationListenerService` and optionally highlights non-favorite apps with active notifications between the date and Favorites (ideal when hiding the system status bar).
- **Usage Statistics in Settings:** Tracks left vs. right wave usage and most-launched apps with a quick `+ Favorite` toggle.
- **Nova Backup Importer (in Settings):** Imports custom icons, app names, and favorites directly from `.novabackup` archives.
- **JSON Backup & Restore (in Settings):** Exports and restores all launcher settings, favorites, pop-up folders, custom names, icons, and statistics as a portable `.json` file.
- **Bilingual UI (English & German):** Defaults to the system language (with English fallback) and includes a manual language switcher in Settings.
- **Pure AMOLED Black Design:** Pitch-black background (`#000000`), monochrome typography, and an instant-start favorites cache.

### 📥 Download & Installation

The signed release APK is available directly from GitHub Releases:

👉 **[Download Latest Release (GitHub Releases)](https://github.com/fisch981/MinimalLauncher/releases/latest)**

### 🛠️ Development & Build

#### Requirements
- Android SDK (API 35, Min SDK 26)
- JDK 17
- Gradle 8.5+

#### Build Command
```bash
./gradlew assembleRelease
```
The signed APK is generated at `app/build/outputs/apk/release/MinimalLauncher-release.apk`.

---

## 📄 Lizenz / License

Veröffentlicht unter der [MIT-Lizenz](LICENSE) · Copyright (c) 2026 [fisch981](https://github.com/fisch981)  
Licensed under the [MIT License](LICENSE) · Copyright (c) 2026 [fisch981](https://github.com/fisch981)
