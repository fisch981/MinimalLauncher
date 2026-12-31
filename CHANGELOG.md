# Changelog

Alle nennenswerten Ã„nderungen werden hier auf **Deutsch** und **Englisch** dokumentiert.  
All notable changes are documented here in **German** and **English**.  
Format: [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

---

## [1.10.1] - 2026-12-31

### Deutsch
- Akkustand im Header bei R�ckkehr zum Launcher �ber sticky ACTION_BATTERY_CHANGED synchronisiert (verhindert Abweichung durch BATTERY_PROPERTY_CAPACITY) / Sync header battery level via sticky ACTION_BATTERY_CHANGED on resume (prevents divergence from BATTERY_PROPERTY_CAPACITY)

### English
- Akkustand im Header bei R�ckkehr zum Launcher �ber sticky ACTION_BATTERY_CHANGED synchronisiert (verhindert Abweichung durch BATTERY_PROPERTY_CAPACITY) / Sync header battery level via sticky ACTION_BATTERY_CHANGED on resume (prevents divergence from BATTERY_PROPERTY_CAPACITY)

## [1.10.0] - 2026-12-26

### Deutsch
- **Toggle squash + Haptik:** Einstellungs-Schalter (`SettingSwitchItem`) federn beim Umschalten kurz zusammen und geben dezentes haptisches Feedback.
- **Tab pill glide + Haptik:** Die 3er-Auswahlfelder für Wellen-Position (Links/Rechts/Beidseitig) und App-Sprache (System/Deutsch/English) nutzen eine GPU-beschleunigte, gleitende Auswahl-Pill mit sanftem Textkontrast-Übergang.
- **Button to progress:** Die Update-Buttons in den Einstellungen (*Jetzt prüfen*) und im Update-Dialog (*Laden & installieren*) wechseln bei aktiver Netzwerkaktion weich in einen kompakten Lade-/Fortschrittsindikator.
- **Hold to confirm:** Das Zurücksetzen von Nutzungsstatistiken und benutzerdefinierten Icon-Zuordnungen erfordert nun kurzes Gedrückthalten (700 ms mit monochromer Fortschrittsfüllung und Haptik) statt eines einzelnen Taps.
- **`ForceMotionDurationScale`:** Alle benutzerdefinierten Mikro-Interaktionen laufen per `Animatable` mit erzwungener `MotionDurationScale(1f)`, sodass sie auch bei in den Entwickleroptionen deaktivierten System-Animationen sichtbar bleiben.

### English
- **Toggle squash + haptics:** Settings switches (`SettingSwitchItem`) briefly squash and spring back on toggle with subtle haptic feedback.
- **Tab pill glide + haptics:** The 3-option segmented selectors for wave position (Left/Right/Both) and app language (System/German/English) now feature a GPU-accelerated gliding pill with smooth text-contrast interpolation.
- **Button to progress:** Update buttons in Settings (*Check now*) and the Update dialog (*Download & install*) smoothly transition into a compact circular progress indicator during active network operations.
- **Hold to confirm:** Resetting usage statistics and custom icon mappings now requires a brief press-and-hold (700 ms with monochrome progress fill and haptic confirmation) to prevent accidental resets.
- **`ForceMotionDurationScale`:** All custom micro-interactions run via `Animatable` under `MotionDurationScale(1f)` so they remain visible even when system animations are disabled in Developer Options.

## [1.9.5] - 2026-12-23

### Deutsch
- Versionsbump zum Testen des Auto-Update-Mechanismus (keine weiteren Aenderungen).

### English
- Versionsbump zum Testen des Auto-Update-Mechanismus (keine weiteren Aenderungen).

## [1.9.4] - 2026-12-23

### Deutsch
- Doppelte Anzeige von Benachrichtigungen für sichtbare zuletzt benutzte Apps auf dem Homescreen verhindert / Avoid duplicate notifications for visible recently used apps on the home screen

### English
- Doppelte Anzeige von Benachrichtigungen für sichtbare zuletzt benutzte Apps auf dem Homescreen verhindert / Avoid duplicate notifications for visible recently used apps on the home screen

## [1.9.3] - 2026-12-19

### Deutsch
- Nicht mehr genutzte Dialog-Strings für Pinned Shortcuts aus AppStrings entfernt

### English
- Nicht mehr genutzte Dialog-Strings für Pinned Shortcuts aus AppStrings entfernt

## [1.9.2] - 2026-12-19

### Deutsch
- Pinned Shortcuts werden direkt ohne zweiten Bestätigungsdialog angenommen (nur noch Chrome-Dialog + kurze Toast-Meldung)

### English
- Pinned Shortcuts werden direkt ohne zweiten Bestätigungsdialog angenommen (nur noch Chrome-Dialog + kurze Toast-Meldung)

## [1.9.1] - 2026-12-19

### Deutsch
- PinShortcutActivity abgesichert (taskAffinity, singleTop, ProGuard-Keep, kein runBlocking, sichtbares Fehler-Feedback via Toast)

### English
- PinShortcutActivity abgesichert (taskAffinity, singleTop, ProGuard-Keep, kein runBlocking, sichtbares Fehler-Feedback via Toast)

## [1.9.0] - 2026-12-19

### Deutsch
- Unterstützung für Pinned Shortcuts (Webseiten-Verknüpfungen aus Chrome & anderen Apps) über ACTION_CONFIRM_PIN_SHORTCUT / PinItemRequest

### English
- Unterstützung für Pinned Shortcuts (Webseiten-Verknüpfungen aus Chrome & anderen Apps) über ACTION_CONFIRM_PIN_SHORTCUT / PinItemRequest

## [1.8.7] - 2026-12-19

### Deutsch
- Update-Dialog fasst nun alle Changelogs zwischen installierter und neuester Version zusammen

### English
- Update-Dialog fasst nun alle Changelogs zwischen installierter und neuester Version zusammen

## [1.8.6] - 2026-12-19

### Deutsch
- Doppelten Schalter für 'Sanfter Übergang beim Zurückkehren' in den Einstellungen entfernt / Removed duplicate 'Smooth fade on auto-return' toggle in settings

### English
- Doppelten Schalter für 'Sanfter Übergang beim Zurückkehren' in den Einstellungen entfernt / Removed duplicate 'Smooth fade on auto-return' toggle in settings

## [1.8.5] - 2026-12-18

### Deutsch
- Footer-Aktionen (Suche, Favoriten bearbeiten, Launcher-Einstellungen) bei ausgeblendeten App-Icons um 16dp eingerückt, bündig mit den App-Bezeichnungen

### English
- Footer-Aktionen (Suche, Favoriten bearbeiten, Launcher-Einstellungen) bei ausgeblendeten App-Icons um 16dp eingerückt, bündig mit den App-Bezeichnungen

## [1.8.4] - 2026-12-18

### Deutsch
- Icons vor Suche, Favoriten bearbeiten und Launcher-Einstellungen im App-Drawer-Footer werden bei ausgeblendeten App-Icons ebenfalls ausgeblendet

### English
- Icons vor Suche, Favoriten bearbeiten und Launcher-Einstellungen im App-Drawer-Footer werden bei ausgeblendeten App-Icons ebenfalls ausgeblendet

## [1.8.3] - 2026-12-18

### Deutsch
- Einrückung ohne App-Icons (16dp) auch in der App-Liste (alle Apps) aktiviert, identisch zum Homescreen

### English
- Einrückung ohne App-Icons (16dp) auch in der App-Liste (alle Apps) aktiviert, identisch zum Homescreen

## [1.8.2] - 2026-12-18

### Deutsch
- Text auf dem Homescreen (Favoriten & Zuletzt benutzt) auch ohne App-Icons leicht nach rechts eingerückt (16dp)

### English
- Text auf dem Homescreen (Favoriten & Zuletzt benutzt) auch ohne App-Icons leicht nach rechts eingerückt (16dp)

## [1.8.1] - 2026-12-18

### Deutsch
- Option in den Einstellungen zum Ausblenden des Symbols vor Zuletzt benutzt auf dem Homescreen ergaenzt.

### English
- Option in den Einstellungen zum Ausblenden des Symbols vor Zuletzt benutzt auf dem Homescreen ergaenzt.

## [1.8.0] - 2026-12-18

### Deutsch
- **Zuletzt benutzte Apps immer ausklappen:** Neue Option in den Einstellungen (*Homescreen & Apps*), um die Liste der zuletzt benutzten Apps auf der Startseite dauerhaft ausgeklappt zu halten. Ist die Option aktiv, lÃ¤sst sich die Liste nicht mehr einklappen und der Pfeil neben der Ãœberschrift wird ausgeblendet.

### English
- **Always expand recently used apps:** Added a new setting (*Home Screen & Apps*) to keep the recently used apps list permanently expanded on the home screen. When enabled, the list cannot be collapsed and the arrow icon next to the heading is hidden.

---

## [1.7.2] - 2026-12-16

### Deutsch
- Interne Verbesserungen und StabilitÃ¤tspflege.

### English
- Internal improvements and maintenance.

---

## [1.7.1] - 2026-12-16

### Deutsch
- **Suchlimit-Bearbeitung erst beim Verlassen der Einstellungen fixieren:** WÃ¤hrend die Seite *Homescreen & Apps* geÃ¶ffnet ist, lÃ¤sst sich das 24h-Suchlimit beim Aktivieren bzw. nach Ablauf der 24h-Frist frei in beide Richtungen anpassen (`+` und `âˆ’`). Die 24-Stunden-Sperre gegen ErhÃ¶hen und Deaktivieren greift erst beim Verlassen der Einstellungsseite.

### English
- **Commit 24h Search Limit Cooldown on Leaving Settings:** While *Home Screen & Apps* is open, the search limit can be freely adjusted in both directions (`+` and `âˆ’`) when enabling or after cooldown expiry; the 24-hour lock against increasing or disabling now takes effect when leaving the Settings page.

---

## [1.7.0] - 2026-12-16

### Deutsch
- **Sanftes Ãœberblenden bei automatischer RÃ¼ckkehr:** Neue umschaltbare Option unter *Homescreen & Apps* (*â€žSanfter Ãœbergang beim ZurÃ¼ckkehrenâ€œ*). Ist sie aktiv, blenden App-Liste und Suche nach Ablauf der InaktivitÃ¤tszeit langsam und flÃ¼ssig zur Hauptanzeige Ã¼ber.
- **24-Stunden-Suchlimit (Digital Wellbeing):** Unter *Homescreen & Apps* lÃ¤sst sich die Anzahl der Suchanfragen pro 24 Stunden begrenzen (Standard: 10). Das Limit kann jederzeit gesenkt werden; ein ErhÃ¶hen oder komplettes Deaktivieren ist frÃ¼hestens nach 24 Stunden wieder mÃ¶glich.
- **Umlaut-Sortierung in der App-Liste:** Apps mit `Ã„`, `Ã–`, `Ãœ` (sowie akzentuierte Zeichen) werden nun alphabetisch unter ihren Basisbuchstaben `A`, `O`, `U` einsortiert statt am Ende unter `#`.

### English
- **Smooth Fade on Auto-Return:** Added an optional toggle under *Home Screen & Apps* (*"Smooth fade on auto-return"*) that gently fades the app list and search back to the home screen after inactivity.
- **24-Hour Search Query Limit:** Added an option under *Home Screen & Apps* to limit searches per rolling 24-hour window (default: 10). Decreasing the limit is always allowed, while increasing or disabling it is locked for 24 hours.
- **Umlaut Sorting in App List:** Apps starting with `Ã„`, `Ã–`, `Ãœ` (and accented characters) are now sorted under `A`, `O`, `U` instead of `#`.

---

## [1.6.0] - 2026-12-15

### Deutsch
- **Suchfeld unten Ã¼ber der Tastatur (Einhandbedienung):** Neue umschaltbare Option unter *Homescreen & Apps* (*â€žSuchfeld unten (Einhandbedienung)â€œ*, standardmÃ¤ÃŸig aus). Ist sie aktiv, Ã¶ffnet sich das Sucheingabefeld direkt oberhalb der Tastatur und listet die Suchergebnisse von unten nach oben, sodass der nÃ¤chste Treffer unmittelbar am Daumen liegt.

### English
- **Bottom Search Bar Above Keyboard (One-Handed Use):** Added a new toggle under *Home Screen & Apps* (*"Bottom search bar (one-handed)"*, off by default). When enabled, the search input sits directly above the keyboard and results are listed from bottom to top within easy thumb reach.

---

## [1.5.9] - 2026-12-14

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Ã„nderungen zum Testen des Auto-Updaters und des direkten Sprungs auf das neueste Release.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to test the auto-updater and jumping directly to the latest release.

---

## [1.5.8] - 2026-12-14

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Ã„nderungen zum Testen des Auto-Updaters und der sofortigen NachprÃ¼fung ab `v1.5.7`.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to test the auto-updater and instant latest-release refresh from `v1.5.7`.

---

## [1.5.7] - 2026-12-14

### Deutsch
- **Sofort auf das allerneueste Release aktualisieren:** Beim Ã–ffnen des Update-Dialogs prÃ¼ft der Launcher nun automatisch im Hintergrund via `ETag`, ob inzwischen eine noch neuere Version auf GitHub verÃ¶ffentlicht wurde, und springt direkt darauf. ZusÃ¤tzlich gibt es in den Einstellungen ein dezentes Aktualisieren-Symbol neben dem Update-Button, um auch bei bereits gefundenem Update jederzeit sofort neu suchen zu kÃ¶nnen.

### English
- **Always Jump to the Latest Release:** Opening the update dialog now silently checks GitHub via `ETag` in the background and automatically switches to any even newer release if available. Settings also includes a subtle refresh icon next to the update button to re-check manually at any time.

---

## [1.5.6] - 2026-12-14

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Ã„nderungen zum Testen des Auto-Updaters und der 72-Stunden-Erinnerung ab `v1.5.5`.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to test the auto-updater and 72-hour reminder from `v1.5.5`.

---

## [1.5.5] - 2026-12-14

### Deutsch
- **72-Stunden-Erinnerung fÃ¼r ignorierte Updates:** Wenn eine Update-Meldung weggewischt oder der Homescreen-Hinweis Ã¼ber `Ã—` geschlossen wird, erinnert der Launcher spÃ¤testens nach **72 Stunden** automatisch erneut an das noch verfÃ¼gbare Update (sofern inzwischen keine neuere Version erschienen ist).

### English
- **72-Hour Reminder for Ignored Updates:** Dismissed update notifications and closed home screen update hints now automatically remind again after **72 hours** if the update is still pending.

---

## [1.5.4] - 2026-12-13

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Ã„nderungen zum Testen des zuverlÃ¤ssigen 24-Stunden-Auto-Updaters (inkl. Vordergrund-Fallback) und der Update-Benachrichtigung ab `v1.5.3`.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to test the reliable 24-hour auto-updater (including foreground fallback) and update notifications from `v1.5.3`.

---

## [1.5.3] - 2026-12-13

### Deutsch
- **ZuverlÃ¤ssiger 24-Stunden-Update-Check:** ErgÃ¤nzt `WorkManager` um einen stromsparenden Vordergrund-Check bei RÃ¼ckkehr auf den Homescreen (`onResume`), sobald seit der letzten PrÃ¼fung mindestens 24 Stunden vergangen sind (inkl. 1-Stunden-Cooldown bei Netzwerkfehlern). Dadurch greift das 24h-Intervall pÃ¼nktlich, auch wenn Androids Doze-Modus Hintergrundjobs verzÃ¶gert.
- **ETag- & Benachrichtigungs-Fixes:** LÃ¶scht beim ZurÃ¼cksetzen des Update-Caches nun auch den gespeicherten `ETag`, umgeht beim manuellen â€žJetzt prÃ¼fenâ€œ veraltete ETags und markiert Update-Versionen erst dann als benachrichtigt, wenn die System-Benachrichtigung tatsÃ¤chlich angezeigt werden konnte.
- **Automatische Benachrichtigungsabfrage (Android 13+):** Fragt nach Installation/Start automatisch nach der Berechtigung zum Anzeigen eigener Update-Benachrichtigungen (`POST_NOTIFICATIONS`). Der Schalter *â€žUpdate-Benachrichtigungenâ€œ* in den Einstellungen spiegelt nun exakt den tatsÃ¤chlichen Berechtigungsstatus wider und Ã¶ffnet bei dauerhafter Ablehnung direkt die App-Benachrichtigungseinstellungen.

### English
- **Reliable 24-Hour Update Check:** Added a lightweight foreground fallback check on returning to the home screen (`onResume`) whenever at least 24 hours have elapsed since the last check (with a 1-hour error cooldown), ensuring the 24-hour interval runs on time even when Android Doze delays background work.
- **ETag & Notification Fixes:** Clears the stored `ETag` alongside the cached release when resetting the update cache, bypasses stale ETags on manual checks, and only records a version as notified when the system notification was actually displayed.
- **Automatic Notification Permission Prompt (Android 13+):** Automatically prompts for `POST_NOTIFICATIONS` on launch after installing/updating. The *Update notifications* switch in Settings now reflects the actual system permission state and opens Android's app notification settings if previously denied.

---

## [1.5.2] - 2026-12-13

### Deutsch
- **Automatisierte Compose-Screenshots & GitHub-README aktualisiert:** Die Einstellungs-Seiten wurden als zustandslose Compose-Komponenten herausgelÃ¶st und mit **Paparazzi** direkt aus dem echten UI-Code gerendert (`04-settings-overview.png`, `05-settings-home-gestures.png` sowie neu `08-settings-icons-wave.png` und `09-settings-system-updates.png`). Die Versionsanzeige in den Einstellungen liest nun automatisch `BuildConfig.VERSION_NAME`.

### English
- **Automated Compose Screenshots & GitHub README Update:** Extracted stateless settings UI composables and set up **Paparazzi** screenshot rendering directly from the real Compose UI (`04-settings-overview.png`, `05-settings-home-gestures.png`, plus new `08-settings-icons-wave.png` and `09-settings-system-updates.png`). The settings version footer now reads `BuildConfig.VERSION_NAME` dynamically.

---

## [1.5.1] - 2026-12-12

### Deutsch
- **24-Stunden-Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Ã„nderungen zum automatischen Testen der tÃ¤glichen HintergrundprÃ¼fung (`WorkManager`) und des WLAN-Vorabdownloads ab `v1.5.0`.

### English
- **24-Hour Auto-Updater Verification Release:** Version-only bump with no functional changes to test automatic 24-hour background update discovery (`WorkManager`) and Wi-Fi pre-download from `v1.5.0`.

---

## [1.5.0] - 2026-12-12

### Deutsch
- **Optionale HÃ¶henbegrenzung der Alphabet-Welle:** Unter *Icons & Alphabet-Welle* kann die Welle nun optional auf einen prozentualen Bereich vom unteren Bildschirmrand nach oben (`40 % â€“ 100 %`, Standard bei Aktivierung `70 %`) begrenzt werden â€“ ideal fÃ¼r komfortable Einhand-Bedienung mit dem Daumen. StandardmÃ¤ÃŸig bleibt die klassische Vollbild-HÃ¶he aktiv und lÃ¤sst sich Ã¼ber den Schalter jederzeit sofort wiederherstellen.

### English
- **Optional Alphabet Wave Height Limit:** Under *Icons & Alphabet Wave*, the wave can now optionally be anchored to the bottom edge and limited to a custom percentage of screen height (`40% â€“ 100%`, default `70%` when enabled) for easier one-handed thumb reach. Classic full-screen height remains the default and can be restored anytime with a single toggle.

---

## [1.4.0] - 2026-12-12

### Deutsch
- **Unter-Apps / Pop-up-Ordner vollstÃ¤ndig entfernt:** Die Funktion fÃ¼r Unter-Apps bzw. Pop-up-Ordner wurde aus dem App-KontextmenÃ¼ (`AppPopupSheet`), dem Datenmodell (`AppItem`), der Persistenz, dem Startup-Cache und dem JSON-Backup entfernt. Ã„ltere Backups bleiben weiterhin kompatibel und lassen sich problemlos importieren.

### English
- **Removed Sub-Apps / Pop-Up Folders:** Completely removed the sub-apps / pop-up folders feature from the app context menu (`AppPopupSheet`), data model (`AppItem`), persistence, startup cache, and JSON backup. Older backup files remain compatible for import.

---

## [1.3.1] - 2026-12-12

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Ã„nderungen zur ÃœberprÃ¼fung des in `v1.3.0` eingefÃ¼hrten In-App-Auto-Updaters.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to verify the in-app auto-updater introduced in `v1.3.0`.

---

## [1.3.0] - 2026-12-12

### Deutsch
- **Integrierter Auto-Updater Ã¼ber GitHub Releases:** MinimalLauncher prÃ¼ft nun direkt Ã¼ber die Ã¶ffentlichen GitHub Releases (`fisch981/MinimalLauncher`, mit `ETag`-Caching ohne API-Limit-Verschwendung) einmal tÃ¤glich per `WorkManager` auf neue stabile Versionen.
- **Automatischer Vorabdownload im WLAN:** Im ungetakteten WLAN kann die neue Release-APK automatisch in den App-Cache vorgeladen werden, sodass der System-Installer beim Tippen sofort startet (`FileProvider`). Alte Cache-APKs werden nach der Aktualisierung automatisch bereinigt.
- **Monochrome Benachrichtigung & Homescreen-Hinweis:** VerfÃ¼gbare Updates werden optional Ã¼ber eine dezente System-Benachrichtigung sowie einen einzeiligen, pro Version ausblendbaren Homescreen-Hinweis gemeldet. Tippen Ã¶ffnet den neuen `UpdateDialog` mit Versionshinweisen und Fortschrittsanzeige.
- **Neuer Abschnitt â€žApp-Updatesâ€œ:** Unter *System, Sprache & Sicherung* stehen Statusanzeige, manuelle PrÃ¼fung (*Jetzt prÃ¼fen*) sowie die drei Schalter fÃ¼r tÃ¤gliche PrÃ¼fung, WLAN-Vorabdownload und Benachrichtigungen bereit.

### English
- **Built-in GitHub Releases Auto-Updater:** MinimalLauncher now checks `fisch981/MinimalLauncher` public GitHub Releases once daily via `WorkManager` (using `ETag` conditional requests) for new stable releases.
- **Automatic Wi-Fi Pre-Download:** On unmetered Wi-Fi, the new release APK can be pre-downloaded into the app cache so the Android system installer launches immediately via `FileProvider`. Stale cached APKs are cleaned up automatically after updating.
- **Monochrome Notification & Homescreen Hint:** Available updates are surfaced via an optional monochrome system notification and a subtle, per-version dismissible homescreen hint. Tapping opens `UpdateDialog` with release notes and download progress.
- **New "App Updates" Section:** Added status, manual check (*Check now*), and toggles for daily background checks, Wi-Fi pre-download, and notifications under *System, Language & Backup*.

---

## [1.2.4] - 2026-12-10

### Deutsch
- **Absturz bei langem DrÃ¼cken in der Suche behoben:** Beim langen DrÃ¼cken auf ausgeblendete (und sichtbare) Apps in den Suchergebnissen werden Suchfeld-Fokus und Tastatur (IME) nun sauber geschlossen, bevor das KontextmenÃ¼ (`AppPopupSheet`) geÃ¶ffnet wird. Zudem nutzt das Bottom-Sheet entkoppelte `WindowInsets.navigationBars`, rendert in `HomeScreen` korrekt Ã¼ber der Suche und lÃ¤dt App-Shortcuts sicher im Hintergrund (`Dispatchers.IO`).

### English
- **Fixed Crash on Long-Press in Search Results:** Long-pressing hidden (or visible) apps in search results now cleanly clears search focus and hides the soft keyboard (IME) before opening `AppPopupSheet`. The bottom sheet also decouples its `contentWindowInsets` from IME insets, renders above `SearchOverlay` in `HomeScreen`, and loads app shortcuts safely on `Dispatchers.IO`.

---

## [1.2.3] - 2026-12-02

### Deutsch
- **Keine Unter-App-Zahl (`+N`) mehr in der App-Liste:** Die Anzeige der Anzahl enthaltener Unter-Apps am rechten Rand von App-EintrÃ¤gen wurde entfernt; Pop-up-Ordner selbst bleiben im KontextmenÃ¼ vollstÃ¤ndig erhalten.

### English
- **Removed `+N` Sub-App Count Indicator:** Removed the sub-app count (`+N`) badge on the right edge of app list items while keeping pop-up folders fully intact in the context menu.

---

## [1.2.2] - 2026-12-01

### Deutsch
- **Deutlich bewussteres â€žNach oben wischenâ€œ:** Die AuslÃ¶seschwelle der Geste *Nach oben wischen* auf dem Homescreen wurde auf mindestens `180 dp` bzw. `22 %` der BildschirmhÃ¶he (bei strengerer vertikaler RichtungsprÃ¼fung `1.5Ã—`) angehoben, sodass die Geste nicht mehr versehentlich zu frÃ¼h auslÃ¶st.

### English
- **Deliberate Swipe-Up Gesture Threshold:** Raised the Home Screen swipe-up trigger distance to `max(180 dp, 22% of viewport height)` with stricter verticality (`1.5Ã—`) so accidental short upward swipes no longer trigger prematurely.

---

## [1.2.1] - 2026-12-01

### Deutsch
- **Automatische RÃ¼ckkehr auch in der Suche:** Der konfigurierbare InaktivitÃ¤ts-Timer (*Automatisch zu Favoriten zurÃ¼ck*) schlieÃŸt bei InaktivitÃ¤t nun auch die Suchansicht und kehrt auf die Favoriten zurÃ¼ck (jede Eingabe, BerÃ¼hrung oder Scrollbewegung setzt den Timer zurÃ¼ck).
- **LÃ¤ngerer Wischweg fÃ¼r â€žNach oben wischenâ€œ:** Die AuslÃ¶seschwelle der Geste *Nach oben wischen* auf dem Homescreen wurde von `64 dp` auf `112 dp` erhÃ¶ht, um versehentliches AuslÃ¶sen zu vermeiden.

### English
- **Auto-Return Extended to Search View:** The configurable inactivity timer (*Auto-return to Favorites*) now also closes the Search overlay and returns to Favorites when idle (resetting on any typing, touch, or scroll activity).
- **Longer Swipe-Up Gesture Threshold:** Increased the Home Screen swipe-up trigger distance from `64 dp` to `112 dp` to prevent accidental triggers.

---

## [1.2.0] - 2026-12-01

### Deutsch
- **Ausgeblendete Apps in der Suche finden & verwalten:** Die App-Suche findet ab sofort auch ausgeblendete Apps und markiert sie dezent mit einem monochromen *Ausgeblendet*-Hinweis. Ein langes DrÃ¼cken auf ein Suchergebnis Ã¶ffnet das normale KontextmenÃ¼ (inkl. *App wieder einblenden*).
- **Automatische RÃ¼ckkehr aus der App-Liste zu den Favoriten:** Unter *Einstellungen â†’ Homescreen & Apps* lÃ¤sst sich Ã¼ber *Automatisch zu Favoriten zurÃ¼ck* eine InaktivitÃ¤tszeit (`5â€“120 s` oder `Aus`, Standard: `15 s`) festlegen, nach der der Launcher aus der App-Liste selbststÃ¤ndig auf den Favoriten-Homescreen zurÃ¼ckwechselt.

### English
- **Search & Manage Hidden Apps:** App search now also includes hidden apps with a subtle monochrome *Hidden* badge. Long-pressing any search result opens the standard context menu (with *Unhide app* for hidden apps).
- **Configurable Auto-Return from App List to Favorites:** Added an *Auto-return to Favorites* slider under *Settings â†’ Home Screen & Apps* (`5â€“120 s` or `Off`, default `15 s`) that automatically returns from the app list to Favorites after inactivity.

---

## [1.1.12] - 2026-11-30

### Deutsch
- **Touch-Bereich der Alphabet-Welle bis an den Bildschirmrand erweitert:** Der `10 dp` breite inaktive Streifen zwischen linkem/rechtem Bildschirmrand und der jeweiligen Alphabet-Welle ist entfernt (`WaveScroller`-Touch-Breite von `52 dp` auf `62 dp` bis zum Rand `0 dp` erweitert), ohne die sichtbare Position der Buchstaben oder Blase zu verÃ¤ndern.

### English
- **Extended WaveScroller Touch Target to Screen Edges:** Removed the `10 dp` inactive gap between the left/right screen edges and the alphabet wave (widened `WaveScroller` touch area from `52 dp` to `62 dp` starting at `0 dp`), while keeping the visual letter and bubble positions unchanged.

---

## [1.1.11] - 2026-11-30

### Deutsch
- **FlÃ¼ssiges Ausweichen bei der linken Welle (deaktivierbar):** Beim BerÃ¼hren und Loslassen der linken Alphabet-Welle rÃ¼ckt die App-Liste jetzt per GPU-`graphicsLayer` und Frame-gesteuerter kubischer Ease-Out-Animation (`220 ms`, unabhÃ¤ngig von System-Animationen) weich nach rechts und zurÃ¼ck nach links. Ãœber den neuen Schalter *FlÃ¼ssiges Ausweichen (linke Welle)* unter *Einstellungen â†’ Icons & Alphabet-Welle* jederzeit deaktivierbar (inkl. JSON-Backup/Restore).

### English
- **Smooth Toggleable Horizontal Shift for Left Alphabet Wave:** Touching and releasing the left alphabet wave now smoothly glides the app list right and back left via GPU `graphicsLayer` using the same frame-driven cubic ease-out loop (`220 ms`, independent of system animator scale). Toggleable via *Smooth list shift (left wave)* under *Settings â†’ Icons & Alphabet Wave* (including JSON backup/restore).

---

## [1.1.10] - 2026-11-29

### Deutsch
- **FlÃ¼ssiges Wellen-Scrollen deaktivierbar:** Unter *Einstellungen â†’ Icons & Alphabet-Welle* lÃ¤sst sich *FlÃ¼ssiges Wellen-Scrollen* jetzt bei Bedarf ein- oder ausschalten (inkl. JSON-Backup/Restore).

### English
- **Toggleable Smooth Wave Scrolling:** Added a *Smooth wave scrolling* toggle under *Settings â†’ Icons & Alphabet Wave* to enable or disable animated letter-to-letter gliding (including JSON backup/restore).

---

## [1.1.9] - 2026-11-29

### Deutsch
- **UnabhÃ¤ngige, Frame-gesteuerte Scroll-Animation auf der Welle:** Compose-eigene Scroll-Animationen (`animateScrollToItem` / `animateScrollBy`) werden von Android auf `0 ms` verkÃ¼rzt, sobald die System-Animationsdauer deaktiviert oder reduziert ist. Die Buchstaben-Scroll-Animation nutzt jetzt direkt `withFrameNanos` + `SystemClock.uptimeMillis()` und gleitet dadurch auf jedem GerÃ¤t sichtbar weich.

### English
- **System-Animator-Independent Smooth Wave Scrolling:** Compose's built-in `animateScrollToItem` / `animateScrollBy` collapse to `0 ms` when Android's system animator duration scale is disabled or reduced. Letter transitions now run on a direct `withFrameNanos` + `SystemClock.uptimeMillis()` `scrollBy` loop so smooth gliding works on every device.

---

## [1.1.8] - 2026-11-29

### Deutsch
- **Sichtbar flÃ¼ssiges Scrollen bei Buchstabenwechsel auf der Welle:** `LazyListState.animateScrollToItem` springt in Jetpack Compose bei negativen Zentrier-Offsets intern sofort; daher wurde auf eine explizite pixelbasierte `animateScrollBy`-Animation (`220â€“240 ms`, `FastOutSlowInEasing`) umgestellt, sodass die App-Liste beim Wechsel zwischen Buchstaben wirklich weich gleitet.

### English
- **Visibly Smooth Letter-to-Letter Wave Scrolling:** Replaced `LazyListState.animateScrollToItem` (which snaps immediately when given a negative centering offset) with an explicit pixel-based `animateScrollBy` animation (`220â€“240 ms`, `FastOutSlowInEasing`) so the app list visibly glides between letters on the alphabet wave.

---

## [1.1.7] - 2026-11-29

### Deutsch
- **FlÃ¼ssiges Scrollen beim Buchstabenwechsel auf der Welle:** Beim Wechseln zwischen Buchstaben auf der Alphabet-Welle gleitet die App-Liste nun weich per `animateScrollToItem` zum Zielbereich (mit sofortigem Abbruch laufender Animationen bei schnellem Wischen), statt hart zu springen.

### English
- **Smooth Animated Scrolling Between Alphabet Wave Letters:** Switching between letters on the alphabet wave now smoothly animates the app list (`animateScrollToItem`, cancelling in-flight scrolls on fast scrubbing) instead of jumping abruptly.

---

## [1.1.6] - 2026-11-26

### Deutsch
- **ZeilenumbrÃ¼che in Buttons & Auswahlfeldern behoben:** Im Dialog *App umbenennen* nutzt der Dialog nun komfortable Breite mit einzeiligen Aktionen (`ZurÃ¼cksetzen`, `Abbrechen`, `Speichern`), sodass der *Speichern*-Button nicht mehr umbricht. Zudem sind auch der Standard-Launcher-Button, die Position-/Sprach-Auswahlfelder, die Statistik-ZÃ¤hler sowie die Buttons im Icon-Picker und Favoriten-Dialog einzeilig abgesichert.

### English
- **Fixed Button & Selector Text Wrapping:** Updated `RenameAppDialog` with `usePlatformDefaultWidth = false`, comfortable horizontal margins, and single-line action labels (`Reset`, `Cancel`, `Save`) so *Save* never wraps mid-word. Also hardened the default launcher button, wave-position and language selector chips, usage-stats counters, and action buttons in `IconPickerDialog` and `FavoritesSelectionDialog` against unintended wrapping.

---

## [1.1.5] - 2026-11-25

### Deutsch
- **Vertikales Zucken beim Entsperren & App-Wechsel behoben:** Die Root-FlÃ¤che nutzt jetzt stabile `*IgnoringVisibility`-Insets (`WindowInsets.navigationBarsIgnoringVisibility` bei ausgeblendeter Statusleiste bzw. `WindowInsets.systemBarsIgnoringVisibility` sonst), sodass temporÃ¤re Sichtbarkeitswechsel von Status- oder Navigationsleiste (z. B. beim Entsperren vom Sperrbildschirm oder beim ZurÃ¼ckkehren aus Apps) keinen Layout-Versatz mehr auslÃ¶sen. Zudem wird `applyStatusBarVisibility` bereits in `onResume` angewendet und redundantes `scrollToItem(0)` Ã¼bersprungen.

### English
- **Fixed Vertical Lockscreen & App-Return Layout Twitch:** Root `Surface` now uses stable `*IgnoringVisibility` insets (`WindowInsets.navigationBarsIgnoringVisibility` when status bar is hidden, `WindowInsets.systemBarsIgnoringVisibility` otherwise) so transient bar-visibility transitions on lockscreen unlock or app return never shift the vertically centered Home Screen. Also applies `applyStatusBarVisibility` immediately in `onResume` and skips redundant `scrollToItem(0)` calls.

---

## [1.1.4] - 2026-11-25

### Deutsch
- **Zucken beim Entsperren aus dem Sperrbildschirm behoben:** `HeaderWidget`, `LauncherNotificationService`, `MediaSessionHelper` und `AppRepository` pausieren im Hintergrund nicht mehr Ã¼ber `onStop`/`ON_STOP`, sodass Uhrzeit, Akku, Lade-Blitz, Benachrichtigungen und Media-Widget beim Entsperren bereits aktuell sind und das Layout nicht mehr kurz springt. Die Ã¼brigen Energiespar-Optimierungen (selektive Broadcast-Auswertung, Debouncing, `StartupCache`-SignaturprÃ¼fung, GPU-`WaveScroller`-Fade, Bitmap-Caching) bleiben vollstÃ¤ndig erhalten.
- **Standby-/Entsperr-Einblenden entfernt:** Das in `v1.1.3` testweise eingefÃ¼hrte Einblenden nach dem Entsperren sowie die zugehÃ¶rige Einstellung wurden wieder entfernt.

### English
- **Fixed Lockscreen-Return Layout Twitch:** Removed `onStop`/`ON_STOP` listener freezing in `HeaderWidget`, `LauncherNotificationService`, `MediaSessionHelper`, and `AppRepository` so header, notifications, and media state stay current before unlock and never cause a post-unlock jump. All twitch-free power optimizations (selective broadcast handling, debouncing, `StartupCache` signature gating, GPU `WaveScroller` fade, bitmap caching) remain active.
- **Removed Wake/Unlock Fade-In:** Removed the experimental wake/unlock fade-in animation and its settings introduced in `v1.1.3`.

---

## [1.1.3] - 2026-11-25

### Deutsch
- **Sanftes Einblenden nach Standby & Sperrbildschirm:** Beim Entsperren bzw. Aufwecken des Smartphones blendet sich der Homescreen per GPU-Animation (`graphicsLayer`) weich aus reinem Schwarz ein.
- **Deaktivierbar & in der Dauer einstellbar:** Unter *Einstellungen â†’ Homescreen & Apps* lÃ¤sst sich *Sanftes Einblenden* ein-/ausschalten und die Einblend-Dauer stufenlos zwischen `200 ms` und `2000 ms` (Standard: `500 ms`) anpassen (inkl. JSON-Backup/Restore).

### English
- **Smooth Wake & Unlock Fade-In:** Smoothly fades in the home screen from pure black via GPU `graphicsLayer` when waking or unlocking the device.
- **Toggleable & Adjustable Duration:** Under *Settings â†’ Home Screen & Apps*, *Smooth fade-in* can be toggled on/off and its duration adjusted from `200 ms` to `2000 ms` (default: `500 ms`), including JSON backup/restore support.

---

## [1.1.2] - 2026-11-25

### Deutsch
- **Monochromes Lade-Symbol im Header:** Solange das GerÃ¤t lÃ¤dt, erscheint direkt hinter der Akku-Prozentanzeige ein dezentes weiÃŸes Blitz-Symbol (`Icons.Filled.Bolt`) im einheitlichen WeiÃŸ-auf-Schwarz-Design.
- **Akku- & Energie-Optimierung (ohne Funktions- oder Anzeige-EinschrÃ¤nkung):**
  - **Lifecycle-gebundene Header-Broadcasts:** Uhrzeit-, Datums-, Akku- und Wecker-EmpfÃ¤nger (`HeaderWidget`) sind nur noch aktiv, solange der Launcher sichtbar ist (`ON_START`â€“`ON_STOP`), verarbeiten Events selektiv (Akku-Updates aktualisieren nur noch den Akkustand) und verwenden `SimpleDateFormat`-Instanzen wieder.
  - **Foreground-Gating & Debouncing fÃ¼r Benachrichtigungen:** Im Hintergrund oder bei ausgeschaltetem Display fÃ¼hrt `LauncherNotificationService` keine Binder-IPCs oder Ranking-Scans mehr aus, sondern merkt sich Ã„nderungen leichtgewichtig und synchronisiert sofort beim RÃ¼ckkehren auf den Homescreen; im Vordergrund werden Bursts mit 120 ms gebÃ¼ndelt.
  - **MediaSession-Listener an Lifecycle & Einstellung gekoppelt:** Der Media-Listener pausiert automatisch im Hintergrund (`onStop`) sowie bei deaktiviertem Media-Widget (`showMedia = false`).
  - **Startup-Cache ohne unnÃ¶tige Flash-SchreibvorgÃ¤nge:** `StartupCache.saveSnapshot` wird nur noch ausgefÃ¼hrt, wenn sich Favoriten, Ordner-Icons oder verfÃ¼gbare Buchstaben wirklich geÃ¤ndert haben (nicht mehr bei jedem normalen App-Start).
  - **Debounced App-Updates:** Hintergrund-PaketÃ¤nderungen (z. B. Play-Store-Updates) werden auf den nÃ¤chsten Vordergrund-Aufruf verschoben und per 400 ms Debounce gebÃ¼ndelt.
  - **GPU-effizientes WaveScroller-Fading & Bitmap-Caching:** Das 1,8-s-Ausblenden der Buchstabenleiste lÃ¤uft Ã¼ber `graphicsLayer` ohne 120-Hz-Text-Rekomposition (und wird bei 100 % Deckkraft komplett Ã¼bersprungen); App-Icons werden in `AppListItem` per `remember(app.icon)` gecacht.

### English
- **Monochrome Charging Indicator in Header:** Displays a subtle white lightning bolt (`Icons.Filled.Bolt`) directly after the battery percentage while charging, matching the strict monochrome design.
- **Battery & Power Efficiency Optimizations (Zero Functional or Visual Trade-offs):**
  - **Lifecycle-Bound Selective Header Broadcasts:** `HeaderWidget` receivers now register only while the launcher is visible (`ON_START`â€“`ON_STOP`), handle battery and alarm broadcasts selectively without redundant date/alarm work, and reuse `SimpleDateFormat` instances.
  - **Foreground-Gated & Debounced Notification Sync:** While the launcher is in the background or the screen is off, `LauncherNotificationService` skips Binder IPC scans and records a lightweight pending flag, syncing immediately on return; foreground bursts are debounced (120 ms).
  - **Lifecycle- & Setting-Aware MediaSession Listener:** `MediaSessionHelper` automatically stops listening in `onStop` and whenever the media widget is disabled (`showMedia = false`).
  - **Signature-Gated StartupCache Writes:** `StartupCache.saveSnapshot` now only runs when favorites, folder icons, or available letters actually change rather than re-encoding PNGs on every app launch.
  - **Debounced Background App Refreshes:** Package add/change/remove callbacks during background Play Store updates are deferred until foreground return and debounced (400 ms).
  - **GPU-Only WaveScroller Fade & Bitmap Caching:** `WaveScroller` idle fading uses `graphicsLayer` alpha without 120 Hz text recomposition (and skips the animation loop at 100% idle opacity), and `AppListItem` caches `asImageBitmap()` per icon instance.

---

## [1.1.1] - 2026-11-24

### Deutsch
- **Einheitliche Header-Darstellung fÃ¼r Datum, Akku & Wecker:** Die Prozentanzeige des Akkus sowie die Trennpunkte (`â€¢`) und Wecker-Uhrzeit im Header verwenden jetzt exakt dieselbe SchriftgrÃ¶ÃŸe und Helligkeit (`GrayLight`) wie das Datum, sodass nichts mehr blasser oder dÃ¼nner wirkt.

### English
- **Consistent Header Styling for Date, Battery & Alarm:** Aligned battery percentage, separator dots (`â€¢`), and next-alarm time in the header to the exact same font size and brightness (`GrayLight`) as the date so the battery indicator no longer appears dimmer or thinner.

---

## [1.1.0] - 2026-11-24

### Deutsch
- **Akku-Optimierung im Header (Event-gesteuert statt 1-Sekunden-Schleife):** Uhrzeit, Datum, Akkustand und Wecker-Anzeige reagieren jetzt ausschlieÃŸlich auf System-Events (`ACTION_TIME_TICK`, `ACTION_BATTERY_CHANGED`, `ACTION_NEXT_ALARM_CLOCK_CHANGED`, `ON_RESUME`) â€“ 60Ã— weniger Hintergrund-Wakeups bei vollem Funktionsumfang.
- **NÃ¤chster aktiver Wecker im strengen WeiÃŸ-auf-Schwarz-Design:** Neben Datum und Akku wird optional der nÃ¤chste gestellte System-Wecker mit rein monochromem Vektor-Symbol (ohne farbige Emojis) angezeigt und lÃ¤sst sich direkt antippen (konfigurierbar unter *Header & Widgets*).
- **Dezenter ZÃ¤hler fÃ¼r aktive Benachrichtigungen:** Hat eine App mehrere aktive Benachrichtigungen, wird dezent ein monochromer ZÃ¤hler (`Â· N`) angezeigt â€“ ohne DoppelzÃ¤hlung von Gruppen-Zusammenfassungen und abschaltbar unter *Benachrichtigungen*.
- **Konfigurierbare Homescreen-Gesten (inkl. *â€žKeine Aktionâ€œ*):** Unter *Homescreen & Apps* lassen sich *Nach unten wischen*, *Nach oben wischen* und *Doppeltipp auf freien Bereich* individuell belegen (*Keine Aktion*, *Benachrichtigungen*, *Suche*, *Alle Apps*).
- **R8 Code- & Resource-Shrinking aktiviert:** Deutlich kompaktere Release-APK und schnellerer App-Start bei vollstÃ¤ndiger Erhaltung sÃ¤mtlicher Funktionen, Icon-Packs, Nova-Imports und Einstellungen.

### English
- **Event-Driven Header Battery Optimization:** Replaced the 1-second header polling loop with system broadcast listeners (`ACTION_TIME_TICK`, `ACTION_BATTERY_CHANGED`, `ACTION_NEXT_ALARM_CLOCK_CHANGED`) and `ON_RESUME` refresh, cutting idle wakeups by 60Ã— with zero loss of responsiveness.
- **Strict Monochrome Next Active Alarm Indicator:** Optionally shows the next scheduled system alarm (`AlarmManager`) in the header using a crisp monochrome white-on-black vector icon (no color emojis) that opens alarms when tapped, configurable under *Header & Widgets*.
- **Subtle Active Notification Counter:** Displays a monochrome count (`Â· N`) when an app has multiple active notifications, excluding redundant synthetic group summaries and toggleable under *Notifications*.
- **Configurable Home Screen Gestures (Including *â€œNo actionâ€�*):** Added gesture selectors under *Home Screen & Apps* for *Swipe down*, *Swipe up*, and *Double-tap on empty space* (*No action*, *Notifications*, *Search*, *All apps*).
- **R8 Code & Resource Shrinking:** Enabled safe R8 minification and resource shrinking for release builds to significantly reduce APK size and speed up startup while preserving 100% of launcher features.

---

## [1.0.39] - 2026-11-24

### Deutsch
- **Einheitliche Schriftart fÃ¼r Suche, Favoriten, Einstellungen & Dialoge:** Die gewÃ¤hlte App-Schriftart (z. B. *DÃ¼nn*, *Serif* oder *Monospace*) wird nun auch auf die Aktionen am Ende des App-Drawers (*Suche*, *Favoriten bearbeiten*, *Launcher-Einstellungen*), den *Suche*-Button auf dem Homescreen, das Such-Overlay (Eingabefeld & Ergebnisliste), die Favoriten-Auswahl sowie das App-Pop-up-MenÃ¼ angewendet. Zudem Ã¼bernimmt der Medienplayer im Header die gewÃ¤hlte Uhrzeit-/Datums-Schriftart.

### English
- **Consistent Font Family Across Search, Favorites, Settings Actions & Dialogs:** The selected app font family (e.g., *Thin*, *Serif*, or *Monospace*) is now also applied to the App Drawer footer actions (*Search*, *Edit favorites*, *Launcher settings*), the bottom Home Screen *Search* action, the Search Overlay input/placeholder/settings result, `FavoritesSelectionDialog`, and `AppPopupSheet`. The Header media player now also uses the Clock & Date font family.

---

## [1.0.38] - 2026-11-24

### Deutsch
- **Einstellungen komplett in 7 Ã¼bersichtliche Kategorien unterteilt:** Die Hauptseite der Launcher-Einstellungen dient nun als aufgerÃ¤umtes AuswahlmenÃ¼. Jede Kategorie Ã¶ffnet auf einer eigenen Unterseite:
  - *Homescreen & Apps* (Favoriten, zuletzt benutzte Apps, ausgeblendete Apps, Schnellaktionen unten, Haltezeit)
  - *Header & Widgets* (Uhrzeit, Datum, Akku, Medienplayer, Statusleiste ausblenden)
  - *Benachrichtigungen* (Apps mit Benachrichtigungen, Vorschautexte, System-Benachrichtigungszugriff)
  - *Schriftarten & GrÃ¶ÃŸen* (eigene Unterseite mit fixierter Live-Vorschau)
  - *Icons & Alphabet-Welle* (App-Icons, Lines Icon-Pack, Wellen-Position, Ruhe-Helligkeit)
  - *Nutzungsstatistik* (Wellen-Statistik & meistgenutzte Apps)
  - *System, Sprache & Sicherung* (Standard-Launcher, Sprache, `.json`-Backup & Nova-Import)

### English
- **Reorganized Settings into 7 Dedicated Category Subpages:** The main Settings page is now a clean category hub where each topic opens on its own full-screen subpage:
  - *Home Screen & Apps* (favorites, recents, hidden apps, bottom action bar, long-press delay)
  - *Header & Widgets* (clock, date, battery, media player, hide system status bar)
  - *Notifications* (active notification apps list, text previews, system notification access)
  - *Fonts & Sizes* (dedicated subpage with pinned Live Preview card)
  - *Icons & Alphabet Wave* (app icons toggle, Lines icon pack reload, wave position, idle letter brightness)
  - *Usage Statistics* (wave side analytics & top launched apps)
  - *System, Language & Backup* (default launcher role, language selector, `.json` backup/restore & Nova import)

---

## [1.0.37] - 2026-11-24

### Deutsch
- **Kein App-MenÃ¼ mehr beim Wischen:** Horizontales Wischen Ã¼ber App-EintrÃ¤ge Ã¶ffnet den Eigenschaften-Dialog nicht mehr â€“ dieser wird ab sofort ausschlieÃŸlich durch GedrÃ¼ckthalten geÃ¶ffnet. (Bei EintrÃ¤gen mit aktiver Benachrichtigung verwirft das Wischen weiterhin nur die Benachrichtigung.)
- **Einstellbare Haltezeit:** In den *Launcher-Einstellungen â†’ Homescreen & Apps* lÃ¤sst sich nun per Schieberegler festlegen, wie lange ein App-Eintrag gedrÃ¼ckt gehalten werden muss (`250 ms` bis `2000 ms`, Standard `500 ms`; inklusive Sicherung im `.json`-Backup).

### English
- **No App Menu on Horizontal Swipe:** Swiping across app entries never opens the properties pop-up menu anymore â€” it now opens strictly on long-press. (Swiping left or right on entries with active notifications continues to dismiss the notification banner only.)
- **Configurable Long-Press Duration:** Added a hold-duration slider (`250 ms` to `2000 ms`, default `500 ms`) under *Launcher Settings â†’ Home Screen & Apps*, persisted in DataStore and included in `.json` backups.

---

## [1.0.36] - 2026-11-24

### Deutsch
- **Direkte Benachrichtigungs-Aktionen (z. B. *â€žWeckruf lÃ¶schenâ€œ*):** Echte One-Tap-Aktionen aktiver Benachrichtigungen (wie *â€žWeckruf lÃ¶schenâ€œ*, *â€žAls gelesen markierenâ€œ*, *â€žLÃ¶schenâ€œ* oder *â€žArchivierenâ€œ*) werden nun als dezente monochrome Text-Chips direkt unter der Benachrichtigungsvorschau (sowie im App-Pop-up-MenÃ¼) angezeigt.
- **Saubere Trennung von Wischgeste & Aktion:** Durch Tippen auf einen Aktions-Chip wird das System-`PendingIntent` der jeweiligen App ausgefÃ¼hrt (so wird ein Wecker fÃ¼r diesen Tag wirklich deaktiviert); Wischen nach links oder rechts verwirft weiterhin nur das Benachrichtigungsbanner. Antwort-Aktionen (`RemoteInput`) werden bewusst ausgefiltert.

### English
- **Inline One-Tap Notification Actions (e.g., *â€œDismiss alarmâ€�*):** Non-reply Android notification actions (such as Clockâ€™s *â€œDismiss alarmâ€�*, *â€œMark as readâ€�*, *â€œDeleteâ€�*, or *â€œArchiveâ€�*) are now shown as subtle monochrome hairline chips directly underneath notification previews (and inside the app pop-up sheet).
- **Clear Separation from Swipe Dismiss:** Tapping an action chip invokes the appâ€™s actual action `PendingIntent` (so an upcoming alarm is genuinely skipped/dismissed), while swiping left or right continues to dismiss only the notification banner. Inline reply actions (`RemoteInput`) are excluded.

---

## [1.0.35] - 2026-11-24

### Deutsch
- **Benachrichtigungen auch fÃ¼r ausgeblendete & System-Apps anzeigen:** Aktive Benachrichtigungen von ausgeblendeten Apps (z. B. *Uhr â€“ Anstehender Weckruf*) sowie von Paketen ohne direktes App-Drawer-Icon werden nun zwischen Datum und Favoriten angezeigt, lassen sich per Tap direkt Ã¶ffnen und per Wischgeste nach links oder rechts lÃ¶schen. Im App-Drawer bleiben ausgeblendete Apps weiterhin verborgen.
- **Vorrang fÃ¼r `CATEGORY_ALARM`:** Wecker-Benachrichtigungen werden auch dann erfasst, wenn der Hersteller-Wecker sie als Vordergrunddienst (`FLAG_FOREGROUND_SERVICE`) oder mit niedriger PrioritÃ¤t (`IMPORTANCE_MIN`) postet.

### English
- **Show Notifications for Hidden & Non-Launcher Apps:** Active notifications belonging to hidden apps (e.g., *Clock â€“ Upcoming alarm*) or packages without a launcher activity now appear cleanly between the date and Favorites, launch when tapped, and dismiss when swiped left or right, while remaining hidden in the Aâ€“Z app drawer.
- **Priority Handling for `CATEGORY_ALARM`:** Alarm notifications are always tracked even when posted with `FLAG_FOREGROUND_SERVICE` or `IMPORTANCE_MIN`.

---

## [1.0.34] - 2026-11-24

### Deutsch
- **Anstehende Wecker & verwerfbare laufende Benachrichtigungen unterstÃ¼tzt:** Benachrichtigungen wie *â€žUhr â€“ Anstehender Weckrufâ€œ* (`CATEGORY_ALARM`) sowie ab Android 14 vom Nutzer wegwischbare App-Benachrichtigungen ohne `FLAG_FOREGROUND_SERVICE` / `FLAG_NO_CLEAR` erscheinen nun in der Launcher-Benachrichtigungsliste und werden beim Wischen nach links oder rechts direkt in der Systemleiste gelÃ¶scht.
- **Geister-Filter bleibt streng:** Mediensteuerungen (`MediaStyle` / `EXTRA_MEDIA_SESSION`), laufende Vordergrunddienste (VPN, Sync usw.), niedrig priorisierte Stumm-Meldungen und reine System-Hinweise werden weiterhin herausgefiltert.

### English
- **Upcoming Alarms & Android 14+ Dismissible Ongoing Notifications Supported:** Actionable ongoing app notifications such as Clockâ€™s *â€œUpcoming alarmâ€�* (`CATEGORY_ALARM`) and Android 14+ user-dismissible ongoing app notifications (without `FLAG_FOREGROUND_SERVICE` or `FLAG_NO_CLEAR`) now show up in MinimalLauncher and can be swiped left or right to dismiss them from the system shade.
- **Strict Ghost Filtering Preserved:** Media playback resumption controls (`MediaStyle` / `EXTRA_MEDIA_SESSION`), persistent foreground services, `IMPORTANCE_MIN` items, and Android/SystemUI ongoing chrome remain excluded.

---

## [1.0.33] - 2026-11-23

### Deutsch
- **â€žGeisterâ€œ- & Medien-Benachrichtigungen behoben:** Android-Mediensteuerungen (`MediaStyle`, `CATEGORY_TRANSPORT`, `EXTRA_MEDIA_SESSION` wie z. B. Podcast- oder Musik-Player nach dem Wegwischen aus der Systemleiste) sowie nicht-lÃ¶schbare Service-Benachrichtigungen (`FLAG_NO_CLEAR` / `isClearable == false`) werden in der Launcher-Benachrichtigungsliste herausgefiltert, da Medien bereits direkt im Header gesteuert werden.
- **ZuverlÃ¤ssiges Synchronisieren & Verwerfen:** Beim ZurÃ¼ckkehren zum Launcher wird der `NotificationListenerService` aktiv abgeglichen (bzw. per `requestRebind` neu verbunden), und per Wischgeste verworfene Benachrichtigungen verschwinden sofort auch lokal, selbst wenn das System eine Entfernung verzÃ¶gert.

### English
- **Filtered Ghost Media & Non-Clearable Notifications:** Excluded Android `MediaStyle` / `CATEGORY_TRANSPORT` / `EXTRA_MEDIA_SESSION` media-resumption controls (such as podcast or music players lingering after shade dismissal) as well as non-clearable service notifications (`FLAG_NO_CLEAR` / `!isClearable`), since media controls already live in the header widget.
- **Reliable Resume Sync & Immediate Dismissal:** Returning to the launcher now re-syncs active notifications (or calls `requestRebind` if unbound), and any displayed notification row can be swiped left or right with immediate local suppression until superseded by a newer notification.

---

## [1.0.32] - 2026-11-23

### Deutsch
- **Benachrichtigungen per Wischgeste lÃ¶schen:** Bei Apps mit aktiven Benachrichtigungen (sowohl in der Benachrichtigungsliste als auch in Favoriten, â€žZuletzt benutztâ€œ und im App-Drawer) kÃ¶nnen die zugehÃ¶rigen Benachrichtigungen nun einfach durch Wischen nach links oder rechts verworfen werden â€“ inklusive dezentem `NotificationsOff`-Indikator und haptischem Feedback.
- **Saubere Gruppensortierung:** Aktuelle Einzelbenachrichtigungen werden vor Gruppen-Zusammenfassungen angezeigt, sodass gelÃ¶schte Konversationen vollstÃ¤ndig verschwinden und die Vorschau immer die neueste Meldung zeigt. Bei Apps ohne lÃ¶schbare Benachrichtigung bleibt â€žWisch nach rechts = App-MenÃ¼â€œ wie gewohnt erhalten.

### English
- **Swipe Left or Right to Dismiss Notifications:** Swiping left or right on any app entry displaying an active notification (in the active-notifications list as well as Favorites, Recently Used, and the App Drawer) now dismisses that app's clearable notifications, complete with a subtle `NotificationsOff` reveal icon and haptic feedback.
- **Smart Group Ordering & Fallback Preservation:** Individual newest notifications rank ahead of group summaries, grouped notifications are cleared completely from the system shade, and apps without clearable notifications preserve swipe-right to open the app menu.

---

## [1.0.31] - 2026-11-23

### Deutsch
- **AusgewÃ¤hlte Buchstaben in der Bildschirmmitte zentriert:** Beim WÃ¤hlen oder Ziehen eines Buchstabens auf der linken oder rechten Buchstabenwelle erscheinen der Abschnitts-Header und die zugehÃ¶rigen Apps nun vertikal zentriert in der Bildschirmmitte statt am oberen Rand.
- **Saubere Zentrierung von `A` bis `Z`/`#`:** Dynamische AbstÃ¤nde am Anfang und Ende der App-Liste sowie eine nahtlose Ãœbergangs-Positionierung beim Wechsel vom Homescreen in den App-Drawer sorgen dafÃ¼r, dass auch der erste und letzte Buchstabe mittig im Blickfeld liegen.

### English
- **Vertically Centered Wave-Selected Letter Sections:** Selecting or scrubbing any letter on the left or right alphabet wave now positions that letter's section header and app entries in the vertical middle of the screen rather than at the top edge.
- **Clean Edge-Letter & Transition Handling (`A` to `Z`/`#`):** Viewport-proportional top and bottom list spacers plus deferred first-frame drawer scrolling ensure the very first letter (`A`), trailing letters (`Z`/`#`), and the initial Home-to-Drawer switch all land comfortably centered.

---

## [1.0.30] - 2026-11-23

### Deutsch
- **Nutzungsstatistik als eigene Unterseite (`UsageStatsSubScreen`):** Die Wellen-Statistik (Links/Rechts), die meistgenutzten Apps inkl. `+ Favorit`-SchaltflÃ¤che und â€žStatistik zurÃ¼cksetzenâ€œ liegen nun Ã¼bersichtlich auf einer eigenen Unterseite.
- **Einstellungen sinnvoll neu strukturiert:** Die Hauptseite ist klar nach Themen geordnet (*Standard-App*, *Homescreen & Apps*, *Header & Benachrichtigungen*, *Erscheinungsbild & Wave Scroller*, *Statistik & Sprache*, *Sicherung & Import*).

### English
- **Dedicated Usage Statistics Subpage (`UsageStatsSubScreen`):** Moved wave side usage analytics, top launched apps with `+ Favorite` toggles, and â€œReset statisticsâ€� to their own full-screen subpage.
- **Reorganized Main Settings Screen:** Grouped main Settings logically by category (*Default App*, *Home Screen & Apps*, *Header & Notifications*, *Appearance & Wave Scroller*, *Statistics & Language*, *Backup & Import*).

---

## [1.0.29] - 2026-11-23

### Deutsch
- **Apps mit aktiven Benachrichtigungen auf dem Homescreen:**
  - Zeigt Nicht-Favoriten-Apps mit aktiven Benachrichtigungen dynamisch zwischen Datum/Header und der Favoritenliste (sortiert nach neuester Benachrichtigung inkl. direktem App-Start, Benachrichtigungstext/Punkt und Pop-up-MenÃ¼, getrennt durch eine dezente Linie).
  - Besonders praktisch bei ausgeblendeter System-Statusleiste; in den Einstellungen unter *â€žWidgets & Benachrichtigungen â†’ Apps mit Benachrichtigungen anzeigenâ€œ* deaktivierbar und im `.json`-Backup (`showNotificationApps`) gespeichert.

### English
- **Active Notification Apps on Home Screen:**
  - Dynamically lists non-favorite apps with active notifications between the date/header and Favorites (sorted by newest notification with direct launch, notification preview/dot, and pop-up actions, separated by a subtle divider).
  - Especially useful when the system status bar is hidden; toggleable via Settings â†’ *â€œWidgets & Notifications â†’ Show apps with notificationsâ€�* and persisted in `.json` backups (`showNotificationApps`).

---

## [1.0.28] - 2026-11-23

### Deutsch
- **Einstellbarer Zeilenabstand fÃ¼r App-Listen:**
  - Neuer Schieberegler *â€žZeilenabstandâ€œ* (`2`â€“`18 dp`, Standard: `8 dp`) unter â€žEinstellungen â†’ Schriftarten & GrÃ¶ÃŸenâ€œ (`TypographySubScreen`) inkl. zwei-zeiliger Live-Vorschau in der fixierten Vorschaukarte.
  - Wirkt direkt in Favoriten, â€žZuletzt benutztâ€œ, App-Drawer sowie Suche und wird im `.json`-Backup (`appRowSpacingDp`) mitgesichert.

### English
- **Adjustable App List Line Spacing:**
  - Added a *â€œLine spacingâ€�* slider (`2`â€“`18 dp`, default: `8 dp`) under Settings â†’ â€œFonts & sizesâ€� (`TypographySubScreen`) with a two-row live preview in the pinned preview card.
  - Applies across Favorites, Recently used, App Drawer, and Search, and is persisted in `.json` backups (`appRowSpacingDp`).

---

## [1.0.27] - 2026-11-23

### Deutsch
- **Fixierte Schriftarten-Vorschau:** Der Vorschau-Bereich in â€žSchriftarten & GrÃ¶ÃŸenâ€œ (`TypographySubScreen`) bleibt nun fest am oberen Rand unter der Titelleiste stehen, wÃ¤hrend die Einstellungen darunter gescrollt werden kÃ¶nnen.

### English
- **Pinned Font Live Preview:** Fixed the live preview card at the top of Settings â†’ â€œFonts & sizesâ€� (`TypographySubScreen`) so it remains visible while scrolling through the controls below.

---

## [1.0.26] - 2026-11-23

### Deutsch
- **Schriftarten & SchriftgrÃ¶ÃŸen auf eigener Unterseite (`TypographySubScreen`):**
  - Neuer MenÃ¼punkt *â€žSchriftarten & GrÃ¶ÃŸenâ€œ* in den Einstellungen (unter â€žErscheinungsbild & Wave Scrollerâ€œ) mit Live-Vorschau.
  - Separate Auswahl der Schriftart (`Standard`, `Schmal`, `DÃ¼nn`, `Serif`, `Monospace`, `Handschrift`) fÃ¼r **App-Namen**, **Uhrzeit & Datum** sowie die **Buchstaben der Alphabet-Welle** (`LauncherFont`).
  - Alle SchriftgrÃ¶ÃŸen gebÃ¼ndelt auf dieser Unterseite einstellbar: App-Namen (`13`â€“`24 sp`), Uhrzeit (`28`â€“`84 sp`), Datum & Akku (`11`â€“`24 sp`) und Wellen-Buchstaben (`9`â€“`16 sp`) â€“ inklusive `.json`-Backup-UnterstÃ¼tzung.
- **Minimalismus-Erweiterungen auf dem Homescreen:**
  - **Reiner Text-Modus (`showAppIcons`):** App-Icons lassen sich in den Einstellungen unter *â€žErscheinungsbild & Wave Scrollerâ€œ* komplett ausblenden (bei aktiven Benachrichtigungen erscheint ein dezenter weiÃŸer Punkt direkt neben dem App-Namen).
  - **System-Statusleiste ausblendbar (`hideStatusBar`):** Blendet Uhrzeit und System-Icons oben am Bildschirmrand Ã¼ber `WindowInsetsControllerCompat` aus (durch Herunterwischen vom oberen Rand kurzzeitig einblendbar).
  - **Untere Aktionsleiste ausblendbar (`showBottomActions`):** Suche & Zahnrad unten auf der Favoriten-Seite lassen sich optional ausblenden (weiterhin am Ende der App-Liste erreichbar).
  - **Benachrichtigungs-Ruhemodus (`showNotificationPreview`):** Blendet Nachrichtentexte unter den App-Namen aus und belÃ¤sst nur den weiÃŸen Benachrichtigungspunkt.
- **Medienplayer-Verbesserungen:**
  - **Direktklick auf den Titel/Interpreten:** Antippen im Header Ã¶ffnet direkt die abspielende Medien-App.
  - **Sofortige Aktivierung nach Berechtigung:** `MediaSessionHelper` aktualisiert die aktive Session automatisch in `onResume()`, sobald der Benachrichtigungszugriff erteilt wurde.
- **Einstellungen:**
  - **Ausgeblendete Apps als eigene Unterseite:** Statt einer langen Liste direkt am Ende der Einstellungen fÃ¼hrt dort nun ein einzelner MenÃ¼punkt *â€žAusgeblendete Appsâ€œ* auf eine eigene Unterseite.

### English
- **Dedicated Fonts & Sizes Subpage (`TypographySubScreen`):**
  - Added a single *â€œFonts & sizesâ€�* entry under Settings â†’ â€œAppearance & Wave Scrollerâ€� with a live monochrome preview.
  - Independent font family selection (`Default`, `Condensed`, `Thin`, `Serif`, `Monospace`, `Cursive`) for **App names**, **Clock & Date**, and **Alphabet wave letters** (`LauncherFont`).
  - Consolidated all font size sliders onto this subpage: app names (`13`â€“`24 sp`), clock (`28`â€“`84 sp`), date & battery (`11`â€“`24 sp`), and wave letters (`9`â€“`16 sp`), all persisted in `.json` backups.
- **Minimalist Home Screen Controls:**
  - **Text-only mode (`showAppIcons`):** Toggle hiding app icons under Settings â†’ â€œAppearance & Wave Scrollerâ€� (apps with active notifications display a subtle white dot next to their label).
  - **Hide system status bar (`hideStatusBar`):** Optionally hide top clock and system icons via `WindowInsetsControllerCompat` (transiently swipeable from top edge).
  - **Hide bottom action bar (`showBottomActions`):** Toggle the bottom-left Search & Settings controls on the Favorites home screen (always still available in the App Drawer footer).
  - **Quiet notification mode (`showNotificationPreview`):** Hide notification snippet text under app names while keeping the white indicator dot and full pop-up details.
- **Media Player Improvements:**
  - **Direct app launch on tap:** Tapping the track title or artist in the header opens the active media app directly.
  - **Instant activation after permission grant:** `MediaSessionHelper` automatically refreshes listeners on `onResume()` without requiring an app restart.
- **Settings:**
  - **Dedicated Hidden Apps subpage:** Replaced the inline hidden apps list at the bottom of Settings with a compact entry opening a dedicated full-screen subpage.

---

## [1.0.25] - 2026-11-23

### Deutsch
- **Layout-Feinschliff fÃ¼r â€žZuletzt benutztâ€œ:** Der Pfeil zum Ein- und Ausklappen der zuletzt benutzten Apps sitzt auf dem Homescreen nun direkt hinter dem Text â€žZuletzt benutztâ€œ (`6.dp` Abstand) statt am rechten Bildschirmrand.

### English
- **Recent Apps Layout Polish:** Placed the expand/collapse arrow right after the â€œRecently usedâ€� label (`6.dp` spacing) on the home screen instead of aligning it to the far right edge.

---

## [1.0.24] - 2026-11-23

### Deutsch
- **Datum & Uhrzeit optional ausblendbar:**
  - Neue Schalter *â€žUhrzeit im Header anzeigenâ€œ* und *â€žDatum im Header anzeigenâ€œ* in den Einstellungen unter â€žWidgets & Benachrichtigungenâ€œ.
  - Ist das Datum ausgeblendet, erscheint der Akkustand sauber ohne fÃ¼hrenden Trennpunkt (`XX%`); sind alle Header-Elemente ausgeblendet, entsteht oben kein unnÃ¶tiger Leerraum.
- **Einstellbare Uhrzeit-GrÃ¶ÃŸe:**
  - Neuer Schieberegler *â€žGrÃ¶ÃŸe der Uhrzeitâ€œ* (`28`â€“`84 sp`, Standard: `52 sp`) in den Einstellungen â€“ inklusive automatischer Sicherung im `.json`-Backup (`LauncherBackupData`).

### English
- **Optional Clock & Date Visibility:**
  - Added *â€œShow clock in headerâ€�* and *â€œShow date in headerâ€�* switches under Settings â†’ â€œWidgets & Notificationsâ€�.
  - When the date is hidden, battery level renders cleanly without a leading separator bullet; when all header widgets are hidden/inactive, no empty header padding is reserved.
- **Adjustable Clock Size:**
  - Added a *â€œClock sizeâ€�* slider (`28`â€“`84 sp`, default: `52 sp`) in Settings, also persisted in the `.json` backup format (`LauncherBackupData`).

---

## [1.0.23] - 2026-11-23

### Deutsch
- **Eigenes MinimalLauncher Backup & Restore (.json):**
  - Neuer Bereich â€žSicherung & Wiederherstellungâ€œ in den Einstellungen zum vollstÃ¤ndigen Exportieren und Wiederherstellen aller Launcher-Daten Ã¼ber Androids System-Dateiauswahl (`CreateDocument` / `OpenDocument`).
  - Sichert Favoriten, Pop-up-Ordner (Unter-Apps), umbenannte App-Namen, ausgeblendete Apps, manuell gewÃ¤hlte/importierte Icons (inkl. Base64-PNGs), Wave-Scroller-Position & Ruhehelligkeit, Sprache, Header-Schalter, Zuletzt-benutzt-Historie sowie Nutzungsstatistiken in einer einzigen `.json`-Datei.
  - Neuer reiner Kotlin-Codec (`LauncherBackupCodec`) inklusive Round-Trip-Unit-Tests (`LauncherBackupCodecTest`).

### English
- **MinimalLauncher JSON Backup & Restore:**
  - Added a â€œBackup & Restoreâ€� section in Settings to export and restore the complete launcher configuration using Androidâ€™s Storage Access Framework (`CreateDocument` / `OpenDocument`).
  - Persists favorites, pop-up folders (sub-apps), custom app names, hidden apps, custom/imported icons (including Base64 PNG payloads), wave scroller side & idle brightness, app language, header toggles, recent app history, and usage statistics in a single `.json` file.
  - Added pure-Kotlin `LauncherBackupCodec` with unit test coverage (`LauncherBackupCodecTest`).

---

## [1.0.22] - 2026-11-23

### Deutsch
- **Zweisprachige BenutzeroberflÃ¤che (Deutsch & Englisch):**
  - Alle Texte der App (Homescreen, Suche, Pop-up-MenÃ¼s, Dialoge, Datumsformat und Nova-Backup-Fehlermeldungen) sind nun vollstÃ¤ndig auf **Deutsch** und **Englisch** verfÃ¼gbar.
  - **Systemsprache als Standard:** Im Modus *System* wird automatisch die GerÃ¤tesprache Ã¼bernommen (`de` -> Deutsch; alle anderen Sprachen fallen auf Englisch zurÃ¼ck).
  - **Manuelle Sprachwahl:** In den Einstellungen unter â€žErscheinungsbild & Wave Scrollerâ€œ lÃ¤sst sich die Sprache jederzeit zwischen `System`, `Deutsch` und `English` umschalten.
- **Einstellungen:** Der Zusatzhinweis neben der Versionsnummer am Seitenende wurde entfernt (`MinimalLauncher v1.0.22`).

### English
- **Bilingual User Interface (English & German):**
  - All in-app strings (Home screen, Search, Pop-up sheets, Dialogs, Date formatting, and Nova backup error messages) are now fully localized in **English** and **German**.
  - **System Language Default:** In *System* mode, MinimalLauncher automatically uses the device locale (`de` -> German; all other languages fall back to English).
  - **Manual Language Selector:** Added a `System` / `Deutsch` / `English` language toggle in Settings under â€œAppearance & Wave Scrollerâ€�.
- **Settings:** Removed the extra tag next to the version display in the settings footer (`MinimalLauncher v1.0.22`).

---

## [1.0.21] - 2026-11-23

### Deutsch
- **VerÃ¶ffentlichungs-Vorbereitung & Sicherheit:**
  - `app.keystore` und Signatur-PasswÃ¶rter aus Git bzw. `app/build.gradle.kts` entfernt; lokale Builds lesen stattdessen `keystore.properties` bzw. Umgebungsvariablen (mit sauberem Debug-Fallback fÃ¼r externe Builds).
  - `MIT License` (`LICENSE`) hinzugefÃ¼gt und in `README.md` verlinkt.
  - Regionalen Testnamen aus `NovaBackupParserTest` sowie benutzerspezifischen Pfad in `push.ps1` durch neutrale bzw. portablere Werte ersetzt.

### English
- **Public Repository Readiness & Security:**
  - Removed `app.keystore` and signing passwords from Git and `app/build.gradle.kts`; local release signing now reads from gitignored `keystore.properties` or environment variables (with clean debug fallback for external contributors).
  - Added `MIT License` (`LICENSE`) and linked it in `README.md`.
  - Replaced regional sample package names in `NovaBackupParserTest` and machine-specific path in `push.ps1` with neutral/portable values.

---

## [1.0.20] - 2026-11-23

### Deutsch
- **Dokumentation & Bereinigung:** `README.md` und `CHANGELOG.md` vollstÃ¤ndig zweisprachig (Deutsch & Englisch) aufgebaut, `push.ps1`-Vorlage auf zweisprachige Changelog-EintrÃ¤ge umgestellt sowie alle Verweise auf externe Launcher-Marken oder gesonderte Funktionsbezeichnungen aus Code und Dokumentation entfernt.

### English
- **Documentation & Cleanup:** Rewrote `README.md` and `CHANGELOG.md` completely bilingually (German & English), updated the `push.ps1` template to generate bilingual changelog entries, and removed all references to external launcher brands or separate feature tiers from code and documentation.

---

## [1.0.19] - 2026-11-23

### Deutsch
- **Launcher-Logo verfeinert:** Das rechte Bein des weiÃŸen Kontur-**â€žMâ€œ** ist nun selbst als stilisierte Welle nach innen gewÃ¶lbt â€“ alles aus einer durchgehenden Linie auf tiefschwarzem Hintergrund (`ic_launcher.xml`).

### English
- **Launcher logo refined:** The right leg of the white outline **â€œMâ€�** now curves inward into the stylized wave itself as one continuous line on a pitch-black background (`ic_launcher.xml`).

---

## [1.0.18] - 2026-11-23

### Deutsch
- **Launcher-Logo angepasst:** Die stilisierte Welle steht senkrecht rechts neben dem weiÃŸen Kontur-**â€žMâ€œ** (analog zur vertikalen Alphabet-Welle im Launcher) auf tiefschwarzem Hintergrund (`ic_launcher.xml`).

### English
- **Launcher logo updated:** Placed the stylized wave vertically to the right of the white outline **â€œMâ€�** (matching the vertical alphabet wave inside the launcher) on a pitch-black background (`ic_launcher.xml`).

---

## [1.0.17] - 2026-11-23

### Deutsch
- **Neues Launcher-Logo:** Minimalistisches weiÃŸes Kontur-**â€žMâ€œ** mit stilisierter weiÃŸer Welle darunter auf tiefschwarzem Hintergrund (`ic_launcher.xml`).

### English
- **New launcher logo:** Minimalist white outline **â€œMâ€�** with a stylized white wave underneath on a pitch-black background (`ic_launcher.xml`).

---

## [1.0.16] - 2026-11-23

### Deutsch
- **Echtes, sanftes 1,8-Sekunden-Ausfaden der Alphabet-Welle:** Die Ausfade-Animation lÃ¤uft nach Ablauf von 1 Sekunde Wartezeit nun Ã¼ber eine Echtzeit-Frame-Schleife (`withFrameNanos` + `SystemClock.uptimeMillis()`, Smoothstep-Kurve Ã¼ber 1,8 Sekunden) unabhÃ¤ngig von deaktivierter System-Animationsskalierung (`ANIMATOR_DURATION_SCALE`), sodass das langsame Ausfaden zuverlÃ¤ssig und deutlich wahrnehmbar funktioniert.

### English
- **True smooth 1.8-second alphabet wave fade-out:** After the 1-second hold delay, the fade-out animation now runs via a real-time frame loop (`withFrameNanos` + `SystemClock.uptimeMillis()`, 1.8s smoothstep curve) independent of disabled system animation scaling (`ANIMATOR_DURATION_SCALE`), ensuring a consistent and clearly visible dim transition.

---

## [1.0.15] - 2026-11-23

### Deutsch
- **Favoriten immer alphabetisch sortiert:** Sowohl im Live-Zustand (`LauncherViewModel`) als auch beim Laden aus `StartupCache` werden Favoriten automatisch alphabetisch nach ihrem Anzeigenamen sortiert.
- **Abdunkeln & Ausfaden der Alphabet-Welle:** Neuer Regler â€žHelligkeit der Buchstaben im Ruhezustandâ€œ (0â€“100 %, Standard: 40 %) in den Einstellungen unter â€žErscheinungsbild & Wave Scrollerâ€œ. Bei Aktivierung der Welle leuchten die Buchstaben sofort mit voller Helligkeit auf und dimmen nach der Nutzung verzÃ¶gert aus.

### English
- **Alphabetically sorted favorites:** Favorites are always sorted alphabetically by display label both in live state (`LauncherViewModel`) and when loading from `StartupCache`.
- **Adjustable wave letter dimming & fade-out:** Added an â€œIdle wave letter brightnessâ€� slider (0â€“100%, default: 40%) in Settings under Appearance & Wave Scroller. Letters brighten to 100% immediately when touching the wave and fade down after release.

---

## [1.0.14] - 2026-11-22

### Deutsch
- **Kein Einstellungs-Aufruf durch GedrÃ¼ckthalten im leeren Bereich:** Das Long-Press-Ã–ffnen der Launcher-Einstellungen auf dem freien Homescreen-Hintergrund sowie auf Uhrzeit/Datum (`HeaderWidget`) wurde entfernt; die Einstellungen bleiben Ã¼ber das Zahnrad-Symbol, die FuÃŸzeile in der App-Liste oder die Suche erreichbar.
- **Keine automatischen Zufalls-Favoriten mehr:** Wenn alle Favoriten entfernt werden (oder noch keine gewÃ¤hlt wurden), bleibt die Favoritenliste leer statt automatisch Standard-Apps hinzuzufÃ¼gen. `StartupCache` leert dabei auch den gespeicherten Favoriten-Snapshot sauber.

### English
- **Disabled opening Settings via empty-space long-press:** Removed long-press to open Launcher Settings from empty home screen areas and the clock/date header (`HeaderWidget`); Settings remain accessible via the gear icon, app drawer footer, and search overlay.
- **No automatic fallback favorites:** Clearing all favorites leaves the favorites list empty instead of auto-populating default apps, and `StartupCache` clears the stored favorites snapshot accordingly.

---

## [1.0.13] - 2026-11-22

### Deutsch
- **Kein unnÃ¶tiges Scrollen bei ausgeklappten â€žZuletzt benutztâ€œ-Apps:** Vertikale AbstÃ¤nde von Header (`HeaderWidget`), App-Zeilen (`AppListItem`), â€žZuletzt benutztâ€œ-Eintrag und der unteren Aktionsleiste gestrafft sowie `userScrollEnabled` im Favoriten-Modus nur aktiviert, wenn der Inhalt tatsÃ¤chlich grÃ¶ÃŸer als der Viewport ist (inkl. automatischem ZurÃ¼cksetzen von `homeListState` beim Einklappen/ZurÃ¼ckkehren).

### English
- **Eliminated unnecessary scrolling when Recent Apps is expanded:** Tightened vertical paddings on `HeaderWidget`, `AppListItem`, `RecentAppsEntry`, and the bottom action bar, enabled `userScrollEnabled` on the home `LazyColumn` only when content exceeds the viewport, and reset `homeListState` to item 0 on collapse/return.

---

## [1.0.12] - 2026-11-22

### Deutsch
- **Keine Ãœberlagerung von â€žSucheâ€œ & â€žEinstellungenâ€œ:** Die untere Schnellaktions-Leiste (â€žSucheâ€œ + Einstellungen-Icon) liegt im Favoriten-Modus nun unterhalb der `LazyColumn` innerhalb einer gemeinsamen `Column`, sodass ausgeklappte â€žZuletzt benutztâ€œ-Apps oder viele Favoriten den unteren Bereich nicht mehr Ã¼berdecken kÃ¶nnen.

### English
- **Fixed overlap with bottom Search & Settings bar:** Placed the Favorites `LazyColumn` and the bottom Search/Settings action row inside a shared `Column` so expanded Recent Apps or long favorite lists can never overlap the bottom controls.

---

## [1.0.11] - 2026-11-22

### Deutsch
- **Sofortiges Laden der Favoriten ohne VerzÃ¶gerung nach Standby / Cold-Start:**
  - `launcherState` in `LauncherViewModel` nutzt `SharingStarted.Eagerly` statt `WhileSubscribed(5000)`.
  - `MainActivity` verhindert dank `android:configChanges` unnÃ¶tiges Activity-Recreate beim Aufwecken/Entsperren.
  - Neuer synchroner `StartupCache` speichert Favoriten samt 96Ã—96-Monochrom-Icons und stellt sie nach einem Prozess-Neustart sofort im ersten Frame bereit.
  - `IconPackManager` puffert aufgelÃ¶ste Icons im Arbeitsspeicher (`ConcurrentHashMap`) und lÃ¤dt System-Icons Ã¼ber einen Lazy-Provider erst bei Bedarf nach; die Initialisierung lÃ¤uft asynchron auf `Dispatchers.IO`.

### English
- **Instant favorites loading after deep standby / cold starts:**
  - Switched `LauncherViewModel.launcherState` from `WhileSubscribed(5000)` to `SharingStarted.Eagerly`.
  - Added `android:configChanges` to `MainActivity` to prevent unnecessary Activity recreation on unlock.
  - Added synchronous `StartupCache` persisting favorite entries and 96Ã—96 monochrome PNG icons for immediate first-frame display.
  - Added an in-memory `ConcurrentHashMap` icon cache, lazy system fallback icon loading, and asynchronous `Dispatchers.IO` initialization in `IconPackManager`.

---

## [1.0.10] - 2026-11-22

### Deutsch
- **Automatisches Zuklappen von â€žZuletzt benutztâ€œ:** Die vertikale â€žZuletzt benutztâ€œ-Liste startet standardmÃ¤ÃŸig eingeklappt und klappt sich automatisch wieder zu, sobald von irgendwo eine App gestartet wird oder man aus einer App zum Launcher zurÃ¼ckkehrt.

### English
- **Auto-collapse Recent Apps:** The vertical â€œZuletzt benutztâ€� list starts collapsed by default and automatically collapses whenever an app is launched or the user returns to the launcher.

---

## [1.0.9] - 2026-11-22

### Deutsch
- **Klassische vertikale Liste fÃ¼r zuletzt benutzte Apps:** Der Bereich â€žZuletzt benutztâ€œ auf der Favoriten-Seite stellt die bis zu 5 zuletzt geÃ¶ffneten Apps standardmÃ¤ÃŸig untereinander als regulÃ¤re `AppListItem`-Zeilen (Icon + App-Name) dar.

### English
- **Classic vertical list for Recent Apps:** Updated â€œZuletzt benutztâ€� on the Favorites screen to display up to 5 recent apps stacked vertically as standard `AppListItem` rows instead of horizontal icon tiles.

---

## [1.0.8] - 2026-11-22

### Deutsch
- **Zuletzt benutzte Apps ohne Favoriten:** Apps, die bereits als Favorit auf dem Homescreen stehen, werden nicht mehr in â€žZuletzt benutztâ€œ aufgenommen (und bei nachtrÃ¤glicher Markierung automatisch ausgeblendet), um Dopplungen zu vermeiden.

### English
- **Exclude favorites from Recent Apps:** Favorite apps are excluded from the â€œZuletzt benutztâ€� list (and immediately hidden if favorited later) to avoid duplicate entries on the Home screen.

---

## [1.0.7] - 2026-11-22

### Deutsch
- **Zuletzt benutzte Apps auf der Favoriten-Seite:** Optionaler, einklappbarer Eintrag â€žZuletzt benutztâ€œ unterhalb der Favoriten samt Einstellungs-Schalter und persistenter Start-Historie.
- **Nutzungsstatistik in den Einstellungen:** Zeigt Wellen-Nutzung (Links vs. Rechts mit Anzahl, Prozentanteil & Balken) sowie die meistgestarteten Apps mit direkter Favoriten-Aktion (`+ Favorit` / `â˜… Favorit`) und Reset-Button.

### English
- **Recent Apps on Home screen & Usage Statistics in Settings:** Added an optional collapsible â€œZuletzt benutztâ€� section with a Settings toggle, plus usage analytics for left vs. right wave interactions and most-launched apps with direct favorite toggling and stats reset.

---

## [1.0.6] - 2026-11-22

### Deutsch
- **Alphabet-Welle links, rechts oder beidseitig:** Umschaltbar zwischen **Links**, **Rechts** und **Beidseitig** (`ScrollerSide`) inkl. automatischer Abstands- und Wischverschiebungs-Anpassung.
- **Nova-Backup-Import nur in den Einstellungen:** Entfernt aus der App-Listen-FuÃŸzeile und ausschlieÃŸlich in den Einstellungen platziert.

### English
- **Left, Right, or Dual-Sided Wave Scroller & Settings-only Nova Import:** Added a 3-way selector (`ScrollerSide`: Left / Right / Both) with automatic clearance spacing and moved the `.novabackup` import trigger exclusively into Settings.

---

## [1.0.5] - 2026-11-22

### Deutsch
- **Abstand bei linker Alphabet-Welle:** Linksseitiger Wave Scroller verschiebt Listen- und Header-EintrÃ¤ge sauber auf `72.dp` (sowie `76.dp` wÃ¤hrend des Wischens via `animateDpAsState`), um TextÃ¼berlagerungen zu verhindern.

### English
- **Left Wave Scroller clearance:** Added `72.dp` resting start padding and dynamic `76.dp` slide clearance (`animateDpAsState`) when the wave is positioned on the left side.

---

## [1.0.4] - 2026-11-21

### Deutsch
- **Apps umbenennen (â€žName Ã¤ndernâ€œ):** Benutzerdefinierte App-Namen Ã¼ber `RenameAppDialog`, persistent Ã¼ber Favoriten, App-Liste, Ordner, Suche und Nova-Import.
- **Immer zurÃ¼ck zu den Favoriten:** Automatische RÃ¼ckkehr zur Favoriten-Ansicht nach App-Starts sowie bei `onNewIntent` / `onResume`.
- **Monochrome Einstellungen:** Farbige Emojis durch monochrome TexteintrÃ¤ge ersetzt.

### English
- **App Renaming, Return-to-Favorites & Monochrome Settings:** Added custom per-app naming (`RenameAppDialog`), automatic return to Favorites on app launch / home press / resume, and replaced colored emojis in Settings with monochrome styling.

---

## [1.0.3] - 2026-11-21

### Deutsch
- **Nativer Icon-Pack-Picker (â€žIcon Ã¤ndernâ€œ):** Ã–ffnet den System-/Icon-Pack-Auswahldialog installierter Lines-Packs direkt (mit â€žStandard-Icon wiederherstellenâ€œ).
- **Button â€žStandard-Launcherâ€œ repariert:** Verwendet `ActivityResultContracts.StartActivityForResult` fÃ¼r `RoleManager.ROLE_HOME` mit Fallback auf die System-Home-Einstellungen.

### English
- **Native Icon-Pack Picker & Default Launcher Button Fix:** Integrated external `ACTION_PICK_ICON` / theme picker intents with reset support and fixed the `ROLE_HOME` default launcher prompt via `ActivityResultContracts.StartActivityForResult`.

---

## [1.0.2] - 2026-11-21

### Deutsch
- **Monochromes UI & Kontrastfix (`Type.kt` & `HomeScreen.kt`):** Hardcodierte weiÃŸe Textfarbe aus der globalen Typografie entfernt und minimalistisches AMOLED-Startlayout bereinigt.
- **Alphabet-Wellen-Scrollrad (`WaveScroller.kt`):** Einheitliche `awaitEachGesture`-Steuerung ohne Clipping mit dunklem Monochrom-Indikator.
- **Nova Backup Importer (`NovaBackupParser.kt` & `ImportedIconStore.kt`):** Extrahiert PNG-Icons, Icon-Pack-Zuordnungen und Favoriten aus `nova.db` und `nova.xml`.
- **Icon-Editor & Pop-up-Ordner:** Manuelle Icon-Auswahl, Rechtswisch-Geste auf Apps und konfigurierbare Unter-Apps.

### English
- **Monochrome Typography Fix, Unified Wave Gesture & Nova Backup Importer:** Fixed button text contrast in `Type.kt`, unified `WaveScroller` gesture handling via `awaitEachGesture`, implemented SQLite `nova.db` icon/favorite extraction, and added per-app icon editing and pop-up folders.

---

## [1.0.1] - 2026-11-21

### Deutsch
- **Favoriten-Startansicht:** Zeigt auf dem Homescreen gezielt Favoriten; alle Apps Ã¶ffnen sich beim Wischen auf dem Alphabet oder Ã¼ber â€žAlle Appsâ€œ.
- **Alphabet-Welle & Lupen-Indikator:** Verbesserte RandabstÃ¤nde und schwebende Buchstaben-Blase beim Wischen.
- **Nova-Backup-Importer & Favoriten-Auswahl:** `.novabackup`-Import via Storage Access Framework, ZurÃ¼ck-Tasten-Schutz in `MainActivity` und Favoriten-Dialog.

### English
- **Favorites Home View, Letter Bubble & SAF Nova Import:** Switched home view to display Favorites by default, added floating letter bubble on the wave scroller, SAF `.novabackup` import, back-button home protection, and favorites selection dialog.

---

## [1.0.0] - 2026-11-21

### Deutsch
- **Initiales Release von MinimalLauncher (`de.fisch981.minimallauncher`)**
- **Alphabet-Wellen-Scrollrad (Wave Scroller):** Ergonomische Einhandbedienung mit GauÃŸscher AuswÃ¶lbung und haptischem Feedback entlang `A`â€“`Z`.
- **Lines Icon-Pack & Monochrom-Engine:** UnterstÃ¼tzung fÃ¼r `com.natewren.lines`, `linesfree` und `linesdark` sowie automatischer Graustufen-Kontrastfilter fÃ¼r alle anderen Apps.
- **Pure AMOLED Black Design:** Tiefschwarzer Hintergrund (`#000000`) mit weiÃŸer und grauer Typografie.
- **Funktionsumfang:** Pop-up-Ordner & Swipe-Gesten, Benachrichtigungsvorschau via `NotificationListenerService`, Medienplayer-Widget im Header, Uhr/Datum/Akku-Shortcuts, Apps verbergen, Echtzeit-Suche und konfigurierbare HÃ¤ndigkeit.

### English
- **Initial release of MinimalLauncher (`de.fisch981.minimallauncher`)**
- **Alphabet Wave Scroller:** Ergonomic one-handed navigation with Gaussian curve displacement and haptic feedback across `A`â€“`Z`.
- **Lines Icon Pack & Monochrome Engine:** Support for `com.natewren.lines`, `linesfree`, and `linesdark`, plus automatic monochrome contrast filtering for all remaining apps.
- **Pure AMOLED Black Design:** Pitch-black (`#000000`) UI with crisp white and gray typography.
- **Core Features:** Pop-up folders & swipe gestures, notification previews via `NotificationListenerService`, inline media player widget, clock/date/battery header shortcuts, app hiding, real-time search, and configurable handedness.
