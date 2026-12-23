# Changelog

Alle nennenswerten Änderungen werden hier auf **Deutsch** und **Englisch** dokumentiert.  
All notable changes are documented here in **German** and **English**.  
Format: [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).

---

## [1.9.5] - 2026-12-23

### Deutsch
- Versionsbump zum Testen des Auto-Update-Mechanismus (keine weiteren Aenderungen).

### English
- Versionsbump zum Testen des Auto-Update-Mechanismus (keine weiteren Aenderungen).

## [1.9.4] - 2026-12-23

### Deutsch
- Doppelte Anzeige von Benachrichtigungen f�r sichtbare zuletzt benutzte Apps auf dem Homescreen verhindert / Avoid duplicate notifications for visible recently used apps on the home screen

### English
- Doppelte Anzeige von Benachrichtigungen f�r sichtbare zuletzt benutzte Apps auf dem Homescreen verhindert / Avoid duplicate notifications for visible recently used apps on the home screen

## [1.9.3] - 2026-12-19

### Deutsch
- Nicht mehr genutzte Dialog-Strings f�r Pinned Shortcuts aus AppStrings entfernt

### English
- Nicht mehr genutzte Dialog-Strings f�r Pinned Shortcuts aus AppStrings entfernt

## [1.9.2] - 2026-12-19

### Deutsch
- Pinned Shortcuts werden direkt ohne zweiten Best�tigungsdialog angenommen (nur noch Chrome-Dialog + kurze Toast-Meldung)

### English
- Pinned Shortcuts werden direkt ohne zweiten Best�tigungsdialog angenommen (nur noch Chrome-Dialog + kurze Toast-Meldung)

## [1.9.1] - 2026-12-19

### Deutsch
- PinShortcutActivity abgesichert (taskAffinity, singleTop, ProGuard-Keep, kein runBlocking, sichtbares Fehler-Feedback via Toast)

### English
- PinShortcutActivity abgesichert (taskAffinity, singleTop, ProGuard-Keep, kein runBlocking, sichtbares Fehler-Feedback via Toast)

## [1.9.0] - 2026-12-19

### Deutsch
- Unterst�tzung f�r Pinned Shortcuts (Webseiten-Verkn�pfungen aus Chrome & anderen Apps) �ber ACTION_CONFIRM_PIN_SHORTCUT / PinItemRequest

### English
- Unterst�tzung f�r Pinned Shortcuts (Webseiten-Verkn�pfungen aus Chrome & anderen Apps) �ber ACTION_CONFIRM_PIN_SHORTCUT / PinItemRequest

## [1.8.7] - 2026-12-19

### Deutsch
- Update-Dialog fasst nun alle Changelogs zwischen installierter und neuester Version zusammen

### English
- Update-Dialog fasst nun alle Changelogs zwischen installierter und neuester Version zusammen

## [1.8.6] - 2026-12-19

### Deutsch
- Doppelten Schalter f�r 'Sanfter �bergang beim Zur�ckkehren' in den Einstellungen entfernt / Removed duplicate 'Smooth fade on auto-return' toggle in settings

### English
- Doppelten Schalter f�r 'Sanfter �bergang beim Zur�ckkehren' in den Einstellungen entfernt / Removed duplicate 'Smooth fade on auto-return' toggle in settings

## [1.8.5] - 2026-12-18

### Deutsch
- Footer-Aktionen (Suche, Favoriten bearbeiten, Launcher-Einstellungen) bei ausgeblendeten App-Icons um 16dp einger�ckt, b�ndig mit den App-Bezeichnungen

### English
- Footer-Aktionen (Suche, Favoriten bearbeiten, Launcher-Einstellungen) bei ausgeblendeten App-Icons um 16dp einger�ckt, b�ndig mit den App-Bezeichnungen

## [1.8.4] - 2026-12-18

### Deutsch
- Icons vor Suche, Favoriten bearbeiten und Launcher-Einstellungen im App-Drawer-Footer werden bei ausgeblendeten App-Icons ebenfalls ausgeblendet

### English
- Icons vor Suche, Favoriten bearbeiten und Launcher-Einstellungen im App-Drawer-Footer werden bei ausgeblendeten App-Icons ebenfalls ausgeblendet

## [1.8.3] - 2026-12-18

### Deutsch
- Einr�ckung ohne App-Icons (16dp) auch in der App-Liste (alle Apps) aktiviert, identisch zum Homescreen

### English
- Einr�ckung ohne App-Icons (16dp) auch in der App-Liste (alle Apps) aktiviert, identisch zum Homescreen

## [1.8.2] - 2026-12-18

### Deutsch
- Text auf dem Homescreen (Favoriten & Zuletzt benutzt) auch ohne App-Icons leicht nach rechts einger�ckt (16dp)

### English
- Text auf dem Homescreen (Favoriten & Zuletzt benutzt) auch ohne App-Icons leicht nach rechts einger�ckt (16dp)

## [1.8.1] - 2026-12-18

### Deutsch
- Option in den Einstellungen zum Ausblenden des Symbols vor Zuletzt benutzt auf dem Homescreen ergaenzt.

### English
- Option in den Einstellungen zum Ausblenden des Symbols vor Zuletzt benutzt auf dem Homescreen ergaenzt.

## [1.8.0] - 2026-12-18

### Deutsch
- **Zuletzt benutzte Apps immer ausklappen:** Neue Option in den Einstellungen (*Homescreen & Apps*), um die Liste der zuletzt benutzten Apps auf der Startseite dauerhaft ausgeklappt zu halten. Ist die Option aktiv, lässt sich die Liste nicht mehr einklappen und der Pfeil neben der Überschrift wird ausgeblendet.

### English
- **Always expand recently used apps:** Added a new setting (*Home Screen & Apps*) to keep the recently used apps list permanently expanded on the home screen. When enabled, the list cannot be collapsed and the arrow icon next to the heading is hidden.

---

## [1.7.2] - 2026-12-16

### Deutsch
- Interne Verbesserungen und Stabilitätspflege.

### English
- Internal improvements and maintenance.

---

## [1.7.1] - 2026-12-16

### Deutsch
- **Suchlimit-Bearbeitung erst beim Verlassen der Einstellungen fixieren:** Während die Seite *Homescreen & Apps* geöffnet ist, lässt sich das 24h-Suchlimit beim Aktivieren bzw. nach Ablauf der 24h-Frist frei in beide Richtungen anpassen (`+` und `−`). Die 24-Stunden-Sperre gegen Erhöhen und Deaktivieren greift erst beim Verlassen der Einstellungsseite.

### English
- **Commit 24h Search Limit Cooldown on Leaving Settings:** While *Home Screen & Apps* is open, the search limit can be freely adjusted in both directions (`+` and `−`) when enabling or after cooldown expiry; the 24-hour lock against increasing or disabling now takes effect when leaving the Settings page.

---

## [1.7.0] - 2026-12-16

### Deutsch
- **Sanftes Überblenden bei automatischer Rückkehr:** Neue umschaltbare Option unter *Homescreen & Apps* (*„Sanfter Übergang beim Zurückkehren“*). Ist sie aktiv, blenden App-Liste und Suche nach Ablauf der Inaktivitätszeit langsam und flüssig zur Hauptanzeige über.
- **24-Stunden-Suchlimit (Digital Wellbeing):** Unter *Homescreen & Apps* lässt sich die Anzahl der Suchanfragen pro 24 Stunden begrenzen (Standard: 10). Das Limit kann jederzeit gesenkt werden; ein Erhöhen oder komplettes Deaktivieren ist frühestens nach 24 Stunden wieder möglich.
- **Umlaut-Sortierung in der App-Liste:** Apps mit `Ä`, `Ö`, `Ü` (sowie akzentuierte Zeichen) werden nun alphabetisch unter ihren Basisbuchstaben `A`, `O`, `U` einsortiert statt am Ende unter `#`.

### English
- **Smooth Fade on Auto-Return:** Added an optional toggle under *Home Screen & Apps* (*"Smooth fade on auto-return"*) that gently fades the app list and search back to the home screen after inactivity.
- **24-Hour Search Query Limit:** Added an option under *Home Screen & Apps* to limit searches per rolling 24-hour window (default: 10). Decreasing the limit is always allowed, while increasing or disabling it is locked for 24 hours.
- **Umlaut Sorting in App List:** Apps starting with `Ä`, `Ö`, `Ü` (and accented characters) are now sorted under `A`, `O`, `U` instead of `#`.

---

## [1.6.0] - 2026-12-15

### Deutsch
- **Suchfeld unten über der Tastatur (Einhandbedienung):** Neue umschaltbare Option unter *Homescreen & Apps* (*„Suchfeld unten (Einhandbedienung)“*, standardmäßig aus). Ist sie aktiv, öffnet sich das Sucheingabefeld direkt oberhalb der Tastatur und listet die Suchergebnisse von unten nach oben, sodass der nächste Treffer unmittelbar am Daumen liegt.

### English
- **Bottom Search Bar Above Keyboard (One-Handed Use):** Added a new toggle under *Home Screen & Apps* (*"Bottom search bar (one-handed)"*, off by default). When enabled, the search input sits directly above the keyboard and results are listed from bottom to top within easy thumb reach.

---

## [1.5.9] - 2026-12-14

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Änderungen zum Testen des Auto-Updaters und des direkten Sprungs auf das neueste Release.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to test the auto-updater and jumping directly to the latest release.

---

## [1.5.8] - 2026-12-14

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Änderungen zum Testen des Auto-Updaters und der sofortigen Nachprüfung ab `v1.5.7`.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to test the auto-updater and instant latest-release refresh from `v1.5.7`.

---

## [1.5.7] - 2026-12-14

### Deutsch
- **Sofort auf das allerneueste Release aktualisieren:** Beim Öffnen des Update-Dialogs prüft der Launcher nun automatisch im Hintergrund via `ETag`, ob inzwischen eine noch neuere Version auf GitHub veröffentlicht wurde, und springt direkt darauf. Zusätzlich gibt es in den Einstellungen ein dezentes Aktualisieren-Symbol neben dem Update-Button, um auch bei bereits gefundenem Update jederzeit sofort neu suchen zu können.

### English
- **Always Jump to the Latest Release:** Opening the update dialog now silently checks GitHub via `ETag` in the background and automatically switches to any even newer release if available. Settings also includes a subtle refresh icon next to the update button to re-check manually at any time.

---

## [1.5.6] - 2026-12-14

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Änderungen zum Testen des Auto-Updaters und der 72-Stunden-Erinnerung ab `v1.5.5`.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to test the auto-updater and 72-hour reminder from `v1.5.5`.

---

## [1.5.5] - 2026-12-14

### Deutsch
- **72-Stunden-Erinnerung für ignorierte Updates:** Wenn eine Update-Meldung weggewischt oder der Homescreen-Hinweis über `×` geschlossen wird, erinnert der Launcher spätestens nach **72 Stunden** automatisch erneut an das noch verfügbare Update (sofern inzwischen keine neuere Version erschienen ist).

### English
- **72-Hour Reminder for Ignored Updates:** Dismissed update notifications and closed home screen update hints now automatically remind again after **72 hours** if the update is still pending.

---

## [1.5.4] - 2026-12-13

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Änderungen zum Testen des zuverlässigen 24-Stunden-Auto-Updaters (inkl. Vordergrund-Fallback) und der Update-Benachrichtigung ab `v1.5.3`.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to test the reliable 24-hour auto-updater (including foreground fallback) and update notifications from `v1.5.3`.

---

## [1.5.3] - 2026-12-13

### Deutsch
- **Zuverlässiger 24-Stunden-Update-Check:** Ergänzt `WorkManager` um einen stromsparenden Vordergrund-Check bei Rückkehr auf den Homescreen (`onResume`), sobald seit der letzten Prüfung mindestens 24 Stunden vergangen sind (inkl. 1-Stunden-Cooldown bei Netzwerkfehlern). Dadurch greift das 24h-Intervall pünktlich, auch wenn Androids Doze-Modus Hintergrundjobs verzögert.
- **ETag- & Benachrichtigungs-Fixes:** Löscht beim Zurücksetzen des Update-Caches nun auch den gespeicherten `ETag`, umgeht beim manuellen „Jetzt prüfen“ veraltete ETags und markiert Update-Versionen erst dann als benachrichtigt, wenn die System-Benachrichtigung tatsächlich angezeigt werden konnte.
- **Automatische Benachrichtigungsabfrage (Android 13+):** Fragt nach Installation/Start automatisch nach der Berechtigung zum Anzeigen eigener Update-Benachrichtigungen (`POST_NOTIFICATIONS`). Der Schalter *„Update-Benachrichtigungen“* in den Einstellungen spiegelt nun exakt den tatsächlichen Berechtigungsstatus wider und öffnet bei dauerhafter Ablehnung direkt die App-Benachrichtigungseinstellungen.

### English
- **Reliable 24-Hour Update Check:** Added a lightweight foreground fallback check on returning to the home screen (`onResume`) whenever at least 24 hours have elapsed since the last check (with a 1-hour error cooldown), ensuring the 24-hour interval runs on time even when Android Doze delays background work.
- **ETag & Notification Fixes:** Clears the stored `ETag` alongside the cached release when resetting the update cache, bypasses stale ETags on manual checks, and only records a version as notified when the system notification was actually displayed.
- **Automatic Notification Permission Prompt (Android 13+):** Automatically prompts for `POST_NOTIFICATIONS` on launch after installing/updating. The *Update notifications* switch in Settings now reflects the actual system permission state and opens Android's app notification settings if previously denied.

---

## [1.5.2] - 2026-12-13

### Deutsch
- **Automatisierte Compose-Screenshots & GitHub-README aktualisiert:** Die Einstellungs-Seiten wurden als zustandslose Compose-Komponenten herausgelöst und mit **Paparazzi** direkt aus dem echten UI-Code gerendert (`04-settings-overview.png`, `05-settings-home-gestures.png` sowie neu `08-settings-icons-wave.png` und `09-settings-system-updates.png`). Die Versionsanzeige in den Einstellungen liest nun automatisch `BuildConfig.VERSION_NAME`.

### English
- **Automated Compose Screenshots & GitHub README Update:** Extracted stateless settings UI composables and set up **Paparazzi** screenshot rendering directly from the real Compose UI (`04-settings-overview.png`, `05-settings-home-gestures.png`, plus new `08-settings-icons-wave.png` and `09-settings-system-updates.png`). The settings version footer now reads `BuildConfig.VERSION_NAME` dynamically.

---

## [1.5.1] - 2026-12-12

### Deutsch
- **24-Stunden-Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Änderungen zum automatischen Testen der täglichen Hintergrundprüfung (`WorkManager`) und des WLAN-Vorabdownloads ab `v1.5.0`.

### English
- **24-Hour Auto-Updater Verification Release:** Version-only bump with no functional changes to test automatic 24-hour background update discovery (`WorkManager`) and Wi-Fi pre-download from `v1.5.0`.

---

## [1.5.0] - 2026-12-12

### Deutsch
- **Optionale Höhenbegrenzung der Alphabet-Welle:** Unter *Icons & Alphabet-Welle* kann die Welle nun optional auf einen prozentualen Bereich vom unteren Bildschirmrand nach oben (`40 % – 100 %`, Standard bei Aktivierung `70 %`) begrenzt werden – ideal für komfortable Einhand-Bedienung mit dem Daumen. Standardmäßig bleibt die klassische Vollbild-Höhe aktiv und lässt sich über den Schalter jederzeit sofort wiederherstellen.

### English
- **Optional Alphabet Wave Height Limit:** Under *Icons & Alphabet Wave*, the wave can now optionally be anchored to the bottom edge and limited to a custom percentage of screen height (`40% – 100%`, default `70%` when enabled) for easier one-handed thumb reach. Classic full-screen height remains the default and can be restored anytime with a single toggle.

---

## [1.4.0] - 2026-12-12

### Deutsch
- **Unter-Apps / Pop-up-Ordner vollständig entfernt:** Die Funktion für Unter-Apps bzw. Pop-up-Ordner wurde aus dem App-Kontextmenü (`AppPopupSheet`), dem Datenmodell (`AppItem`), der Persistenz, dem Startup-Cache und dem JSON-Backup entfernt. Ältere Backups bleiben weiterhin kompatibel und lassen sich problemlos importieren.

### English
- **Removed Sub-Apps / Pop-Up Folders:** Completely removed the sub-apps / pop-up folders feature from the app context menu (`AppPopupSheet`), data model (`AppItem`), persistence, startup cache, and JSON backup. Older backup files remain compatible for import.

---

## [1.3.1] - 2026-12-12

### Deutsch
- **Auto-Updater-Test-Release:** Reine Versionsanhebung ohne funktionale Änderungen zur Überprüfung des in `v1.3.0` eingeführten In-App-Auto-Updaters.

### English
- **Auto-Updater Verification Release:** Version-only bump with no functional changes to verify the in-app auto-updater introduced in `v1.3.0`.

---

## [1.3.0] - 2026-12-12

### Deutsch
- **Integrierter Auto-Updater über GitHub Releases:** MinimalLauncher prüft nun direkt über die öffentlichen GitHub Releases (`fisch981/MinimalLauncher`, mit `ETag`-Caching ohne API-Limit-Verschwendung) einmal täglich per `WorkManager` auf neue stabile Versionen.
- **Automatischer Vorabdownload im WLAN:** Im ungetakteten WLAN kann die neue Release-APK automatisch in den App-Cache vorgeladen werden, sodass der System-Installer beim Tippen sofort startet (`FileProvider`). Alte Cache-APKs werden nach der Aktualisierung automatisch bereinigt.
- **Monochrome Benachrichtigung & Homescreen-Hinweis:** Verfügbare Updates werden optional über eine dezente System-Benachrichtigung sowie einen einzeiligen, pro Version ausblendbaren Homescreen-Hinweis gemeldet. Tippen öffnet den neuen `UpdateDialog` mit Versionshinweisen und Fortschrittsanzeige.
- **Neuer Abschnitt „App-Updates“:** Unter *System, Sprache & Sicherung* stehen Statusanzeige, manuelle Prüfung (*Jetzt prüfen*) sowie die drei Schalter für tägliche Prüfung, WLAN-Vorabdownload und Benachrichtigungen bereit.

### English
- **Built-in GitHub Releases Auto-Updater:** MinimalLauncher now checks `fisch981/MinimalLauncher` public GitHub Releases once daily via `WorkManager` (using `ETag` conditional requests) for new stable releases.
- **Automatic Wi-Fi Pre-Download:** On unmetered Wi-Fi, the new release APK can be pre-downloaded into the app cache so the Android system installer launches immediately via `FileProvider`. Stale cached APKs are cleaned up automatically after updating.
- **Monochrome Notification & Homescreen Hint:** Available updates are surfaced via an optional monochrome system notification and a subtle, per-version dismissible homescreen hint. Tapping opens `UpdateDialog` with release notes and download progress.
- **New "App Updates" Section:** Added status, manual check (*Check now*), and toggles for daily background checks, Wi-Fi pre-download, and notifications under *System, Language & Backup*.

---

## [1.2.4] - 2026-12-10

### Deutsch
- **Absturz bei langem Drücken in der Suche behoben:** Beim langen Drücken auf ausgeblendete (und sichtbare) Apps in den Suchergebnissen werden Suchfeld-Fokus und Tastatur (IME) nun sauber geschlossen, bevor das Kontextmenü (`AppPopupSheet`) geöffnet wird. Zudem nutzt das Bottom-Sheet entkoppelte `WindowInsets.navigationBars`, rendert in `HomeScreen` korrekt über der Suche und lädt App-Shortcuts sicher im Hintergrund (`Dispatchers.IO`).

### English
- **Fixed Crash on Long-Press in Search Results:** Long-pressing hidden (or visible) apps in search results now cleanly clears search focus and hides the soft keyboard (IME) before opening `AppPopupSheet`. The bottom sheet also decouples its `contentWindowInsets` from IME insets, renders above `SearchOverlay` in `HomeScreen`, and loads app shortcuts safely on `Dispatchers.IO`.

---

## [1.2.3] - 2026-12-02

### Deutsch
- **Keine Unter-App-Zahl (`+N`) mehr in der App-Liste:** Die Anzeige der Anzahl enthaltener Unter-Apps am rechten Rand von App-Einträgen wurde entfernt; Pop-up-Ordner selbst bleiben im Kontextmenü vollständig erhalten.

### English
- **Removed `+N` Sub-App Count Indicator:** Removed the sub-app count (`+N`) badge on the right edge of app list items while keeping pop-up folders fully intact in the context menu.

---

## [1.2.2] - 2026-12-01

### Deutsch
- **Deutlich bewussteres „Nach oben wischen“:** Die Auslöseschwelle der Geste *Nach oben wischen* auf dem Homescreen wurde auf mindestens `180 dp` bzw. `22 %` der Bildschirmhöhe (bei strengerer vertikaler Richtungsprüfung `1.5×`) angehoben, sodass die Geste nicht mehr versehentlich zu früh auslöst.

### English
- **Deliberate Swipe-Up Gesture Threshold:** Raised the Home Screen swipe-up trigger distance to `max(180 dp, 22% of viewport height)` with stricter verticality (`1.5×`) so accidental short upward swipes no longer trigger prematurely.

---

## [1.2.1] - 2026-12-01

### Deutsch
- **Automatische Rückkehr auch in der Suche:** Der konfigurierbare Inaktivitäts-Timer (*Automatisch zu Favoriten zurück*) schließt bei Inaktivität nun auch die Suchansicht und kehrt auf die Favoriten zurück (jede Eingabe, Berührung oder Scrollbewegung setzt den Timer zurück).
- **Längerer Wischweg für „Nach oben wischen“:** Die Auslöseschwelle der Geste *Nach oben wischen* auf dem Homescreen wurde von `64 dp` auf `112 dp` erhöht, um versehentliches Auslösen zu vermeiden.

### English
- **Auto-Return Extended to Search View:** The configurable inactivity timer (*Auto-return to Favorites*) now also closes the Search overlay and returns to Favorites when idle (resetting on any typing, touch, or scroll activity).
- **Longer Swipe-Up Gesture Threshold:** Increased the Home Screen swipe-up trigger distance from `64 dp` to `112 dp` to prevent accidental triggers.

---

## [1.2.0] - 2026-12-01

### Deutsch
- **Ausgeblendete Apps in der Suche finden & verwalten:** Die App-Suche findet ab sofort auch ausgeblendete Apps und markiert sie dezent mit einem monochromen *Ausgeblendet*-Hinweis. Ein langes Drücken auf ein Suchergebnis öffnet das normale Kontextmenü (inkl. *App wieder einblenden*).
- **Automatische Rückkehr aus der App-Liste zu den Favoriten:** Unter *Einstellungen → Homescreen & Apps* lässt sich über *Automatisch zu Favoriten zurück* eine Inaktivitätszeit (`5–120 s` oder `Aus`, Standard: `15 s`) festlegen, nach der der Launcher aus der App-Liste selbstständig auf den Favoriten-Homescreen zurückwechselt.

### English
- **Search & Manage Hidden Apps:** App search now also includes hidden apps with a subtle monochrome *Hidden* badge. Long-pressing any search result opens the standard context menu (with *Unhide app* for hidden apps).
- **Configurable Auto-Return from App List to Favorites:** Added an *Auto-return to Favorites* slider under *Settings → Home Screen & Apps* (`5–120 s` or `Off`, default `15 s`) that automatically returns from the app list to Favorites after inactivity.

---

## [1.1.12] - 2026-11-30

### Deutsch
- **Touch-Bereich der Alphabet-Welle bis an den Bildschirmrand erweitert:** Der `10 dp` breite inaktive Streifen zwischen linkem/rechtem Bildschirmrand und der jeweiligen Alphabet-Welle ist entfernt (`WaveScroller`-Touch-Breite von `52 dp` auf `62 dp` bis zum Rand `0 dp` erweitert), ohne die sichtbare Position der Buchstaben oder Blase zu verändern.

### English
- **Extended WaveScroller Touch Target to Screen Edges:** Removed the `10 dp` inactive gap between the left/right screen edges and the alphabet wave (widened `WaveScroller` touch area from `52 dp` to `62 dp` starting at `0 dp`), while keeping the visual letter and bubble positions unchanged.

---

## [1.1.11] - 2026-11-30

### Deutsch
- **Flüssiges Ausweichen bei der linken Welle (deaktivierbar):** Beim Berühren und Loslassen der linken Alphabet-Welle rückt die App-Liste jetzt per GPU-`graphicsLayer` und Frame-gesteuerter kubischer Ease-Out-Animation (`220 ms`, unabhängig von System-Animationen) weich nach rechts und zurück nach links. Über den neuen Schalter *Flüssiges Ausweichen (linke Welle)* unter *Einstellungen → Icons & Alphabet-Welle* jederzeit deaktivierbar (inkl. JSON-Backup/Restore).

### English
- **Smooth Toggleable Horizontal Shift for Left Alphabet Wave:** Touching and releasing the left alphabet wave now smoothly glides the app list right and back left via GPU `graphicsLayer` using the same frame-driven cubic ease-out loop (`220 ms`, independent of system animator scale). Toggleable via *Smooth list shift (left wave)* under *Settings → Icons & Alphabet Wave* (including JSON backup/restore).

---

## [1.1.10] - 2026-11-29

### Deutsch
- **Flüssiges Wellen-Scrollen deaktivierbar:** Unter *Einstellungen → Icons & Alphabet-Welle* lässt sich *Flüssiges Wellen-Scrollen* jetzt bei Bedarf ein- oder ausschalten (inkl. JSON-Backup/Restore).

### English
- **Toggleable Smooth Wave Scrolling:** Added a *Smooth wave scrolling* toggle under *Settings → Icons & Alphabet Wave* to enable or disable animated letter-to-letter gliding (including JSON backup/restore).

---

## [1.1.9] - 2026-11-29

### Deutsch
- **Unabhängige, Frame-gesteuerte Scroll-Animation auf der Welle:** Compose-eigene Scroll-Animationen (`animateScrollToItem` / `animateScrollBy`) werden von Android auf `0 ms` verkürzt, sobald die System-Animationsdauer deaktiviert oder reduziert ist. Die Buchstaben-Scroll-Animation nutzt jetzt direkt `withFrameNanos` + `SystemClock.uptimeMillis()` und gleitet dadurch auf jedem Gerät sichtbar weich.

### English
- **System-Animator-Independent Smooth Wave Scrolling:** Compose's built-in `animateScrollToItem` / `animateScrollBy` collapse to `0 ms` when Android's system animator duration scale is disabled or reduced. Letter transitions now run on a direct `withFrameNanos` + `SystemClock.uptimeMillis()` `scrollBy` loop so smooth gliding works on every device.

---

## [1.1.8] - 2026-11-29

### Deutsch
- **Sichtbar flüssiges Scrollen bei Buchstabenwechsel auf der Welle:** `LazyListState.animateScrollToItem` springt in Jetpack Compose bei negativen Zentrier-Offsets intern sofort; daher wurde auf eine explizite pixelbasierte `animateScrollBy`-Animation (`220–240 ms`, `FastOutSlowInEasing`) umgestellt, sodass die App-Liste beim Wechsel zwischen Buchstaben wirklich weich gleitet.

### English
- **Visibly Smooth Letter-to-Letter Wave Scrolling:** Replaced `LazyListState.animateScrollToItem` (which snaps immediately when given a negative centering offset) with an explicit pixel-based `animateScrollBy` animation (`220–240 ms`, `FastOutSlowInEasing`) so the app list visibly glides between letters on the alphabet wave.

---

## [1.1.7] - 2026-11-29

### Deutsch
- **Flüssiges Scrollen beim Buchstabenwechsel auf der Welle:** Beim Wechseln zwischen Buchstaben auf der Alphabet-Welle gleitet die App-Liste nun weich per `animateScrollToItem` zum Zielbereich (mit sofortigem Abbruch laufender Animationen bei schnellem Wischen), statt hart zu springen.

### English
- **Smooth Animated Scrolling Between Alphabet Wave Letters:** Switching between letters on the alphabet wave now smoothly animates the app list (`animateScrollToItem`, cancelling in-flight scrolls on fast scrubbing) instead of jumping abruptly.

---

## [1.1.6] - 2026-11-26

### Deutsch
- **Zeilenumbrüche in Buttons & Auswahlfeldern behoben:** Im Dialog *App umbenennen* nutzt der Dialog nun komfortable Breite mit einzeiligen Aktionen (`Zurücksetzen`, `Abbrechen`, `Speichern`), sodass der *Speichern*-Button nicht mehr umbricht. Zudem sind auch der Standard-Launcher-Button, die Position-/Sprach-Auswahlfelder, die Statistik-Zähler sowie die Buttons im Icon-Picker und Favoriten-Dialog einzeilig abgesichert.

### English
- **Fixed Button & Selector Text Wrapping:** Updated `RenameAppDialog` with `usePlatformDefaultWidth = false`, comfortable horizontal margins, and single-line action labels (`Reset`, `Cancel`, `Save`) so *Save* never wraps mid-word. Also hardened the default launcher button, wave-position and language selector chips, usage-stats counters, and action buttons in `IconPickerDialog` and `FavoritesSelectionDialog` against unintended wrapping.

---

## [1.1.5] - 2026-11-25

### Deutsch
- **Vertikales Zucken beim Entsperren & App-Wechsel behoben:** Die Root-Fläche nutzt jetzt stabile `*IgnoringVisibility`-Insets (`WindowInsets.navigationBarsIgnoringVisibility` bei ausgeblendeter Statusleiste bzw. `WindowInsets.systemBarsIgnoringVisibility` sonst), sodass temporäre Sichtbarkeitswechsel von Status- oder Navigationsleiste (z. B. beim Entsperren vom Sperrbildschirm oder beim Zurückkehren aus Apps) keinen Layout-Versatz mehr auslösen. Zudem wird `applyStatusBarVisibility` bereits in `onResume` angewendet und redundantes `scrollToItem(0)` übersprungen.

### English
- **Fixed Vertical Lockscreen & App-Return Layout Twitch:** Root `Surface` now uses stable `*IgnoringVisibility` insets (`WindowInsets.navigationBarsIgnoringVisibility` when status bar is hidden, `WindowInsets.systemBarsIgnoringVisibility` otherwise) so transient bar-visibility transitions on lockscreen unlock or app return never shift the vertically centered Home Screen. Also applies `applyStatusBarVisibility` immediately in `onResume` and skips redundant `scrollToItem(0)` calls.

---

## [1.1.4] - 2026-11-25

### Deutsch
- **Zucken beim Entsperren aus dem Sperrbildschirm behoben:** `HeaderWidget`, `LauncherNotificationService`, `MediaSessionHelper` und `AppRepository` pausieren im Hintergrund nicht mehr über `onStop`/`ON_STOP`, sodass Uhrzeit, Akku, Lade-Blitz, Benachrichtigungen und Media-Widget beim Entsperren bereits aktuell sind und das Layout nicht mehr kurz springt. Die übrigen Energiespar-Optimierungen (selektive Broadcast-Auswertung, Debouncing, `StartupCache`-Signaturprüfung, GPU-`WaveScroller`-Fade, Bitmap-Caching) bleiben vollständig erhalten.
- **Standby-/Entsperr-Einblenden entfernt:** Das in `v1.1.3` testweise eingeführte Einblenden nach dem Entsperren sowie die zugehörige Einstellung wurden wieder entfernt.

### English
- **Fixed Lockscreen-Return Layout Twitch:** Removed `onStop`/`ON_STOP` listener freezing in `HeaderWidget`, `LauncherNotificationService`, `MediaSessionHelper`, and `AppRepository` so header, notifications, and media state stay current before unlock and never cause a post-unlock jump. All twitch-free power optimizations (selective broadcast handling, debouncing, `StartupCache` signature gating, GPU `WaveScroller` fade, bitmap caching) remain active.
- **Removed Wake/Unlock Fade-In:** Removed the experimental wake/unlock fade-in animation and its settings introduced in `v1.1.3`.

---

## [1.1.3] - 2026-11-25

### Deutsch
- **Sanftes Einblenden nach Standby & Sperrbildschirm:** Beim Entsperren bzw. Aufwecken des Smartphones blendet sich der Homescreen per GPU-Animation (`graphicsLayer`) weich aus reinem Schwarz ein.
- **Deaktivierbar & in der Dauer einstellbar:** Unter *Einstellungen → Homescreen & Apps* lässt sich *Sanftes Einblenden* ein-/ausschalten und die Einblend-Dauer stufenlos zwischen `200 ms` und `2000 ms` (Standard: `500 ms`) anpassen (inkl. JSON-Backup/Restore).

### English
- **Smooth Wake & Unlock Fade-In:** Smoothly fades in the home screen from pure black via GPU `graphicsLayer` when waking or unlocking the device.
- **Toggleable & Adjustable Duration:** Under *Settings → Home Screen & Apps*, *Smooth fade-in* can be toggled on/off and its duration adjusted from `200 ms` to `2000 ms` (default: `500 ms`), including JSON backup/restore support.

---

## [1.1.2] - 2026-11-25

### Deutsch
- **Monochromes Lade-Symbol im Header:** Solange das Gerät lädt, erscheint direkt hinter der Akku-Prozentanzeige ein dezentes weißes Blitz-Symbol (`Icons.Filled.Bolt`) im einheitlichen Weiß-auf-Schwarz-Design.
- **Akku- & Energie-Optimierung (ohne Funktions- oder Anzeige-Einschränkung):**
  - **Lifecycle-gebundene Header-Broadcasts:** Uhrzeit-, Datums-, Akku- und Wecker-Empfänger (`HeaderWidget`) sind nur noch aktiv, solange der Launcher sichtbar ist (`ON_START`–`ON_STOP`), verarbeiten Events selektiv (Akku-Updates aktualisieren nur noch den Akkustand) und verwenden `SimpleDateFormat`-Instanzen wieder.
  - **Foreground-Gating & Debouncing für Benachrichtigungen:** Im Hintergrund oder bei ausgeschaltetem Display führt `LauncherNotificationService` keine Binder-IPCs oder Ranking-Scans mehr aus, sondern merkt sich Änderungen leichtgewichtig und synchronisiert sofort beim Rückkehren auf den Homescreen; im Vordergrund werden Bursts mit 120 ms gebündelt.
  - **MediaSession-Listener an Lifecycle & Einstellung gekoppelt:** Der Media-Listener pausiert automatisch im Hintergrund (`onStop`) sowie bei deaktiviertem Media-Widget (`showMedia = false`).
  - **Startup-Cache ohne unnötige Flash-Schreibvorgänge:** `StartupCache.saveSnapshot` wird nur noch ausgeführt, wenn sich Favoriten, Ordner-Icons oder verfügbare Buchstaben wirklich geändert haben (nicht mehr bei jedem normalen App-Start).
  - **Debounced App-Updates:** Hintergrund-Paketänderungen (z. B. Play-Store-Updates) werden auf den nächsten Vordergrund-Aufruf verschoben und per 400 ms Debounce gebündelt.
  - **GPU-effizientes WaveScroller-Fading & Bitmap-Caching:** Das 1,8-s-Ausblenden der Buchstabenleiste läuft über `graphicsLayer` ohne 120-Hz-Text-Rekomposition (und wird bei 100 % Deckkraft komplett übersprungen); App-Icons werden in `AppListItem` per `remember(app.icon)` gecacht.

### English
- **Monochrome Charging Indicator in Header:** Displays a subtle white lightning bolt (`Icons.Filled.Bolt`) directly after the battery percentage while charging, matching the strict monochrome design.
- **Battery & Power Efficiency Optimizations (Zero Functional or Visual Trade-offs):**
  - **Lifecycle-Bound Selective Header Broadcasts:** `HeaderWidget` receivers now register only while the launcher is visible (`ON_START`–`ON_STOP`), handle battery and alarm broadcasts selectively without redundant date/alarm work, and reuse `SimpleDateFormat` instances.
  - **Foreground-Gated & Debounced Notification Sync:** While the launcher is in the background or the screen is off, `LauncherNotificationService` skips Binder IPC scans and records a lightweight pending flag, syncing immediately on return; foreground bursts are debounced (120 ms).
  - **Lifecycle- & Setting-Aware MediaSession Listener:** `MediaSessionHelper` automatically stops listening in `onStop` and whenever the media widget is disabled (`showMedia = false`).
  - **Signature-Gated StartupCache Writes:** `StartupCache.saveSnapshot` now only runs when favorites, folder icons, or available letters actually change rather than re-encoding PNGs on every app launch.
  - **Debounced Background App Refreshes:** Package add/change/remove callbacks during background Play Store updates are deferred until foreground return and debounced (400 ms).
  - **GPU-Only WaveScroller Fade & Bitmap Caching:** `WaveScroller` idle fading uses `graphicsLayer` alpha without 120 Hz text recomposition (and skips the animation loop at 100% idle opacity), and `AppListItem` caches `asImageBitmap()` per icon instance.

---

## [1.1.1] - 2026-11-24

### Deutsch
- **Einheitliche Header-Darstellung für Datum, Akku & Wecker:** Die Prozentanzeige des Akkus sowie die Trennpunkte (`•`) und Wecker-Uhrzeit im Header verwenden jetzt exakt dieselbe Schriftgröße und Helligkeit (`GrayLight`) wie das Datum, sodass nichts mehr blasser oder dünner wirkt.

### English
- **Consistent Header Styling for Date, Battery & Alarm:** Aligned battery percentage, separator dots (`•`), and next-alarm time in the header to the exact same font size and brightness (`GrayLight`) as the date so the battery indicator no longer appears dimmer or thinner.

---

## [1.1.0] - 2026-11-24

### Deutsch
- **Akku-Optimierung im Header (Event-gesteuert statt 1-Sekunden-Schleife):** Uhrzeit, Datum, Akkustand und Wecker-Anzeige reagieren jetzt ausschließlich auf System-Events (`ACTION_TIME_TICK`, `ACTION_BATTERY_CHANGED`, `ACTION_NEXT_ALARM_CLOCK_CHANGED`, `ON_RESUME`) – 60× weniger Hintergrund-Wakeups bei vollem Funktionsumfang.
- **Nächster aktiver Wecker im strengen Weiß-auf-Schwarz-Design:** Neben Datum und Akku wird optional der nächste gestellte System-Wecker mit rein monochromem Vektor-Symbol (ohne farbige Emojis) angezeigt und lässt sich direkt antippen (konfigurierbar unter *Header & Widgets*).
- **Dezenter Zähler für aktive Benachrichtigungen:** Hat eine App mehrere aktive Benachrichtigungen, wird dezent ein monochromer Zähler (`· N`) angezeigt – ohne Doppelzählung von Gruppen-Zusammenfassungen und abschaltbar unter *Benachrichtigungen*.
- **Konfigurierbare Homescreen-Gesten (inkl. *„Keine Aktion“*):** Unter *Homescreen & Apps* lassen sich *Nach unten wischen*, *Nach oben wischen* und *Doppeltipp auf freien Bereich* individuell belegen (*Keine Aktion*, *Benachrichtigungen*, *Suche*, *Alle Apps*).
- **R8 Code- & Resource-Shrinking aktiviert:** Deutlich kompaktere Release-APK und schnellerer App-Start bei vollständiger Erhaltung sämtlicher Funktionen, Icon-Packs, Nova-Imports und Einstellungen.

### English
- **Event-Driven Header Battery Optimization:** Replaced the 1-second header polling loop with system broadcast listeners (`ACTION_TIME_TICK`, `ACTION_BATTERY_CHANGED`, `ACTION_NEXT_ALARM_CLOCK_CHANGED`) and `ON_RESUME` refresh, cutting idle wakeups by 60× with zero loss of responsiveness.
- **Strict Monochrome Next Active Alarm Indicator:** Optionally shows the next scheduled system alarm (`AlarmManager`) in the header using a crisp monochrome white-on-black vector icon (no color emojis) that opens alarms when tapped, configurable under *Header & Widgets*.
- **Subtle Active Notification Counter:** Displays a monochrome count (`· N`) when an app has multiple active notifications, excluding redundant synthetic group summaries and toggleable under *Notifications*.
- **Configurable Home Screen Gestures (Including *“No action”*):** Added gesture selectors under *Home Screen & Apps* for *Swipe down*, *Swipe up*, and *Double-tap on empty space* (*No action*, *Notifications*, *Search*, *All apps*).
- **R8 Code & Resource Shrinking:** Enabled safe R8 minification and resource shrinking for release builds to significantly reduce APK size and speed up startup while preserving 100% of launcher features.

---

## [1.0.39] - 2026-11-24

### Deutsch
- **Einheitliche Schriftart für Suche, Favoriten, Einstellungen & Dialoge:** Die gewählte App-Schriftart (z. B. *Dünn*, *Serif* oder *Monospace*) wird nun auch auf die Aktionen am Ende des App-Drawers (*Suche*, *Favoriten bearbeiten*, *Launcher-Einstellungen*), den *Suche*-Button auf dem Homescreen, das Such-Overlay (Eingabefeld & Ergebnisliste), die Favoriten-Auswahl sowie das App-Pop-up-Menü angewendet. Zudem übernimmt der Medienplayer im Header die gewählte Uhrzeit-/Datums-Schriftart.

### English
- **Consistent Font Family Across Search, Favorites, Settings Actions & Dialogs:** The selected app font family (e.g., *Thin*, *Serif*, or *Monospace*) is now also applied to the App Drawer footer actions (*Search*, *Edit favorites*, *Launcher settings*), the bottom Home Screen *Search* action, the Search Overlay input/placeholder/settings result, `FavoritesSelectionDialog`, and `AppPopupSheet`. The Header media player now also uses the Clock & Date font family.

---

## [1.0.38] - 2026-11-24

### Deutsch
- **Einstellungen komplett in 7 übersichtliche Kategorien unterteilt:** Die Hauptseite der Launcher-Einstellungen dient nun als aufgeräumtes Auswahlmenü. Jede Kategorie öffnet auf einer eigenen Unterseite:
  - *Homescreen & Apps* (Favoriten, zuletzt benutzte Apps, ausgeblendete Apps, Schnellaktionen unten, Haltezeit)
  - *Header & Widgets* (Uhrzeit, Datum, Akku, Medienplayer, Statusleiste ausblenden)
  - *Benachrichtigungen* (Apps mit Benachrichtigungen, Vorschautexte, System-Benachrichtigungszugriff)
  - *Schriftarten & Größen* (eigene Unterseite mit fixierter Live-Vorschau)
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
- **Kein App-Menü mehr beim Wischen:** Horizontales Wischen über App-Einträge öffnet den Eigenschaften-Dialog nicht mehr – dieser wird ab sofort ausschließlich durch Gedrückthalten geöffnet. (Bei Einträgen mit aktiver Benachrichtigung verwirft das Wischen weiterhin nur die Benachrichtigung.)
- **Einstellbare Haltezeit:** In den *Launcher-Einstellungen → Homescreen & Apps* lässt sich nun per Schieberegler festlegen, wie lange ein App-Eintrag gedrückt gehalten werden muss (`250 ms` bis `2000 ms`, Standard `500 ms`; inklusive Sicherung im `.json`-Backup).

### English
- **No App Menu on Horizontal Swipe:** Swiping across app entries never opens the properties pop-up menu anymore — it now opens strictly on long-press. (Swiping left or right on entries with active notifications continues to dismiss the notification banner only.)
- **Configurable Long-Press Duration:** Added a hold-duration slider (`250 ms` to `2000 ms`, default `500 ms`) under *Launcher Settings → Home Screen & Apps*, persisted in DataStore and included in `.json` backups.

---

## [1.0.36] - 2026-11-24

### Deutsch
- **Direkte Benachrichtigungs-Aktionen (z. B. *„Weckruf löschen“*):** Echte One-Tap-Aktionen aktiver Benachrichtigungen (wie *„Weckruf löschen“*, *„Als gelesen markieren“*, *„Löschen“* oder *„Archivieren“*) werden nun als dezente monochrome Text-Chips direkt unter der Benachrichtigungsvorschau (sowie im App-Pop-up-Menü) angezeigt.
- **Saubere Trennung von Wischgeste & Aktion:** Durch Tippen auf einen Aktions-Chip wird das System-`PendingIntent` der jeweiligen App ausgeführt (so wird ein Wecker für diesen Tag wirklich deaktiviert); Wischen nach links oder rechts verwirft weiterhin nur das Benachrichtigungsbanner. Antwort-Aktionen (`RemoteInput`) werden bewusst ausgefiltert.

### English
- **Inline One-Tap Notification Actions (e.g., *“Dismiss alarm”*):** Non-reply Android notification actions (such as Clock’s *“Dismiss alarm”*, *“Mark as read”*, *“Delete”*, or *“Archive”*) are now shown as subtle monochrome hairline chips directly underneath notification previews (and inside the app pop-up sheet).
- **Clear Separation from Swipe Dismiss:** Tapping an action chip invokes the app’s actual action `PendingIntent` (so an upcoming alarm is genuinely skipped/dismissed), while swiping left or right continues to dismiss only the notification banner. Inline reply actions (`RemoteInput`) are excluded.

---

## [1.0.35] - 2026-11-24

### Deutsch
- **Benachrichtigungen auch für ausgeblendete & System-Apps anzeigen:** Aktive Benachrichtigungen von ausgeblendeten Apps (z. B. *Uhr – Anstehender Weckruf*) sowie von Paketen ohne direktes App-Drawer-Icon werden nun zwischen Datum und Favoriten angezeigt, lassen sich per Tap direkt öffnen und per Wischgeste nach links oder rechts löschen. Im App-Drawer bleiben ausgeblendete Apps weiterhin verborgen.
- **Vorrang für `CATEGORY_ALARM`:** Wecker-Benachrichtigungen werden auch dann erfasst, wenn der Hersteller-Wecker sie als Vordergrunddienst (`FLAG_FOREGROUND_SERVICE`) oder mit niedriger Priorität (`IMPORTANCE_MIN`) postet.

### English
- **Show Notifications for Hidden & Non-Launcher Apps:** Active notifications belonging to hidden apps (e.g., *Clock – Upcoming alarm*) or packages without a launcher activity now appear cleanly between the date and Favorites, launch when tapped, and dismiss when swiped left or right, while remaining hidden in the A–Z app drawer.
- **Priority Handling for `CATEGORY_ALARM`:** Alarm notifications are always tracked even when posted with `FLAG_FOREGROUND_SERVICE` or `IMPORTANCE_MIN`.

---

## [1.0.34] - 2026-11-24

### Deutsch
- **Anstehende Wecker & verwerfbare laufende Benachrichtigungen unterstützt:** Benachrichtigungen wie *„Uhr – Anstehender Weckruf“* (`CATEGORY_ALARM`) sowie ab Android 14 vom Nutzer wegwischbare App-Benachrichtigungen ohne `FLAG_FOREGROUND_SERVICE` / `FLAG_NO_CLEAR` erscheinen nun in der Launcher-Benachrichtigungsliste und werden beim Wischen nach links oder rechts direkt in der Systemleiste gelöscht.
- **Geister-Filter bleibt streng:** Mediensteuerungen (`MediaStyle` / `EXTRA_MEDIA_SESSION`), laufende Vordergrunddienste (VPN, Sync usw.), niedrig priorisierte Stumm-Meldungen und reine System-Hinweise werden weiterhin herausgefiltert.

### English
- **Upcoming Alarms & Android 14+ Dismissible Ongoing Notifications Supported:** Actionable ongoing app notifications such as Clock’s *“Upcoming alarm”* (`CATEGORY_ALARM`) and Android 14+ user-dismissible ongoing app notifications (without `FLAG_FOREGROUND_SERVICE` or `FLAG_NO_CLEAR`) now show up in MinimalLauncher and can be swiped left or right to dismiss them from the system shade.
- **Strict Ghost Filtering Preserved:** Media playback resumption controls (`MediaStyle` / `EXTRA_MEDIA_SESSION`), persistent foreground services, `IMPORTANCE_MIN` items, and Android/SystemUI ongoing chrome remain excluded.

---

## [1.0.33] - 2026-11-23

### Deutsch
- **„Geister“- & Medien-Benachrichtigungen behoben:** Android-Mediensteuerungen (`MediaStyle`, `CATEGORY_TRANSPORT`, `EXTRA_MEDIA_SESSION` wie z. B. Podcast- oder Musik-Player nach dem Wegwischen aus der Systemleiste) sowie nicht-löschbare Service-Benachrichtigungen (`FLAG_NO_CLEAR` / `isClearable == false`) werden in der Launcher-Benachrichtigungsliste herausgefiltert, da Medien bereits direkt im Header gesteuert werden.
- **Zuverlässiges Synchronisieren & Verwerfen:** Beim Zurückkehren zum Launcher wird der `NotificationListenerService` aktiv abgeglichen (bzw. per `requestRebind` neu verbunden), und per Wischgeste verworfene Benachrichtigungen verschwinden sofort auch lokal, selbst wenn das System eine Entfernung verzögert.

### English
- **Filtered Ghost Media & Non-Clearable Notifications:** Excluded Android `MediaStyle` / `CATEGORY_TRANSPORT` / `EXTRA_MEDIA_SESSION` media-resumption controls (such as podcast or music players lingering after shade dismissal) as well as non-clearable service notifications (`FLAG_NO_CLEAR` / `!isClearable`), since media controls already live in the header widget.
- **Reliable Resume Sync & Immediate Dismissal:** Returning to the launcher now re-syncs active notifications (or calls `requestRebind` if unbound), and any displayed notification row can be swiped left or right with immediate local suppression until superseded by a newer notification.

---

## [1.0.32] - 2026-11-23

### Deutsch
- **Benachrichtigungen per Wischgeste löschen:** Bei Apps mit aktiven Benachrichtigungen (sowohl in der Benachrichtigungsliste als auch in Favoriten, „Zuletzt benutzt“ und im App-Drawer) können die zugehörigen Benachrichtigungen nun einfach durch Wischen nach links oder rechts verworfen werden – inklusive dezentem `NotificationsOff`-Indikator und haptischem Feedback.
- **Saubere Gruppensortierung:** Aktuelle Einzelbenachrichtigungen werden vor Gruppen-Zusammenfassungen angezeigt, sodass gelöschte Konversationen vollständig verschwinden und die Vorschau immer die neueste Meldung zeigt. Bei Apps ohne löschbare Benachrichtigung bleibt „Wisch nach rechts = App-Menü“ wie gewohnt erhalten.

### English
- **Swipe Left or Right to Dismiss Notifications:** Swiping left or right on any app entry displaying an active notification (in the active-notifications list as well as Favorites, Recently Used, and the App Drawer) now dismisses that app's clearable notifications, complete with a subtle `NotificationsOff` reveal icon and haptic feedback.
- **Smart Group Ordering & Fallback Preservation:** Individual newest notifications rank ahead of group summaries, grouped notifications are cleared completely from the system shade, and apps without clearable notifications preserve swipe-right to open the app menu.

---

## [1.0.31] - 2026-11-23

### Deutsch
- **Ausgewählte Buchstaben in der Bildschirmmitte zentriert:** Beim Wählen oder Ziehen eines Buchstabens auf der linken oder rechten Buchstabenwelle erscheinen der Abschnitts-Header und die zugehörigen Apps nun vertikal zentriert in der Bildschirmmitte statt am oberen Rand.
- **Saubere Zentrierung von `A` bis `Z`/`#`:** Dynamische Abstände am Anfang und Ende der App-Liste sowie eine nahtlose Übergangs-Positionierung beim Wechsel vom Homescreen in den App-Drawer sorgen dafür, dass auch der erste und letzte Buchstabe mittig im Blickfeld liegen.

### English
- **Vertically Centered Wave-Selected Letter Sections:** Selecting or scrubbing any letter on the left or right alphabet wave now positions that letter's section header and app entries in the vertical middle of the screen rather than at the top edge.
- **Clean Edge-Letter & Transition Handling (`A` to `Z`/`#`):** Viewport-proportional top and bottom list spacers plus deferred first-frame drawer scrolling ensure the very first letter (`A`), trailing letters (`Z`/`#`), and the initial Home-to-Drawer switch all land comfortably centered.

---

## [1.0.30] - 2026-11-23

### Deutsch
- **Nutzungsstatistik als eigene Unterseite (`UsageStatsSubScreen`):** Die Wellen-Statistik (Links/Rechts), die meistgenutzten Apps inkl. `+ Favorit`-Schaltfläche und „Statistik zurücksetzen“ liegen nun übersichtlich auf einer eigenen Unterseite.
- **Einstellungen sinnvoll neu strukturiert:** Die Hauptseite ist klar nach Themen geordnet (*Standard-App*, *Homescreen & Apps*, *Header & Benachrichtigungen*, *Erscheinungsbild & Wave Scroller*, *Statistik & Sprache*, *Sicherung & Import*).

### English
- **Dedicated Usage Statistics Subpage (`UsageStatsSubScreen`):** Moved wave side usage analytics, top launched apps with `+ Favorite` toggles, and “Reset statistics” to their own full-screen subpage.
- **Reorganized Main Settings Screen:** Grouped main Settings logically by category (*Default App*, *Home Screen & Apps*, *Header & Notifications*, *Appearance & Wave Scroller*, *Statistics & Language*, *Backup & Import*).

---

## [1.0.29] - 2026-11-23

### Deutsch
- **Apps mit aktiven Benachrichtigungen auf dem Homescreen:**
  - Zeigt Nicht-Favoriten-Apps mit aktiven Benachrichtigungen dynamisch zwischen Datum/Header und der Favoritenliste (sortiert nach neuester Benachrichtigung inkl. direktem App-Start, Benachrichtigungstext/Punkt und Pop-up-Menü, getrennt durch eine dezente Linie).
  - Besonders praktisch bei ausgeblendeter System-Statusleiste; in den Einstellungen unter *„Widgets & Benachrichtigungen → Apps mit Benachrichtigungen anzeigen“* deaktivierbar und im `.json`-Backup (`showNotificationApps`) gespeichert.

### English
- **Active Notification Apps on Home Screen:**
  - Dynamically lists non-favorite apps with active notifications between the date/header and Favorites (sorted by newest notification with direct launch, notification preview/dot, and pop-up actions, separated by a subtle divider).
  - Especially useful when the system status bar is hidden; toggleable via Settings → *“Widgets & Notifications → Show apps with notifications”* and persisted in `.json` backups (`showNotificationApps`).

---

## [1.0.28] - 2026-11-23

### Deutsch
- **Einstellbarer Zeilenabstand für App-Listen:**
  - Neuer Schieberegler *„Zeilenabstand“* (`2`–`18 dp`, Standard: `8 dp`) unter „Einstellungen → Schriftarten & Größen“ (`TypographySubScreen`) inkl. zwei-zeiliger Live-Vorschau in der fixierten Vorschaukarte.
  - Wirkt direkt in Favoriten, „Zuletzt benutzt“, App-Drawer sowie Suche und wird im `.json`-Backup (`appRowSpacingDp`) mitgesichert.

### English
- **Adjustable App List Line Spacing:**
  - Added a *“Line spacing”* slider (`2`–`18 dp`, default: `8 dp`) under Settings → “Fonts & sizes” (`TypographySubScreen`) with a two-row live preview in the pinned preview card.
  - Applies across Favorites, Recently used, App Drawer, and Search, and is persisted in `.json` backups (`appRowSpacingDp`).

---

## [1.0.27] - 2026-11-23

### Deutsch
- **Fixierte Schriftarten-Vorschau:** Der Vorschau-Bereich in „Schriftarten & Größen“ (`TypographySubScreen`) bleibt nun fest am oberen Rand unter der Titelleiste stehen, während die Einstellungen darunter gescrollt werden können.

### English
- **Pinned Font Live Preview:** Fixed the live preview card at the top of Settings → “Fonts & sizes” (`TypographySubScreen`) so it remains visible while scrolling through the controls below.

---

## [1.0.26] - 2026-11-23

### Deutsch
- **Schriftarten & Schriftgrößen auf eigener Unterseite (`TypographySubScreen`):**
  - Neuer Menüpunkt *„Schriftarten & Größen“* in den Einstellungen (unter „Erscheinungsbild & Wave Scroller“) mit Live-Vorschau.
  - Separate Auswahl der Schriftart (`Standard`, `Schmal`, `Dünn`, `Serif`, `Monospace`, `Handschrift`) für **App-Namen**, **Uhrzeit & Datum** sowie die **Buchstaben der Alphabet-Welle** (`LauncherFont`).
  - Alle Schriftgrößen gebündelt auf dieser Unterseite einstellbar: App-Namen (`13`–`24 sp`), Uhrzeit (`28`–`84 sp`), Datum & Akku (`11`–`24 sp`) und Wellen-Buchstaben (`9`–`16 sp`) – inklusive `.json`-Backup-Unterstützung.
- **Minimalismus-Erweiterungen auf dem Homescreen:**
  - **Reiner Text-Modus (`showAppIcons`):** App-Icons lassen sich in den Einstellungen unter *„Erscheinungsbild & Wave Scroller“* komplett ausblenden (bei aktiven Benachrichtigungen erscheint ein dezenter weißer Punkt direkt neben dem App-Namen).
  - **System-Statusleiste ausblendbar (`hideStatusBar`):** Blendet Uhrzeit und System-Icons oben am Bildschirmrand über `WindowInsetsControllerCompat` aus (durch Herunterwischen vom oberen Rand kurzzeitig einblendbar).
  - **Untere Aktionsleiste ausblendbar (`showBottomActions`):** Suche & Zahnrad unten auf der Favoriten-Seite lassen sich optional ausblenden (weiterhin am Ende der App-Liste erreichbar).
  - **Benachrichtigungs-Ruhemodus (`showNotificationPreview`):** Blendet Nachrichtentexte unter den App-Namen aus und belässt nur den weißen Benachrichtigungspunkt.
- **Medienplayer-Verbesserungen:**
  - **Direktklick auf den Titel/Interpreten:** Antippen im Header öffnet direkt die abspielende Medien-App.
  - **Sofortige Aktivierung nach Berechtigung:** `MediaSessionHelper` aktualisiert die aktive Session automatisch in `onResume()`, sobald der Benachrichtigungszugriff erteilt wurde.
- **Einstellungen:**
  - **Ausgeblendete Apps als eigene Unterseite:** Statt einer langen Liste direkt am Ende der Einstellungen führt dort nun ein einzelner Menüpunkt *„Ausgeblendete Apps“* auf eine eigene Unterseite.

### English
- **Dedicated Fonts & Sizes Subpage (`TypographySubScreen`):**
  - Added a single *“Fonts & sizes”* entry under Settings → “Appearance & Wave Scroller” with a live monochrome preview.
  - Independent font family selection (`Default`, `Condensed`, `Thin`, `Serif`, `Monospace`, `Cursive`) for **App names**, **Clock & Date**, and **Alphabet wave letters** (`LauncherFont`).
  - Consolidated all font size sliders onto this subpage: app names (`13`–`24 sp`), clock (`28`–`84 sp`), date & battery (`11`–`24 sp`), and wave letters (`9`–`16 sp`), all persisted in `.json` backups.
- **Minimalist Home Screen Controls:**
  - **Text-only mode (`showAppIcons`):** Toggle hiding app icons under Settings → “Appearance & Wave Scroller” (apps with active notifications display a subtle white dot next to their label).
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
- **Layout-Feinschliff für „Zuletzt benutzt“:** Der Pfeil zum Ein- und Ausklappen der zuletzt benutzten Apps sitzt auf dem Homescreen nun direkt hinter dem Text „Zuletzt benutzt“ (`6.dp` Abstand) statt am rechten Bildschirmrand.

### English
- **Recent Apps Layout Polish:** Placed the expand/collapse arrow right after the “Recently used” label (`6.dp` spacing) on the home screen instead of aligning it to the far right edge.

---

## [1.0.24] - 2026-11-23

### Deutsch
- **Datum & Uhrzeit optional ausblendbar:**
  - Neue Schalter *„Uhrzeit im Header anzeigen“* und *„Datum im Header anzeigen“* in den Einstellungen unter „Widgets & Benachrichtigungen“.
  - Ist das Datum ausgeblendet, erscheint der Akkustand sauber ohne führenden Trennpunkt (`XX%`); sind alle Header-Elemente ausgeblendet, entsteht oben kein unnötiger Leerraum.
- **Einstellbare Uhrzeit-Größe:**
  - Neuer Schieberegler *„Größe der Uhrzeit“* (`28`–`84 sp`, Standard: `52 sp`) in den Einstellungen – inklusive automatischer Sicherung im `.json`-Backup (`LauncherBackupData`).

### English
- **Optional Clock & Date Visibility:**
  - Added *“Show clock in header”* and *“Show date in header”* switches under Settings → “Widgets & Notifications”.
  - When the date is hidden, battery level renders cleanly without a leading separator bullet; when all header widgets are hidden/inactive, no empty header padding is reserved.
- **Adjustable Clock Size:**
  - Added a *“Clock size”* slider (`28`–`84 sp`, default: `52 sp`) in Settings, also persisted in the `.json` backup format (`LauncherBackupData`).

---

## [1.0.23] - 2026-11-23

### Deutsch
- **Eigenes MinimalLauncher Backup & Restore (.json):**
  - Neuer Bereich „Sicherung & Wiederherstellung“ in den Einstellungen zum vollständigen Exportieren und Wiederherstellen aller Launcher-Daten über Androids System-Dateiauswahl (`CreateDocument` / `OpenDocument`).
  - Sichert Favoriten, Pop-up-Ordner (Unter-Apps), umbenannte App-Namen, ausgeblendete Apps, manuell gewählte/importierte Icons (inkl. Base64-PNGs), Wave-Scroller-Position & Ruhehelligkeit, Sprache, Header-Schalter, Zuletzt-benutzt-Historie sowie Nutzungsstatistiken in einer einzigen `.json`-Datei.
  - Neuer reiner Kotlin-Codec (`LauncherBackupCodec`) inklusive Round-Trip-Unit-Tests (`LauncherBackupCodecTest`).

### English
- **MinimalLauncher JSON Backup & Restore:**
  - Added a “Backup & Restore” section in Settings to export and restore the complete launcher configuration using Android’s Storage Access Framework (`CreateDocument` / `OpenDocument`).
  - Persists favorites, pop-up folders (sub-apps), custom app names, hidden apps, custom/imported icons (including Base64 PNG payloads), wave scroller side & idle brightness, app language, header toggles, recent app history, and usage statistics in a single `.json` file.
  - Added pure-Kotlin `LauncherBackupCodec` with unit test coverage (`LauncherBackupCodecTest`).

---

## [1.0.22] - 2026-11-23

### Deutsch
- **Zweisprachige Benutzeroberfläche (Deutsch & Englisch):**
  - Alle Texte der App (Homescreen, Suche, Pop-up-Menüs, Dialoge, Datumsformat und Nova-Backup-Fehlermeldungen) sind nun vollständig auf **Deutsch** und **Englisch** verfügbar.
  - **Systemsprache als Standard:** Im Modus *System* wird automatisch die Gerätesprache übernommen (`de` -> Deutsch; alle anderen Sprachen fallen auf Englisch zurück).
  - **Manuelle Sprachwahl:** In den Einstellungen unter „Erscheinungsbild & Wave Scroller“ lässt sich die Sprache jederzeit zwischen `System`, `Deutsch` und `English` umschalten.
- **Einstellungen:** Der Zusatzhinweis neben der Versionsnummer am Seitenende wurde entfernt (`MinimalLauncher v1.0.22`).

### English
- **Bilingual User Interface (English & German):**
  - All in-app strings (Home screen, Search, Pop-up sheets, Dialogs, Date formatting, and Nova backup error messages) are now fully localized in **English** and **German**.
  - **System Language Default:** In *System* mode, MinimalLauncher automatically uses the device locale (`de` -> German; all other languages fall back to English).
  - **Manual Language Selector:** Added a `System` / `Deutsch` / `English` language toggle in Settings under “Appearance & Wave Scroller”.
- **Settings:** Removed the extra tag next to the version display in the settings footer (`MinimalLauncher v1.0.22`).

---

## [1.0.21] - 2026-11-23

### Deutsch
- **Veröffentlichungs-Vorbereitung & Sicherheit:**
  - `app.keystore` und Signatur-Passwörter aus Git bzw. `app/build.gradle.kts` entfernt; lokale Builds lesen stattdessen `keystore.properties` bzw. Umgebungsvariablen (mit sauberem Debug-Fallback für externe Builds).
  - `MIT License` (`LICENSE`) hinzugefügt und in `README.md` verlinkt.
  - Regionalen Testnamen aus `NovaBackupParserTest` sowie benutzerspezifischen Pfad in `push.ps1` durch neutrale bzw. portablere Werte ersetzt.

### English
- **Public Repository Readiness & Security:**
  - Removed `app.keystore` and signing passwords from Git and `app/build.gradle.kts`; local release signing now reads from gitignored `keystore.properties` or environment variables (with clean debug fallback for external contributors).
  - Added `MIT License` (`LICENSE`) and linked it in `README.md`.
  - Replaced regional sample package names in `NovaBackupParserTest` and machine-specific path in `push.ps1` with neutral/portable values.

---

## [1.0.20] - 2026-11-23

### Deutsch
- **Dokumentation & Bereinigung:** `README.md` und `CHANGELOG.md` vollständig zweisprachig (Deutsch & Englisch) aufgebaut, `push.ps1`-Vorlage auf zweisprachige Changelog-Einträge umgestellt sowie alle Verweise auf externe Launcher-Marken oder gesonderte Funktionsbezeichnungen aus Code und Dokumentation entfernt.

### English
- **Documentation & Cleanup:** Rewrote `README.md` and `CHANGELOG.md` completely bilingually (German & English), updated the `push.ps1` template to generate bilingual changelog entries, and removed all references to external launcher brands or separate feature tiers from code and documentation.

---

## [1.0.19] - 2026-11-23

### Deutsch
- **Launcher-Logo verfeinert:** Das rechte Bein des weißen Kontur-**„M“** ist nun selbst als stilisierte Welle nach innen gewölbt – alles aus einer durchgehenden Linie auf tiefschwarzem Hintergrund (`ic_launcher.xml`).

### English
- **Launcher logo refined:** The right leg of the white outline **“M”** now curves inward into the stylized wave itself as one continuous line on a pitch-black background (`ic_launcher.xml`).

---

## [1.0.18] - 2026-11-23

### Deutsch
- **Launcher-Logo angepasst:** Die stilisierte Welle steht senkrecht rechts neben dem weißen Kontur-**„M“** (analog zur vertikalen Alphabet-Welle im Launcher) auf tiefschwarzem Hintergrund (`ic_launcher.xml`).

### English
- **Launcher logo updated:** Placed the stylized wave vertically to the right of the white outline **“M”** (matching the vertical alphabet wave inside the launcher) on a pitch-black background (`ic_launcher.xml`).

---

## [1.0.17] - 2026-11-23

### Deutsch
- **Neues Launcher-Logo:** Minimalistisches weißes Kontur-**„M“** mit stilisierter weißer Welle darunter auf tiefschwarzem Hintergrund (`ic_launcher.xml`).

### English
- **New launcher logo:** Minimalist white outline **“M”** with a stylized white wave underneath on a pitch-black background (`ic_launcher.xml`).

---

## [1.0.16] - 2026-11-23

### Deutsch
- **Echtes, sanftes 1,8-Sekunden-Ausfaden der Alphabet-Welle:** Die Ausfade-Animation läuft nach Ablauf von 1 Sekunde Wartezeit nun über eine Echtzeit-Frame-Schleife (`withFrameNanos` + `SystemClock.uptimeMillis()`, Smoothstep-Kurve über 1,8 Sekunden) unabhängig von deaktivierter System-Animationsskalierung (`ANIMATOR_DURATION_SCALE`), sodass das langsame Ausfaden zuverlässig und deutlich wahrnehmbar funktioniert.

### English
- **True smooth 1.8-second alphabet wave fade-out:** After the 1-second hold delay, the fade-out animation now runs via a real-time frame loop (`withFrameNanos` + `SystemClock.uptimeMillis()`, 1.8s smoothstep curve) independent of disabled system animation scaling (`ANIMATOR_DURATION_SCALE`), ensuring a consistent and clearly visible dim transition.

---

## [1.0.15] - 2026-11-23

### Deutsch
- **Favoriten immer alphabetisch sortiert:** Sowohl im Live-Zustand (`LauncherViewModel`) als auch beim Laden aus `StartupCache` werden Favoriten automatisch alphabetisch nach ihrem Anzeigenamen sortiert.
- **Abdunkeln & Ausfaden der Alphabet-Welle:** Neuer Regler „Helligkeit der Buchstaben im Ruhezustand“ (0–100 %, Standard: 40 %) in den Einstellungen unter „Erscheinungsbild & Wave Scroller“. Bei Aktivierung der Welle leuchten die Buchstaben sofort mit voller Helligkeit auf und dimmen nach der Nutzung verzögert aus.

### English
- **Alphabetically sorted favorites:** Favorites are always sorted alphabetically by display label both in live state (`LauncherViewModel`) and when loading from `StartupCache`.
- **Adjustable wave letter dimming & fade-out:** Added an “Idle wave letter brightness” slider (0–100%, default: 40%) in Settings under Appearance & Wave Scroller. Letters brighten to 100% immediately when touching the wave and fade down after release.

---

## [1.0.14] - 2026-11-22

### Deutsch
- **Kein Einstellungs-Aufruf durch Gedrückthalten im leeren Bereich:** Das Long-Press-Öffnen der Launcher-Einstellungen auf dem freien Homescreen-Hintergrund sowie auf Uhrzeit/Datum (`HeaderWidget`) wurde entfernt; die Einstellungen bleiben über das Zahnrad-Symbol, die Fußzeile in der App-Liste oder die Suche erreichbar.
- **Keine automatischen Zufalls-Favoriten mehr:** Wenn alle Favoriten entfernt werden (oder noch keine gewählt wurden), bleibt die Favoritenliste leer statt automatisch Standard-Apps hinzuzufügen. `StartupCache` leert dabei auch den gespeicherten Favoriten-Snapshot sauber.

### English
- **Disabled opening Settings via empty-space long-press:** Removed long-press to open Launcher Settings from empty home screen areas and the clock/date header (`HeaderWidget`); Settings remain accessible via the gear icon, app drawer footer, and search overlay.
- **No automatic fallback favorites:** Clearing all favorites leaves the favorites list empty instead of auto-populating default apps, and `StartupCache` clears the stored favorites snapshot accordingly.

---

## [1.0.13] - 2026-11-22

### Deutsch
- **Kein unnötiges Scrollen bei ausgeklappten „Zuletzt benutzt“-Apps:** Vertikale Abstände von Header (`HeaderWidget`), App-Zeilen (`AppListItem`), „Zuletzt benutzt“-Eintrag und der unteren Aktionsleiste gestrafft sowie `userScrollEnabled` im Favoriten-Modus nur aktiviert, wenn der Inhalt tatsächlich größer als der Viewport ist (inkl. automatischem Zurücksetzen von `homeListState` beim Einklappen/Zurückkehren).

### English
- **Eliminated unnecessary scrolling when Recent Apps is expanded:** Tightened vertical paddings on `HeaderWidget`, `AppListItem`, `RecentAppsEntry`, and the bottom action bar, enabled `userScrollEnabled` on the home `LazyColumn` only when content exceeds the viewport, and reset `homeListState` to item 0 on collapse/return.

---

## [1.0.12] - 2026-11-22

### Deutsch
- **Keine Überlagerung von „Suche“ & „Einstellungen“:** Die untere Schnellaktions-Leiste („Suche“ + Einstellungen-Icon) liegt im Favoriten-Modus nun unterhalb der `LazyColumn` innerhalb einer gemeinsamen `Column`, sodass ausgeklappte „Zuletzt benutzt“-Apps oder viele Favoriten den unteren Bereich nicht mehr überdecken können.

### English
- **Fixed overlap with bottom Search & Settings bar:** Placed the Favorites `LazyColumn` and the bottom Search/Settings action row inside a shared `Column` so expanded Recent Apps or long favorite lists can never overlap the bottom controls.

---

## [1.0.11] - 2026-11-22

### Deutsch
- **Sofortiges Laden der Favoriten ohne Verzögerung nach Standby / Cold-Start:**
  - `launcherState` in `LauncherViewModel` nutzt `SharingStarted.Eagerly` statt `WhileSubscribed(5000)`.
  - `MainActivity` verhindert dank `android:configChanges` unnötiges Activity-Recreate beim Aufwecken/Entsperren.
  - Neuer synchroner `StartupCache` speichert Favoriten samt 96×96-Monochrom-Icons und stellt sie nach einem Prozess-Neustart sofort im ersten Frame bereit.
  - `IconPackManager` puffert aufgelöste Icons im Arbeitsspeicher (`ConcurrentHashMap`) und lädt System-Icons über einen Lazy-Provider erst bei Bedarf nach; die Initialisierung läuft asynchron auf `Dispatchers.IO`.

### English
- **Instant favorites loading after deep standby / cold starts:**
  - Switched `LauncherViewModel.launcherState` from `WhileSubscribed(5000)` to `SharingStarted.Eagerly`.
  - Added `android:configChanges` to `MainActivity` to prevent unnecessary Activity recreation on unlock.
  - Added synchronous `StartupCache` persisting favorite entries and 96×96 monochrome PNG icons for immediate first-frame display.
  - Added an in-memory `ConcurrentHashMap` icon cache, lazy system fallback icon loading, and asynchronous `Dispatchers.IO` initialization in `IconPackManager`.

---

## [1.0.10] - 2026-11-22

### Deutsch
- **Automatisches Zuklappen von „Zuletzt benutzt“:** Die vertikale „Zuletzt benutzt“-Liste startet standardmäßig eingeklappt und klappt sich automatisch wieder zu, sobald von irgendwo eine App gestartet wird oder man aus einer App zum Launcher zurückkehrt.

### English
- **Auto-collapse Recent Apps:** The vertical “Zuletzt benutzt” list starts collapsed by default and automatically collapses whenever an app is launched or the user returns to the launcher.

---

## [1.0.9] - 2026-11-22

### Deutsch
- **Klassische vertikale Liste für zuletzt benutzte Apps:** Der Bereich „Zuletzt benutzt“ auf der Favoriten-Seite stellt die bis zu 5 zuletzt geöffneten Apps standardmäßig untereinander als reguläre `AppListItem`-Zeilen (Icon + App-Name) dar.

### English
- **Classic vertical list for Recent Apps:** Updated “Zuletzt benutzt” on the Favorites screen to display up to 5 recent apps stacked vertically as standard `AppListItem` rows instead of horizontal icon tiles.

---

## [1.0.8] - 2026-11-22

### Deutsch
- **Zuletzt benutzte Apps ohne Favoriten:** Apps, die bereits als Favorit auf dem Homescreen stehen, werden nicht mehr in „Zuletzt benutzt“ aufgenommen (und bei nachträglicher Markierung automatisch ausgeblendet), um Dopplungen zu vermeiden.

### English
- **Exclude favorites from Recent Apps:** Favorite apps are excluded from the “Zuletzt benutzt” list (and immediately hidden if favorited later) to avoid duplicate entries on the Home screen.

---

## [1.0.7] - 2026-11-22

### Deutsch
- **Zuletzt benutzte Apps auf der Favoriten-Seite:** Optionaler, einklappbarer Eintrag „Zuletzt benutzt“ unterhalb der Favoriten samt Einstellungs-Schalter und persistenter Start-Historie.
- **Nutzungsstatistik in den Einstellungen:** Zeigt Wellen-Nutzung (Links vs. Rechts mit Anzahl, Prozentanteil & Balken) sowie die meistgestarteten Apps mit direkter Favoriten-Aktion (`+ Favorit` / `★ Favorit`) und Reset-Button.

### English
- **Recent Apps on Home screen & Usage Statistics in Settings:** Added an optional collapsible “Zuletzt benutzt” section with a Settings toggle, plus usage analytics for left vs. right wave interactions and most-launched apps with direct favorite toggling and stats reset.

---

## [1.0.6] - 2026-11-22

### Deutsch
- **Alphabet-Welle links, rechts oder beidseitig:** Umschaltbar zwischen **Links**, **Rechts** und **Beidseitig** (`ScrollerSide`) inkl. automatischer Abstands- und Wischverschiebungs-Anpassung.
- **Nova-Backup-Import nur in den Einstellungen:** Entfernt aus der App-Listen-Fußzeile und ausschließlich in den Einstellungen platziert.

### English
- **Left, Right, or Dual-Sided Wave Scroller & Settings-only Nova Import:** Added a 3-way selector (`ScrollerSide`: Left / Right / Both) with automatic clearance spacing and moved the `.novabackup` import trigger exclusively into Settings.

---

## [1.0.5] - 2026-11-22

### Deutsch
- **Abstand bei linker Alphabet-Welle:** Linksseitiger Wave Scroller verschiebt Listen- und Header-Einträge sauber auf `72.dp` (sowie `76.dp` während des Wischens via `animateDpAsState`), um Textüberlagerungen zu verhindern.

### English
- **Left Wave Scroller clearance:** Added `72.dp` resting start padding and dynamic `76.dp` slide clearance (`animateDpAsState`) when the wave is positioned on the left side.

---

## [1.0.4] - 2026-11-21

### Deutsch
- **Apps umbenennen („Name ändern“):** Benutzerdefinierte App-Namen über `RenameAppDialog`, persistent über Favoriten, App-Liste, Ordner, Suche und Nova-Import.
- **Immer zurück zu den Favoriten:** Automatische Rückkehr zur Favoriten-Ansicht nach App-Starts sowie bei `onNewIntent` / `onResume`.
- **Monochrome Einstellungen:** Farbige Emojis durch monochrome Texteinträge ersetzt.

### English
- **App Renaming, Return-to-Favorites & Monochrome Settings:** Added custom per-app naming (`RenameAppDialog`), automatic return to Favorites on app launch / home press / resume, and replaced colored emojis in Settings with monochrome styling.

---

## [1.0.3] - 2026-11-21

### Deutsch
- **Nativer Icon-Pack-Picker („Icon ändern“):** Öffnet den System-/Icon-Pack-Auswahldialog installierter Lines-Packs direkt (mit „Standard-Icon wiederherstellen“).
- **Button „Standard-Launcher“ repariert:** Verwendet `ActivityResultContracts.StartActivityForResult` für `RoleManager.ROLE_HOME` mit Fallback auf die System-Home-Einstellungen.

### English
- **Native Icon-Pack Picker & Default Launcher Button Fix:** Integrated external `ACTION_PICK_ICON` / theme picker intents with reset support and fixed the `ROLE_HOME` default launcher prompt via `ActivityResultContracts.StartActivityForResult`.

---

## [1.0.2] - 2026-11-21

### Deutsch
- **Monochromes UI & Kontrastfix (`Type.kt` & `HomeScreen.kt`):** Hardcodierte weiße Textfarbe aus der globalen Typografie entfernt und minimalistisches AMOLED-Startlayout bereinigt.
- **Alphabet-Wellen-Scrollrad (`WaveScroller.kt`):** Einheitliche `awaitEachGesture`-Steuerung ohne Clipping mit dunklem Monochrom-Indikator.
- **Nova Backup Importer (`NovaBackupParser.kt` & `ImportedIconStore.kt`):** Extrahiert PNG-Icons, Icon-Pack-Zuordnungen und Favoriten aus `nova.db` und `nova.xml`.
- **Icon-Editor & Pop-up-Ordner:** Manuelle Icon-Auswahl, Rechtswisch-Geste auf Apps und konfigurierbare Unter-Apps.

### English
- **Monochrome Typography Fix, Unified Wave Gesture & Nova Backup Importer:** Fixed button text contrast in `Type.kt`, unified `WaveScroller` gesture handling via `awaitEachGesture`, implemented SQLite `nova.db` icon/favorite extraction, and added per-app icon editing and pop-up folders.

---

## [1.0.1] - 2026-11-21

### Deutsch
- **Favoriten-Startansicht:** Zeigt auf dem Homescreen gezielt Favoriten; alle Apps öffnen sich beim Wischen auf dem Alphabet oder über „Alle Apps“.
- **Alphabet-Welle & Lupen-Indikator:** Verbesserte Randabstände und schwebende Buchstaben-Blase beim Wischen.
- **Nova-Backup-Importer & Favoriten-Auswahl:** `.novabackup`-Import via Storage Access Framework, Zurück-Tasten-Schutz in `MainActivity` und Favoriten-Dialog.

### English
- **Favorites Home View, Letter Bubble & SAF Nova Import:** Switched home view to display Favorites by default, added floating letter bubble on the wave scroller, SAF `.novabackup` import, back-button home protection, and favorites selection dialog.

---

## [1.0.0] - 2026-11-21

### Deutsch
- **Initiales Release von MinimalLauncher (`de.fisch981.minimallauncher`)**
- **Alphabet-Wellen-Scrollrad (Wave Scroller):** Ergonomische Einhandbedienung mit Gaußscher Auswölbung und haptischem Feedback entlang `A`–`Z`.
- **Lines Icon-Pack & Monochrom-Engine:** Unterstützung für `com.natewren.lines`, `linesfree` und `linesdark` sowie automatischer Graustufen-Kontrastfilter für alle anderen Apps.
- **Pure AMOLED Black Design:** Tiefschwarzer Hintergrund (`#000000`) mit weißer und grauer Typografie.
- **Funktionsumfang:** Pop-up-Ordner & Swipe-Gesten, Benachrichtigungsvorschau via `NotificationListenerService`, Medienplayer-Widget im Header, Uhr/Datum/Akku-Shortcuts, Apps verbergen, Echtzeit-Suche und konfigurierbare Händigkeit.

### English
- **Initial release of MinimalLauncher (`de.fisch981.minimallauncher`)**
- **Alphabet Wave Scroller:** Ergonomic one-handed navigation with Gaussian curve displacement and haptic feedback across `A`–`Z`.
- **Lines Icon Pack & Monochrome Engine:** Support for `com.natewren.lines`, `linesfree`, and `linesdark`, plus automatic monochrome contrast filtering for all remaining apps.
- **Pure AMOLED Black Design:** Pitch-black (`#000000`) UI with crisp white and gray typography.
- **Core Features:** Pop-up folders & swipe gestures, notification previews via `NotificationListenerService`, inline media player widget, clock/date/battery header shortcuts, app hiding, real-time search, and configurable handedness.
