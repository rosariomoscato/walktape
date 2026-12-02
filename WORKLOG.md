# WalkTape — registro del lavoro

Registro append-only. Aggiungere nuove voci in fondo; correggere eventuali errori con una nuova voce che richiami quella precedente.

Non inserire credenziali, token, chiavi di firma o output che li contengano. Distinguere attività svolta, risultato verificato e controllo ancora da eseguire.

## Modello per le prossime voci

```text
## AAAA-MM-GG — Titolo dell'incremento
Task: WXX-TYY (anche più ID)
Attività: cosa è stato effettivamente fatto e perché.
File/decisioni: percorsi rilevanti e ID delle decisioni nuove o modificate.
Verifiche: comando o procedura, esito e ambiente; indicare quelle non eseguite.
Stato: completato / parziale / bloccato, con motivazione.
Prossimo passo: azione precisa; aggiornare anche PROJECT_MEMORY.md.
```

## 2026-10-12 — Contesto iniziale e specifica approvata

Task: prerequisiti di W00-T01.

- Installate a livello progetto le quattro skill `leonvanzyl/skills`: start-an-app, review-an-app, deploy-an-app e create-brand-kit.
- Configurato Playwright MCP di progetto in `opencode.json`.
- Verifiche già riportate nella conversazione: elenco skill con scope project; `npx.cmd -y opencode-ai mcp list` ha indicato Playwright connesso.
- Intervista svolta con `start-an-app`, adattandone lo stack alla scelta Android nativa dell'utente.
- Approvata la specifica completa di WalkTape, inclusi Android Auto, offline, effetti audio opzionali e identità TPS-L2.
- Ricevuti dati del server e dispositivi: Navidrome 0.62.0, circa 10.000 brani MP3/FLAC, URL locale `http://localhost:4533`, Motorola G55 e successivi su Android 15/16.

Stato: discovery completata. Nessuna verifica del server o implementazione Android ancora eseguita.

## 2026-10-12 — Piano per wave e continuità tra sessioni

Task: W00-T01, W00-T02, W00-T03, W00-T04.

- Trascritto il perimetro approvato in `SPEC.md`.
- Creato `PLAN.md` con wave 00–12, task stabili, dipendenze, criteri di uscita e backlog.
- Creati `WORKLOG.md` e `PROJECT_MEMORY.md`, distinguendo cronologia da sintesi corrente.
- Creato `AGENTS.md` con protocollo di lettura, verifica, aggiornamento e handoff.
- Decisione D13: mantenere piano, log e memoria come documenti operativi per la continuità del progetto.

Verifiche preliminari: lettura della radice e ricerca di `AGENTS.md`; nessun documento preesistente sovrascritto. `git status --short` prima della modifica mostrava solo skill e configurazione non tracciate.

Stato: documentazione creata; controllo finale di coerenza da registrare nella voce successiva.

Prossimo passo: verifica documentale, poi W01-T01 per l'ambiente Android.

## 2026-10-12 — Verifica della documentazione e handoff

Task: W00-T01, W00-T02, W00-T03, W00-T04.

- Verificata copertura della specifica approvata e separazione del backlog.
- Controllati ID e checkbox tramite ricerca dedicata: 78 task nelle wave 00–12, quattro completati relativi esclusivamente alla documentazione; ogni wave ha un criterio di uscita.
- Esplicitata l'integrazione delle azioni di selezione multipla nelle wave dei relativi servizi, per non creare dipendenze circolari.
- Riletta la memoria: contiene decisioni, prerequisiti e punto di ripresa W01-T01, senza dichiarare verifiche Android/server non eseguite.
- `git diff --no-index --check -- NUL <file>` su tutti e cinque i documenti: nessun errore di whitespace; Git segnala soltanto la normalizzazione LF/CRLF prevista nell'ambiente Windows.
- `git status --short`: nuovi documenti e file di configurazione/skill non tracciati; nessun commit eseguito.
- Il tentativo di conteggio con `rg` non è stato eseguito perché il comando non è nel PATH; verifica effettuata con lo strumento dedicato di ricerca.

Stato: wave 00 completata e verificata. Nessun test applicativo richiesto per questo incremento documentale.

Prossimo passo: **W01-T01**, verificare toolchain Android/JDK/ADB e registrare l'ambiente disponibile, poi proseguire con la fattibilità tecnica della wave 01.

## 2026-10-12 — Prompt per la prossima sessione

Task: manutenzione dell'handoff di W00-T03 e W00-T04, su richiesta dell'utente.

- Creato `NEXT_PROMPT.md` con testo copiabile, ordine di lettura dei documenti, vincoli approvati e azione iniziale W01-T01.
- Esplicitato che il punto di ripresa aggiornato nella memoria prevale sul prompt se il progetto avanza.
- Aggiunto il riferimento al prompt in `PROJECT_MEMORY.md`.
- Verifica documentale: riferimenti e task di ripresa coerenti con piano e memoria; nessuna modifica al perimetro funzionale.

Stato: prompt di handoff disponibile. Prossima azione invariata: W01-T01 nella prossima sessione.

## 2026-10-12 — Wave 01: fattibilità e ambiente Android

Task: W01-T01, W01-T02, W01-T03, W01-T04, W01-T05, W01-T06, W01-T07.

Attività:

- Inventario ambiente iniziale: nessun JDK/SDK/ADB/Gradle/Android Studio presente; winget e Node 22.23.1 disponibili; residuo `adb_usb.ini` in `~/.android` lasciato intatto.
- Con autorizzazione dell'utente: installata Android Studio 2026.2.1.8 via winget (JBR 25.0.3); scaricati cmdline-tools ufficiali (build 15859902, URL ricavato da developer.android.com/studio) in `%LOCALAPPDATA%\Android\Sdk`; accettate le licenze; installati platform-tools 37.0.1, emulator 37.2.12, build-tools 37.0.0, piattaforme android-36 rev 2 e android-37.2 rev 1; impostate variabili utente `JAVA_HOME` e `ANDROID_HOME`.
- Versioni stabilite su fonti ufficiali (Playwright/Edge su developer.android.com e kotlinlang.org): Kotlin 2.4.20, AGP 9.4.0 (Gradle min 9.6, JDK min 17, build-tools min 36), Compose BOM 2026.09.00 (Compose 1.12.1, Material3 1.4.0), Media3 1.11.0. Decisione: minSdk 26, target/compileSdk 36.
- API Navidrome/OpenSubsonic verificate su documentazione ufficiale (navidrome.org, opensubsonic.netlify.app) e sul server reale.
- Percorso audio verificato su release note e reference Media3; Android Auto verificato su guide ufficiali (manifest, unknown sources, DHU).
- Creato `docs/ARCHITECTURE.md` con stack, architettura proposta, esiti server, percorso audio, Android Auto, decisioni D14–D17 e controlli non eseguiti.
- Creati `.gitignore` (esclude `local/`, `.playwright-mcp/`, chiavi, build) e `local/README.md`.

File/decisioni: `docs/ARCHITECTURE.md`; D14, D15, D16, D17 in `PROJECT_MEMORY.md`; `local/test-server.env` (fuori da Git).

Verifiche (tutte su ambiente reale, non emulatore):

- `adb version` 37.0.1, `emulator -version` 37.2.12, `sdkmanager --list_installed` conforme; `java -version` JBR 25.0.3.
- Server `http://localhost:4533`: login web raggiungibile (browser Edge via Playwright MCP); `/rest/ping` con token+salt MD5 → ok (server 0.62.0/1b46b977, openSubsonic true); `p=hex:` rifiutato (registro per il client).
- Account di test `walktape-test` creato dall'UI admin (Playwright, su autorizzazione dell'utente; password generata a runtime e salvata direttamente in `local/test-server.env` tramite listener TCP locale senza esposizione in chat/output; verifica file: sole chiavi presenti).
- API letture: getOpenSubsonicExtensions (songLyrics, transcoding, formPost, playbackReport, transcodeOffset, indexBasedQueue), getArtists (196), getAlbumList2, getRandomSongs, getPlaylists (1), getScanStatus (460 cartelle, scan 2026-10-04).
- Media: stream pass-through 206 con `Content-Range` e originale audio/mpeg; stream con maxBitRate/format → 200 audio/ogg (Opus): transcoding server attivo, Range ignorato su transcode; download 206 sempre originale.
- Non eseguiti: AVD/system image (nessuna verifica emulatore), LAN/Tailscale dal telefono, testi con contenuti reali (nessun brano campione li aveva), funzioni mutative su server, audio combinato su hardware.

Stato: wave 01 completata; criterio di uscita soddisfatto (percorso tecnico documentato, ambiente di build disponibile, vincoli espliciti). Nessuna incompatibilità col perimetro approvata emersa; unica deriva potenziale: suggerimenti/artisti simili dipendono da integrazioni esterne del server, già prevista da SPEC come “secondo disponibilità server”.

Prossimo passo: **W02-T01**, creare il progetto Android nativo nella radice preservando documentazione, skill e configurazioni.

## 2026-10-12 — Commit e push iniziali su richiesta dell'utente

Task: operazione git richiesta esplicitamente dall'utente (fuori dalle wave).

- Verificati `git status`, assenza di remote e contenuto dei file in stage; `local/` e `.playwright-mcp/` esclusi da `.gitignore`, nessun segreto incluso (controllato anche `opencode.json`).
- Identità commit senza modificare la config Git: `user.name`/`user.email` forniti solo per il commit (`-c`), con email noreply GitHub ricavata dall'ID pubblico dell'account (53149348+rosariomoscato@users.noreply.github.com).
- Commit `47ef5c0` (57 file), branch rinominato `master` → `main`, remote `origin` = https://github.com/rosariomoscato/walkman, push con tracking `main` → `origin/main` riuscito.
- Verifica: `git status` pulito dopo il primo commit; push confermato da Git (`* [new branch] main -> main`).

Stato: repository pubblicato con la sola documentazione (nessun codice applicativo). Nessun segreto nel repository.

Prossimo passo: invariato (**W02-T01**).

## 2026-10-12 — Wave 02: fondamenta native e design system

Task: W02-T01, W02-T02, W02-T03, W02-T04, W02-T05, W02-T06.

Attività:

- Verificate versioni stabili su Google Maven (`dl.google.com` maven-metadata) e canali ufficiali: Room 2.8.5, DataStore 1.2.1, Navigation Compose 2.10.2, lifecycle 2.11.0, activity-compose 1.13.0, core-ktx 1.19.1, appcompat 1.8.0, media3 1.11.1 (patch successiva a 1.11.0), Gradle 9.8.1, KSP 2.3.12 (versioning indipendente da Kotlin).
- Scaffold mono-modulo `:app` nella radice (package `com.walktape.app`): settings/build Gradle Kotlin DSL, version catalog `gradle/libs.versions.toml`, wrapper Gradle 9.8.1 generato da distribuzione ufficiale, `local.properties` con sdk.dir (escluso da Git).
- Scoperta e migrazione **AGP 9 built-in Kotlin** (guida ufficiale developer.android.com/build/migrate-to-built-in-kotlin): rimosso plugin `kotlin.android` (module/root/catalog); jvmTarget segue `compileOptions` (17).
- `compileSdk` alzato a 37 (AAR metadata: navigation-compose 2.10.2 richiede ≥37); installata piattaforma `android-37.0`; `targetSdk` resta 36 (D14 emendato in PROJECT_MEMORY).
- Architettura (W02-T02): contenitore `Graph` (niente framework DI), Room `WalkTapeDatabase` v1 con `ProfileEntity`/`ProfileDao` e schema esportato in `app/schemas/`, array `MIGRATIONS` pronto per le migrazioni future, DataStore preferenze (`ThemeMode`), `DiagnosticsCollector`+`Redactor` con test unitari.
- `DESIGN.md` (W02-T03): principi, token TPS-L2 (blu/acciaio/arancio/crema/notte), tipografia, materiali, spaziature, stati, accessibilità, localizzazione; implementati i token in `ui/theme`.
- Componenti condivisi (W02-T04): `EmptyState`, `MechanicalKey` (tasto meccanico con pressione animata), `SectionHeader`; navigazione Compose con `NavigationBar`/`NavigationRail` in base a `WindowSizeClass`; schermate Home/Impostazioni/Diagnostica.
- i18n e diagnostica (W02-T05): stringhe IT (default) + EN, `locales_config` + per-app locale via AppCompat (`setApplicationLocales`, autoStore), diagnostica con rapporto reale e oscuramento credenziali/token; `allowBackup=false` + `dataExtractionRules` che esclude tutto (nessun cloud backup, coerente con SPEC).
- Icona launcher provvisoria: adaptive (blu + bobine vettoriali) con `monochrome`; descrizione in `DESIGN.md`.

File principali: `settings.gradle.kts`, `build.gradle.kts`, `gradle/libs.versions.toml`, `app/**`, `DESIGN.md`, `docs/ARCHITECTURE.md` (emendato).

Verifiche:

- `gradlew assembleDebug`: BUILD SUCCESSFUL (dopo correzioni: alias catalog non riservato, built-in Kotlin, calculateWindowSizeClass dentro setContent, material-icons-extended, Alignment orizzontale in Column).
- `gradlew test`: 5/5 test Redactor superati.
- `gradlew lintDebug`: nessun errore (warning residui accettati e documentati: targetSdk 36 intenzionale, patch AGP/Kotlin disponibili, localeConfig API 33+).
- Emulatore: system image AOSP `android-36/default/x86_64` (AVD `walktape_aosp`, 3 GB/4 core; l'immagine google_apis va sistematicamente in ANR su questo host — registrato). Con AOSP: build/install/avvio OK, `mFocusedApp=MainActivity`; UI verificata con `uiautomator dump`: home con stato vuoto onesto e navigation bar; impostazioni complete (tema/lingua/diagnostica); tema scuro verificato oggettivamente tramite colore medio screenshot (chiaro RGB medio 241,238,233 ≈ WtCream; scuro 31,40,60 ≈ WtBlueNight) e **persistenza dopo force-stop** (DataStore `theme_mode=DARK`, colore medio a regime 32,40,60); lingua per-app IT applicata a caldo (dump interamente in italiano) e persistita dopo reinstall; diagnostica con dati reali (versione 0.1.0, modello, API 36, storage, `profiles.configured: 0`); landscape con `user_rotation=1`: navigation rail a sinistra (bounds verificati) al posto della bottom bar.
- Non eseguiti: prove su telefono fisico (nessun dispositivo collegato), TalkBack manuale, caratteri ingranditi al 200% (rimandati a wave 06/12), screenshot non ispezionabili visivamente dal modello (verifiche fatte con dump UI e colori medi).

Vincoli registrati:

- L'host soffre di carico da kDrive (sync della cartella progetto durante le build: ~0,7 core costanti; CPU cumulata altissima) e Docker Desktop; gli ANR dell'emulatore google_apis dipendono da ciò. Suggerito all'utente di escludere `build/`, `.gradle/` dal sync kDrive.
- `local.properties` necessario (le variabili utente JAVA_HOME/ANDROID_HOME non si propagano alle shell dei tool): contiene solo sdk.dir.

Stato: wave 02 completata; criterio di uscita soddisfatto (shell nativa avviabile su emulatore, design documentato, nessun dato dimostrativo). Modifiche non committate (commit solo su richiesta).

Prossimo passo: **W03-T01** — client Navidrome/OpenSubsonic, autenticazione e gestione errori.

## 2026-10-12 — Commit wave 02 e esclusione di NEXT_PROMPT.md dal repository

Task: operazione git richiesta esplicitamente dall'utente (fuori dalle wave).

- Richiesta dell'utente: commit/push della wave 02 e **NEXT_PROMPT.md non deve stare su GitHub**; il file era già nei due commit precedenti.
- Aggiunto `NEXT_PROMPT.md` a `.gitignore`; rimosso dal tracking (`git rm --cached`); aggiornata la memoria con la nota.
- Commit della wave 02; riscrittura della cronologia con `git filter-branch --index-filter "git rm --cached --ignore-unmatch NEXT_PROMPT.md"` per eliminarlo da tutti i commit e push forzato sul repository personale (nessun altro clone).
- Verifica: `git log --stat` senza NEXT_PROMPT.md in nessun commit; file ancora presente localmente per le sessioni future.

Stato: wave 02 pubblicata senza il prompt di ripresa. Prossimo passo: invariato (**W03-T01**).

## 2026-10-12 — Handoff dopo push e anteprima della shell

- Push della cronologia ripulita completato con lease esplicita: `origin/main` e HEAD allineati a `62b56303af6c64f2a320f73639acfcbdcbe1c048`. Working tree pulita prima di questo handoff; `NEXT_PROMPT.md` presente sul computer, ignorato e assente dalla cronologia di main.
- Aperto l'emulatore AOSP in finestra visibile, installato APK debug e avviata MainActivity per anteprima dell'utente; riscontro positivo. Emulatore poi chiuso su richiesta tramite ADB; verificata assenza di dispositivi/processi emulatore.
- Aggiornati PROJECT_MEMORY.md e NEXT_PROMPT.md per ripresa esatta da W03-T01, senza ripetere scaffold o discovery. Questi aggiornamenti documentali non sono committati.
- Precisazione sulla voce precedente: carico kDrive e ANR di sistema sono stati osservati, ma il rapporto causale non è stato dimostrato. Non considerare la causa isolata.

Prossima azione: W03-T01. Nessuna implementazione della wave 03 eseguita.

## 2026-10-12 — W03-T01: client OpenSubsonic e login reale

Task: W03-T01.

- Implementato `core/net`: indirizzi HTTPS con opt-in HTTP locale/VPN, token MD5 UTF-8 con salt SecureRandom nuovo per richiesta, ping ed estensioni, envelope JSON rigoroso e dimensione massima 8 MiB; parametri ripetuti e prefissi URL preservati.
- Errori tipizzati: protocollo (anche HTTP 200 failed), autenticazione/permessi/versioni, HTTP, timeout, TLS, server irraggiungibile e risposte malformate. Testi e cause remoti non escono dal layer rete. Redirect e retry impliciti disabilitati; cancellazione coroutine cancella la chiamata.
- Dipendenze stabili verificate nei metadata ufficiali Maven Central: OkHttp/MockWebServer 5.5.0, Gson 2.14.0 (JSON tree, senza reflection su modelli Kotlin); permission INTERNET e factory in Graph. Fonti API: OpenSubsonic `docs/api-reference` (sorgente ufficiale GitHub).
- Verifica: `:app:testDebugUnitTest -PrealServerTest=true --offline` BUILD SUCCESSFUL, 16 test (5 diagnostica, 10 client, 1 integrazione), senza skip nel test reale. Server reale dal computer: ping Navidrome, estensioni e rifiuto password errata superati. Credenziali lette dal test, nessun output sensibile.
- `:app:assembleDebug` riuscito; `:app:lintDebug --offline` BUILD SUCCESSFUL. Prime esecuzioni interrotte per timeout dei tool; correzione del fixture MockWebServer 5 (start esplicito). Risultati finali verificati nei report XML.
- Non ancora verificati: client su emulatore tramite 10.0.2.2, telefono/LAN/Tailscale, profili, QR e biometria.

Stato: W03-T01 completato; wave 03 ancora aperta. Prossima azione: W03-T02/T03, storage protetto e configurazione profili.

## 2026-10-12 — Wave 03: profili, credenziali protette, QR e blocco (T01–T05)

Task: W03-T01, W03-T02, W03-T03, W03-T04 (parziale), W03-T05.

Attività:

- **Profili e storage protetto (T02)**: schema Room v2 con `credentialId`/`encryptedPassword`/`allowLocalHttp` e migrazione 1→2 (i profili shell wave-02 restano metadati ma vengono disattivati: richiedono nuovo login). `CredentialVault`: chiave AES-GCM per profilo non esportabile in Android Keystore, IV randomizzato, AAA bindato all'id; cancellazione chiave alla rimozione. `ProfileRepository`: aggiunta solo dopo verifica live, transazione atomica di attivazione (un solo attivo), directory dati `files/profiles/<id>`, rimozione con conteggio byte e retryabilità; nessuna mutazione server.
- **Configurazione e verifica (T03)**: schermata Profili con form (nome/URL/utente/password), opt-in esplicito HTTP locale/VPN (default rifiutato, `usesCleartextTraffic`), tipo connessione mostrato, verifica connessione salvata, errori localizzati per categoria (rete/timeout/TLS/protocollo/autenticazione/permessi/versione). `MainActivity`/navigazione aggiornate; home con stato reale del profilo attivo.
- **QR senza password (T04, parziale)**: `QrCodec` JSON v1 `{v,n,u,un}` (mai password; fallback URL nudo; nome vuoto ammesso per solo-URL), generazione bitmap zxing-core locale e dialog di condivisione; scansione via zxing-android-embedded 4.3.0 che precompila il form. Test JVM: 6/6.
- **Blocco biometrico opzionale (T04, parziale)**: preferenza `app_lock_enabled` (default off), interruttore in impostazioni solo se `canAuthenticate(BIOMETRIC_WEAK|DEVICE_CREDENTIAL)` riesce, gate `LockGate` con BiometricPrompt all'avvio (attende il primo emissione DataStore: nessun gate su default).
- **Cambio/rimozione (T05)**: attiva/disattiva transatomico, rimozione con conferma (nome profilo + byte locali) e pulizia chiave+dati+coda DB. Ripristino coda/posizione per profilo demandato a W05-T04 per dipendenza dal motore di riproduzione (già previsto dal piano).
- Dipendenze aggiunte dopo verifica metadata ufficiali: zxing core 3.5.4, zxing-android-embedded 4.3.0, androidx.biometric 1.1.0, androidx.test runner 1.7.0/ext-junit 1.3.0. Room-testing scartato su androidTest (conflitto kotlinx-serialization in AGP 9): migrazione validata aprendo Room v2 su DB v1 ricostruito dallo schema esportato.

Verifiche:

- JVM (`:app:testDebugUnitTest -PrealServerTest=true`): 22/22 (5 Redactor, 10 client, 1 server reale dal computer, 6 QrCodec). Build APK, androidTest APK e `lintDebug` riusciti.
- Emulatore AOSP `walktape_aosp`: 4/4 test di strumentazione — migrazione 1→2 con validazione Room; round-trip/tamper/cross-profile/eliminazione Keystore; due profili con autenticazione separata verso MockWebServer, cambio attivo concorrente (sempre 1 attivo), file isolati per profilo; **server reale da emulatore via 10.0.2.2:4533** con credenziali da `/data/local/tmp` (rimosso dopo l'uso): password errata rifiutata senza creare profilo, credenziali cifrate riconnettono, ciphertext non contiene la password.
- UI emulatore (uiautomator dump): home con stato vuoto onesto + pulsante Profili; form completo con "Verifica e salva" disabilitato a campi vuoti e checkbox HTTP; impostazioni con "Blocco app" correttamente non disponibile (nessuna biometria/PIN sull'emulatore AOSP) e senza switch; schermata profili con "Aggiungi profilo" e "Scansiona QR".
- Non eseguiti: scansione QR via camera (scena virtuale emulatore non affidabile), dialog di condivisione QR su profilo reale (richiede profilo configurato su UI), gate biometrico interattivo (nessuna biometria sull'emulatore), HTTPS contro server TLS reale, telefono fisico LAN/Tailscale/VPN, seconda verifica profilo su telefono.
- Ambiente: l'emulatore sotto carico host va in ANR di sistema; workaround collaudato: `pm compile -m speed -f` sugli APK prima di `am instrument` (test poi OK in 6-13 s). Build con processo detached + log su file e `-Dkotlin.compiler.execution.strategy=in-process` per evitare kill da timeout strumenti (host: kDrive + Docker + qemu). Emulatore spento al termine.

File: `app/src/main/java/com/walktape/app/core/profiles/**`, `core/db/**` (v2+migrazione), `core/net/**`, `core/settings/**`, `ui/screens/profiles/**`, `ui/screens/settings/**`, `MainActivity.kt`, `res/values*/profiles.xml`, stringhe aggiornate, `gradle/libs.versions.toml`, `app/build.gradle.kts`, test in `src/test` e `src/androidTest`.

Stato: T01, T02, T03, T05 completati e verificati; T04 implementato con verifiche parziali (codec e UI), resta verifica camera/biometria su telefono; T06 aperto (login reale e isolamento già verificati su computer+emulatore; VPN assente e doppio profilo richiedono telefono). Wave 03 non completata.

Prossimo passo: verifica T04/T06 su telefono (LAN/Tailscale, scansione QR, blocco biometria, due profili) con la collaborazione dell'utente; parallelamente avviabile wave 04 (indicizzazione libreria).

## 2026-10-12 — Commit e push wave 03 su richiesta dell'utente

Task: operazione git richiesta esplicitamente (fuori dalle wave).

- Verificati `git status`, file in stage (35) e assenza di `local/`, `NEXT_PROMPT.md`, file `.env`/keystore nello stage.
- Commit `c97fe7d` "Wave 03: profili e connessione reale (T01-T03, T05)" con identità per-commit Rosario Moscato <53149348+rosariomoscato@users.noreply.github.com>; push riuscito `62b5630..c97fe7d main -> main`.
- Working tree pulita dopo il push; questa voce resta locale (non committata).

Stato: wave 03 pubblicata. Prossimo passo invariato: verifiche telefoniche T04/T06 e/o avvio wave 04.

## 2026-10-13 — Wave 04: indice reale, navigazione e consultazione locale

Task: W04-T01, W04-T04, W04-T05 completati; W04-T02, W04-T03, W04-T06 parziali.

- Schema Room v3 con artisti, album, brani, generi e stato dell'indice, chiavi composte per profilo e indici SQL; migrazione 2→3 e schema esportato. Rimozione profilo estesa alla pulizia dell'indice relativo.
- Client libreria: `getArtists`, `getGenres`, `getAlbumList2`, `getAlbum`, `getCoverArt`. Parser senza reflection; mancati envelope e dettagli inconsistenti non vengono interpretati come libreria vuota. Copertine binarie limitate a 8 MiB, errori JSON tipizzati, niente log di autenticazione.
- Indicizzatore: pagine album di 500, quattro dettagli simultanei al massimo, cancellazione coroutine/rete effettiva, refresh dei brani di ogni album in transazione (rimuove quelli obsoleti). Eliminazione degli album assenti soltanto dopo lettura riuscita; indice parziale consultabile durante il caricamento.
- Room Paging + Paging runtime/Compose 3.5.3, Room Paging 2.8.5: liste e dettaglio genere a caricamento progressivo; ricerca testuale locale e ordinamenti persistenti. UI album/artisti/brani/generi, dettaglio album/artista/genere, copertine e selezione multipla con conteggio/annullamento; azioni audio/playlist/download da collegare nelle wave previste.
- Cache copertine per profilo: 250 MiB disco LRU, 16 MiB bitmap per store, scrittura temporanea e rename; validazione immagini prima del salvataggio. Test di limite, isolamento e riapertura offline su disco.
- Artista traccia distinto dall'artista album, `displayAlbumArtist` quando disponibile con fallback ai metadati album; flag compilation; ordine disco/numero traccia verificato in Room.

Verifiche finali:

- Build app e androidTest, `lintDebug`: BUILD SUCCESSFUL (log locale wt-wave04-navigation.log); `testDebugUnitTest -PrealServerTest=true`: **36/36**, nessuno skip. Comprende 7 test sync (aggiornamento, album scomparsi, brani obsoleti, cancellazione e risposta malformata), 6 API libreria, regressione chiavi tra tab/profili, login reale dal computer e suite wave 02/03.
- AOSP `walktape_aosp`: **7/7** test core (migrazioni, profili/Keystore, indice reale e isolamento, cache copertine), poi **2/2** regressioni UI e ordine multidisco. UI: passaggio fra tutte le tab, dettaglio album, ricerca, cancellazione ricerca, selezione/annullamento e ordinamento. Cleanup del profilo di ispezione: **1/1**.
- Server reale via 10.0.2.2:4533: **196 artisti, 459 album, 6.403 brani**, prima indicizzazione misurata **52,062 s**. Sono dati letti dal server; la precedente cifra di circa 10.000 era una stima iniziale. Copertina reale decodificata. Nessuna mutazione sul server.
- Offline emulatore: disattivati temporaneamente Wi-Fi/dati e modalità aereo; `dumpsys connectivity` confermava **Active default network: none**. Regressione UI **1/1** superata in tale stato; rete ripristinata nel finally. Non è una prova di ascolto/download offline, servizi ancora da implementare.
- File segreto di test trasferito solo nel percorso temporaneo dell'emulatore e rimosso dopo le prove. Profilo UI temporaneo e marker rimossi; nessun segreto in app/test APK o documenti.

Correzioni e limiti:

- Rettifica delle precedenti ipotesi nella chat: il ritorno al launcher durante il cambio tab aveva anche una **ClassCastException applicativa** (album ancora presenti nel vecchio snapshot Paging, chiavi già convertite ad artista), identificata da logcat. Corretto con chiavi tipizzate per tipo/profilo; non attribuire quel crash ai soli ANR di sistema. Restano distinti gli ANR di System UI/launcher osservati sull'emulatore.
- Corretto il dettaglio creato prematuramente con profileId=0 e il pager che manteneva l'id del profilo precedente. Corretto anche il ripristino della posizione quando cambia il risultato di ricerca/ordinamento; pulsante accessibile Cancella ricerca.
- Fixture MockWebServer resa indipendente dall'ordine delle richieste concorrenti: ciascun dettaglio è risposto per id. Test di navigazione fallito inizialmente, poi corretto e ripetuto fino all'esito positivo completo (compresa la prova offline).
- W04-T02 resta aperto: sezioni home approvate e playlist in lettura. W04-T03 resta aperto: filtri anno/genere/offline e ricerca unificata completa. W04-T06 resta aperto per misure mirate e verifica delle parti ancora mancanti. Nessuna prova telefono fisico eseguita.
- Aggiunta `docs/PHONE_TESTS.md` con checklist W03-T04/T06 e controlli libreria; aggiornati architettura e design con l'incremento effettivo. Nessun commit/push della wave 04.

Prossima azione precisa: W04-T02 — completare le sezioni home con metadati reali e playlist in lettura, poi filtri W04-T03 e misure W04-T06. La wave 04 resta aperta.

Chiusura incremento: `git diff --check` senza errori (solo avvisi LF/CRLF); `NEXT_PROMPT.md` e `local/test-server.env` confermati ignorati. Emulatore chiuso e ADB senza dispositivi. Modifiche wave 04 e documenti preservati localmente; nessun commit/push.

## 2026-10-13 — Commit e push dell'incremento wave 04

Task: operazione Git richiesta e confermata esplicitamente dall'utente.

- Ispezionati status, diff, ultimi commit, remote e tracking; controllati i 38 file in stage e il diff dei nuovi test. Nessun file locale riservato, credenziale reale, APK o artefatto di build nello stage; NEXT_PROMPT.md resta ignorato.
- Commit `fa17b0e` — "Wave 04: indice reale, navigazione e ricerca locale" (38 file, 2.988 inserimenti/77 rimozioni). Il messaggio dichiara l'incremento parziale e i task ancora aperti.
- Push ordinario riuscito: `c97fe7d..fa17b0e main -> main`, senza riscritture della cronologia.
- Verifica: HEAD e origin/main entrambi `fa17b0e330f42a3eb0353129df1fd974e2a422b4`; working tree pulita immediatamente dopo il push. Queste note successive e l'aggiornamento della memoria restano locali, non committati.

Prossima azione invariata: W04-T02. W04-T03/T06 e le prove telefono W03-T04/T06 restano aperti.

## 2026-10-13 — Anteprima visibile dell'app su richiesta dell'utente

- Avviato `walktape_aosp` in finestra visibile; atteso completamento del boot Android.
- Installati APK debug app/test già costruiti, precompilati con filtro speed. Helper opt-in `UiSeedTest#seedRealLibraryForManualInspection`: 1/1 superato con server reale via 10.0.2.2, credenziali lette solo dalla configurazione temporanea esclusa da Git.
- Preparato il profilo di test `UI check` con libreria reale (459 album, 6.403 brani, 196 artisti) per consentire all'utente l'esplorazione. Profilo cifrato e indice conservati nell'app dell'emulatore; file segreto temporaneo e marker rimossi nel finally.
- Avvio MainActivity riuscito: `am start -W` Status ok; `mCurrentFocus` e `mFocusedApp` riferiti a WalkTape. Emulatore lasciato aperto per l'utente.
- Nessuna nuova funzione dichiarata completata, nessun commit/push; punto di ripresa sempre W04-T02. Non è una verifica sul telefono fisico e la riproduzione audio resta da implementare.

## 2026-10-13 — Fine anteprima e chiusura emulatore

- L'utente ha visto l'app e dato riscontro positivo («per adesso mi sembra ok»), poi richiesto la chiusura dell'emulatore.
- Eseguito `adb -s emulator-5554 emu kill`; dopo l'arresto verificato `adb devices` senza dispositivi.
- Profilo di test e indice locale conservati. Aggiornati memoria e prompt locale; punto di ripresa W04-T02 invariato. Nessun commit/push.

## 2026-10-13 — Aggiornamento remote dopo rinomina GitHub

- L'utente ha rinominato il repository GitHub in `rosariomoscato/walktape` e chiesto l'aggiornamento locale.
- Eseguito `git remote set-url origin https://github.com/rosariomoscato/walktape.git`; nome e percorso della cartella locale `walkman` invariati.
- Verificati URL fetch/push con `git remote -v` e accesso con `git ls-remote --heads origin main`: branch remoto `main` al commit `fa17b0e330f42a3eb0353129df1fd974e2a422b4`.
- Preservate le modifiche documentali preesistenti. Aggiornati memoria e prompt locale; nessun commit/push. I riferimenti al vecchio URL nel log storico restano come registrazione delle operazioni precedenti.

## 2026-10-13 — Wave 04 completata: home, playlist in lettura, filtri e ricerca unificata

Task: W04-T02, W04-T03, W04-T06 (completano la wave 04).

Attività:

- Room v4 (migrazione 3→4 esplicita, indice conservato): tabelle `playlist`/`playlist_entry` per profilo con chiave posizione (brani ripetuti preservati) e foreign key CASCADE, catalogo `local_audio` per la disponibilità offline, metadati `played` (album) e `starred` (artisti) per le sezioni home. Pulizia estesa alla rimozione profilo.
- API playlist: `getPlaylists`/`getPlaylist` senza parametro amministrativo username; il dettaglio rifiuta id o conteggio incoerenti e gli errori di protocollo non svuotano la cache. `PlaylistIndex` sostituisce ogni playlist in transazione e rimuove solo dopo una lettura riuscita della lista.
- Home "Panoramica": sezioni Continua ascolto (stato vuoto onesto fino alla wave 05), Aggiunti/Ascoltati di recente, Preferiti, Download (stato vuoto fino alla wave 08) e Playlist, tutte da Room osservata per profilo con schermatura anti-profilo-stallo durante i cambi profilo.
- Liste riscritte su `BrowseQueries`/`RawQuery`: parametri bindati (LIKE con escape, tentativi SQL injection neutralizzati), ordinamenti in whitelist, filtri genere/anno/offline per brani, album (offline = intero album scaricato), artisti, generi e playlist; tab Playlist (nome/aggiornamento) e tab "Tutti" con ricerca unificata UNION su tutti i tipi; chip "Disponibili offline" e stato "Nessun risultato". `LocalAudioCatalog` registra solo file non vuoti dentro la directory privata del profilo (path traversal rifiutato); popolamento reale previsto in wave 08.
- UI: navigazione playlist con dettaglio paginato nell'ordine server (badge "Playlist in lettura"), testTag `library-tabs` per l'automazione, righe filtrate per profilo attivo.

Verifiche:

- JVM `testDebugUnitTest -PrealServerTest=true`: **39/39** (nuovi: 3 PlaylistApi con ripetizioni/ownership/404-formali). Il RealServerTest era fallito alle 09:09 per indisponibilità temporanea del server (ping HTTP fuori test confermato lento), poi superato a regime: nessun cambiamento di codice tra i due esiti.
- Android `walktape_aosp`: suite core **12/12** (migrazioni, profili, indice reale e isolamento, cache copertine, ordine multidisco), **BrowseInstrumentedTest 4/4** (migrazione da schema v3 esportato con indice e credenziali conservati; 10.000 brani di fixture con paging/filtri/escape/offline/isolamento; playlist con ordine, ripetuti e cache non cancellata da errori; lista playlist reale → 0 playlist per l'account di test), **LibraryNavigationTest 1/1** in 206 s su libreria reale: tutte le tab con scorrimento della striscia, dettaglio album, ricerca "adele", cancellazione, selezione multipla, ordinamento persistito (attesa scrittura DataStore), Panoramica, playlist fixture (brani ripetuti visibili) con cleanup, filtro offline (vuoto onesto), ricerca unificata, filtri genere+anno validati contro SQL diretto.
- Prestazioni registrate (emulatore AOSP, host sotto carico): fixture 10.000 brani, pagina filtrata di 80 → **487 ms a freddo, 205 ms in media a caldo**; indicizzazione reale 6.403 brani ~52-76 s a seconda del carico.
- Ambiente: durante le prove l'emulatore ha attraversato ANR ripetuti del launcher (Quickstep) fino a bloccare il dialog; risolto riavviando l'emulatore da zero. Il test ora gestisce i dialog "Wait" e alterna le direzioni di scorrimento della striscia tab (il secondo `clickTab("Album")` falliva perché la tab era fuori schermo a sinistra dopo Generi: correzione nel test, non nell'app). Registrazione onesta: ANR di sistema osservati anche su emulatore appena riavviato sotto carico host.
- Cleanup: marker ed env temporanei rimossi da `/data/local/tmp`; emulatore spento; nessun segreto in output, APK o documenti.

File principali: `core/db/Browse*`, `core/library/{BrowseQueries,PlaylistIndex,LocalAudioCatalog}.kt`, `LibrarySync` (+pipeline playlist), `core/net` (Dtos/OpenSubsonicClient playlist), `ui/screens/library/*` (Panoramica, filtri, playlist, ricerca unificata), `ui/nav`, stringhe it/en, schema 4.json, test JVM/Android aggiunti.

Stato: **wave 04 completata** (T01–T06 verificati; criterio di uscita soddisfatto). Modifiche non committate. Prossima azione precisa: **W05-T01** — servizio di riproduzione Media3 (`MediaSessionService` + ExoPlayer) con streaming MP3/FLAC e DataSource autenticato dal client OpenSubsonic.

Nota: dettaglio playlist reale sul server da ripetere in wave 07 quando esisterà una playlist di prova (l'account di test non ne ha); il percorso è coperto da fixture e API reali di lista.

## 2026-10-13 — Commit e push del completamento wave 04

Task: operazione Git richiesta esplicitamente dall'utente.

- Ispezionati status, diff e stage (32 file); nessun file riservato, credenziale, APK o artefatto di build incluso; `NEXT_PROMPT.md` resta ignorato.
- Commit `26584bc` — "Wave 04: Panoramica, playlist in lettura, filtri e ricerca unificata" (32 file, 1.872 inserimenti/57 rimozioni), messaggio con verifiche allegate.
- Push ordinario riuscito su `https://github.com/rosariomoscato/walktape.git`: `fa17b0e..26584bc main -> main`.
- Verifica: HEAD e origin/main entrambi `26584bcd2b6c1c1bcb7660c556b6adf37341a4bb`; working tree pulita subito dopo il push. Note successive restano locali.

Prossima azione invariata: **W05-T01** (servizio di riproduzione Media3).

## 2026-10-13 — W05-T01: servizio Media3 e streaming originale reale

Task: **W05-T01 completato**. Configurazione base dei servizi T05 e breve prova preliminare T07; quei task restano aperti.

- Letti documenti di progetto e controllati status/diff: HEAD `26584bc`, origin/main allineato; modifiche preesistenti solo alle note post-push in memoria/log, preservate.
- Attivati Media3 ExoPlayer/session e aggiunto datasource-okhttp **1.11.1**. `playback/PlaybackService` ospita ExoPlayer e MediaSession con notifica predefinita, PendingIntent per l'activity, attributi music/media, focus automatico, becoming-noisy e wake lock locale. Manifest con permessi e foreground type mediaPlayback.
- `SubsonicStreamDataSourceFactory`: URI logiche con profilo+brano, niente credenziali nei media; risoluzione ad ogni apertura via client OpenSubsonic, token+salt fresco, `format=raw`, Range e DataSpec preservati. JSON rifiutato come contenuto audio. HTTP streaming senza timeout totale, timeout connessione/lettura e redirect disabilitati. Media di altro profilo rifiutati prima della rete; cambio profilo arresta/svuota prima di caricare nuove credenziali. Callback async attende il collegamento iniziale Room/Keystore. Sessione disponibile a UID app/controller trusted.
- `PlaybackConnection`/Graph/MainActivity: MediaController sul main executor, bind onStart/release onStop. Dettaglio album: pulsante Riproduci album e tap su traccia, metadati titolo/artista/album. Touch target minimo 48dp e stringhe IT/EN. Continua ascolto indica l'assenza di coda salvata (persistenza T04).
- File principali: `playback/{SubsonicStream,SubsonicStreamDataSource,PlaybackService,PlaybackConnection}.kt`, `core/net/{OpenSubsonicClient,Connection}.kt`, Graph/MainActivity, manifest/build/catalogo versioni, DetailScreens/stringhe, test JVM e Android in `playback/`. Nessuna migrazione DB.

Verifiche:

- **Server reale host** (credenziali lette localmente senza stampa): campioni MP3 e FLAC via `stream.view?format=raw` → 200 `audio/mpeg`/`audio/flac`; Range 0–1023 → 206, Content-Range corretto e 1024 byte. Anche senza `format` i campioni con client `probe` sono originali; corretta l'assunzione di transcode predefinito per tutti i client. Prima richiesta di sonda con URL malformato → 404, corretta e ripetuta con successo.
- **Build finale**: `assembleDebug assembleDebugAndroidTest testDebugUnitTest lintDebug -PrealServerTest=true`, JBR Android Studio, compiler in-process, log in temp fuori dal repo → BUILD SUCCESSFUL (6m32s). Lint **0 errori/18 warning**: versioni/target fissati, attributi per API nuove, plurali/risorsa non usata/KTX; ExportedService previsto per la sessione, accesso filtrato dal servizio. Nessun warning ignorato tramite nuova baseline.
- **JVM: 45/45**, nessun fallimento/skipped (39 regressione incluso login reale + 6 URI/isolamento/token/parametri streaming).
- **Android AOSP: 6/6**, esecuzione finale 59,49 s: 5 DataSource con MockWebServer (Range chiuso 1000–1007 e lettura byte, salt diverso a ogni apertura, JSON rifiutato, credenziali assenti, profilo errato senza rete); 1 end-to-end sul **server reale via 10.0.2.2**, campioni MP3+FLAC con decoder emulatore, posizione >1 s, pausa stabile, cambio/rimozione profilo ferma e svuota la sessione. MediaController esercitato sul main thread; nessuna attesa fissa per caricamento credenziali nella versione finale.
- **UI reale emulatore**: indice conservato 6.403 brani/196 artisti; aperto Greatest Hits di Björk, pulsante Riproduci album → sessione con coda di 15, PLAYING e metadati corretti, posizione ~33 s. Home Android + KEYCODE_SLEEP → posizione ~87 s ancora PLAYING; dumpsys power `Asleep`, wake lock ExoPlayer, servizio foreground tipo mediaPlayback/notifica transport confermati. Prova breve, non ascolto qualitativo né hardware.
- Risolti durante compilazione: firme Media3 verificate con `javap` e sorgenti ufficiali, `HttpUrl` non accetta scheme custom (codec logico JVM-puro), URI Android distinto da java.net.URI, nomi androidTest senza spazi per DEX minSdk26; primo test APK obsoleto ricostruito con assembleDebugAndroidTest. Primo build interattivo in timeout: passaggio al percorso detached già previsto da D25.
- ANR **System UI** durante il controllo UI, chiuso con Wait; causa non isolata, non attribuita al filesystem né all'app. Prove audio automatiche riuscite.
- File env temporaneo in `/data/local/tmp` rimosso e assenza verificata; profilo di test e2e rimosso e profilo precedente ripristinato. Nessuna operazione mutativa su playlist/preferiti. Emulatore chiuso a fine incremento.

Fonti ufficiali: sorgente AndroidX MediaSessionService (branch release) e OkHttpDataSource **tag 1.11.1**, link in ARCHITECTURE. Developer.android.com non raggiungibile tramite webfetch; browser MCP non avviabile (cerca Chrome non installato), nessuna configurazione/installazione aggiunta. Android verificato tramite Gradle/ADB, non browser.

Documenti: PLAN, ARCHITECTURE, DESIGN, PROJECT_MEMORY e prompt locale aggiornati. **Discrepanza con prompt**: `git ls-files` conferma `docs/PHONE_TESTS.md` già tracciato; il file originario è preservato. Nuova checklist hardware esclusivamente in `local/PHONE_TESTS_W05.md`, ignore verificato insieme a NEXT_PROMPT.

Non eseguiti: Motorola/ascolto qualitativo, schermo spento prolungato su hardware, chiamate/focus concorrente/cuffie/Bluetooth/lockscreen completo (T05/T07), TLS reale, regressione UI completa wave04 in questo incremento. Coda modificabile/persistita, ripetizione/seek/volume esposti, timer, copertina notifica/player e qualità configurabile seguono i task pertinenti. Nessun commit/push. Prossima azione precisa: **W05-T02**.

## 2026-10-13 — Riscontro dell'utente sul Motorola G55 5G

Task: **W05-T01**, verifiche parziali **W05-T05/T07**, raggiungibilità **W03-T06**. Fonte: prove hardware eseguite e riferite dall'utente in chat; non esecuzione diretta dell'agente.

- Dispositivo: **Motorola G55 5G / Android 16**. Connessione: **Tailscale**.
- MP3: **OK**. FLAC: **OK**.
- Pausa/ripresa dalla notifica: **OK**.
- Schermo spento per 10 minuti: **OK**.
- Osservazione: nessun comando play/pausa/avanti/indietro dentro l'app; per pausa/ripresa l'utente ha minimizzato e usato il widget di sistema. È la parte ancora aperta di **W05-T02**, da rendere accessibile nell'app nel prossimo incremento.
- Questi ascolti confermano la raggiungibilità del server via Tailscale dal telefono. Non attestano LAN, VPN assente, QR/biometria, cambio profilo hardware, chiamate/cuffie/Bluetooth/lockscreen completo; W03-T04/T06 e W05-T05/T07 conservano i task aperti pertinenti.
- Aggiornati PLAN, PROJECT_MEMORY, NEXT_PROMPT locale e checklist hardware privata `local/PHONE_TESTS_W05.md`; codice/APK invariati. Verifica documentale tramite diff; nessun nuovo build/test automatico necessario. Modifiche preesistenti preservate; nessun commit/push.

Prossima azione precisa: **W05-T02**, controlli di riproduzione dentro l'app sopra MediaController, prima della scocca definitiva wave 06.

## 2026-10-13 — W05-T02: controlli di riproduzione nell'app

Task: **W05-T02 completato**. W05-T01/T06/T05 restano come già registrati (fine coda default e stop&clear sono coperti; timer e interruzioni complete no).

Implementazione:

- `PlaybackSnapshot`/`PlaybackFailure`: stato immutabile per la UI (metadati, posizione/durata effettiva, disponibilità comandi, ripetizione, volume Android) senza URL, credenziali o messaggi d'eccezione.
- `PlaybackConnection`: snapshot via `Player.Listener.onEvents` + polling 500 ms solo con media e connessione attiva (Media3 non emette eventi per il avanzamento regolare). Comandi sul main looper con `isCommandAvailable`: play/pausa (con prepare da idle e ripartenza da inizio coda dopo `STATE_ENDED`), `seekToPrevious`/`seekToNext`, seek ms limitato a durata e media seekable con chiave traccia+indice (un gesto non si applica alla traccia/profilo successivo), ripetizione OFF→ONE→ALL→OFF. Coda richiesta validata contro il profilo attivo; job pendente annullato sul disconnect; riconnessione onStart senza avvio automatico (verificato). Scollegamento riportato come CONNECTION senza crash.
- Volume: `AudioManager.STREAM_MUSIC` reale (slider, `setStreamVolume`; mai `Player.setVolume`, verificato gain 1.0); `volumeControlStream` sull'activity e sulla finestra del pannello; permesso normale `MODIFY_AUDIO_SETTINGS`. ExoPlayer con `setDeviceVolumeControlEnabled(true)`.
- `PlaybackControls` (shell, sopra la navigation bar/rail): titolo/artista, precedente/play-pausa/successivo, apertura pannello; barra a due righe con font scale >130% o larghezza <320dp; pannello `ModalBottomSheet` scrollabile con stato, seek con tempi, ripetizione e volume; slider con nodo unico accessibile (`clearAndSetSemantics` con `ProgressBarRangeInfo` + `setProgress`), after aver rilevato cursore ed etichetta esposti come nodi separati (diagnostica via `sendStatus`); indicatore di caricamento e messaggi di errore generici. Stringhe IT/EN.
- `PlaybackService`: reset di `repeatMode` al cambio profilo. Test diagnostico volume separato (`VolumeKeyDiagnosticTest`, opt-in `-e volumeKeyDiagnostic true`).

Verifiche (tutte su emulatore AOSP `walktape_aosp`; server reale via 10.0.2.2 con credenziali da file locale, poi rimosso):

- Build `assembleDebug assembleDebugAndroidTest testDebugUnitTest lintDebug -PrealServerTest=true`: **BUILD SUCCESSFUL**; lint 0 errori/18 warning (informazioni già note). JVM **45/45** (regressione + login reale).
- Android **6/6** (esecuzione finale ~114 s): 5 DataSource + `PlaybackServiceTest` esteso, che ora oltre a MP3/FLAC reali e cambio profilo esercita dall'UI: pausa/play con sincronizzazione bridge↔sessione, seek accessibile (10.000 ms precisi in pausa) e **seek touch iniettato** (~60% della traccia senza avviare la riproduzione), precedente/successivo con metadati aggiornati, gesto di seek non più valido ignorato sulla traccia successiva, ripetizione brano/coda con **wrap effettivo a fine traccia**, ripetizione off con **fine coda** e ripartenza dal primo brano con play, slider volume → volume Android a 0 con gain del player invariato e **intervallo device-volume reale** pubblicato dalla sessione, variazione volume da sistema riflessa nell'app, riconnessione bridge senza avvio automatico e con ripetizione conservata.
- UI reale via dump: home → album → "Riproduci album" → sessione PLAYING con coda 15; barra di trasporto sopra la navigazione con "Precedente o inizio brano/Pausa/Successivo/Apri controlli"; pannello con "In riproduzione", slider 0:48/4:46, "Ripetizione: disattivata"→"brano" via tap, "Volume multimediale: 5 / 15", pausa → "In pausa" e icona "Riproduci". Un dump fallito con "null root node" si è ripreso al tentativo successivo; primo tap su "Riproduci album" dopo la riapertura dell'app non ha avviato la riproduzione (sessione NONE), riuscito al secondo tentativo con logcat pulito: nessun errore ExoPlayer/Media3 né crash registrati; non isolato oltre.
- **Limitazioni registrate**: (1) su questo AVD l'iniezione di `KEYCODE_VOLUME_UP` (`input keyevent` e `sendKeyDownUpSync`) non modifica il volume musica, mentre `AudioManager` funziona; pertanto i tasti fisici restano da verificare sul Motorola (aggiunto alla checklist locale). (2) Il `MediaController` locale non espone i comandi di scrittura volume dispositivo; `deviceInfo.maxVolume` riflette però l'intervallo reale dopo `setDeviceVolumeControlEnabled(true)`. Nessuna delle due riguarda il comportamento utente dell'app su telefono, ma restano non attestati lì.
- Correzioni durante il lavoro: attesa posizione in pausa basata su campioni stabili (l'attesa fissa 300 ms falliva sotto carico), nomi azione accessibilità (`AccessibilityAction.ACTION_SET_PROGRESS.id`), semantica slider unificata, `setDeviceVolumeControlEnabled`, WAKEUP+KEEP_SCREEN_ON nei test per il display e la strategia volume.

Non eseguiti: prove su telefono dei nuovi comandi (l'utente testerà l'APK aggiornato), tasti volume fisici, interruzioni/cuffie/Bluetooth (T05/T07), TalkBack sui nuovi controlli (solo nodi verificati), font scale reale oltre la regola adattiva del layout. Nessun commit/push.

File principali: `playback/{PlaybackSnapshot,PlaybackConnection,PlaybackService}.kt`, `ui/components/PlaybackControls.kt`, `res/values{,-en}/playback.xml`, manifest, test `playback/{PlaybackServiceTest,VolumeKeyDiagnosticTest}.kt`. Documenti aggiornati: PLAN, ARCHITECTURE, DESIGN, memoria, prompt locale, checklist telefono locale.

Prossima azione precisa: **W05-T03** — coda modificabile, azioni dalla selezione multipla, shuffle senza ripetizioni e ripristino dell'ordine.

## 2026-10-13 — Riscontro dell'utente sui comandi in-app (T02)

Task: **W05-T02**, prove hardware. Fonte: riscontro dell'utente in chat.

- L'utente ha installato l'APK T02 sul Motorola G55 5G / Android 16 e conferma che **funziona** (comandi di riproduzione dentro l'app). Nessun dettaglio fornito sui singoli punti della checklist (seek, ripetizione, volume/tasti fisici, fine coda): la checklist locale resta con le voci non ancora attestate esplicitamente.
- Nessuna azione sul codice. Aggiornati WORKLOG, memoria, piano e checklist locale; commit dell'incremento W05-T01+T02 su richiesta esplicita.

## 2026-10-13 — Commit W05-T01+T02

Task: operazione Git richiesta esplicitamente dall'utente.

- Ispezionati status/diff/stage: 27 file, nessun file riservato né credenziali (uniche occorrenze `ND_USER`/`ND_PASS` sono i riferimenti al file di configurazione locale già usati dai test storici); `local/`, `local.properties` e `NEXT_PROMPT.md` restano esclusi.
- Commit **`74be2d0`** — "Wave 05: motore di riproduzione e controlli (T01-T02)" (27 file, 1.669 inserimenti/36 rimozioni) con messaggio descrittivo e verifiche allegate.
- Working tree pulita dopo il commit (documenti di progetto aggiornati prima dello stage). Nessun push: solo su nuova richiesta esplicita.

Prossima azione precisa: **W05-T03** — coda modificabile, azioni dalla selezione multipla, shuffle senza ripetizioni e ripristino dell'ordine.

## 2026-10-13 — W05-T03: coda modificabile, selezione e shuffle nativo

Task: **W05-T03 completato**, incremento locale dopo `74be2d0`. Note post-commit e bozza della sessione precedente preservate e investigate; nessun commit/push richiesto o eseguito.

- Corretto lo shuffle della bozza: ExoPlayer nativo con permutazione completa ancorata al corrente in `ServiceShuffle`, mantenuta nel servizio. Nessun rimpiazzo della coda o ricaricamento del corrente al toggle. Sorgente ufficiale Timeline **1.11.1** conferma la serializzazione degli indici shuffle: la UI percorre getFirst/getNext in ordine reale, con repeat OFF per leggere la lista completa. Ordine canonico intatto al toggle off, stato conservato al rebind UI.
- Normalizzati i MediaItems nel callback del servizio: UUID univoco per occorrenza, songId negli extras, URI originale logica e vincolata al profilo. Due copie dello stesso brano non condividono identità; rimozione, tap e move colpiscono ID stabili. Nuovi gruppi AFTER/NEXT o APPEND riconciliati con la permutazione senza perdita/doppioni/resurrezione; cambio profilo resetta anche shuffle.
- Inserimenti serializzati e in attesa dell'identità normalizzata; profilo validato prima di agire. NEXT/APPEND con coda vuota rimangono in pausa, NOW avvia; coda non vuota mantiene intenzione d'ascolto salvo NOW. Riordino manuale disattiva shuffle e usa moveMediaItem conservando sorgente/posizione.
- UI Coda da pannello: LazyColumn nell'ordine effettivo, corrente evidenziato, tap per ascoltare, X, menu Sposta su/Sposta giù/Rimuovi e azioni accessibili. Prototipo drag non ha superato i test touch (destinazione rimasta 0): rimosso il gesto/handle non operativo; il menu è verificato dall'UI. Riordino resta pienamente operativo, la specifica non impone il drag. Nuovi token/palette non introdotti.
- Selezione multipla Album/Brani: FlowRow di azioni NOW/NEXT/APPEND; risoluzione Room per profilo con bind IN in blocchi di 500, ordine visualizzato + ordine disco/traccia degli album, anche per ID fuori dal paging snapshot. Cambio selezione/profilo annulla la richiesta; record mancanti non vengono omessi silenziosamente. Stato busy/error inline. Nuova query `songsByIds`, nessuna migrazione/schema modificato.

Verifiche concluse:

- Build `assembleDebug assembleDebugAndroidTest` riuscita, ultimi APK reinstallati/precompilati su `walktape_aosp`.
- JVM `testDebugUnitTest -PrealServerTest=true`: **53/53, 0 failure/skip** (report HTML e XML controllati); 8 test QueueShuffle incl. permutazione completa/determinismo, duplicati come occorrenze, gruppi NEXT/APPEND e fixture 10.000 voci con modifiche (~90 ms JVM, non benchmark Android). Login reale incluso nella regressione.
- **Android 7/7**, 343,445 s: DataSource 5, regressione T01/T02 1, nuovo test coda reale 1. MP3/FLAC dal Navidrome via 10.0.2.2; cinque occorrenze con brani duplicati e corrente all'indice 3: toggle shuffle conserva sorgente e posizione 10 s in pausa, visita tutte le occorrenze senza ripetizioni, riallineamento UI mantiene shuffle, off ripristina ordine e copia esatta. Rimozione individuale, tap, move del corrente a posizione 11 s invariata, riordino da menu, sostituzione esterna senza ricreare vecchie voci verificati.
- **Android 2/2 selezione**, 117,991 s su profilo `UI check` con indice reale: brani APPEND da vuota in pausa, NEXT in shuffle collocato dopo corrente, NOW avvia l'inserito; due album con tutte le tracce in ordine disco/traccia. Code di test svuotate, ordinamenti originali ripristinati. Nessuna mutazione playlist/preferiti sul server.
- Lint `lintDebug` separato: **BUILD SUCCESSFUL (2m55s), 0 errori/22 warning**; avvisi prevalentemente versioni/target, attributi, plurali (anche conteggi coda), risorsa non usata e KTX; nessuna baseline nuova.
- Risolti durante verifiche: failure UI iniziale cold boot, identificazione righe duplicate tramite testTag/UUID, cache accessibilità con nodi eliminati e ricreati tra selezioni (`UiAutomation.clearCache` nel test), drag non verificato sostituito dal menu. Una build con JVM/lint in parallelo al carico emulatore ha perso la connessione al processo test (timeout 120 s, non assertion): ripetuti i controlli separati, tutti passati. Nessuna attribuzione della causa a kDrive.
- Env temporaneo `/data/local/tmp/walktape-test-server.env` e marker `/data/local/tmp/wt-seed` rimossi; assenza env verificata. Profili temporanei rimossi e profilo precedente riattivato; emulatore spento e ADB senza dispositivi. Config originale `local/test-server.env` preservata, mai stampata.

Fonti ufficiali: AndroidX Media3 **tag 1.11.1**, Timeline con `FIELD_SHUFFLED_WINDOW_INDICES`, Player/ShuffleOrder. Link e scelte in ARCHITECTURE; decisione D31 in memoria. File principali: playback/{PlaybackConnection,PlaybackSnapshot,PlaybackService,QueueShuffle,ServiceShuffle}, UI/{QueueSheet,PlaybackControls,LibraryScreen,LibraryViewModel}, LibraryDao e test pertinenti.

Non eseguiti: coda/shuffle/selezione sul Motorola, TalkBack manuale e gesture drag (non esposta), persistenza/riavvio del processo (T04), interruzioni complete/Bluetooth (T05/T07), TLS reale. Checklist telefono privata aggiornata, docs PHONE_TESTS già tracciato non modificato. Prossima azione precisa **W05-T04**: coda/posizione e shuffle per profilo in Room, migrazione esplicita e ripristino sempre in pausa.

## 2026-10-13 — Commit W05-T03

Operazione Git richiesta esplicitamente dall'utente.

- Ispezionati status, diff, log recente e stage; staged diff --check riuscito. 21 file intenzionali, nessun APK/artefatto, configurazione privata o valore segreto incluso. Verificato ignore di local/test-server.env, checklist telefono e NEXT_PROMPT.
- Commit **afe7f9f** — “Wave 05: coda modificabile, selezione multipla e shuffle (T03)”: 21 file, 1.148 inserimenti/16 rimozioni. Messaggio con risultati già verificati (53/53 JVM, 9/9 Android, lint 0 errori/22 warning), limite hardware e punto di ripresa T04.
- Commit riuscito senza hook falliti; working tree pulita subito dopo. Nessun push: main avanti di 2 commit su origin/main (74be2d0 e afe7f9f). Note post-commit di log/memoria restano locali.

Prossimo task **W05-T04**; i controlli telefono T03 restano aperti. Nessuna nuova build/test necessaria per l'operazione Git; codice invariato rispetto alle verifiche dell'incremento.

## 2026-10-13 — W05-T04: persistenza coda e posizione per profilo

Task: **W05-T04 completato**, incremento locale dopo `afe7f9f`, su richiesta di prosecuzione autonoma dell'utente (nota di prosecuzione in memoria). Nessun commit/push.

Implementazione:

- **Room v5**: `queue_state` + `queue_entry` con doppio CASCADE su profilo e indice unico entryId per profilo; migrazione esplicita 4→5 e schema 5.json esportato (glob verificato). `QueueDao` con transazioni `replace`/`load` e invarianti in `require`.
- `SavedQueue`/`SavedQueueItem`: solo stato musicale (mai URL autenticati/credenziali/token); `isValid()` copre duplicati, traversal come permutazione esatta, range posizione/profilo/ripetizione, durate non positive, coda vuota coerente. Test JVM dedicati.
- `QueueStore` (Graph.queues): scrittore unico su canale illimitato; `load`/`flush` barriere FIFO; update-only a layout invariato; failure per profilo con ultimo stato valido conservato; write post-rimozione scartati da FK; `failedProfiles` osservabile dalla UI.
- `PlaybackPersistence` nel servizio: cattura su main looper, tick 1 s solo in riproduzione; cambio profilo con save finale prima dello stop; restore senza prepare/play (STATE_IDLE: zero HTTP/audio, offline-safe); `ServiceShuffle.restore` installa la permutazione esatta senza generarne una nuova; profilo con load fallito resta senza owner per non sovrascrivere una coda corrotta; `onDestroy` salva lo stato finale. Play dopo restore riparte dall'inizio se la posizione salvata è a fine traccia (durata salvata nota).
- UI: “Continua ascolto” con brano in pausa e **Riprendi ascolto**; banner errore storage per profilo attivo; stringhe IT/EN. Regressione T01/T02 aggiornata: il cambio profilo ora **ripristina** la coda del profilo precedente anziché lasciare la sessione vuota.

Verifiche:

- Build `assembleDebug assembleDebugAndroidTest testDebugUnitTest -PrealServerTest=true` → BUILD SUCCESSFUL (4m10s dopo correzione `positionMs == 0L`). Corretto in corsa: caching di traversal/shuffle fuori dallo snapshot caldo.
- **JVM 58/58** (report HTML: 58 test, 0 fallimenti, 0 skipped, 1m07s): 5 nuovi `SavedQueueTest` (duplicati esatti, traversal non permutazione rifiutato, range, coda vuota coerente, durata ignota non scarta la posizione) + regressione con login reale.
- **Android `QueueStorageTest` 4/4** (16 s): migrazione 4→5 da schema 4.json reale con profilo/album/playlist preservati e code vuote; round-trip su disco tra due aperture del DB con isolamento due profili e coda vuota esplicita; ordering dello scrittore (25 salvataggi, load barriera), CASCADE alla rimozione profilo, write tardivo non resuscita; snapshot invalido non sovrascrive l'ultimo valido e riporta failure, con ripresa dopo salvataggio valido.
- **Android `QueueRestoreTest#profileSwitchAndServiceRestartRestoreWithoutHttpOrAutoplay` 1/1** (15 s, MockWebServer con soli 2 login fixture): restore di occorrenza corrente esatta con duplicati, posizione, ripetizione, shuffle e permutazione, `STATE_IDLE` e nessun autoplay; A→B→A con stato modificato salvato e ripristinato; `stopService` con distruzione verificata e riconnessione che ripristina l'ultimo stato (save finale di onDestroy); svuotamento esplicito conservato; **zero richieste di streaming** durante tutti i restore.
- **Processo separato**: fase seed (salva coda fixture e attiva profilo) → `am force-stop` dell'app → riapertura MainActivity (dumpsys: sessione assente/`NONE`, nessuna attività di riproduzione avviata dall'UI) → fase verify 1/1: il servizio ripristina coda/posizione/shuffle in pausa senza autoplay; marker nella cache privata dell'app cancellato.
- **Android regressione motore 8/8** (258 s): 5 DataSource + 3 del servizio, incluso il nuovo `realSavedFlacResumesAtPositionOnlyAfterExplicitPlay` con **FLAC reale** via 10.0.2.2: ascolto da 10 s, pausa+ripetizione coda+shuffle, cambio profilo, stato salvato con posizione >10 s verificato da `QueueStore`, ritorno al profilo con restore idle/in pausa sull'occorrenza salvata con shuffle, nessun autoplay dopo 1 s, **play esplicito in-app che riprende lo streaming dalla posizione salvata**. La regressione cambio profilo ora verifica il ripristino del profilo precedente.
- **Android `QueueSelectionTest` 2/2** (88 s) come regressione post-T04.
- **Lint: 0 errori / 22 warning** (report txt, invariati rispetto a T03). Nessuna baseline aggiunta.
- Env `/data/local/tmp/walktape-test-server.env` e marker `wt-seed` rimossi dopo l'uso (assenza verificata); profili fixture eliminati e profilo precedente riattivato in ogni test; emulatore spento, ADB senza dispositivi. Schema 5.json generato. Nessuna mutazione playlist/preferiti sul server.

Non eseguiti: prove telefono di T04 (riavvio app, cambio profilo, ripresa senza autoplay), T03 su telefono, interruzioni/cuffie/Bluetooth (T05), timer/fine coda come comportamento dedicato (T06), TLS reale, TalkBack. Nessun commit/push.

File principali: `core/db/{QueueEntities,QueueDao,WalkTapeDatabase}.kt`, `playback/{SavedQueue,QueueStore,PlaybackPersistence,ServiceShuffle,PlaybackConnection}.kt`, `Graph`, `HomeSections`, `PlaybackControls`, `values{,-en}/playback.xml`, test `SavedQueueTest` (JVM), `QueueStorageTest`, `QueueRestoreTest`, `PlaybackServiceTest`. Documenti: PLAN, ARCHITECTURE, DESIGN, memoria, prompt locale, checklist telefono locale.

Prossima azione precisa: **W05-T05** — audio focus/chiamate, scollegamento cuffie, comandi Bluetooth/notifica/lockscreen; gran parte della configurazione Media3 è già attiva (focus automatico, becoming-noisy), il task riguarda i comportamenti residui e le verifiche dedicate.

## 2026-10-14 — W05-T05: focus, noisy e comandi sessione su emulatore

Task: **W05-T05 parziale** (verifiche automatiche concluse, hardware aperto); l'utente ha autorizzato prosecuzione mentre prova T04. T04 e note locali preservati, nessun commit/push.

Implementazione/verifiche:

- Focus automatico e becoming-noisy Media3 già attivi da T01, mantenuti. Aggiunto `AudioOutputMonitor` in Graph/PlaybackService: `ForwardingAudioSink` delega tutte le operazioni al sink predefinito e conserva soltanto l'ultima scrittura gain in StateFlow volatile, reset al ciclo vita servizio. Nessuna elaborazione/campione audio, rete, log o persistenza. Nessuna nuova dipendenza/schema/permesso, nessun cambio UI/design.
- `FocusInterruptionsTest` opt-in su AOSP e Navidrome reale: richiedente focus distinto nello **stesso processo/UID**, concessione GRANTED verificata e notifiche reali del framework. Ducking → sink gain **0,2**, playback continua, `Player.volume=1` e STREAM_MUSIC invariati; regain → sink gain **1**. Perdita transitoria → playWhenReady mantenuto, output soppresso con reason focus transient, regain riprende; pausa manuale durante la seconda interruzione impedisce la ripresa. Perdita permanente → pausa e nessun autoplay, play manuale riacquisisce focus.
- Broadcast protetto `AUDIO_BECOMING_NOISY` sintetico via `su 0 am broadcast` **solo nel test AOSP**, esito di consegna controllato: pausa senza ripartenze, play manuale funziona. Non è uno scollegamento cuffie fisico; nessun root applicativo.
- Comandi framework `cmd media_session dispatch` play/pausa/next/previous con app in background, precedente vicino all'inizio in pausa, sessione media-button WalkTape verificata via dumpsys. Play/pausa con display **mWakefulness=Asleep** e posizione audio in avanzamento. Nessuna prova dei tasti/route Bluetooth o del widget lockscreen Motorola.
- Helper reali `playbackCandidates`/`toQueueItem` estratti in `RealLibrary.kt` per riuso nei test, durata musicale inclusa nei metadata. `PlaybackServiceTest.awaitUi` ora svuota cache UiAutomation su API≥33 prima di ricercare i nodi dinamici.

Esiti finali:

- Build app/androidTest riuscita; ultimo `assembleDebug assembleDebugAndroidTest lintDebug` **BUILD SUCCESSFUL (2m47s)**. APK reinstallati/precompilati sull'AVD. **Lint 0 errori/22 warning**, nessuna baseline nuova.
- **58/58 JVM**, 0 failure/skip, login reale incluso (XML RealServerTest del 2026-10-14 controllato); `testDebugUnitTest lintDebug -PrealServerTest=true` riuscito (7m53s, suite JVM 3m18s).
- Suite **T05 1/1**, 121,372 s, tutti i controlli descritti sopra superati.
- Regressioni pertinenti **9/9 su due esecuzioni**: prima suite 9 test (364,819 s) → 8 passati (coda reale/shuffle, FLAC salvato e ripreso solo su play, 5 DataSource e restore switch/restart senza HTTP/autoplay); UI MP3/FLAC/controlli fallita cercando “Ripetizione: brano”. Dopo refresh cache accessibilità, **ripetuto soltanto quel test: 1/1**, confermato da TestRunner `run finished: 1 tests, 0 failed, 0 ignored` (07:34:24–07:38:15). Il comando shell combinato install/precompile/test ha raggiunto timeout 300 s prima di restituire il riepilogo, ma il test si è concluso e l'esito è stato recuperato dal log Android. Nessun nuovo problema audio riscontrato.

Correzioni/limiti durante il lavoro:

- Prima bozza attendeva ducking su `MediaController.volume`: aspettativa errata, è il gain effettivo al sink a cambiare. Prima verifica monitor attendeva anche una scrittura iniziale 1: il sink usa il default implicito, il monitor resta null fino alla prima scrittura; ora controlla volume pubblico iniziale e scritture reali duck/regain, senza inventare osservazioni.
- `am broadcast` da UID shell rifiutato con SecurityException: corretto usando root AOSP nel test e verificando la consegna. `input keyevent KEYCODE_MEDIA_*` intermittente (una prova fermata sulla pausa background, una sulla pausa a display spento); passaggio al percorso ufficiale `media_session dispatch`, suite finale passata. Non dichiarato risolto/verificato il percorso tasto fisico sull'emulatore.
- Revisione documentale T04: chiarito che dopo load fallito `PlaybackPersistence` mantiene owner null; un normale evento player non recupera l'owner. Serve nuova lettura riuscita al cambio profilo/ricreazione servizio. Il recovery di QueueStore dopo save valido è un contratto separato; codice T04 invariato.
- Consultati sorgenti ufficiali Media3 **1.11.1** (AudioFocusManager, DefaultRenderersFactory, ForwardingAudioSink, MediaCodecAudioRenderer, ExoPlayerImpl, MediaSession resumption); link in ARCHITECTURE. Nessun receiver/callback `onPlaybackResumption` aggiunto; media key da processo/servizio freddo non verificato.
- Cleanup: profili temporanei rimossi e profilo precedente ripristinato nei finally; env e marker in `/data/local/tmp` rimossi con assenza verificata; emulatore spento. Credenziali locali originali conservate e mai stampate.

File/documenti: `playback/AudioOutputMonitor.kt`, Graph, PlaybackService, androidTest/{FocusInterruptionsTest,RealLibrary,PlaybackServiceTest}; PLAN, ARCHITECTURE, memoria, NEXT_PROMPT e checklist locale. DESIGN/SPEC senza nuovi requisiti o modifiche visive.

Non eseguiti: chiamate vere (risposta/rifiuto), cuffie/USB-C e Bluetooth fisici, widget lockscreen Motorola, T03/T04 hardware, cold-start da media key, TLS reale, TalkBack, timer/suggerimenti. **T05/T07 restano `[ ]`** per le prove hardware; checklist aggiornata in `local/PHONE_TESTS_W05.md`. Prossimo sviluppo indipendente: **W05-T06** (timer con breve dissolvenza e continuazione suggerita opzionale; arresto a fine coda default già verificato in T02).

## 2026-10-14 — Commit W05-T04+T05

Operazione Git richiesta esplicitamente dall'utente.

- Ispezionati status, diff e stage: 27 file intenzionali (codice, test, schema 5.json, documenti); nessun APK/artefatto di build, configurazione privata o valore segreto. Verificato ignore di `local/`, `local.properties` e `NEXT_PROMPT.md`; staged diff --check senza errori.
- Commit **`1252406`** — “Wave 05: persistenza coda per profilo e interruzioni audio (T04, T05 parziale)” (27 file, 2.039 inserimenti/62 rimozioni), messaggio con verifiche allegate e limiti hardware espliciti. Identità per-commit non persistita.
- Working tree pulita subito dopo il commit. **Nessun push**: main avanti di 3 su origin/main (74be2d0, afe7f9f, 1252406); push solo su nuova richiesta esplicita.

Prossima azione invariata: **W05-T06**; prove telefono T03/T04/T05 aperte.

## 2026-10-14 — W05-T06: checkpoint parziale su richiesta

- Utente: iniziare T06 e rimandare prove complessive/hardware alla fine di W05; successivamente richiesto commit e prosecuzione. Task resta `[ ]`.
- Bozza: SleepTimer in Graph agganciato al servizio (tempo/brano/coda, dissolvenza gain player, volume Android invariato); ContinuationSuggestion/SuggestionSelection, getSimilarSongs2, opt-in DataStore default off; controlli IT/EN nel pannello e toggle impostazioni. Fine album distinta dalla fine coda **ancora da implementare**.
- Build principali e androidTest riusciti dopo correzione import/coroutine; 67/67 JVM, 0 skipped (9 nuovi). Prima esecuzione Android con APK app stantio: NoSuchMethodError, ricompilato/reinstallato. Esecuzione successiva 3 test (178,507 s): fine coda reale/valutazione suggerimenti 1 passato; test timer fallito perché non riprendeva dopo pausa brano; apply fixture fallito perché Graph.playback non connesso. Correzioni nel working tree, inclusa attesa normalizzazione identità: **non ancora ricompilate/verificate**.
- Lint T06, regressioni, fine album, lifecycle e isolamento suggerimenti/timer restano aperti. Non presentare l'apply con byte fixture non decodificabili come streaming verificato. Test Motorola a fine wave.
- Commit checkpoint autorizzato; stage solo codice/test/documenti intenzionali, segreti/config locali/APK esclusi. Nessun push. Prossima azione: ricompilare entrambi gli APK e rieseguire i test dedicati, quindi completare gli aspetti mancanti.

## 2026-10-14 — Commit checkpoint T06 e completamento successivo

- Su richiesta esplicita: ispezionati status/diff/log ultimi 10, stage e diff --check, ignore dei file riservati verificati. Commit **`0a9e844` — “Wave 05: checkpoint timer e suggerimenti (T06 parziale)”**, 25 file (928 inserimenti/5 rimozioni), identità per-commit senza configurazione persistita. Working tree pulita subito dopo, main avanti di 4; nessun push. Il completamento descritto sotto **è successivo al checkpoint e non committato**.

Task **W05-T06 completato** per implementazione e verifiche pertinenti; W05-T05/T07 conservano verifiche hardware finali aperte, su richiesta dell'utente.

Implementazione successiva:

- SleepTimer: tempo monotono elapsedRealtime, pausa alla scadenza con gain temporaneo negli ultimi 3 s (STREAM_MUSIC invariato), cancel mid-fade ripristina 1, detach cancella prima del rilascio player. Nessun riferimento al player rilasciato e nessuna persistenza timer/process-death. Resta operativo senza controller UI.
- Fine **album distinto dalla coda**, basato su albumId negli extras: gruppo consecutivo dell'album corrente nel traversal reale, stop al cambio album/termine del gruppo. Brani ripetuti dello stesso album non interrompono il timer; albumId ignoto disabilita il comando. songMediaItem/DTO includono ID; PlaybackPersistence.restore arricchisce gli ID dall'indice Room per profilo, query in blocchi da 500, senza HTTP e senza cambio schema.
- Suggerimenti: DataStore default off, invalidazione su cambio profilo/coda, uscita da ENDED e disattivazione. Proposta con profilo e sorgente; apply ricontrolla opt-in/ENDED/sorgente/profilo e la consuma una sola volta, normalizzazione UUID asincrona attesa tramite conteggio+identità prima di seek/play. Deduplica ranking, no source/ID vuoti/durata non positiva, massimo 15, niente fallback casuale/autoplay.
- UI: Timer dopo volume/coda nel pannello scrollabile, Fine album e stato IT/EN, campo albumId nello snapshot reattivo; impostazioni scrollabili e toggle unico accessibile. Nessun nuovo token visivo. MainThread/lifecycle espliciti; cambio profilo cancella prima del restore, non tramite collector parallelo tardivo.

Verifiche finali:

- Build app+androidTest **BUILD SUCCESSFUL (2m37s)**; ultima `assembleDebugAndroidTest testDebugUnitTest lintDebug` **BUILD SUCCESSFUL (1m58s)**. Report JVM **67/67, 0 failure/skip**, suite ~57,581 s, login reale incluso; lint **0 errori/22 warning**. Nessuna baseline introdotta.
- **Android dedicati 3/3 su esecuzioni separate**: prima suite 174,062 s → timer e continuazione reale passati; fixture fallita mentre richiedeva la proposta prima dell'ack di normalizzazione coda. Attesa di UUID servizio aggiunta; ripetuto solo fixture → **1/1 in 10,36 s**. Timer reale: countdown/dissolvenza/pausa e gain ripristinato con bridge scollegato; annullamento senza stop; fine brano; fine coda; album A/A/B con copie duplicate, passa al secondo A continuando e si ferma su B in pausa; annullamento mid-fade ripristina gain e conserva playback.
- Suggerimenti: fixture verifica zero richieste se off, selezione risultati, failure→Unavailable, rifiuto apply su coda non terminata e clearing disattivando opt-in. Il test reale arriva a ENDED, valuta il server senza ripartenza; poi una **raccomandazione fixture con ID FLAC reale** viene accettata tramite il bridge: coda estesa, nuova identità UUID e **FLAC realmente in riproduzione dal Navidrome** con posizione >500 ms. Doppio tap non duplica la continuazione. Nessun test positivo usa byte audio finti; la raccomandazione positiva del server reale non è attestata da questa fixture.
- **Regressioni Android pertinenti 5/5 su esecuzioni separate**: suite 438,409 s → 4 passati (MP3/FLAC e controlli UI, FLAC salvato e ripreso manualmente, restore cambio profilo/restart zero HTTP, focus/noisy/media key incluso display spento); test coda fallito su “Shuffle survives release/rebind”. Rinforzata l'attesa dell'ordine shuffle con ack del secondo controller (non solo masking ottimistico del bridge), nessun cambio al motore shuffle; ripetuto solo quel test → **1/1 in 170,906 s**. Coda/menu/rimozione/shuffle/rebind passati. Non attribuita la failure a hardware/kDrive.
- Lint intermedio aveva rilevato StateFlow.value in composizione per Fine album: corretto usando albumId nello snapshot osservato. APK precedente stantio della bozza già corretto/reinstallato. Nessuna nuova dipendenza. Fonti wave 01/Media3 1.11.1 conservate; fetch pagina OpenSubsonic fallito per errore trasporto, non presentato come consultazione riuscita. Sorgente ufficiale Navidrome v0.62.0 media_retrieval consultato (non contiene getSimilarSongs2); nessuna capacità positiva reale dedotta da esso.
- Env/marker temporanei rimossi da /data/local/tmp, assenza verificata; profili e impostazioni test ripristinati nei finally; emulatore spento. Segreti originali locali conservati e mai stampati. Nessuna mutazione playlist/preferiti server.

File principali: playback/{SleepTimer,ContinuationSuggestion,SuggestionSelection,PlaybackConnection,PlaybackSnapshot,PlaybackService,PlaybackPersistence,SubsonicStream}, Graph, client/settings/UI/stringhe, test dedicati e regressione. PLAN/DESIGN/ARCHITECTURE/memoria/prompt/checklist aggiornati. SPEC invariata: Fine album è implementata, non sostituita con Fine coda.

Non eseguiti: collaudo Motorola dei nuovi timer/dissolvenza, chiamate/cuffie/Bluetooth/lockscreen completo, TalkBack/font scale manuali, timer preset 15–90 min su hardware, raccomandazioni positive prodotte realmente dal server, cold-start media key e TLS reale. Checklist finale W05 privata pronta. **Prossima azione W05-T07: test complessivi sul Motorola con APK aggiornato; T05/T07 restano aperti.**

## 2026-10-14 — Riscontro utente sulle azioni album e fine coda

Task: W05-T02/T03, avanzamento collaudo W05-T07. L'utente conferma «ha funzionato tutto» dopo le istruzioni specifiche: selezione album con pressione prolungata → Aggiungi in coda/Dopo il corrente/Riproduci ora; ultima traccia con ripetizione off → arresto, Play → primo brano della coda. Registrati questi punti come riusciti; nessuna estensione a persistenza/timer/chiamate/Bluetooth non ancora riferiti.

Checklist locale e memoria aggiornate; nessun cambio codice/APK, nessuna nuova build necessaria per questo riscontro. T05/T07 restano aperti; prossima azione: continuare gli altri punti della checklist finale W05. Nessun commit/push.

## 2026-10-14 — Esiti della checklist numerata finale W05

Fonte: utente in chat; prove hardware riferite, non eseguite dall'agente. **1 OK tutto, 2 OK tutto, 3 OK tutto, 4 OK tutto, 7 OK tutto**: coda/riordino/shuffle/background, repeat brano/coda, volume e tasti fisici, persistenza dopo chiusura/riavvio e ripresa senza autoplay, notifica/lockscreen. **9: solo Bluetooth testato, OK** (nessun dettaglio separato sui singoli passaggi).

Punti ancora aperti: 5 non provato (un solo profilo); 6 «credo OK» con prova completa 15 minuti ancora da effettuare; 8 chiamate da provare alla prossima chiamata, altra app audio non riferita; 9 cuffie cablate/USB-C non provate; 10 richiesta spiegazione, nessun esito. T05/T07 restano `[ ]`. Aggiornati PLAN, memoria e checklist privata; codice/APK invariati, nessuna build richiesta, nessun commit/push. Prossimo passo: spiegare opt-in suggerimenti prima di un nuovo ENDED, quindi raccogliere gli esiti mancanti.

## 2026-10-14 — Suggerimenti di continuazione confermati dall'utente

Task: W05-T06, collaudo finale W05-T07. Dopo la guida sul punto 10, l'utente riferisce «Punto 19 il pulsante compare e funziona»: dal contesto il riferimento è al pulsante Continua con brani simili. Registrati comparsa e funzionamento della continuazione **sul server/account reale dell'utente**, distinto dalla precedente prova positiva fixture dell'agente. Doppio tap/disattivazione non dettagliati separatamente; nessuna estensione a timer/chiamate ancora pendenti.

Aggiornati checklist locale, memoria e PLAN; nessun cambio codice/APK, nessuna build necessaria, nessun commit/push. Prossimo passo: esito timer 15 minuti/schermo spento e prove interruzioni. T05/T07 restano aperti.

## 2026-10-14 — Pubblicazione degli incrementi W05

Operazione richiesta dall'utente («un push sarebbe opportuno»).

- Ispezionati status, diff, log ultimi 10, remote e tracking; fetch origin riuscito, divergenza 0 remoti/4 locali. Rivisti i quattro incrementi pendenti e il diff del completamento T06. Ignore verificato per configurazione server, local.properties, checklist telefono e NEXT_PROMPT.
- Stage esplicito di **23 file** intenzionali; diff --check senza errori. Commit **`acf6c1a` — “Wave 05: completamento timer e continuazione suggerita (T06)”**, 256 inserimenti/66 rimozioni. Identità per-commit non persistita; nessun segreto, APK o file locale privato incluso. Codice invariato rispetto alle verifiche 67/67 JVM, 3/3 Android dedicati + 5/5 regressioni, lint 0/22: nessuna ripetizione di build per l'operazione Git.
- **Push ordinario riuscito** su origin/main: `26584bc..acf6c1a`, pubblicati T01/T02 `74be2d0`, T03 `afe7f9f`, T04/T05 parte automatica `1252406`, checkpoint T06 `0a9e844`, completamento `acf6c1a`.
- Verifica `git ls-remote origin refs/heads/main`: SHA remoto e HEAD locale **`acf6c1a525074fa6fd341299b01e924de18bc982`** identici, working tree pulita subito dopo la pubblicazione del codice. Memoria/log/prompt locale riallineati all'esito; note tracciate pubblicate con l'aggiornamento documentale dell'operazione. Nessuna release/APK pubblicata.

Punto di ripresa invariato: collaudo W05-T07, timer 15 minuti/schermo spento e interruzioni (chiamate/altra app audio); un solo profilo e cuffie cablate non provati. T05/T07 restano aperti, riscontri già riusciti conservati.

## 2026-10-14 — Handoff per avvio W06 e collaudo congiunto

Utente: «Adesso implementiamo W06 e poi lo testiamo insieme ai test rimanenti di W05. Scrivimi il prompt per ripartire in una nuova sessione». Approvata questa sequenza: avvio W06-T01 e prosecuzione T02–T06 sul motore W05, con test hardware congiunti al termine; W05-T05/T07 mantengono i controlli aperti. Perimetro SPEC invariato, nessuna funzione o verifica rimossa.

Verificato Git: HEAD/origin/main allineati su **ba37529**, working tree pulita prima delle note. Codice applicativo W05 pubblicato fino a acf6c1a, note Git in ba37529. Aggiornati PLAN e memoria con la sequenza; NEXT_PROMPT locale ignorato aggiornato con istruzioni operative, stato/test/prerequisiti e checklist da preservare. Nessun codice W06 implementato in questo handoff, nessuna build necessaria, nessun nuovo commit/push.

Prossima azione precisa: nuova sessione → leggere documenti/design → W06-T01 (scocca e tasti TPS-L2), poi cassetta/bobine/metadati/copertina, controlli reali e long-press seek, aptica/clic opzionali, accesso globale/coda/layout adattivi e verifiche accessibilità. Preparare a fine W06 il collaudo Motorola con i test W05 rimasti.

## 2026-10-15 — W06-T01–T05: player TPS-L2 e verifiche T06 parziali

Richiesta: implementare W06 prima del collaudo finale hardware W05. Letti documenti e status; preservate note locali PLAN/memoria/log. Nessun commit, push o release. Baseline ba37529.

Implementazione:

- Rotta Player aperta dalla mini-bar globale, scocca con materiali blu/acciaio/arancio, marchio WalkTape e MechanicalKey con target 56dp+, stato attivo e feedback. Schermata scrollabile, layout che dispone i tasti su più righe; player e coda affiancati da 840dp di contenuto disponibile.
- Cassetta Canvas con tape/reel, counter monospace, etichetta album basata su albumId (album omonimi distinti), playlist da origine omogenea o Mixtape. CoverArtById riusa cache limitata e profilo, copertina ingrandibile; vuoto senza art finta. Angolo bobine dal frame clock solo durante `isPlaying`; preferenze movimento ridotto tramite ContentObserver.
- Trasporto, repeat/shuffle/coda, seek slider e volume/timer/suggerimenti tutti dal servizio/bridge W05. STOP pausa conservando posizione; FF/REW long-press a passi crescenti 5/10/15 s, target cumulativo, key del media con UUID+URI+indice e sottogruppo tasti keyed. Fine gesto lungo non esegue lo skip; cambi traccia annullano l'input. Loop hold limitato al lifecycle RESUMED.
- DataStore aptica on/disattivabile e clic off/opt-in; click FX_KEY_CLICK soltanto con suoni Android attivi, haptics View secondo Android. Test persistenza delle due preferenze e ripristino valori originali.
- PlaylistDetail in sola lettura: nuovo comando play/tap traccia, risoluzione completa locale con ordine e duplicati, check profilo e errore se indice incompleto. Origine in extras e **Room v6**, colonna nullable originName per queue_entry, migrazione 5→6, schema 6.json. Writer e isolamento W05 conservati. Nessuna mutazione playlist server.
- Correzioni layout trovate durante T05: la Column fillMaxSize dentro NavigationRail occupava tutta la larghezza e azzerava il NavHost (riprodotto anche con sorgenti W05); sostituita con fillMaxHeight e peso al NavHost. Corretto accesso player dietro navbar laterale in landscape con inset orizzontali; eliminato scroll infinito attorno alla LazyColumn affiancata. Layout verificato dopo correzione.

Verifiche finali:

- Build `assembleDebug assembleDebugAndroidTest testDebugUnitTest lintDebug -PrealServerTest=true` riuscita (ultima completa 6m47s). **78/78 JVM**, zero failure/skip, login reale incluso, 8 label e 3 contrasto. **Lint 0 errori/22 warning**; rimossi warning nuovi di naming/risorse obsolete. Nessuna nuova baseline o dipendenza.
- **7/7 Android** storage+player/preferenze (171,854 s): migrazione 4→6 con profili/libreria/playlist conservati; 5→6 da schema 5 reale con coda/posizione e origin null; round-trip su disco due profili e origine playlist, writer/FK/invalid. Player reale: apri/indietro, label album, long-hold forward/rewind e track-change con dito ancora giù, no seek/skip sul nuovo brano, volume STREAM_MUSIC, repeat, shuffle, coda, cover e preferenze feedback.
- Ultima suite **9 test: 7 passati/2 falliti (676,452 s)**: PlayerUiTest 2 passati, PlaybackServiceTest 3 passati (MP3/FLAC+UI/seek/volume/repeat; FLAC salvato e ripreso manualmente; editing/shuffle/rebind), QueueRestoreTest switch/restart senza HTTP/autoplay passato, continuazione reale passata. Timer fallito su «Cancelled timer must not stop playback», fixture suggerimenti su ack identità. **Ripetuti separatamente gli esatti falliti senza modifiche al motore: timer 1/1 (117,892 s), fixture 1/1 (8,867 s)**. Quindi 9/9 su esecuzioni separate, non suite unica verde. Fixture playlist locale con brani reali esercita il medesimo comando del dettaglio, ordine A/B/A e seconda occorrenza avviata realmente, label aggiornata. Non prova una playlist esistente sul server/account (che non ne ha una attestata).
- Selezioni libreria: prima esecuzione rapida saltata per marker mancante, **non contata**; con wt-seed **2/2 (123,945 s)** nella fase iniziale dell'incremento. Timer 1/1 e suggerimenti 2/2 passati anche nella fase iniziale. Focus/noisy hardware non ripetuti né dichiarati nuovi esiti.
- Dump Android e screenshot: portrait IT, light/dark (sfondo notte 16,26,48; materiali acciaio/crema/blu invariati), landscape con libreria e player finalmente visibili, viewport tablet simulato 1920×1200/density160 con coda completa affiancata e timer/volume, EN (Player/Queue/Sleep timer), font_scale 2.0 con testo e tasti presenti. Sono controlli UI/semantica di base, non TalkBack manuale o collaudo tablet fisico. Prova riduzione movimento configurata, ma avvio da media_session su coda idle non ha attestato playback: osservazione bobine col movimento ridotto resta manuale.

Diagnostica e limiti:

- Diverse iterazioni Android hanno evidenziato test non aggiornati al passaggio sheet→route: vecchi descrittori repeat/coda, off-screen volume, riapertura sheet dal player, cache accessibilità e back durante dismiss. Corrette attese/scroll e uso della toolbar; preservate asserzioni su motore/sessione. Finestre wrap da duration−400 rese indipendenti dal poll entro 3 s; controllato effettivo ritorno prima del termine. Nel nuovo hold test attesa UUID normalizzati prima di catturare la key.
- Prima JVM combinata fallita senza failure XML conservata; due rerun green e build finali green, nessun esito iniziale trasformato in successo. Alcuni comandi PowerShell iniziali falliti (quoting -D, PNG via redirect, archivio aar); corrette procedure e PNG ripresi con adb pull. Test runner inizialmente rifiutava ritorno non-Unit; corretto.
- AVD sotto carico: avvii lenti, root accessibilità null e ANR anche System UI/com.android.phone; registrati, non attribuiti indistintamente all'app. Avvio cold senza snapshot e chiusura del dialog Wait hanno permesso di proseguire. Non usare screenshot stantii come evidenza: le misure finali sono state riprese sullo stato verificato via dump.
- Per la diagnosi rail, stash temporaneo dei sorgenti W06 e spostamento dei nuovi file nel temp approvato; prima build baseline fallita per nuovi file ancora presenti (nessuna evidenza dedotta), seconda build W05 pura riuscita e bug landscape riprodotto. Sorgenti W06 ripristinati, stash eliminato dal pop riuscito; nessuna modifica documentale utente rimossa.

Non eseguiti: TalkBack sul Motorola, ascolto/percezione aptica e clic, osservazione diretta bobine/riduzione movimento, review visiva finale, tablet fisico, cambio profilo hardware (utente ne ha uno), cuffie cablate/USB-C, timer 15 minuti a schermo spento con fade, chiamate/pausa manuale e altra app audio. **T06 resta aperto, come W05-T05/T07**; checklist privata congiunta pronta e checklist W05 preservata. APK debug aggiornato nel percorso standard, firma debug ordinaria, nessuna release. Prossimo passo: collaudo congiunto guidato dalla checklist locale.

Cleanup finale verificato: configurazione server e marker rimossi da `/data/local/tmp` (test di assenza riuscito); override size/density/font/rotazione/animation scales ripristinati, emulatore spento. File privati W05/W06, env locale e NEXT_PROMPT confermati ignorati da Git; nessun contenuto segreto stampato. Stash diagnostico assente dopo il ripristino. SHA256 APK debug finale: `471E157C8C0CF16EFD4C24F1959431C841B2CF6E3B12209C67FC2C94FE80AFA3`.

## 2026-10-15 — Riscontro generale W06 e handoff W07

Utente: «mi sembra tutto ok, se il W06 è stato completato allora scrivimi il prompt per il W07 che implementeremo in un'altra sessione». Registrato il riscontro generale positivo sul player. Non dedotti esiti specifici TalkBack/aptica/clic/riduzione movimento/timer/chiamate: **W06-T06 e W05-T05/T07 restano aperti**, checklist private preservate.

Verificati status Git, memoria, SPEC e task W07: working tree W06 modificato con nuovi sorgenti/test/schema6 non tracciati, da preservare integralmente; nessun commit/push/release. Nessuna build necessaria per questo handoff documentale, APK e verifiche precedenti invariati.

Aggiornati PLAN, PROJECT_MEMORY e prompt locale NEXT_PROMPT.md con ripresa **W07-T01 → T02–T06**, tutte le funzioni approvate (playlist/permesse, preferiti senza stelle, coda→playlist/nome mixtape, testi/dettagli, cronologia/scrobbling con recupero offline e deduplica). Indicati riuso dello stack e servizi W05/W06, Room v6, account/playlist dedicate per mutazioni, verifica API ufficiali, controlli reali distinti dalle fixture, regressioni pertinenti e limiti manuali conservati. Nessuna implementazione W07 avviata in questa sessione.

## 2026-10-15 — Commit e push W06 richiesti dall'utente

Richiesta esplicita «allora falli», riferita a commit e push.

- Ispezionati status, diff, log ultimi 10, remoto/tracking e nuovi file. Fetch origin riuscito, divergenza iniziale 0/0 su ba37529. Stage esplicito di 45 file intenzionali: codice, test, schema Room6 e documenti; diff --check senza errori, controllo pattern di chiavi/token senza riscontri.
- Ignore verificato per env/credenziali, local.properties, APK, entrambe le checklist e NEXT_PROMPT. Nessun segreto, APK o file privato incluso. Nessuna modifica al codice per la pubblicazione e nessuna nuova build necessaria: conservate le verifiche W06 precedenti e i relativi limiti.
- Commit **`93187a8` — «Wave 06: player TPS-L2, controlli e layout adattivi (T01-T05)»**, 45 file, 3.063 inserimenti/345 rimozioni. Identità per-commit conforme ai precedenti, nessun cambio persistente alla configurazione Git.
- Push ordinario riuscito **`ba37529..93187a8`** su origin/main. SHA locale/remoto **`93187a826513b97fd50e00143a9370fc9e1fea6f`** identici, working tree pulita subito dopo. Nessuna release creata.
- PLAN/memoria e NEXT_PROMPT locale aggiornati all'esito; note tracciate della pubblicazione incluse nel successivo commit documentale. Punto di ripresa **W07-T01**, controlli W06-T06 e W05-T05/T07 ancora aperti.

## 2026-10-15 — Rimozione skill locale deploy-an-app

Richiesta esplicita dell'utente: rimuovere la skill dal progetto, non pertinente all'app Android nativa. Working tree inizialmente pulita. Eliminati SKILL.md e 13 reference sotto `.agents/skills/deploy-an-app`, rimossa soltanto la voce corrispondente in `skills-lock.json`. Altre skill e configurazioni preservate; il riferimento descrittivo in review-an-app e il registro storico d'installazione non sono dipendenze operative e restano nella loro forma originale.

Controlli: directory della skill rimossa, lockfile JSON valido con le tre skill rimanenti e nessuna voce deploy-an-app, diff --check senza errori. PLAN e memoria aggiornati; nessuna build Android necessaria, nessun codice applicativo modificato. Nessun nuovo commit/push richiesto o eseguito; prossima azione funzionale W07-T01 invariata.

## 2026-10-15 — W07-T01–T05, incremento locale in verifica

Letti memoria/SPEC/PLAN/DESIGN/ARCHITECTURE e ultimi log. Baseline effettiva 40004d3, W06 già pubblicata in 93187a8: preservate rimozione skill, lockfile e note locali. Nessun commit/push/release.

Probe Navidrome 0.62.0 con account test e playlist `wt-test-*`: createPlaylist ritorna dettaglio, append e duplicati A/B/A preservati, ricostruzione ordine con remove-all+append e POST form riuscita, rename/delete persistiti e cleanup verificato (nessuna playlist residua). readonly presente anche in lista; playlistRole=false non blocca CRUD. Star/unstar brano, album e artista con lettura timestamp e ripristino. Testi: 1/60 brani ha contenuto reale non sincronizzato. Due scrobble identici id+time incrementano playCount a 2: server non idempotente; conteggi di probe restano sull'account test, non annullabili via API.

Fonti ufficiali consultate OpenSubsonic: updatePlaylist, scrobble, getLyricsBySongId e structuredLyrics (offset positivo anticipa, quindi start-offset). Client esteso con POST form e parametri ripetuti, senza log segreti. Corretta regressione intermedia GET che ometteva parametri, aggiunti test trasporto.

File: client/DTO, repository playlist/preferiti/testi, Graph, DAO/entità e Room v7+schema7, servizio/persistenza/snapshot/cassetta/coda, UI libreria/playlist/player/cronologia e risorse IT/EN. Eventi di ascolto dal vero ExoPlayer nel servizio; soglia min(50%,4min) su tempo monotono in riproduzione, stato listening_state ripristinato con UUID dell'occorrenza, record evento e stato in transazione. Invio per profilo serializzato, solo ACK marca sent; errori mantengono pending, retry servizio ogni 60s e manuale dalla cronologia. Nessuna garanzia exactly-once su risposta persa dopo accettazione server.

Verifiche intermedie: app/androidTest compilati; JVM 82 passati/1 errore server (iniziale timeout campione), isolato RealWave07ApiTest successivo 1/1 passato (14,938 s). Android Wave07StorageTest+QueueStorageTest iniziale 5 passati/3 failure migrazione DEFAULT NULL; fix applicato. Rerun con ScrobbleServiceTest: **9/9 (78,308 s)**, migrazioni 4/5/6→7, duplicati/origine/nome mixtape, isolamento preferiti e cache testi, persistenza eventi/reopen/503→ACK/niente reinvio, ExoPlayer nel servizio con PCM fixture: pausa, seek, riavvio, repeat. Non Navidrome/hardware per il PCM. Lint aveva un errore LocalContextGetResourceValueCall, corretto con LocalResources; verifica finale ancora in corso. Preparati ulteriori test permessi e UI con server reale. Nessuna checkbox W07 chiusa su queste sole verifiche intermedie.

### W07 — completamento funzionale T01–T05 e collaudo UI/server

- Build app/androidTest riuscita; suite JVM completa **84/84**, zero failure/skip, 43,270 s, login e CRUD sul server reale inclusi. Il test reale usa ora album newest+getAlbum, evitando il campionamento random lento sotto carico. Ultima build+lint successiva: **BUILD SUCCESSFUL (6m26s)**, **0 errori/22 avvisi**, senza baseline nuova. APK aggiornato nel percorso standard.
- Android `Wave07StorageTest`: aggiunto test owner diverso/readonly e versione cache obsoleta: quattro test passati. Questi rifiuti sono **fixture**, non un rifiuto dell'account reale su playlist condivisa.
- `Wave07UiServerTest`: azioni UI reali di rinomina, riordino, rimozione di un'occorrenza A/B/A, eliminazione; coda reale salvata come playlist nell'ordine mostrato con shuffle e copie, nome mixtape persistito, sheet metadati/testo reale. Prima positivo **1/1 (126,808 s)**; test ampliato con pulsante selezione multipla→playlist, aggiunte controllate sul server e ripristino: **1/1 (108,406 s)**. Playlist `wt-test-ui-*` eliminate dal finally; recupero mirato delle fixture create dal test in caso di crash di processo. Nessuna playlist utente modificata.
- Problemi trovati nel collaudo: ANR System UI dell'AVD (visibile nella diagnostica), selettore di test Rinomina che colpiva il titolo invece del pulsante (corretto cercando ancestor cliccabile), quindi **crash applicativo reale** per chiavi Compose duplicate nella coda ancora non normalizzata. Corretto con chiavi provvisorie indice+songId, UUID standard dopo normalizzazione; rerun UI passato. Questi fallimenti non sono contati come passati prima dei fix.
- Preferiti aggiornati **dopo ACK**, senza ottimismo/rollback: il codice iniziale era ottimistico, il comportamento finale serializza e conserva l'ultimo valore confermato su errore. Cuori nel colore primary per contrasto sui temi. Rimossa risorsa playlist_read_only superata e collegato Rimuovi nome, mantenendo lint a 22 avvisi.
- Regressioni W05/W06: sessione combinata 9 test **7 passati/2 falliti**, conclusione riscontrata anche dai log TestRunner dopo timeout del tool host a 600s. Player UI non trovava REW; restore fixture non raggiungeva lo stato atteso dopo quella UI. Ripetuti isolati **senza modifiche al motore**: restore **1/1 (11,546 s)** e player TPS-L2 **1/1 (152,848 s)**. Timer, due suggerimenti, tre PlaybackServiceTest (MP3/FLAC, restore FLAC, queue/shuffle) e preferenze passati nella combinata. Quindi 9/9 su esecuzioni separate, non suite unica verde.
- Riesaminato isolamento dei nuovi dialog: snapshot espone il profileId dalla URI logica del media; chiusura dialog al cambio profilo e guardie per nome/salvataggio/dettagli, evitando azioni sul profilo nuovo durante il passaggio. Build/lint delle guardie riusciti; verifica Android finale dedicata in corso.
- Aggiunto `RealScrobbleRecoveryTest`: **evento di recupero injected**, HTTP503 fixture→invio al vero Navidrome, lettura playCount/ACK e nessun reinvio dopo sender ricreato. Non confonderlo con l'origine dal player: quella è verificata da ScrobbleServiceTest con PCM. Esito finale riportato nel seguito.
- Stato piano: **T01–T05 [x]**, T06 resta parziale per il rifiuto reale su playlist condivisa di altro account test non disponibile; criterio di chiusura wave non dichiarato superato. Testi sincronizzati verificati con fixture, solo testo non sincronizzato disponibile nel campione reale. Nessuna nuova attestazione hardware W05/W06; checklist private preservate e nuova `local/PHONE_TESTS_W07.md` pronta.
- Tutti gli artefatti/configurazioni privati confermati ignorati da Git; diff --check senza errori. Documenti PLAN/MEMORY/NEXT_PROMPT/DESIGN/ARCHITECTURE aggiornati. Rimossi script e JSON dei probe nel temp approvato (nomi noti della sessione); credenziali originali in local/test-server.env preservate. Nessun commit/push/release.
- Ultima coda di test Android ostacolata da AVD: `failed to attach`, poi dopo reboot `DeadSystemException` di permissioncontroller/System UI. Arresto e riavvio cold dello stesso walktape_aosp senza snapshot; daemon Gradle fermati al termine delle build per liberare RAM. Non attribuiti questi crash del sistema ad Android all'app. Cleanup emulatore/env da confermare nel seguito.

### W07 — verifica conclusiva e cleanup

AVD dopo cold boot con override **temporanei** `-memory 2048 -cores 2 -no-snapshot -no-boot-anim` (config originale non modificata). Attesa esplicita sys.boot_completed e nuova precompilazione speed di app/test necessarie dopo avvii strumentazione falliti; poi runner operativo.

- **RealScrobbleRecoveryTest 1/1, 3,573 s**: evento injected in Room rappresenta il recupero, primo tentativo 503 fixture conservato, secondo al vero Navidrome marcato dopo ACK; getSong.playCount **+1**, terzo tentativo con sender nuovo senza aumento. Il conteggio di test resta nell'account dedicato (API non offre annullamento). Non è una prova di ascolto naturale: origine da ExoPlayer nel servizio testata separatamente con PCM.
- Prima coppia UI+restore dopo ultima guardia: restore passato, UI fallita su ordine shuffle atteso. Diagnosi: il test catturava la timeline provvisoria subito dopo toggle, prima dell'ACK/permutazione del servizio; la playlist aveva invece l'ordine effettivamente mostrato al salvataggio. Corretto **solo il punto di cattura nel test**, attendendo UUID normalizzati e nome persistito prima di confrontare ordine/copie al salvataggio; nessun allentamento del confronto esatto. Rerun UI **1/1, 152,373 s**, inclusa selezione multipla→playlist, editing, origine/duplicati, nome persistito, shuffle→playlist, dettagli/testo reale e guardie profilo. APK applicativo invariato dal build/lint verde, ricompilato/precompilato soltanto androidTest per questa correzione.
- Risultati finali: JVM 84/84 (ultima suite completa), build app/androidTest, lint 0/22; test storage/servizio e permessi fixture passati; UI/recovery reale/restore passati separatamente. Matrice regressioni 9/9 su esecuzioni separate, con i due fallimenti combinati conservati sopra. Non rivendicati TalkBack/hardware, testi sincronizzati sul server reale o rifiuto reale di playlist condivisa non disponibile.
- **Cleanup verificato**: `/data/local/tmp/walktape-test-server.env` rimosso, test di assenza con esito `env-removed`; nessun marker wt-seed/wt-seed-cleanup/wt-focus-test presente. Emulatore arrestato con `emu kill` riuscito. Override runtime non persistenti; nessuna impostazione display/font/animazione modificata in W07. Script/JSON temporanei probe eliminati, credenziali originali locali e checklist W05/W06 preservate. Checklist privata W07 pronta e ignorata. **SHA256 APK debug: 6713DD5BCC98E069D0963648CF1BA153F941472CFF592556EF1C483A26E5C40A**.

Punto di ripresa **W07-T06**: predisporre una playlist condivisa readonly di secondo account di test e verificare rifiuto reale update/delete (nessuna prova su playlist personali altrui). T01–T05 chiusi, T06 resta `[ ]`; nessun cambio di perimetro SPEC. Commit/push/release non eseguiti.

## 2026-10-15 — Riscontro W07 e pubblicazione richiesta

L'utente, dopo il percorso di collaudo e chiarimenti su singolo brano in coda/Cronologia ascolti, riferisce «bene, mi sembra tutto ok» e richiede esplicitamente commit e push. Registrato riscontro generale positivo; non dedotti esiti puntuali di ogni controllo telefono né del caso permessi condivisi T06, che resta aperto insieme ai residui W05/W06.

Ispezionati status, diff, log ultimi 10, nuovi file e remoto/tracking. Fetch origin riuscito: divergenza 0/0 su 40004d3. Modifiche intenzionali: W07 (codice/test/schema7/documenti) e precedente rimozione della skill deploy-an-app con sola voce lockfile corrispondente, già richiesta e documentata. Configurazioni di test, APK, checklist private e NEXT_PROMPT devono restare ignorati. Nessuna modifica applicativa richiesta per la pubblicazione: mantenute verifiche e relativi limiti del precedente incremento, nessuna nuova build necessaria.

Pubblicazione eseguita su richiesta:

- Commit **a07e905 — «Rimozione della skill deploy-an-app dal progetto Android»**: 15 file intenzionali, rimozione già autorizzata della skill e della sola voce lockfile; altre skill preservate.
- Commit **043e43c — «Wave 07: playlist, preferiti, testi e cronologia ascolti (T01-T05)»**: 61 file, 3.689 inserimenti/79 rimozioni, inclusi nuovi test e schema7. Stage esplicito, diff --check senza errori; controllo percorsi privati e pattern di chiavi/token senza riscontri. Credenziali/env, local.properties, APK, NEXT_PROMPT e tutte le checklist private confermati ignorati ed esclusi. Identità per-commit conforme ai precedenti, nessun cambio persistente Git config; hook non saltati.
- Push ordinario **40004d3..043e43c** su origin/main riuscito. SHA codice locale/remoto **043e43c8833eae6e565daba918dc22276c357243** identici, working tree pulita subito dopo. Nessuna release creata. Nessun codice cambiato per la pubblicazione, APK/test precedenti e relativi limiti invariati.
- PLAN/memoria/NEXT_PROMPT aggiornati all'esito; note tracciate dell'operazione nel successivo commit documentale. Punto di ripresa **W07-T06**, residui hardware W05/W06 ancora aperti. Riscontro generale utente positivo, non chiusura automatica della matrice manuale.

## 2026-10-15 — Handoff per tutta W08

Richiesta dell'utente: prompt per implementare la prossima wave in un'altra sessione. Letti stato Git, memoria, SPEC e W08 del piano. HEAD b18691b, codice W07 043e43c, working tree inizialmente pulita. Nessuna implementazione applicativa o nuova build in questo handoff documentale.

Sostituito il prompt locale NEXT_PROMPT.md con W08-T01–T07 completo: download persistenti, policy Wi-Fi, cache/contabilità, sorgenti locali e zero traffico in solo offline, origini multiple, playlist scaricate e conservazione singoli rimossi dal server, modifiche offline e conflitti senza perdita silenziosa, riconciliazione ACK ambigui e verifica isolamento/riavvio/spazio. Richiesto riuso dei layer esistenti, migrazioni da v7 e API stabili ufficiali, test reali distinti da fixture, APK/checklist privata W08 e cleanup. W07-T06 e hardware W05/W06 conservati aperti; prerequisito secondo account non blocca il lavoro indipendente W08. Memoria/piano aggiornati. Nessun nuovo commit/push/release autorizzato o eseguito.

## 2026-10-15 — Implementazione W08-T01–T06; W08-T07 parziale

Richiesta: implementare tutta W08 autonomamente, preservando handoff, dati e residui hardware. Letti memoria/SPEC/wave08/DESIGN/ARCHITECTURE e recenti voci; Git iniziale con sole note PLAN/PROJECT_MEMORY/WORKLOG già modificate, preservate. Base b18691b, codice W07 043e43c. Nessuna discovery/scaffold, backend, DSP W09, commit/push/release.

### File e implementazione

- **W08-T01/T02**: nuovi `core/db/DownloadEntities.kt`, `DownloadDao.kt`, `core/downloads/DownloadStore.kt`, `HttpResume.kt`, `DownloadEngine.kt`, `DownloadNetworkPolicy.kt`, `DownloadedPlaylistWorker.kt`; endpoint originale `downloadUrl` nel client. Una copia audio per profilo/songId, riferimenti single/album/playlist; UUID delle occorrenze e snapshot ordinato con duplicati distinti dal file fisico. Selezioni Brani/Album/Playlist, pulsanti dettaglio e foglio `DownloadsSheet`, stato/progresso reale, pausa/ripresa/rimozione. WorkManager 2.12.0 verificato sui metadati Google Maven; queue worker per profilo, input solo ID, credenziali Keystore rilette, vincoli rete/backoff e budget ordinario 8 minuti senza FGS dataSync. Job/rimozione profilo isolati, update-only per avanzamenti tardivi.
- Range: `.part` con sidecar ETag forte, If-Range e 206 coerente su offset/total/body length; 200 riparte, 416 invalida il parziale. Senza ETag forte riparte da zero. File validato con MediaExtractor prima di completamento/catalogo; envelope JSON e audio invalido rifiutati. Byte aggiornati anche dopo pausa/errore. Completion+catalogo nella stessa transazione nel Graph; late transfer dopo cancellazione profilo elimina il parziale e non registra local_audio.
- **W08-T03/T04**: `AudioCacheManager`, `ProtectedCacheEvictor`, `LocalFirstDataSource`, `ProfileNetworkGate`, `NetworkTraffic`; servizio e bridge esistenti riusati. Cache audio 1 GiB con LRU dinamica/lease (chiave aperta protetta), download espliciti fuori dalla cache; copertine 250 MiB riusate con trim/clear tollerante alle letture concorrenti. Limiti e byte reali su disco in Settings. Priorità locale→cache→rete, URI/profili controllati prima del cache hit. Gate solo offline fail-closed, attesa iniziale della policy, cancellazione chiamate HTTP e blocco di API/upstream/worker; indice/cover/testi/suggerimenti/verify/scrobble protetti. Skip configurabile e notice, ascolti pendenti conservati, zero autoplay.
- **W08-T05**: `download_group` registra sottoscrizioni anche vuote e JSON degli ID nell'ordine completo, incluse ripetizioni. Refresh automatico Wi-Fi (6h e post-indice) e manuale, origini indipendenti: le rimozioni di una playlist non toccano audio necessario ad altre origini. Snapshot e audio conservati con segnalazione se la playlist sparisce; metadati del singolo separati dall'indice e flag serverMissing dopo refresh. Gruppi riproducibili nello stesso bridge.
- **W08-T06**: `sync/OfflineOps.kt`, `OfflineSyncWorker.kt`, estensioni PlaylistRepository/StarRepository e `OfflineEditsSheet`. Scrittura locale+operazione atomica, serializzazione con drain/risoluzioni, pending/rifiuto/conflitto visibili. Create/rename/delete/aggiunta/rimozione/riordino e cuori offline. Strutturali con lista completa/baseline; create con lista ID server pre-invio e marker possibly-sent durevoli. Risposta persa: adozione solo di nuovo ID univoco e contenuto coerente; se mancano prove, conflitto conservando la versione locale, mai reinvio cieco. Scelta locale/server/nuova playlist riguarda l'intera versione locale; non resta una rinomina ritardata sull'originale. Owner/readonly/permessi rifiutati non diventano successi. Refresh indice evita di sostituire preferiti pendenti; PlaylistIndex protegge modifiche e tombstone locali. Resta il limite API senza CAS tra preflight e mutazione.
- Room **v10** e schemi **8/9/10**. 7→8: download/origini/operazioni/impostazioni/flag playlist; 8→9: serverMissing; 9→10: gruppi. All'inizio una modifica del v8 già installato sull'AVD ha fatto emergere hash incompatibile: corretto con migrazioni versionate, preservando DB e schemi intermedi, senza clear/reset. Coda/profili/libreria/testi/ascolti conservati.
- DESIGN/ARCHITECTURE/PLAN/memoria/NEXT_PROMPT aggiornati; checklist privata nuova `local/PHONE_TESTS_W08.md`. Originali W05/W06/W07 presenti e intatti; SPEC e wave09 non ridimensionate.

### Verifiche e difetti corretti

- Comando build finale: `gradlew.bat :app:assembleDebug :app:assembleDebugAndroidTest :app:testDebugUnitTest :app:lintDebug -PrealServerTest=true "-Dkotlin.compiler.execution.strategy=in-process" --console=plain`, JAVA_HOME al JBR Android Studio. Build app/test riuscite, **110/110 JVM** (realServerTest e RealWave07ApiTest inclusi, non saltati), lint **0 errori/28 avvisi**. Prime esecuzioni senza opt-in avevano 2 skip reali: non conteggiati come API test passati.
- Nuovi JVM: DownloadStore (origini, dedup file, riconciliazione, file reali temp), HttpResume (range errati/lunghezze/ETag), PlaylistOffline, OfflineNetworkGate (zero chiamate per API/cover/testi/mutazioni/scrobble), OfflineOps (ACK perso, baseline, conflitti, rifiuti, recupero SYNCING e scelta riferita a tutta la versione). Inizialmente 9 fallimenti: corretti difetti e fixture (fra cui baseline catturata dopo la modifica, fake CASCADE e aspettative sbagliate sui file rimasti nella playlist); nessuna suite iniziale dichiarata verde.
- Difetto importante corretto: `REPLACE` sul download avrebbe cascato le origini; ora Upsert per creazione/richiesta e update condizionali per progresso/completion. Corretti anche doppio conteggio dell'offset Range, collisioni filename sanitizzati, refresh che sovrascriveva playlist pendenti, stato di creazione non idempotente e contenuto locale da conservare in risoluzione.
- Android `walktape_aosp`, headless, override runtime 2048 MiB/2 core, APK app/test precompilati con `pm compile -m speed -f`. **Suite mirata finale 21/21, 48,054 s**, comprende Wave08Storage/Cache/RealDownload/RealSync/Worker/OfflineService + Wave07Storage/QueueStorage/CoverCache. Include budget spazio impossibile prima della rete (fixture, non filesystem pieno), JSON/audio corrotto rifiutati e profilo eliminato durante trasferimento senza parziali/catalogo resuscitati.
- Server reale: originale Navidrome scaricato, dimensione originale e hash SHA-256 identico nella rilettura locale con upstream bloccato. Sync reale su playlist dal nome UUID dedicato dell'account test: create offline+rename, A/B/A, modifiche locali aggregate, modifica concorrente server, conflitto senza sovrascrittura e scelta locale riscontrata dal server; playlist di prova eliminata nel finally. Nessuna cancellazione di file musicali sul server. Preferiti offline/ACK ambigui aggiuntivi verificati con fixture, non presentati come tutti casi reali.
- Worker effettivo WorkManager con credenziali rilette dal vault: pausa→resume→file PCM WAV completo, origini conservate. Primo tentativo fallito perché la fixture inventava un'origine playlist inesistente e il nuovo worker periodico consumava la risposta: corretto il test usando origine album, senza cambiare il motore.
- Servizio effettivo PCM fixture: copia locale riprodotta, traccia non disponibile saltata, notice, ascolto maturato nel tracker del servizio e rimasto pending; cover/testi/indice/verify/sender esercitati con contatore HTTP fermo in solo offline. Il primo tentativo controllava l'evento troppo presto rispetto al tick/commit: corretto attendendo il pending durevole prima del seek. **2/2 worker+servizio poi passati**, inclusi nella suite finale.
- `Wave08RestartTest`: seed e verify separati con marker solo ID/size. Download originale ripreso dopo **force-stop e nuovo processo (1+1 passati, verify 23,836 s)**, poi dopo **reboot effettivo dell'AVD (1+1 passati, verify 62,747 s)**. Queste prove precedono gli ultimi affinamenti di gate/cleanup, che non cambiano lo schema del job; non sono reboot hardware.
- Regressioni W05/W06/W07: prima combinata 11 passati+2 skip opt-in (274,573 s). Una ripetizione successiva: **10 passati, 1 fallito, 2 skip (313,003 s)** per richiesta fixture streaming partita prima della policy app caricata. Trovata race fail-closed iniziale; aggiunto `awaitReady` in servizio/worker e setup del test DataSource. Non attribuita ad ANR di sistema.
- **Ultima combinata sul medesimo APK finale: 34 scoperti, 32 passati, 2 skip opt-in, zero falliti, 333,652 s**. Comprende le 21 prove mirate sopra e DataSource, restore senza HTTP/autoplay, timer, servizio ascolti, UI playlist server reale e player TPS-L2. I 2 skip sono il seed/verify W05 da invocare separatamente: non sono 34 test passati. La suite storica W07 7/9+2 isolate resta un'esecuzione distinta.

### Stato e controlli mancanti

T01–T06 segnati verificati nei percorsi descritti; **T07 resta aperto**. Nessuna nuova prova Motorola: mancano handoff reale Wi-Fi/mobile e perdita rete durante download/ascolto/sync sul dispositivo, saturazione fisica durante scrittura, UI/adattività/TalkBack W08 e stress prolungato concorrenza. Rimozione durante trasferimento già verificata con fixture; matrice multiprofilo/rete hardware ancora incompleta. Restano da stressare file lunghi su rete lenta senza ETag e la finestra API priva di CAS. W07-T06 richiede ancora secondo account/playlist readonly reale; riscontri hardware W05/W06 conservati, nessuna deduzione dal generico «bene, tutto ok» precedente.

Pulizia eseguita: env copiato su AVD rimosso e `test -e` restituisce assente; marker W08 restart e W05 processo assenti, originali `local/test-server.env` e checklist W05/W06/W07 preservati. SHA256 APK finale **97B2C3F8532EEF8AD792EB962C63CDF79DC3957485C3272514BF9995A50BBF7E**. **AVD spento con `emu kill`; dopo attesa, `adb devices` vuoto**. `git check-ignore` conferma env, checklist W05/W06/W07/W08 e NEXT_PROMPT ignorati. Nessun commit/push/release.

## 2026-10-15 — Pubblicazione W08 su richiesta dell'utente

Richiesta esplicita: «fai commit e push». Controllati status, diff, nuovi file, ultimi dieci commit, remote/tracking e aggiornamento origin tramite fetch. Tutte le modifiche presenti appartenevano all'incremento W08 e alle note di handoff già preservate; nessun nuovo cambio applicativo in questa pubblicazione.

- Stage limitato a sorgenti/test Android e JVM, schemi Room 8/9/10, file di build/versioni e documenti DESIGN/PLAN/PROJECT_MEMORY/WORKLOG/ARCHITECTURE. `git diff --cached --check` senza errori; controllo percorsi privati/artefatti e pattern credenziali senza riscontri. Ignore di env, checklist W05/W06/W07/W08, NEXT_PROMPT e APK verificati.
- Commit **b90b9f3 — «Wave 08: download, cache e sincronizzazione offline (T01-T06)»**: **71 file, 10.086 inserimenti/89 rimozioni**. Identità per-commit conforme al repository (`Rosario Moscato`, indirizzo GitHub noreply già usato); nessuna modifica persistente alla configurazione Git e nessun hook saltato.
- Push ordinario **b18691b..b90b9f3** su origin/main riuscito. SHA codice locale/remoto **b90b9f33edf90ed9abfdd875ffb9ecba3e9f64b3** verificati identici con ls-remote; working tree pulita subito dopo. Note della pubblicazione nel presente aggiornamento documentale.
- Verifiche applicative e SHA APK restano quelli dell'incremento precedente: nessuna nuova build necessaria per la sola pubblicazione. T07 e residui W07/W05/W06 invariati; nessuna release o pubblicazione dell'APK. File privati locali preservati. PLAN/memoria/NEXT_PROMPT aggiornati; nuovi commit/push successivi solo su nuova richiesta.

## 2026-10-15 — Handoff per tutta W09

Richiesta dell'utente: «molto bene scrivimi prompt per implementare wave 09 in nuova sessione». Letti memoria, SPEC (riproduzione/qualità/offline), intera wave09 del piano, ricerca audio ARCHITECTURE e ultime voci del log; verificati status pulito e HEAD pubblicata **0902d82**, codice W08 **b90b9f3**. Riscontro positivo generale registrato senza dedurre esiti hardware puntuali.

Sostituito il prompt locale NEXT_PROMPT.md con l'handoff completo **W09-T01–T06**: qualità per rete/profilo e download opzionalmente ridotti; rappresentazioni/cache/Range separate; originali di default e fallback transcoding onesto; gapless/crossfade reale nello stesso motore logico; ReplayGain/tag/headroom, EQ/bassi, effetto cassetta, tutti inizialmente spenti. Vincoli per timer/focus/seek/shuffle/UUID/restore, zero rete anche nel preload offline, niente scrobble da preload né doppi eventi dai deck. Richiesti API stabili ufficiali, migrazioni da v10, misure del segnale e prove reali/fixture/hardware distinte, regressioni, APK e checklist privata W09 con cleanup. Proposte audio W01 da verificare, nessuna funzione sostituita o rimossa dal perimetro.

PLAN e PROJECT_MEMORY aggiornati alla ripresa W09-T01. W08-T07, W07-T06 e residui hardware W05/W06 conservati; checklist private precedenti da preservare. Nessun codice W09, build o collaudo nuovo in questa attività documentale. Nessun commit/push/release richiesto o eseguito; nuove note locali non committate. Controllo proporzionato: diff documentale e whitespace, presenza/ignore del prompt.

## 2026-10-15 — W09 implementazione locale e verifiche in corso

Task W09-T01–T06. Stato iniziale: HEAD 0902d82, note PLAN/MEMORY/WORKLOG già modificate preservate; nessun commit/push autorizzato. Letti handoff, specifica, wave09, architettura e DESIGN. Stack invariato. API audio ricontrollate sugli artefatti 1.11.1 e sorgenti ufficiali AndroidX (AudioOutput, BaseAudioProcessor); endpoint stream dalla documentazione OpenSubsonic.

- Room v11, migrazione esplicita 10→11 e schema11: qualità per profilo e rappresentazione/bitrate richiesto nei download. Test Android conservazione coda, profilo, download/origini e default originali **passato**. Nessun reset database.
- Qualità originale di default, Opus esplicito a bitrate ridotto per rete a consumo; nuovi download opzionalmente ridotti via stream, non download.view. Verifica iniziale host reale: maxBitRate96 → audio/ogg, chunked, niente ETag, Range ignorato (200); format=raw → originale. Selezione congelata per DataSource; chiavi originali/ridotte distinte. **Transcode non frammentato nella cache** per evitare concatenazione di byte rigenerati senza validatore: originali restano cachati, copie ridotte complete disponibili nei download. Ridotti mai ripresi con Range; parziali e finali distinti per codec/bitrate. Validazione sul parziale prima del rename, fatti MIME dal MediaExtractor, fallback originale riconosciuto, file completi/origini preesistenti conservati al cambio preferenza.
- DSP locale: processori PCM ReplayGain e cassetta nel DefaultAudioSink; parser TXXX/Vorbis, picchi/headroom/clamp, bypass byte-exact con effetti off, attivazione runtime. EQ/BassBoost reali via audiofx e sessionId condiviso; stato controllo negato/route indisponibile esplicito. Preferenze DataStore e UI IT/EN. Crossfade deck ausiliario nel servizio con stessa sorgente/gate, nessuna sessione/focus/coda/tracker secondari; guardie pausa/seek/timer/profilo e priorità locale. Ancora da consolidare il handover al player principale (seek), attribuzione tempo overlap e combinazioni complete: nessuna chiusura anticipata di T02/T06.
- JVM prima serie **128/128, zero skip/failure** (realServerTest). I primi test DSP avevano errori: parsing dB case-sensitive, flush richiesto prima del queueInput, flip output mancante, scala del rumore e drain test che poteva essere vacuo. Corretti; suite DSP 12/12 passata prima degli ultimi affinamenti. Successivamente rafforzato il test -6dB con conteggio esatto dei campioni e corretto bypass runtime/float: riesecuzione finale da fare.
- Build app e androidTest riuscite più volte con JAVA_HOME JBR e strategia in-process. Prima compilazione androidTest fallita per firma AudioOutput.write (booleano, buffer da avanzare), lambda finale clientProvider e predicate suspend: corretti contro API 1.11.1. Lint in una combinata ha superato timeout host 600s: esito finale non attestato.
- Android AOSP walktape_aosp, 2048MiB/2core runtime, app/test installati e **precompilati speed**. Prima coppia migrazione+qualità: **1 passato/1 fallito** (monitor qualità non inizializzato prima dei tracks), corretto. Prima suite engine **1 passato/4 falliti**: buffer vuoto nel bypass provocava vera IllegalArgumentException e blocco del renderer; corretto con guardia hasRemaining. Rerun engine+qualità **4 passati/2 falliti**: timestamp TIME_UNSET usato erroneamente come gap e capture non resettato alla ricreazione output. Corretto il test gapless a confronto PCM al seam; reset output della capture corretto.
- Combinata successiva 8 casi: **6 passati/2 falliti** (Opus catturato erroneamente come formato passthrough e crossfade capture bloccata nel handover). Corretto FormatSupport: solo audio/raw diretto, altri formati devono passare dal decoder MediaCodec; reset a ogni getAudioOutput. Rerun due casi: **W09RealQualityTest passato, crossfade fallito** sul confronto finestre non allineate (somma0,1626 vs corpo0,2589). I ramp A/B e il ritorno su item2 avanzato erano verificati prima del failure, ma non basta per chiamare completato il crossfade. Test ora allinea le finestre PCM per playout previsto, da rieseguire.
- Prova reale passata: MP3 e FLAC della libreria Navidrome→Opus96, HTTP200 e Range ignorato, download completo/validazione, decoder Android→PCM non nullo, cambio qualità senza sostituzione file/origini condivise. Nessun ascolto/scrobble o mutazione server prodotto da questo test. Audiofx test può riportare indisponibilità onesta: non è misura spettrale EQ sul telefono.
- Fixture codec: generati MP3/LAME e FLAC sintetici (tono440Hz,2s,44.1kHz, tag ReplayGain) con FFmpeg6.1.1 già nel container, directory /tmp dedicata rimossa dal finally. Script `tools/Generate-W09AudioFixtures.ps1`, output locale ignorato e copie AVD per test opt-in. `Wave09CodecGaplessTest` e `Wave09ServiceTest` aggiunti, non ancora eseguiti. Nessuna musica utente modificata, nessun software globale installato.

Stato incremento: in corso. Env/fixture temporanei AVD da rimuovere alla fine, AVD acceso; checklist W09/cleanup e documenti finali da completare. Residui W05–W08 e tutte le checklist private precedenti conservati.

### W09 — esiti finali, limiti residui e consegna locale

- Ulteriori correzioni T01: target Opus esplicito invece di formato server implicito; rappresentazione congelata per sorgente, file/parziali nominati per codec/bitrate; transcode esclusi dalla cache a frammenti (non esiste una prova sicura di identità senza validator). Factory HTTP con fallback raw su errore di formato/protocollo **solo a offset0**, niente switch codec a metà byte stream; MIME incoerente nei retry rifiutato. URI esposta a decoder/cache rimane logica senza token. Etichetta qualità pubblicata solo dai tracks del principale, non dalla preparazione del deck secondario; copie locali distinte da streaming. Wi-Fi resta originale anche se a consumo, opzione ridotta applicata al trasporto cellulare. Corretto anche il salvataggio dell'ultimo livello EQ al termine del drag e aggiunte etichette accessibili agli slider/durata0,5s corretta.
- API DSP in opt-in esplicito, onFlush(StreamMetadata), formati16bit/float coerenti, picchi lineari>1 e gain non finiti gestiti. I 60 errori del primo lint (UnsafeOptInUsageError nelle tre classi DSP) sono stati corretti senza baseline/soppressione della verifica. Ultima build/lint completa sul codice applicativo finale: `:app:assembleDebug :app:assembleDebugAndroidTest :app:testDebugUnitTest :app:lintDebug -PrealServerTest=true "-Dkotlin.compiler.execution.strategy=in-process" --max-workers=2 --console=plain`, JAVA_HOME JBR. **129/129 JVM**, 0skip/failure/error; **lint0errori/30avvisi**; APK app/test prodotti. Il tool shell ha avuto anche ritorni Unknown:ChildProcess.kill all'avvio di processi: stato Gradle successivamente IDLE e ripetizione del comando BUILD SUCCESSFUL con task up-to-date verificata, non risultato dedotto solo dall'errore del tool.
- Codec gapless: test iniziale FLAC confrontava il cold-start ramp con l'inizio non rampato del secondo elemento; MP3 assumeva che anche il padding finale a fine coda fosse scartato. Misure rilevate: **FLAC88200/176400 frame; MP388751/176951 frame** per uno/due file di2s@44.1kHz. Il secondo elemento aggiunge esattamente88200 frame: il padding finale551 non viene inserito al seam. Corretto il test a confronto waveform corrispondente dopo il ramp, deltaframe esatto e tag ReplayGain realmente estratti. **Entrambi passati**, nessun taglio arbitrario di551 sample nel codice app.
- Crossfade capture: corretta semantica AudioOutput (write booleano, consumo buffer, formato PCM vs formato codificato, reset alla ricreazione); allineate finestre per playout e scartati dalla misura i buffer scritti ma non riprodotti dopo release. La combinata41casi aveva ancora un failure somma0,3250 vs corpo0,2589 (includeva la coda accodata del deck rilasciato). Dopo correzione **test crossfade passato** anche nella suite W09 finale. Dimostra due ramp reali/overlap e prosecuzione item entrante, **non elimina il limite architetturale del handover via seek**.
- Android combinata regressioni: **41eseguiti,39passati/2falliti,537,379s**. Failure crossfade sopra e controllo UI W05 non trovato con rootPackage=android. Dump successivo mostrava **Quickstep isn't responding**, non ANR WalkTape. Atteso/ripristinato AVD; prima ripetizione W05 con nodo diventato non cliccabile durante ricomposizione: corretto helper test a lookup/action rinnovati e ACTION_SHOW_ON_SCREEN, mantenendo tutte le verifiche effettive sul controller. Non indebolita la semantica musicale dell'app.
- Esecuzione W09+focus/worker/sync sull'APK intermedio: **13W09 passati**, poi AVD scomparso da ADB durante focus; risultato interrotto, **non16/16**. Gradle daemon fermati, coldboot dello stesso walktape_aosp, nessun wipe/config globale. Test app/test precompilati speed di nuovo. Coppia W05+crossfade precedente:1passato/1fallito; dopo coldboot/prefs/UI W05/W06: **4passati/1fallito (344,992s)**, solo W07UI in timeout40s. Rerun **W07UI+W08Worker+W08RealSync3/3,93,21s**: playlist reali test pulite nel finally, worker persistente e conflitti conservati/risolti. Successivo **FocusInterruptions+QueueRestore2passati/2skip opt-in,82,692s**: ducking al sink, focus/noisy/media keys in AVD (stesso UID, non chiamata reale) e restore profilo/servizio zeroHTTP/autoplay. I due protocolli seed/verify separati restano skip, non test passati. Non si rivendica una combinata unica W05–W09 tutta verde.
- **Suite W09 finale sull'APK definitivo:14/14,111,68s**, zero skip/failure: `Wave09CodecGaplessTest`2, `Wave09ServiceTest`1, `Wave09AudioEngineTest`6, `Wave09StorageTest`2, `Wave09QualityStreamTest`2, `Wave09RealQualityTest`1. Comprende timer durante crossfade+cassetta+ReplayGain(no tag→neutro) nel vero servizio, nessuno scrobble aggiuntivo da preload, pause/seek senza autoplay; gain+tape con headroom e bypass runtime misurati sul PCM; persistenza di tutte le preferenze DSP; migrazione; fallback501→raw e rifiuto cambio codec con offset; MP3+FLAC reali Navidrome→Opus96 scaricati, validati e decodificati. Test unit aggiuntivo misura davvero la variazione dei periodi del tono per wow/flutter (non solo media dell'ampiezza).
- Audiofx AVD effettivamente **Ready**, 5bande [60,230,910,3600,14000]Hz, range[-1500,1500]mB; setband500mB, enable e BassBoost400 con lettura di ritorno, rilascioIdle verificati. Preferenze persistenti testate tramite editDataStore e repository ricreato, poi ripristinate. È controllo del motore reale/sessione, **non misura della risposta spettrale o clipping dopo audiofx su route fisica**.
- **Stato task**: T01/T03/T04/T05 marcati verificati nei rispettivi criteri funzionali. **T02 parziale**: gapless verificato e crossfade operativo, ma completeSwap usa seek/rebuffering del principale e il tempo iniziale entrante realmente udibile durante overlap non è ancora attribuito al tracker durevole; completare architettura/attribuzione e test della continuità del mix. **T06 parziale**: restano questi casi, matrice completa combinata e collaudo Motorola/Bluetooth/risposta audiofx/clipping/batteria. Nessuna nuova prova hardware, nessun requisito rimosso da SPEC; residui W05–W08 invariati.
- Consegna: APK debug standard SHA256 **1573D341579EF5634355DC388E6B9E05D856828DFB848BA38CCEFC9C3D205F06**, `local/PHONE_TESTS_W09.md` pronta (checklist precedenti intatte). PLAN/MEMORY/NEXT_PROMPT/DESIGN/ARCHITECTURE aggiornati. Copie AVD env, fixtureMP3/FLAC e dumpUI noti rimosse; shell ha confermato **w09-temporary-files-absent**. `emu kill` riuscito, verifica adb vuoto nel controllo conclusivo. Originale `local/test-server.env` e tutte le checklist ignorati/preservati; fixture locali sintetiche conservate come output riproducibile ignorato. Nessun commit/push/release.

Prossimo intervento: **W09-T02** motore/handover continuo e attribuzione overlap, quindi chiusura matrice T06; non passare a W10 assumendo W09 completa.

## 2026-10-16 — Pubblicazione W09 su richiesta esplicita

Richiesta dell'utente: «fai commit e push». Ispezionati status, diff completo, nuovi file, ultimi10commit, remoto e tracking; fetch origin riuscito, divergenza iniziale0/0 su0902d82. Stage limitato ai43file intenzionali W09 (codice/test/schema11/UI/documenti/script fixture). Diff staged senza errori di whitespace; percorsi privati/artefatti e pattern di chiavi/token controllati senza riscontri. Env originale, NEXT_PROMPT, APK e checklist W05–W09 ignorati ed esclusi. Nessuna nuova modifica applicativa o build per la sola pubblicazione.

- Commit **c1cddd9 — «Wave 09: qualità e DSP, crossfade parziale (T01/T03-T05)»**:43file,4907inserimenti/83rimozioni; identità per-commit conforme al repository, nessuna configurazione Git persistente modificata o hook saltato.
- Push ordinario **0902d82..c1cddd9** su origin/main riuscito; SHA locale/remoto **c1cddd98effa7131eb38b7378a171de84fef9f35** identici, working tree pulita subito dopo. Note della pubblicazione nel successivo commit documentale.
- T02/T06 restano parziali; criteri e limiti tecnici/hardware invariati. Test e hash APK dell'incremento precedente conservati; nessuna release o pubblicazione dell'APK. PLAN/MEMORY/NEXT_PROMPT aggiornati; nuovi commit/push dopo questa pubblicazione soltanto su nuova richiesta.

## 2026-10-16 — Completamento W09-T02 e parte automatica T06

Autorizzazione utente «autorizzo, procedi», dopo proposta esplicita di consolidare il crossfade/tempo overlap e verificare le combinazioni prima del collaudo Motorola. Letti AGENTS/MEMORY/NEXT_PROMPT integrale/SPEC/wave09/ARCHITECTURE/voci recenti; Git iniziale pulito su82f0657 (codicec1cddd9). Nessuna discovery/scaffold o nuova richiesta commit/push. UI/identità TPS-L2 invariata, nessuna riduzione del perimetro; residui W05–W08 conservati.

### Motore e persistenza

- Riscritto `playback/CrossfadeCoordinator.kt`: un ExoPlayer logico stabile instrada la API **pubblica** ai deck e possiede i listener. Handover tramite promozione del deck già in riproduzione, senza seek/prepare/setMediaItems/riapertura sorgente o reset output sul successore. Coda canonica e permutazione nativa complete installate nel preload con UUID esatti; restano gli stessi MediaSession, bridge, ServiceShuffle e PlaybackPersistence. Eventi sintetici AUTO/timeline/metadati/tracks hanno la stessa identità logica e vengono emessi una volta, gli eventi del deck rilasciato sono filtrati. Comandi manuali/mutazioni invalidano il successore prima di applicarsi, evitando promozioni stale. Repeat-one/fine coda senza successore restano nativi; parametri playback/skipSilence copiati nel preload.
- `LogicalAudioFocus.kt`: unico AudioFocusManager ufficiale1.11.1, su HandlerThread come indicato dalla API; comandi al player sul main, focus automatico dei deck disabilitato. Volume logico separato dagli inviluppi/ducking, STREAM_MUSIC intatto; perdita transitoria congela entrambi, pausa manuale prevale sul regain, noisy/perdita permanente fermano l'intenzione. ReplayGain/cassetta per ciascun deck e audiofx su sessionId condiviso preservati; aggiornamenti preferenze applicati a tutti i deck vivi.
- `ScrobbleTracker`/`ListeningStore`/`ScrobbleDao`: clock entrante solo per isPlaying+inviluppo nonzero; nessuno stato/evento dal preload silenzioso. Scrittore FIFO con barriere load, salvataggio stato+eventi in transazione e promozione dello stesso eventId/flag emitted. Tempo precedente alla promozione incluso, pausa e seek non accreditano tempo saltato; repeat distinto. Prefisso già udibile mantenuto anche con edit/rimozione corrente che seleziona lo stesso successore; un altro passaggio lo sostituisce correttamente. ACK conservati dopo ricreazione, nessun doppio evento già confermato; resta il limite della risposta persa Navidrome.
- **Room v12**: `OverlapListeningStateEntity`, tabella overlap_listening_state, migrazione11→12 e schema12 esportato, schemi1–11 intatti. Ricevuta promoted/outgoingSnapshot conserva entrambi i passaggi se la promozione listening precede il salvataggio QueueStore; viene aggiornata dai salvataggi successivi del passaggio primario e protegge gli ACK. Test di riapertura Room, replay della finestra di crash tramite fixture, conservazione profili/qualità/code/download/origini e cascade profilo passati; nessun reset distruttivo. Regole R8 preliminari per interfacce pubbliche instradate e campi della ricevuta JSON (minify/release restano W12, non eseguiti qui).
- `SleepTimer.allowsOverlap(indiceUscente)` ora query pura. Durante un callback nativo AUTO il cursor fisico può già essere sul brano entrante: usare quello per aggiornare lastBoundary causava una pausa album anticipata. Controllo vincolato al vecchio indice canonico e distinto dal watcher; TRACK/ALBUM/QUEUE non fanno partire un deck oltre il confine. DURATION compone il proprio gain con ducking/crossfade, e tutti i deck si fermano a scadenza.
- Preload anticipato con margine10s anziché3, sufficiente anche al caso transcode non ancora in cache del server osservato nel test reale. Sempre silenzioso, same gate/local-first; fade effettivo limitato per brani brevi. Se non è pronto, resta la transizione nativa senza loop di richieste o player residui. Durata musicale di metadata come fallback per stream Opus non seekable con durata container ignota. Nessun nuovo backend/SaaS/servizio/account o dipendenza audio introdotti.

### Verifiche e correzioni intermedie

- Prime build app/androidTest compilate; una prima combinata Gradle ha superato timeout300s e una ripetizione ha restituito Unknown:ChildProcess.kill. Eseguita successiva build esplicita con BUILD SUCCESSFUL/UP-TO-DATE per confermare gli artefatti, non dedotto successo dal tool fallito. Corretto anche un unsafe-call nullable in tracker durante l'ultimo affinamento di recovery.
- Nuovi test `Wave09HandoverTest`, `Wave09OverlapStorageTest`, `Wave09OfflineHandoverTest`, `Wave09RealHandoverTest`; estesi engine/capture e test precedente qualità reale. Prima selezione **6/6,50,745s** (handover/clock/ACK/migrazione/timer servizio). Successiva **14/14,106,231s**, inclusi sorgenti reali e zeroHTTP offline. Sono fixture/capture/emulatore e server nei casi espressamente indicati, mai ascolto hardware.
- Prima combinata25: **23passati/2falliti,175,058s**. Test reale handover pretendeva posizione entrante fissa>1500 invece della conservazione del clock; corretto a posizione monotona prima/dopo, output singolo e nessuna riapertura della sorgente. Test qualità pretendeva HTTP200 su ogni transcode: rilevato **206 coerente su transcode completo nella cache del server**; uncached200 ignorato Range continua a esistere. Test ora valida entrambi e MIME/Content-Range; policy locale conservativa invariata. Rerun2/2 confermato dai log TestRunner (il tool host aveva restituito Unknown nonostante il processo terminato con0failure).
- Aggiunta conservazione del prefisso durante edit/rimozione corrente, con test dedicato del medesimo eventId/tempo. Combinata27 successiva: **25passati/2falliti,265,035s**. Failure su timer album (atteso cursor2, trovava1) ha individuato la race reale lastBoundary sopra; failure real incoming audible ha individuato il preload troppo breve per un transcode non pronto. Corrette entrambe **nel motore**, non risolte aumentando solo timeout/allargando soglie. Test mirati timer+server reale successivi2/2 (log TestRunner), quindi nuova combinata finale verde sotto.
- Capture test: allineamento dei buffer preparati ma non ancora riprodotti al momento PLAY, non al momento WRITE; distinzione buffer rilasciati/non riprodotti. Prova di handover verifica identità del player logico/deck entrante e **un solo output** mantenuto, sorgente non riaperta, clock che prosegue. PCM virtuale/capture non è misura fisica del mixer o risposta dopo audiofx.

### Esito conclusivo

- Build finale PowerShell/JAVA_HOME JBR: `:app:assembleDebug :app:assembleDebugAndroidTest :app:testDebugUnitTest :app:lintDebug -PrealServerTest=true "-Dkotlin.compiler.execution.strategy=in-process" --max-workers=2 --console=plain`, **BUILD SUCCESSFUL (6m15s ultima esecuzione)**; **129/129 JVM**, zero skip/failure/error; lint **0errori/29avvisi**. Nessuna baseline lint o hook saltati. AVD walktape_aosp, override runtime2048MiB/2core, APK app/test precompilati `pm compile -m speed -f` prima di instrument, daemon Gradle fermati prima delle prove pesanti.
- **Suite finale27/27 Android,276,661s**, zero skip/failure:26W09 più ScrobbleService. Include timer track/album/queue/duration, repeat-all al confine/repeat-one, shuffle/duplicati/skip/rimozioni, perdita focus simulata sul motore/pausa manuale/regain, DSP+timer+ducking con volume Android invariato/headroom PCM; clock udibile/ACK/receipts/ricreazione/edit, migrazioni, offline con tutti gli effetti+audiofx richiesti, indisponibile saltato e restore senza autoplay/HTTP.
- Server reale letto senza scrobble o mutazioni musicali dal test handover: **MP3→FLAC, FLAC→MP3, originale→Opus96** con stesso deck/sorgente/output entrante prima e dopo la promozione. Download originali/ridotti e conservazione origini della suite precedente ripetuti. I file codec sintetici MP3/LAME/FLAC esistenti sono stati riusati senza modificare musica/configurazione server.
- Regressioni aggiuntive sul nuovo player logico: **27/27 storage/cache/download/worker/sync/lyrics/suggerimenti,66,222s**; **3/3 UI playerW06+playlist/serverW07,160,139s**; **7passati+2skip opt-in focus/restore/timer/scrobble/servizioW05,365,513s**. I due protocolli seed/verify di processo separato non sono invocati, non sono9test passati. Focus/ducking/noisy/media key reali del frameworkAOSP con concorrente stessoUID, non telefonata/altra app fisica. Regioni mutate server solo playlist test dedicate con cleanup dei test esistenti. Non dichiarata una suite unica che sommi esecuzioni separate o versioni intermedie.
- **T02 [x]**. T06 parte automatica verificata; checkbox **T06 [ ]** per Motorola/Bluetooth, cambi route, risposta/clipping dopo audiofx, batteria e ascolto/interruzioni fisiche. Nessuna nuova attestazione hardware o chiusura automatica di W05–W08. No AndroidAutoW10 iniziata, nessun requisito SPEC sostituito/rimosso.
- APK debug standard SHA256 **CE703DD677FB758DB104379B055B29BB0414D0263D5234123B24C5CF7C2CBE1B**. PLAN/MEMORY/NEXT_PROMPT/ARCHITECTURE e checklist privata `local/PHONE_TESTS_W09.md` aggiornati; tutte le precedenti preservate. Copie env/fixture AVD rimosse, conferma **w09-overlap-temporary-files-absent**, `emu kill` riuscito e adb vuoto nel controllo finale. Originale `local/test-server.env` intatto e ignorato; nessun file privato pubblicato. Nessun commit/push/release in questo incremento.

Prossima azione: **W09-T06 collaudo Motorola**, raccogliere caselle della checklist W09 e residui precedenti; modificare codice solo se emerge un difetto riproducibile. Non considerare il capture o il framework AOSP prova hardware.

## 2026-10-16 — Riscontro generale positivo sul primo giro W09

Task W09-T06. L'utente risponde **«Tutto ok»** alle indicazioni per il primo giro breve (suono pulito, crossfade, comandi, effetti e offline). Registrato riscontro generale positivo; non dedotti versioneAndroid/route, esiti puntuali dei singoli passi, misure o prove prolungate non descritte. Restano da raccogliere i controlli hardware specifici: timer/schermo spento, interruzioni e pausa manuale, Bluetooth/cuffie/cambio route, risposta/clipping dopo audiofx, batteria/accessibilità. T06 e residui W05–W08 non chiusi automaticamente.

Aggiornati PLAN, memoria corrente, NEXT_PROMPT e nota della checklist privata, senza modificare caselle hardware. Nella memoria corretta anche la precedenza dello stato corrente: il blocco vecchio T02-parziale/schema11 era rimasto davanti allo stato consolidato; ora è esplicitamente storico e prevalgono T02 completato/Roomv12 e verifiche già registrate. Git mostra le modifiche applicative locali preesistenti, tutte preservate. Solo documentazione: nessuna build/test/emulatore o nuova implementazione necessaria, nessun commit/push/release o avvio W10 autorizzato dal riscontro.

## 2026-10-16 — Collaudi hardware differiti e pubblicazione del consolidamento richiesta

L'utente chiarisce «Tutto ok riguarda primo giro» e rimanda le prove residue perché ora non può. Conservati T06 e residui W05–W08 aperti. Proposto l'ordine commit/push W09, poi sviluppo indipendente W10 e collaudo congiunto successivo; l'utente risponde «bene, fai commit e push». Questa attività esegue la pubblicazione richiesta, senza avviare W10.

Preflight: status/diff/nuovi file e ultimi10commit ispezionati; origine/tracking origin/main su82f0657, fetch riuscito e divergenza0/0. Modifiche corrispondenti al consolidamento T02, schema12/migrazione, test e documentazione; file privati/checklist/APK/NEXT_PROMPT ignorati e preservati. Nessuna modifica applicativa o nuova build per la sola pubblicazione; restano valide le verifiche dell'incremento (129JVM, finale27Android, lint0/29) e i relativi limiti hardware. Esito commit/push registrato dopo l'esecuzione.

Pubblicazione eseguita:

- Stage limitato ai23file intenzionali, diff staged senza errori di whitespace, controllo percorsi privati/artefatti e pattern di chiavi/token senza riscontri. Nessun segreto, APK o checklist privata incluso.
- Commit **278e889 — «Wave 09: crossfade continuo e ascolti overlap persistenti (T02)»**:23file,3282inserimenti/294rimozioni, schema12 e sette nuovi file compresi. Identità per-commit conforme ai precedenti, nessuna configurazione Git persistente modificata o hook saltato.
- Push ordinario **82f0657..278e889** su origin/main riuscito; SHA locale/remoto **278e889e2d97ec036b292553d4fcb3ab97a53a36** verificati identici e working tree pulita subito dopo. Note nel successivo commit documentale.
- Memoria/PLAN/NEXT_PROMPT aggiornati. T06 e collaudi residui differiti per disponibilità dell'utente, non chiusi; W10 non avviata. Nessuna release o pubblicazione APK, nessuna nuova build/test per la sola pubblicazione. Ulteriori commit/push solo su nuova richiesta esplicita.

## 2026-10-16 — Handoff per tutta W10 Android Auto

Richiesta: prompt per continuare in nuova sessione. Letti memoria, SPEC (riproduzione/Auto/offline/design/verifiche), wave10 completa del piano, voci recenti e proposta Auto storica di ARCHITECTURE. Verificati status iniziale pulito e HEAD pubblicata **3febc1d**, codice consolidamentoW09 **278e889**. Nessun codice W10 avviato o nuovo collaudo in questa attività.

Preparato **NEXT_PROMPT.md W10-T01–T05**: catalogo/search/paginazione e download reali da Room, evoluzione del servizio/sessione Media3 esistente, stesso player logico/coda/bridge, comandi bidirezionali telefono/Auto, ID browse separati dagli UUID delle occorrenze, trust/isolamento e immagini senza credenziali, lifecycle e riconnessione senza autoplay. Gate awaitReady/zeroHTTP per ogni richiesta in solo offline, qualità/rappresentazioni/download condivisi e ledger overlap/ACK W09 preservati. API ufficiali effettive1.11.1 da verificare, guida sideload e test significativi, APK e checklist privata W10 con cleanup.

Esplicitato che MediaBrowser sull'AVD AOSP non equivale alla proiezione Auto; DHU può richiedere telefono/Android Auto/head-unit server e la prova in auto rimane separata. Mancanza attuale del telefono non blocca i task software indipendenti e non autorizza a segnare T05 passato senza prove. W09-T06 e gli altri residui restano differiti come chiarito dall'utente: «Tutto ok» riguarda solo il primo giro breve.

Precedente NEXT_PROMPT W09 conservato in **local/NEXT_PROMPT_W09_ARCHIVE_20261016.md** con intestazione di archivio, ignorato da Git; credenziali/checklist e fixture originali preservate. PLAN e PROJECT_MEMORY aggiornati a W10-T01. Nessun cambio SPEC/design, build/test o avvio emulatore richiesti per questo handoff documentale; controlli proporzionati su coerenza ID/stato, diff whitespace, percorsi e ignore. Nessun commit/push/release.

## 2026-10-16 — W10 Android Auto: software verificato e preparazione collaudo

Richiesta: implementare tutta W10 autonomamente, conservando player logico/coda/Roomv12 e i
collaudi hardware W05–W09 differiti. Base **3febc1d**, codice W09 **278e889**. Git iniziale con
PLAN/MEMORY/WORKLOG modificati per l'handoff: note, NEXT_PROMPT locale, checklist e credenziali
preservati. Letti handoff integrale, memoria, specifica, wave10, log recente, DESIGN e architettura.
Nessun commit/push/release richiesto o eseguito.

### Implementazione W10-T01–T03

- `PlaybackService` evolve in **MediaLibraryService.MediaLibrarySession** (API nested1.11.1),
  sullo stesso `CrossfadeCoordinator.player`. Sessione/coda, ServiceShuffle, timer, focus/noisy,
  STREAM_MUSIC, DSP, persistence e tracker sono unici; nessun motore/account/backend aggiuntivo.
- `playback/browse/AutoBrowse.kt` e `AutoBrowseItems.kt`: root La mia musica (Album/Artisti/Brani),
  Playlist, Download; ID stabili per profilo/tipo/risorsa codificata, separati dagli UUID
  `queue/...` delle occorrenze. Tipi Media3, copertine contentURI e stringhe IT/EN; nessuna UI
  Compose TPS-L2 automobilistica. Query locali in LibraryDao/BrowseDao/DownloadDao, pagine200
  e continuazioni legacy non annidabili: **10.003brani raggiungibili in51finestre**.
- Playlist lette a finestre per posizione; play espande selezioni complete con ordine/origine
  e copie A/B/A. Album/playlist incompleti non riprodotti troncati come falso successo. Artisti
  includono anche l'artista album/compilation. Ricerca locale brano/album/artista/playlist,
  massimo500risultati/query, nessuna cache di risultati fra query/profili; query vocali legacy
  Media3 via `RequestMetadata.searchQuery` nella stessa pipeline di risoluzione dei media.
- Download pubblicati solo con file canonico nel profilo, COMPLETED, byte positivi e dimensione
  coerente: non solo rigaDB/span cache. Consultazione file a finestre; snapshot ordinati anche
  vuoti, parziali e serverMissing, conteggio disponibili/totali e play gruppo completo solo
  se tutte le copie sono disponibili. File stale non presentati come scaricati.
- `CoverArtProvider` read-only: caller UID app/sistema/Auto con package appartenente all'UID,
  soltanto copertine del profilo attivo ricontrollato dopo il fetch. `CoverArtStore.file()`
  riusa cache/gate/validazione immagini e timeout; mai URL autenticati né percorsi audio/DB.
- Browse/search/root/rebind non preparano audio o ascolti; `awaitReady`/gate W08/W09 preservati.
  Profilo verificato da Room e collegamento servizio prima delle risposte/coda; risposte vecchie
  scartate. Osservazioni Room per profilo cancellate con coroutineScope/collectLatest;
  invalidazioni aggiornano i parent osservati/subscritti senza fetch impliciti.
- Restore/rebind senza autoplay e play esplicito della stessa occorrenza/posizione. Callback
  resumption con barriera QueueStore/owner/profilo e riapplicazione permutazione dopo il set
  del framework. Verificato restore→rebind→play, non una nuova kill-process/media-key cold-start.
- Manifest con automotive_app_desc media, azioni MediaLibraryService/MediaBrowserService e
  play-from-search. **Nessuna migrazione/dependency nuova**: Roomv12/schema1–12, Media3 1.11.1
  e WorkManager2.12.0 conservati. SPEC invariata; ARCHITECTURE/DESIGN aggiornati.

### Fonti ufficiali e compatibilità legacy

Firme verificate tramite `javap` sugli AAR1.11.1 e sorgenti ufficiali:
[MediaLibraryService](https://github.com/androidx/media/blob/1.11.1/libraries/session/src/main/java/androidx/media3/session/MediaLibraryService.java),
[MediaSessionService](https://github.com/androidx/media/blob/1.11.1/libraries/session/src/main/java/androidx/media3/session/MediaSessionService.java),
[OkHttpDataSource](https://github.com/androidx/media/blob/1.11.1/libraries/datasource_okhttp/src/main/java/androidx/media3/datasource/okhttp/OkHttpDataSource.java).
Root legacy: future completato suIO, non tramite post al main potenzialmente bloccato.

**Difetto reale individuato dal test framework legacy**: onGetSession rifiutava il placeholder
del primo bind. La prima correzione sulla stringa descritta dal javadoc non bastava: runtime1.11.1
usa **uid=-1 e `ControllerInfo.LEGACY_CONTROLLER_PACKAGE_NAME`** (`android.media.session.MediaController`).
Ora solo quel placeholder negativo ottiene il binder prima dell'identificazione; **onConnect
filtra il client reale**: UID app, framework trusted, gearhead con package→UID verificato.
Non si accettano controller esterni genericamente. Tracce diagnostiche temporanee rimosse;
root+subscribe con framework MediaBrowser ora passano anche nella suite finale.

### Verifiche e failure intermedi

- Gradle PowerShell/JAVA_HOME JBR, `"-Dkotlin.compiler.execution.strategy=in-process"`,
  --max-workers=2. Primo errore tool ChildProcess.kill seguito da invocazioni con esito
  Gradle esplicito, senza presumere successo. Corrette firme nested/callback3-arg, coroutine
  receiver/suspend, fakeDAO e costante voice MediaStore durante le compilazioni iniziali.
- Primo lint Auto: **MissingIntentFilterForMediaSearch**. Dichiarata l'azione e verificata
  la risoluzione vera via RequestMetadata, non un presunto intent voice nel callback media-button.
  Nessuna baseline lint introdotta. Finale app/androidTest/test/lint **BUILD SUCCESSFUL (7m56s)**,
  **137/137 JVM**, zero failure/error/skip, con RealServerTest e RealWave07ApiTest opt-in;
  **lint0errori/33avvisi** (suggerimentiKTX/plurali aggiuntivi rispetto ai29precedenti).
- JVM inizialmente non compilati per nuovi metodiDAO mancanti nei fake (vecchi report129 non
  contati come nuova verifica). Successiva136con3failure: slash codificati rifiutati e NUL
  accettato dal parser; corretti e aggiunti controlli overflow/continuazioni. Finale137 sopra.
- AVD walktape_aosp headless/swiftshader, runtime2048MiB/2core; boot molto lento. Primo install
  durante package-manager non pronto lasciava APK vecchio: ClassNotFound del test nuovo;
  reinstallati entrambi con Success e **precompilati speed** prima della strumentazione.
- Prime W10: failure sulla pagina negativa rifiutata dal **client** MediaBrowser (clamp resta
  testatoJVM) e timeout restore fixture. Un rerun isolato ha avuto anche login fixtureFailure;
  adottato dispatcher per endpoint invece di risposte enqueue fragili, senza attribuire una
  causa worker/server reale non dimostrata. Il restore isolato era già corretto.
- **Race della fixture**: il primo profilo viene attivato automaticamente; con servizio già
  vivo il seed della coda poteva essere superato da un salvataggio vuoto. Il solo stopService
  non garantiva distruzione immediata. Ora seed su profilo **inattivo**, parkingProfile attivo,
  flush e attivazione esplicita. Nessun cambio al motore audio/aumento timeout per mascherarlo.
- W10 finale sull'APK consegnato: **6/6 Android,78,603s**, zero failure/skip:
  Wave10AutoBrowseTest4 + Wave10RealBrowserTest1 + Wave10LegacyBrowserTest1. Comprende root/
  children/item/search, query consecutive, 10.003brani, UUID/copie/origini/shuffle/repeat e
  secondo controller telefono, file stale escluso, gruppi vuoti/parziali, cambio A→B/comando
  vecchio rifiutato, offline con contatore di **tutti** gli endpoint fermo (cover cached/
  uncached/foreign), restore/rebind senza richieste/audio. Framework legacy senza profilo
  mostra setup onesto senza deadlock. MP3/FLAC Navidrome reali riprodotti via ID browse e
  richiesta vocale Media3 risolta/suonata. WAV/PNG sintetici restano fixture, non server/hardware.
- Regressione W05/W08: **26scoperti,24passati+2skip opt-in,zero falliti,217,268s**: focus/duck/
  noisy/media keys, timer, restore, DataSource, coda/migrazioni, cache/download originale reale,
  sync/conflitto playlist test reale poi ripulita, worker e servizio offline. Seed/verify
  processo separato W05 sono assumption skip, anche se il runner stampa `OK (26tests)`.
- W09 combinata27 iniziale: **25passati/2falliti,305,5s**, audiofxState inatteso nell'offline
  dopo le altre suite e timeout incoming-audible reale. Entrambi poi passati isolati
  (**28,133s/82,716s**), senza cambi audio. Non è una suite27/27 verde. Sull'APK conclusivo:
  **12/12,117,878s** Handover/OverlapStorage/Service/Scrobble, **1/1offline,27,83s** e
  **1/1handover reale,85,352s** in esecuzioni separate. Promozione, overlap/ACK, timer e zeroHTTP
  preservati. Non sommate prove intermedie/versioni diverse come una combinata unica.

### Blocchi W10-T04/T05, consegna e cleanup

**T01–T03 [x] nei percorsi software disponibili; T04/T05 [ ]**. Guide developer.android.com
Auto/DHU non raggiungibili via WebFetch (transporterror); browser strumenti senza eseguibile
Chrome, nessuna installazione globale fatta. API consultate su fonti ufficiali sopra, ma
Unknown sources W01 non presentato come verifica corrente dell'APK W10 sul launcher.

`sdkmanager --list_installed`: **DHU/extras;google;auto non installato**; adb mostrava solo AVD,
nessun telefono fisico. DHU con head-unit server richiede Android Auto sul telefono; nessuna
proiezione/auto reale effettuata. Mancano abilitazione APK, launcher, assistente/rotella/touch,
copertine suhead-unit e matrice fisica Wi-Fi/mobile/VPN/USB-wireless. Guida **docs/ANDROID_AUTO.md**
con passaggi consultati/storici/preparati/eseguiti distinti, checklist **local/PHONE_TESTS_W10.md**.

APK debug standard SHA256 **A57F561527FCD1D641D9198E68876393CD665F6D999BC25A8AE56F819A5A3DBB**.
PLAN/MEMORY/NEXT_PROMPT/ARCHITECTURE/DESIGN aggiornati; handoff iniziale conservato sotto lo stato
corrente in NEXT_PROMPT. ChecklistW05–W09 preservate. Env e fixtureMP3/FLAC AVD rimossi con
`w10-temporary-files-absent`, marker queue-process-test.ids assente, nessun forward presente/creato.
**AVD spento e adb vuoto**. Rimossa solo la directory temporanea nota m3session con estrazioniAAR
nel temp approvato (assenza verificata), originali local/test-server.env/fixture locali intatti.
Ignore di segreti/APK/NEXT_PROMPT e checklistW05–W10 confermati. Nessun commit/push/release.

Prossima azione: **W10-T04 abilitazione APK sul Motorola, poi T05 DHU/auto reale** seguendo
guida/checklist quando il telefono è disponibile. W09-T06 e residui W05–W08 restano differiti,
senza nuove attestazioni hardware dedotte dal primo giro W09 positivo.

Controllo finale: `git diff --check` senza errori (solo avvisi LF→CRLF), HEAD3febc1d invariata,
ignore privati confermati, adb ancora vuoto. Working tree W10 lasciato locale non committato.

## 2026-10-16 — Pubblicazione W10 richiesta dall'utente

Richiesta esplicita «fai commit e push». Ispezionati status, diff applicativo/documentale,
nuovi file, ultimi10commit e remoto/tracking; fetch origin riuscito, divergenza iniziale0/0
su3febc1d. File intenzionali W10 e note dell'handoff precedente preservati; verificato ignore
di env, APK, NEXT_PROMPT e checklist private. Stage limitato a codice/test/risorse/documenti W10.
Nessuna modifica applicativa o nuova build per la sola pubblicazione; restano validi gli esiti
137JVM, lint0/33, suiteW10 finale6/6 e regressioni sopra. T04/T05/hardware restano aperti.
Esito commit/push registrato dopo l'operazione; nessuna release richiesta.

Pubblicazione eseguita:

- Stage limitato ai27file intenzionali W10 (codice/test/risorse/documenti); `git diff --cached
  --check` senza errori. Verificati percorsi privati/artefatti e pattern di chiavi/token/password
  senza riscontri nello stage; nessuna credenziale/APK/checklist privata inclusa.
- Commit **109b652 — «Wave 10: Android Auto, catalogo e continuità (T01-T03)»**:
  27file,2463inserimenti/75rimozioni. Identità per-commit conforme ai precedenti, nessuna
  configurazione Git persistente modificata e nessun hook saltato.
- Push ordinario **3febc1d..109b652** su origin/main riuscito. SHA locale/remoto
  **109b65218cf07ad3fe3f217a7c54e88fc0139d28** verificati identici con ls-remote; working tree
  pulita subito dopo. Note della pubblicazione nel presente aggiornamento documentale.
- PLAN/MEMORY/NEXT_PROMPT aggiornati. T04/T05 e residui hardware invariati; nessuna release
  o pubblicazione APK, nessuna nuova build per la sola operazione Git. File privati preservati.
  Ulteriori commit/push successivi a questa pubblicazione soltanto su nuova richiesta esplicita.

## 2026-10-16 — Handoff per tutta W11; collaudo Auto previsto domani

Richiesta utente: «scrivimi il prompt per implementare W11 in nuova sessione (i test li faccio
domani in auto)». Registrato collaudo Auto previsto per17ottobre2026, **non eseguito né superato**:
W10-T04/T05 rimangono aperti, insieme a W09-T06 e residui W05–W08. Il lavoro indipendente
W11 è richiesto esplicitamente senza attendere i controlli fisici wave08–10.

Letti AGENTS/memoria/NEXT_PROMPT precedente, wave11 completa, requisiti SPEC operatività/backup/
update e voci recenti; esaminati AppSettings e diagnostica/redattore esistenti per indicare
punti di estensione concreti. Verificati Git inizialmente pulito e HEAD **a49d0e7**, codiceW10
**109b652** pubblicato. Nessuna nuova discovery, modifica applicativa o esecuzione test/emulatore.

Preparato **NEXT_PROMPT.md W11-T01–T05**: impostazioni/sistema reali sui repository esistenti;
diagnostica da allowlist con anteprima/controllo dei dati ed export/share; backup versionato
di profili/preferenze/lista download/coda/posizione senza credenziali/audio e con nuovo login,
validazione/mapping/collisioni senza perdita dati; aggiornamenti GitHub manuali e automatici
opt-in, asset/APK/versionCode/package/firma, download e conferma dell'installer Android.
Esplicitati gate offline anche su GitHub, assenza autoplay/download silenziosi nell'import,
non trasferimento del ledger ascolti/pending_op come nuovi eventi, conservazione Roomv12 o
nuove migrazioni esplicite se necessarie, test significativi e prove reali/fixture distinte.
Nessuna release/nuova chiave per fabbricare un test di update; stato Releases da verificare.

Prompt W10 originale preservato integralmente in **local/NEXT_PROMPT_W10_ARCHIVE_20261016.md**
con intestazione storica aggiunta; nuovo punto corrente W11-T01 in memoria/piano. Checklist
W05–W10 ed esiti precedenti conservati; W11 dovrà preparare la propria checklist privata.
SPEC/DESIGN/ARCHITECTURE senza modifiche: nessun nuovo requisito o cambiamento visivo in questa
attività. Controlli proporzionati: diff documentale/whitespace, presenza e ignore dei prompt.
Nessun task W11 segnato completo e nessun commit/push/release richiesto o eseguito.

## 2026-10-17 — Wave 11 completa: impostazioni sistema, diagnostica, backup, aggiornamenti (T01–T05)

Richiesta: implementare tutta W11 dalla baseline a49d0e7. Working tree iniziale con sole note
dell'handoff (PLAN/WORKLOG/PROJECT_MEMORY) preservate. Letti memoria/NEXT_PROMPT W11/SPEC/wave11/
ARCHITECTURE/DESIGN; mappati i punti di estensione esistenti (SettingsRepository, DiagnosticsCollector/
Redactor, Graph, DownloadDao/Engine/Store, OfflineOps, LibrarySync, ProfileRepository, QueueStore).

**T01 — Impostazioni/sistema operative.** `Graph.librarySyncEngine` singleton: libreria e
impostazioni condividono lo stesso motore/Mutex (nessun refresh parallelo dello stesso profilo;
LibraryViewModel instradata su di esso). SettingsViewModel espone stati reali osservati da Room
(library_state ultimo aggiornamento+esito, SyncProgress condiviso, pending/conflitti pending_op,
download attivi/in pausa/falliti) e azioni con effetti reali: verifica connessione singola
(repository.verify con gate), aggiorna/annulla indice (syncEngine), invia modifiche
(offlineOps.drain), pausa tutti (pauseWork+pauseAll) e riprendi tutti (resumeAll+schedule).
`SettingsScreen.SystemStatusSection` con stato onesto (mai dati non caricati), date formattate,
errori per categoria come nei profili; nuovi entry Backup e Aggiornamenti. DownloadDao:
observeProblemCount (CONFLICT+FAILED) e observePausedCount.

**T02 — Diagnostica esportabile.** DiagnosticsCollector riscritto a **sezioni con allowlist**
(APP/DEVICE/STORAGE/LIBRARY/DOWNLOADS/SYNC/PLAYER/CONNECTIONS/PREFERENCES) con Sources iniettabili
per test (default bind Graph). CONNECTIONS (URL+username, nessun segreto) è **opt-in esclusa di
default** con avviso in UI. Nessun logcat/dump DB/telemetria. Redactor esteso in difesa in
profondità: parametri corti OpenSubsonic `p=/t=/s=/u=` (anche dopo `?/&/;/spazio`), header
Authorization/Cookie per intera riga, secret con etichetta (password/token/credentialId/
encryptedPassword…), blob base64 ≥48, query degli URL completa sostituita con `?***`; URL nudi
senza query sopravvivono. UI: interruttori per sezione, anteprima immediata senza ricampionare,
Copia, Esporta file (SAF CreateDocument text/plain) e Condividi file via FileProvider dedicato
`com.walktape.app.files` (cache-path reports/updates, sola lettura per chiamata).

**T03 — Backup manuale.** Formato JSON versionato `walktape.backup` v1 con **DTO espliciti**
(Gson già in dipendenze): profili (nome/URL/username/allowLocalHttp, **mai** credentialId/
encryptedPassword), preferenze dispositivo (senza flag `loaded`), lista da riscaricare (solo
download COMPLETED con metadati + origini + gruppi playlist con duplicati), coda con occorrenze
duplicate/UUID/traversal/posizione/repeat/shuffle/nome mixtape. Codec a validazione totale prima
dell'applicazione (format/versione/limiti 32 profili-5k coda-20k download-10MB/URL via
ServerAddress/permutazioni/prefissi queue/); file troncati/futuri/corrotti rifiutati interi.
Import: match per URL+username (merge nel profilo esistente, credenziali e file COMPLETED mai
degradati), altrimenti creazione con suffisso onesto "(2)" e **credentialId vuoto** (nuovo login);
righe download importate come PAUSED (nessun download silenzioso: claimNext non le prende);
coda sostituita per profilo matched **tranne** se attivo con media caricata (skip dichiarato);
preferenze applicate solo se richiesto e solo senza fallimenti; transazione per profilo.
`ProfileRepository.login` (verifica ping → nuova chiave Keystore, rimozione vecchia) + dialog
"Accedi" per profili importati con URL/username precompilati. Export/import via SAF con anteprima
contenuti obbligatoria prima di entrambi.

**T04 — Aggiornamenti GitHub Releases.** Client dedicato (mai il client Navidrome): OkHttp
proprio con redirect (asset su objects.githubusercontent.com), header ufficiali
(Accept/vnd.github+json, X-GitHub-Api-Version 2022-11-28, User-Agent) e NetworkTraffic.listener
(gate globale). `/repos/rosariomoscato/walktape/releases/latest`: 200 parse, **404→NoReleases
onesto**, 403/429 con rate limit→RateLimited, rete/JSON invalidi distinti. Versioni v MAVJOR.MINOR
.PATCH paragonate alla versionName; tag non paragonabili→UnknownVersion senza decisioni implicite.
Asset: selezione APK univoca con preferenza universal su ABI-specifici, ambiguità rifiutata.
Download in cache privata con `.part`, progresso, verifica dimensione, cancellazione con pulizia
(file troncati mai consegnati al verifier/installer). `ApkVerifier` fail-closed: package ==
com.walktape.app, versionCode strettamente maggiore, **firma uguale all'installato** (digest
SHA-256 certificati; nessuna disinstallazione proposta per firme incompatibili). Installazione:
permesso REQUEST_INSTALL_PACKAGES, canRequestPackageInstalls→altrimenti pagina Sorgenti
sconosciute limitata a WalkTape, poi Intent ACTION_VIEW su URI FileProvider: conferma sempre di
Android. Controllo automatico opt-in **default off** (DataStore), max 1/die, check-only; in Solo
offline il gate (awaitReady+offlineOnly(-1)) blocca senza consumare il giorno. API verificate su
docs.github.com (settembre 2026) e stato reale: **HTTP 404, nessuna release pubblicata**.

**T05 — Verifiche.** JVM **172/172** (0 falliti, 2 skip preesistenti): BackupCodecTest (roundtrip,
not-json/format/versione/URL/duplicati/traversal/entryId/limiti/preferenze/coda vuota, JSON senza
campi credenziali), UpdateLogicTest (parsing/versioni/decisioni pure/asset/MockWebServer
parse-404-ratelimit-invalid-header), RedactorTest esteso (aggiornate 2 attese alla policy u=/s=
per requisito W11; nuovi casi p/t/s/u, header, blob, query URL). FakeDownloadDao esteso ai nuovi
metodi DAO. Android su walktape_aosp (APK precompilati pm compile): **BackupStorageTest 4/4**
(roundtrip due profili in DB isolati sandbox: coda duplicati/traversal/repeat/posizione/mixtape,
download COMPLETED→PAUSED, nessun profilo attivo né credenziali, zero richieste al server del
profilo; merge matched con credenziali/file conservati e coda sostituita; collisione nome→"(2)";
skip coda su profilo attivo con media; troncato/versione futura/traversal invalido lasciano i
dati intatti), **DiagnosticsReportTest 1/1** (allowlist, CONNECTIONS opt-in assente dal default,
nessun materiale credenziali), **UpdateFlowTest 5/5** (parse release reale HTTP, 404 onesto,
download con progresso→rifiuto Corrupt su non-APK, **gate Solo offline blocca con 0 richieste**
tramite ProfileNetworkGate isolato, APK installato letto dal verifier→NotNewer). Regressioni
percorsi toccati: **ProfilesInstrumentedTest 4/4 + QueueStorageTest 5/5**. **Upgrade reale con
dati persistenti**: marker seme (profilo+coda) nel DB dell'app via test temporaneo → APK
versionCode 2 (stessa firma debug) `install -r` → app avviata senza crash, marker intatto →
ritorno a v1 con `install -r -d` → marker intatto; test temporaneo rimosso e marker pulito.
Build app/androidTest e **lint 0 errori/45 avvisi** (rimosse 2 stringhe poi inutilizzate;
PluralsCandidate/UnusedResources preesistenti). **Room v12 invariata**: nessuna migrazione.

Controlli NON eseguiti (registro onesto): navigazione UI via dump delle nuove schermate — l'AVD
ha subito crash di system_server (bluetooth headless) e tempesta ANR System UI/startup sotto
carico host (D25/D28): processi app vivi, zero FATAL walktape in logcat, suite strumentata verde
sullo stesso APK, ma il dump non è stato possibile; da ripetere insieme ai collaudi telefono.
Confronto firma tra due APK firmati diversamente, dialog installer di sistema e flusso
unknown-sources interattivo, download/cancellazione a metà file su rete reale e release GitHub
reale (inesistente: 404) restano prove telefoniche/hardware o W12. TalkBack/adattività delle
nuove superfici in `local/PHONE_TESTS_W11.md`.

File principali: nuovi `core/backup/*` (Models/Codec/Manager), `core/updates/*` (Models/
GitHubReleases/ApkVerifier/Manager), `ui/screens/backup|updates/*`, `res/{values,values-en}/
system.xml`, `res/xml/file_paths.xml`; modificati Graph (librarySyncEngine/backupManager/
updateManager/auto-check), AppSettings/SettingsRepository (preferenze update), DownloadDao/
ProfileDao, ProfileRepository.login, DiagnosticsCollector/Redactor, Settings ViewModel/Screen,
Diagnostics ViewModel/Screen, Profiles ViewModel/Screen (login), LibraryViewModel, NavHost/
MainActivity, Manifest (REQUEST_INSTALL_PACKAGES, FileProvider). APK debug finale SHA256
**658F31DA5E388ACB169874673DDC0E3D26D2254C10FC86767C37E05F22DA1DFD**. Emulatore spento, adb
vuoto, temporanei di test rimossi (file storici in temp non toccati). Nessun commit/push/release;
versionCode tornato a 1 dopo la prova upgrade.

**Pubblicazione su richiesta esplicita dell'utente** (17ottobre2026): codice/test/documenti W11
in **2805aa9 — Wave 11: impostazioni sistema, diagnostica, backup e aggiornamenti (T01-T05)**,
49 file/4140 inserimenti/94 rimozioni. Push ordinario a49d0e7..2805aa9 riuscito; SHA locale e
remoto `2805aa9e9bcfb64520fe11c40cc276c7f2259c5e` verificati identici, working tree pulita subito
dopo. Esclusi come da prassi: local/ (credenziali, checklist W05–W11, archivi NEXT_PROMPT),
NEXT_PROMPT.md corrente, APK. Nessuna release creata. Collaudi telefono W11 e Auto W10-T04/T05
restano aperti; altri commit/push soltanto su nuova richiesta.

## 2026-10-17 — Handoff per W12 (prompt di ripresa)

Richiesta utente: «Scrivimi il prompt per continuare con W12 in una nuova sessione». Attività
solo documentale: nessun codice, test, build o commit/push/release. Verificato git status
pulito dopo la pubblicazione 530e83a (solo file locali ignorati toccati).

Preparato **NEXT_PROMPT.md W12-T01→T07** (verifica complessiva e distribuzione): cancello
qualità con suite complete in esecuzioni separate; matrice end-to-end server reale/
offline/backup limitata al hardware disponibile; impegni trasversali SPEC (prestazioni,
accessibilità, lingue, privacy); icona originale con **approvazione utente obbligatoria**;
README/guide/privacy/licenza MIT e note di rilascio; firma stabile con keystore **locale mai
in Git** e decisione utente sulla chiave (raccomandato riusare la debug per preservare dati e
percorso upgrade in-app); APK firmato con versionCode/versionName da concordare e
**pubblicazione repository/release solo su richiesta esplicita**; chiusura perimetro con
registro onesto di verificato/aperto/backlog. Prompt post-W11 (collaudi) preservato integralmente
in local/NEXT_PROMPT_POSTW11_ARCHIVE_20261017.md con archivi precedenti; nuovo punto corrente
in memoria/piano. Checklist W05–W11 e credenziali originali intatte; collaudi utente
(W10-T04/T05 auto, telefono W11) restano pendenti e distinti da qualsiasi fixture.

## 2026-10-17 � Wave 12: cancello qualit�, coerenza UI, firma e preparazione distribuzione (T01�T07)

Task: W12-T01, W12-T02 (parte emulatore/server reale), W12-T03 (porzioni emulatore/codice),
W12-T04, W12-T05, W12-T06 (preparazione), W12-T07. Attivita' su HEAD 530e83a con working
tree contenente solo le note handoff W12 (preservate).

Attivita':

- **T01 cancello qualita'**: build app+androidTest+lint+JVM `-PrealServerTest=true`
  (processo detached, JBR, in-process, max-workers 2): **172/172 JVM** zero fail/skip,
  lint **0 errori/45 avvisi**. Suite Android su walktape_aosp in esecuzioni separate con
  APK precompilati `pm compile -m speed -f` e server reale via 10.0.2.2:
  G1 core/migrazioni/profili **12/12 (75,9s)**; G2 coda/playback **21 OK (169,7s)** con gli
  skip opt-in attesi (QueueSelectionx2 senza wt-seed; VolumeKeyDiagnostic opt-in); G3
  servizio/focus/PlayerUi **6/6 (512,5s)**; G4 W07Storage **4/4** + W07UiServer **1/1 dopo
  correzioni ambiente** (v. sotto); G5 W08 **13/13 (45,6s)**; G6 W09 **25/25** +
  RealQuality **1/1 dopo cold reboot**; G7 W10 **6/6 (64,5s)**; G8 W11 **10/10 (8,1s)**;
  seeded UI: UiSeed seed **1/1**, LibraryNavigation **1/1 (151,4s)**, QueueSelection
  **2/2 (190,5s)**, PlayerUi **2/2 (148,4s)**; VolumeKeyDiagnostic opt-in eseguito
  (fallimento iniezione = limitazione AVD gia' documentata; tasti fisici confermati
  dall'utente su telefono in W05).
- **Difetti corretti prima di procedere**: 4 difetti di infrastruttura nel test W04-era
  LibraryNavigationTest (stale-node click retry; IME aperto da SET_TEXT su Compose
  attuale -> chiusura condizionata via dumpsys input_method; albero a11y stantio dopo
  ricomposizione selezione -> clearCache nel polling; stringa playlist readonly W07).
  Dettagli e diagnostica "visible:" in ARCHITECTURE W12. Errore mio nel build script
  firma (java.util vs accessor `java`) corretto con import esplicito Properties.
- **Fail ambientali registrati, non difetti app**: W07UiServer timeout 40s x2 sotto carico
  + login fallito a 2min dal cold boot (stesso login verde nel canarino subito dopo) ->
  **1/1 dopo cold reboot**; Wave09RealQuality PCM tutto-zero x2 per decoder Opus c2
  silente su un boot dell'AVD (server verificato: transcode Opus valido; MP3/FLAC decode
  verdi nello stesso giro) -> **1/1 dopo cold reboot**. ANR di sistema (phone/media/
  systemui/quickstep) e tempesta ANR a fine giornata per RAM host esaurita (0,8GB liberi):
  risolta fermando i daemon Gradle; boot poi completato. Un rollback qcow2 aveva
  "resuscitato" i temporanei rimossi prima di emu kill: pulizia rieseguita con `sync`
  prima dello shutdown e verifica ls finale.
- **T02 richieste utente**: TopAppBar+freccia Indietro su Diagnostica/Backup/Update/
  Profili; versione reale "WalkTape 0.1.0" a fondo Impostazioni; crediti esatti
  "� 2026 Rosario Moscato - handcrafted by a human, upgraded by agents." con nome-link
  https://rosmoscato.xyz. Verifica manuale via dump+tap su emulatore: tutte le quattro
  sotto-pagine tornano alla provenienza (freccia `content-desc="Indietro"`); versione
  coerente con Aggiornamenti app ("Versione installata: 0.1.0") e Diagnostica; il tap sul
  nome apre il browser (verificato su WebViewBrowserActivity resumed); ricerca "adele" su
  tab Album con risultati corretti (21/19/25) guidata manualmente; long-press selezione
  funzionante nell'app (il difetto era nell'attesa del test). Dettagli libreria con back
  gia' coperti da LibraryNavigationTest. Stringhe IT/EN simmetriche (lint
  MissingTranslation 0 errori; action_back EN riusato).
- **T03**: default SPEC puntuali verificati nel codice (cache 1024MiB/250MiB, wifiOnly=1,
  skipUnavailable=1, haptics=1, suggerimenti/clic/autocheck/lock/crossfade/ReplayGain/EQ/
  bassi/cassetta=0, allowBackup=false + dataExtractionRules). Misure walktape_aosp (non
  rappresentative telefono): cold start TotalTime 8,57s, PSS 83MB con indice 6.403 brani.
  Ambiguita' documentale registrata: "solo offline inizialmente on" (DESIGN/WORKLOG W08)
  vs default implementato off con gate fail-closed al load: comportamento conforme SPEC,
  nessun cambio applicato. TalkBack/font200%/batteria restano telefono (checklist W12).
- **T04**: proposte icona (3 varianti GDI+/SVG, anteprima PNG in local/) -> **utente
  approva A "Cassetta"**: sostituito ic_launcher_foreground.xml (adaptive+monochrome,
  background #2A4D9B invariato). README.md, LICENSE MIT, docs/PRIVACY.md, docs/INSTALL.md
  creati; bozza note di rilascio local/DRAFT_RELEASE_NOTES.md; checklist
  local/PHONE_TESTS_W12.md.
- **T05/T06**: decisione utente: **riuso chiave debug** come firma stabile e **v0.1.0 con
  versionCode 2**. local/signing.env (ignored) + signingConfigs condizionale; nessun
  segreto in file committati. Build release: APK **139A391A1C130AA4E788CE9C4740B314
  6ED7BFF497FCEA49070C8A48D5FFA74E**, V2 signer CN=Android Debug, cert SHA-256
  **60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c**. Upgrade reale:
  marker dati -> `adb install -r` release v2 sopra debug v1 Success -> versionCode 2,
  marker intatto, app resumed senza crash, vuoto onesto post-cleanup. APK debug per
  collaudi telefono (icona nuova, code 2): **BA766F2CD5BD8AA818FAEDBD1D0E386BB84D94A5F
  1A08B2FBE438560E9FEC95F**. Nessun tag/release/push pubblicati (manca richiesta).
- **T07**: PLAN/DESIGN/ARCHITECTURE/WORKLOG/PROJECT_MEMORY/NEXT_PROMPT aggiornati;
  emulatori spenti, adb vuoto, temporanei /data/local/tmp rimossi con sync verificato
  (ls finale: solo dalvik-cache). local/test-server.env e checklist W05�W12 intatti.

Verifiche non eseguite (registro onesto): collaudi hardware utente (W10-T04/T05 auto,
telefono W11, checklist W12 incluse TalkBack/font200%/batteria/Bluetooth/chiamate reali),
download update da release GitHub reale (API 404: nessuna release pubblicata), confronto
firm tra APK realmente diversi e dialog installer interattivi (restano telefono), misure
prestazioni su telefono. W09-T06 e residui W05�W08 invariati aperti.

Stato: W12-T01/T04/T05/T06(prep)/T07 completati; T02/T03 aperti sulle sole porzioni
hardware/utente. Prima versione non dichiarata completa: collaudi pendenti.

Prossimo passo: raccogliere gli esiti delle checklist utente (W10 auto, W11 telefono, W12)
e correggere gli eventuali difetti reali; pubblicazione release GitHub solo su richiesta
esplicita (bozza note pronta; APK e digest gia' preparati).

## 2026-10-17 � Collaudi telefono W12 sez. A+B: tutti positivi

Task: W12-T02 (porzione telefono), W12-T03 (TalkBack superfici principali).

Riscontri utente registrati punto per punto da `local/PHONE_TESTS_W12.md` (checklist
aggiornata dall'utente; nessun difetto segnalato):

Sez. A navigazione/informazioni (tutte [x]): frecce Indietro funzionanti da Diagnostica,
Backup e trasferimento, Aggiornamenti app e Profili (con barra inferiore raggiungibile);
versione "WalkTape �" coerente con Aggiornamenti app e release; crediti esatti con tap sul
nome che apre rosmoscato.xyz nel browser senza aperture automatiche; sotto-pagine La mia
musica (album/artista/genere/playlist) confermate; **TalkBack: frecce annunciate e link
crediti annunciato come link** (prima attestazione TalkBack reale delle superfici W12).

Sez. B matrice e2e (tutte [x]): login reale LAN/Tailscale con indicizzazione progressiva
MP3/FLAC; streaming MP3/FLAC con pausa/ripresa da notifica e schermo spento; Solo offline
zero richieste; ripristino coda dopo riavvio app senza autoplay; download con
pausa/ripresa e riproduzione offline; backup export+import con nuovo login.

Ambiente: Motorola, APK debug code 2 SHA256 BA766F2CD5BD8AA818FAEDBD1D0E386BB84D94A5F
1A08B2FBE438560E9FEC95F (upgrade in-place dalla build W11, stessa firma debug).

Non estesi ad altri controlli: restano aperti W10-T04/T05 (Android Auto in auto),
checklist telefono W11, batteria/font 200% reali (W09-T06 e residui W05�W08), misure
prestazioni su telefono. Nessun difetto da correggere; nessuna modifica applicativa.

Stato: W12-T02telefono/T03-TalkBack attestate; T02/T03 restano aperti sulle porzioni
Auto/batteria. Prossimo passo: checklist W11 telefono e W10 auto quando disponibili;
pubblicazione release solo su richiesta esplicita.

## 2026-10-17 � Collaudi telefono W11 (parziali): 12/21 positivi, nessun difetto

Task: telefono W11 (checklist `local/PHONE_TESTS_W11.md` aggiornata dall'utente).

Riscontri registrati punto per punto (checkmark come da file; voci non spuntate restano
aperte, non superate):

- **Diagnostica [3/4]**: sezioni on/off con Connessioni esclusa di default e avviso quando
  inclusa; anteprima coerente con copia/esporta senza token/password; Copia/Esporta/
  Condividi funzionanti. TalkBack delle sezioni (facoltativo) non eseguito.
- **Backup [3/6]**: esporta con anteprima e JSON senza password; re-import dello stesso
  file con merge che conserva credenziali e file gi� scaricati; file troncato/di altra app
  rifiutato con dati intatti. Restano: import su ambiente pulito (badge Accesso richiesto
  + nuovo login + attivazione), brani da riscaricare in pausa con consenso esplicito e
  nessun download automatico, coda ripristinata con duplicati/shuffle/posizione/mixtape.
- **Aggiornamenti [3/5]**: "Nessuna release pubblicata per ora" su 404 reale; Solo offline
  blocca il controllo senza richieste; auto-check default off e "Ultimo controllo" max
  1/giorno quando acceso. Le due voci restanti dipendono da una release esistente o da un
  APK con firma diversa (non disponibile: nessun difetto).
- **Regressione [3/3]**: verifica/attivazione profilo; refresh indice da La mia musica;
  riproduzione/coda/restore senza autoplay dopo le prove.
- **Sezione 1 "Stato e recupero" [0/6]**: nessuna voce spuntata � resta interamente da
  collaudare (profilo attivo/indice, Verifica, Aggiorna indice con annullamento, modifiche
  pending, pausa/riprendi tutti i download, gate in Solo offline). Non esteso con gli
  esiti W12 sez. B (controlli diversi).
- Ambiente (data/modello/server) non compilato nel file: registrato qui per trasparenza.

Nessun difetto segnalato: nessuna correzione applicativa. APK collaudo: debug code 2
BA766F2C�FEC95F (upgrade in-place, stessa firma).

Stato: checklist telefono W11 parziale (12/21). Restano inoltre W10-T04/T05 auto,
W12 sez. C riferimenti, batteria/font 200% reali e residui W05�W09. Pubblicazione
release solo su richiesta esplicita.

## 2026-10-17 � Collaudi telefono W11 sez.1 "Stato e recupero": 6/6 positivi

Task: telefono W11 (completamento sez.1 della checklist).

Riscontri utente registrati punto per punto, tutti [x] senza difetti: sezione Stato e
recupero con profilo attivo e indice reale (ultimo aggiornamento/conteggi); Verifica
connessione positiva con server raggiungibile e errore pulito con server fermo; Aggiorna
indice con progresso annullabile e data/conteggi aggiornati a fine corsa; contatore
modifiche coerente con "Invia adesso" che svuota la coda con rete e conflitti rimandati
alla gestione in La mia musica; pausa/riprendi tutti con effetti reali in Gestisci
download e contatori attivi/pausa/errori coerenti; con Solo offline verifica/aggiornamento
indice disabilitati senza richieste.

Checklist telefono W11 ora **18/24**: restano TalkBack diagnostica (facoltativo), 3 voci
backup su ambiente pulito (badge Accesso richiesto, da-riscaricare in pausa, coda con
duplicati/shuffle/mixtape) e 2 voci aggiornamenti dipendenti da release/firma diversa.
Nessuna correzione applicativa.

Stato: W11 telefono sostanzialmente collaudato; restano W10-T04/T05 auto, batteria/
font 200% reali (residui W05�W09) e le 6 voci sopra. Pubblicazione release solo su
richiesta esplicita.

## 2026-10-17 — Segnalazione Rinforzo bassi: diagnosi e correzione UI

Task: W09-T04/W12-T02. Utente: «In Opzioni la funzione Rinforzo bassi non funziona».
Sintomo preciso e uscita audio ancora da confermare; non attribuito a un limite hardware.
Ispezionati SystemEffectsController, PlaybackService e SoundSection: sessione condivisa
generata dal servizio e assegnata ai deck; preferenze applicate dal collector.
Difetto concreto trovato nella UI: a intensità zero il controller disabilita audiofx;
la UI usava quello stato per spegnere lo switch e nascondere lo slider, rendendo
impossibile aumentare nuovamente l'intensità. SoundSection ora usa le preferenze per
switch, visibilità e valore dello slider; lo stato effettivo rimane distinto.
Build debug e lint con strategia in-process, max-workers=2, log temporaneo
`wt-bass-fix.log`: **BUILD SUCCESSFUL in 12m03s**. APK debug SHA256
`D2FAAEE9036DF1F0F47C1C50CE060EF18404E844EBABE98BFCF15CC1F389E0A1`.
Nessuna prova di risposta acustica o UI su dispositivo per questa correzione.
Segnalazione utente aperta: questa correzione non dimostra risolto l'eventuale mancato
rinforzo udibile. Nessun commit/push/release.

## 2026-10-17 — Diagnostica USB reale: clic e feedback aptico

Task: W06-T05/T06, segnalazione hardware aperta. Motorola G55 5G autorizzato via USB,
Android16, WalkTape versionName0.1.0/versionCode2. Letture sole impostazioni mirate:
`sound_effects_enabled=0`, `haptic_feedback_enabled=1`, ringer normale (2), volume
SYSTEM non muted (5/7). Confermato il gate che sopprime i clic nell'implementazione
attuale quando i suoni sistema sono spenti. Nessuna impostazione modificata.
Vibrator manager registra diversi eventi di WalkTape `performHapticFeedback(constant=1)`
CLICK completati (circa52–57ms), scala LOW; presenti anche eventi LONG_PRESS.
Questi dati attestano richieste elaborate da Android, non la percezione tattile né la
correlazione con uno specifico tasto player. Da eseguire pressione manuale controllata
con successiva lettura dell'evento e riscontro utente. Nessuna conclusione di guasto
hardware, nessun aggiramento delle preferenze sistema, nessuna modifica codice.

### Riscontro successivo — aptica Coda percepita sul Motorola

Utente: «premuto, vibrazione sentita» dopo la richiesta di premere il tasto Coda del
player con aptica attiva. Confermata percezione reale su quel controllo. Nuova lettura
vibrator_manager: eventi WalkTape completati alle18:23 (~53–54ms, scala LOW), coerenti
con le pressioni recenti; nessuna attribuzione arbitraria di un singolo timestamp.
Nessuna modifica codice o impostazioni. Non esteso a tutti i controlli o a clic sonori:
questi ultimi restano bloccati da sound_effects_enabled=0, attivazione globale da
concordare con l'utente.

### Suoni al tocco abilitati su richiesta dell'utente

Utente: «puoi farlo tu per me?». Sul solo Motorola collegato: lettura iniziale
sound_effects_enabled=0, scrittura1 e lettura finale1 riuscite. Preferenza globale Android
ora attiva, precedente0; nessun altro parametro modificato. Prossima prova: tasto Coda
con Clic dei tasti ON in WalkTape. Percezione sonora non ancora attestata; eventuale
ripristino a0 da concordare con l'utente.
ripristino a0 da concordare con l'utente.

### Conferma utente — clic percepito e preferenza da mantenere

Riscontro: «lo sento e va bene, lascia tutto così» sulla prova del tasto Coda.
Clic sonoro confermato sul Motorola dopo attivazione dei suoni al tocco Android.
L'utente approva di lasciare sound_effects_enabled=1: nessun ripristino richiesto.
Nessuna modifica applicativa per clic/aptica; esito limitato al controllo collaudato.
## 2026-10-17 — Player: tasti distribuiti su tutta la larghezza

Task: W06 UI/W12-T02, su richiesta utente di due file armoniose a larghezza piena.
PlayerScreen.KeysPanel usa ora pesi per i MechanicalKey nelle FlowRow: prima fila
alta60dp con precedente/successivo peso1 e Play/Pausa/Stop peso1,25; seconda fila
alta56dp, larghezze uguali. Spazi10dp anche sulle righe aggiuntive in wrapping.
Base56dp, adattività telefono/tablet e comandi/semantica/hold/feedback invariati.
DESIGN e memoria aggiornati. Build assembleDebug+lintDebug riuscita in8m13s,
diff --check senza errori. Nessuna nuova prova strumentata o visiva su dispositivo:
layout da far giudicare all'utente sul telefono, senza dichiararlo già collaudato.
APK debug SHA256 `3928C4D3A9BE3224EDEEE9ECBDA2F93A4E722B88DF6729F29B208A8532825251`;
include la precedente fix Rinforzo bassi. APK release non aggiornato. Nessun commit/push.

## 2026-10-17 — Splash con logo, versione e credits richiesto dall'utente

Task: W12 UI/W06, nuovo requisito registrato in SPEC e DESIGN. LaunchIntroduction
Compose con icona Cassetta, nome, versione PackageManager e claim autore approvato.
Fondo blu/token crema, testo scalabile e scroll, nessuna animazione/rete/suono/autoplay.
MainActivity presenta il benvenuto per1200ms nominali al primo ingresso launcher del
processo (AtomicBoolean), poi mantiene gate settings loaded e biometria. Deadline
elapsedRealtime e stato salvato non ricominciano il timer alla rotazione; ingressi
da notifica e rientri nello stesso processo non richiedono il benvenuto. Nessuna nuova
Activity/dipendenza. Tema v31 coordina colore e icona dello splash Android12+.
Fonte developer.android.com splash-screen tentata ma non raggiungibile (transport error);
attributi API31 compilati contro SDK corrente.
Verifiche: assembleDebug+lintDebug BUILD SUCCESSFUL8m25s, diff --check senza errori.
Nessuna prova lifecycle strumentata o visiva sul telefono eseguita in questo incremento:
da verificare avvio launcher, ritorno notifica, rotazione, landscape/font200% e lock.
APK debug SHA256 `55D9199904A171F84424203318D0202290EB649379D83448FEE2CC10296E0998`,
comprende le precedenti fix tasti/bassi. Release139A391A resta antecedente; non pubblicare
quel vecchio APK come se contenesse le nuove funzioni. Memoria/handoff aggiornati.
Nessuna installazione su telefono, nessun commit/push/release.

## 2026-10-17 — UI approvata; risposta Rinforzo bassi ancora da diagnosticare

Utente: «le modifiche introdotte sono ok», riferito a splash/tasti, ma «Rinforzo bassi
quando attivato mi sembra che riduca solo il volume». Registrata approvazione UI e
nuovo sintomo audio; non esteso a verifica acustica superata.
Diagnostica USB readonly Motorola: uscita speaker, traccia attiva sulla sessione16385
di WalkTape; EqualizerBundle NXP abilitato, Dynamic Bass Boost NXP presente con controllo
del client ma disabilitato nell'istantanea; Music Volume Listener e DAP Dolby attivi.
Questo non prova che Dolby sia la causa né attesta la risposta in frequenza.
Richiesta prova controllata stesso brano/volume con bassi accesi per leggere lo stato
attivo. Nessun cambio a effetti/preferenze/volume o codice; difetto W09-T04 aperto.

### Bassi attivi — stato reale e fonte NXP/LVM

Utente: «bassi attivi». Lettura USB sulla stessa sessione16385: Dynamic Bass Boost
NXP enabled=y/suspended=n, controllo client concesso, tracce attive. Volume musica
speaker ancora4/15, EQ e Dolby attivi. Non è uno switch che rimane spento.
Consultato sorgente ufficiale AOSP (main):
https://android.googlesource.com/platform/frameworks/av/+/refs/heads/main/media/libeffects/lvm/wrapper/Bundle/EffectBundle.cpp
Contenuto base64 decodificato in memoria: EFFECT_CMD_SET_DEVICE su speaker (anche
A2DP_SPEAKER/BLE_SPEAKER/SCO_CARKIT) imposta bBassTempDisabled e disabilita il motore
senza cancellare bBassEnabled; LvmEffect_limitLevel calcola attenuazione gainCorrection
anche dalla contribuzione BassBoost. Spiegazione coerente con il sintomo riferito,
non prova del comportamento esatto della variante OEM né risposta in frequenza misurata.
Da verificare con cuffie e rappresentare onestamente lo stato route nella UI.
Nessuna modifica a volume/Dolby/impostazioni/code o DSP durante la diagnosi.

### Riscontro cuffie Bluetooth — rinforzo lieve e incerto

Utente: «Con cuffie bluetooth forse un minimo rinforzo dei bassi si avverte».
Riscontro soggettivo prudente, registrato senza trasformarlo in prova positiva certa:
nessun modello cuffie/intensità/misura specificati. Compatibile con risposta dipendente
dalla route, non prova della causa su speaker né esclusione di EQ/Dolby. Nessun cambio
applicativo, nessun task audio hardware chiuso. Resta da gestire onestamente in UI la
disponibilità del rinforzo sull'uscita corrente.

## 2026-10-17 — D41: rinforzo bassi sospeso su speaker e ripristino su cuffie

Task W09-T04/W12-T02. Approvazione utente: «per adesso va bene soluzione suggerita,
procedi». SPEC/DESIGN emendati: sospensione su speaker e route ignota, preferenza e
intensità conservate per ritorno cuffie; niente DSP sostitutivo o compensazione volume.

Implementazione: BassBoostRouting puro aggrega output/deck attivi; speaker prevale,
route ignota fail-closed, cuffie tutte consentono opt-in/intensità>0. Provider Media3
standard delegato da RoutedAudioOutputProvider osservando AudioTrack reale tramite
getter pubblico e OnRoutingChangedListener (fonti ufficiali Media3 1.11.1 consultate).
Notifiche serializzate main, token per output, guardia atomica release; osservazione
interrotta in pausa/stop/release. SystemEffectsController distingue richiesta utente da
stato effettivo audiofx, aggiorna solo bassi alle transizioni e conserva EQ indipendente.
UI IT/EN con motivo esplicito su speaker/unknown, switch non interattivo e slider su
cuffie anche a zero. Nessuna migrazione/dipendenza aggiunta; volume Android/Dolby intatti.

Verifiche intermedie: build app/androidTest,177/177 JVM (0fail/skip, compresi5 nuovi
test policy overlap/zero/opt-in/pausa/release e API reali), lint0errori/45avvisi.
Controller Android isolato1/1: effetto reale5bande, route simulate consentita/bloccata/
consentita, richiesta preservata senza altro apply, EQ e intensità invariati.
Primo Wave09OfflineHandoverTest fallito timeout30s (runtime58,981s), non escluso.
Diagnostica temporanea rilevava AudioTrack reale tipo2/speaker; rerun1/1 in26,941s.
Rimossa diagnostica: nuovo timeout esplicito «actual AudioTrack route must be observed»,
effects Ready/UNKNOWN. Corretto difetto osservatore: al play la route può essere ancora
null e il callback iniziale non aggiornarla successivamente in modo affidabile.
Aggiunta rilettura500ms soltanto in play, cancellata a pause/stop/release; nessun tracing
diagnostico nel codice finale. Nuova build/verifiche finali in corso, log
`wt-bass-route-verified.log`; esito da completare nella nota seguente.

Test offline aggiornato alla policy approvata: verifica route reale conosciuta e stato
bassi coerente, non richiede più bassi ON su speaker; verifica opt-in/intensità200
persistenti, volume STREAM_MUSIC invariato, zeroHTTP e restore senza autoplay.
Checklist privata W12 sezioneD aggiunta senza alterare esiti utente A/B. Telefono non
modificato/installato in questo incremento, release precedente non aggiornata.

### Esiti finali D41

Codice definitivo senza log diagnostico, polling route500ms solo in play:
build app/androidTest/JVM/lint **BUILD SUCCESSFUL15m36s**, **177/177 JVM**, zero
failure/skip (API reali incluse), **lint0errori/45avvisi**. Report finali letti.
APK app/test installati e precompilati speed sull'AOSP, telefono non modificato.
Esecuzioni Android finali separate: controller1/1(0,694s), Wave09OfflineHandover1/1
(27,269s: route reale rilevata, gate bassi coerente, preferenza/intensità conservate,
volume Android invariato, zeroHTTP offline e restore senza autoplay), Wave09Service1/1
(26,525s: timer durante overlap, entrambi i deck fermati e niente ascolti dal preload).
Non sommate come suite unica. Timeout intermedi documentati sopra; nessun test escluso.
SHA256 debug `C222F47A06F590A5D9A692844CA85DBFADF93C49EB202A9467122870624ABBBF`.
Diff --check senza errori. Emulator shutdown con sync, /data/local/tmp solo dalvik-cache,
adb vuoto verificato. Aggiornati SPEC/DESIGN/ARCHITECTURE/README/PLAN/memoria/handoff e
checklistW12D. Nessun commit/push/release. APK release precedente non riallineato.
Prossimo passo: installazione in-place del debug sul Motorola e riscontri puntuali della
sezioneD per speaker↔cuffie; risposta acustica non dichiarata superata da queste prove.

## 2026-10-17 — Riscontro D41 positivo e richiesta commit/push W12

Utente: «funziona, fai commt e push». Registrata conferma generale positiva sulla
correzione bassi per route; non chiuse automaticamente tutte le singole voci checklistD
né le altre prove hardware (Auto/batteria/font). Nessun nuovo difetto segnalato.
Autorizzati commit e push del lavoro W12 e degli incrementi successivi (splash/tasti/
feedback/bassi). Preflight: status, diff e ultimi10commit revisionati; origine/tracking
main allineati a530e83a, fetch riuscito, divergenza0/0. Esclusioni confermate tramite
git check-ignore per local/signing.env, test-server.env, NEXT_PROMPT e APK.
Rifinite le nuove guide prima della pubblicazione: release ancora non disponibile,
permesso sorgente APK per browser/file manager distinto da quello updater; privacy
distingue telemetria da sync/ascolti funzionali e descrive i permessi effettivi.
Nessuna modifica applicativa ulteriore: valgono177/177 JVM,lint0/45 e tre Android
separati1/1 già eseguiti sul codice finale, più riscontro utente. Nessuna nuova build
necessaria per queste sole note. Esito commit/push da registrare dopo esecuzione.

### Pubblicazione W12 riuscita su richiesta dell'utente

Stage esplicito35file intenzionali; diff --cached --check senza errori. Controllati
percorsi staged ed esclusi local/, APK, NEXT_PROMPT, chiavi e file segreti; controlli
materiale sensibile senza riscontri. Identità Rosario Moscato/noreply impostata per
singolo comando git, nessuna modifica persistente di configurazione e nessun hook saltato.
Commit **bc93c3c — Wave 12: verifiche, interfaccia e bassi per uscita**,
35file/1576inserimenti/95rimozioni. Push ordinario530e83a..bc93c3c riuscito; SHA locale
e remoto `bc93c3c4826b256066ad2764bd22c74a78e20ce0` verificati identici e working tree
pulita subito dopo. Nessun tag/release/asset APK pubblicato. Questa nota e la memoria
sono nel successivo commit documentale. Restano aperti i collaudi residui già elencati;
per una futura release ricostruire il relativo APK con le modifiche ultime.

## 2026-10-17 — Preparazione pubblicazione v0.1.0 autorizzata

Task W12-T06/T07. Richiesta esplicita: «pubblichamol'apk disponibile e aggiorniamo tutta
la documentazione di conseguenza, quindi commit e push». Preflight working tree pulita
su afdb6a5, fetch0/0, repository pubblico rosariomoscato/walktape, nessuna release/tag
esistente. Autorizzate pubblicazione tag/release/upload APK e commit/push documenti.
Conservata versione concordata0.1.0/code2; nessuna modifica applicativa. Ricostruito
release finale per includere splash/tasti/D41, non distribuito il vecchio139A391A.

Build `assembleRelease lintRelease` con JBR/in-process/max-workers2: **BUILD SUCCESSFUL
12m53s**, **lint release0errori/45avvisi**. APK packagecom.walktape.app,0.1.0/code2,
ABIarm64-v8a/armeabi-v7a/x86/x86_64; firma V2 verificata con apksigner, certSHA256
`60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c`.
Artefatto ignorato `local/walktape-universal-0.1.0.apk`, SHA256
`c1ccacb4632d39da11c4bd0344cbe092a90f1eca7d6badc253ca04be72668957`;
checksum in local/SHA256SUMS.txt. Keystore/configurazione locali intatte, nessun segreto
nei documenti o negli asset.

Prova upgrade emulatore debug0.1.0/code2→release0.1.0/code2: primo install fallito
con broken pipe del servizio package, secondo timeout del tool. Verifica successiva:
installazione completata, pkgFlags senza DEBUGGABLE e marker files/ conservato; SHA256
di base.apk installato letto sul dispositivo identico all'artefattoC1CC. MainActivity
resumed e am start Statusok, ma dumpUI iniziali coperti da ANR Quickstep/system/systemUI.
Crash buffer: abort del processo app in AndroidXProfileInstaller/JNI durante
DeadSystemRuntimeException/DeadSystemException del PackageManager (system_server morto),
coerente con broken pipe e tempesta ANR; non dichiarato «zero crash app» né bug risolto.
Cold reboot dello stesso AVD senza wipe per nuova verifica avvio.

Aggiornate guide README/INSTALL/UPDATES/Auto/Backup/Diagnostica/Privacy/PhoneTests e
SPEC/PLAN/ARCHITECTURE; nuove docs/RELEASE_NOTES.md e RELEASING.md con checksum,
certificato pubblico, limiti e processo. Evidenziato passaggio manuale dalle build di
test già denominate0.1.0: updater le considera pari versione, non si inventa un'offerta
né si chiude il collaudo di un futuro aggiornamento a versione maggiore.
Tag previsto sul sorgenteafdb6a57e381c574b2df94e4d17446b90dc2dd39, aggiornamenti docs
successivi su main. Pubblicazione effettiva e controlli download da registrare dopo.

### Pubblicazione v0.1.0 e verifiche degli asset

Documenti aggiornati in **decdbc6 — Documentazione e preparazione release v0.1.0**,
15file/323inserimenti/33rimozioni, push ordinario riuscito su main e SHA remoto/locale
`decdbc6f31cf041ad79089e7f8a07fe313e8b288` identici. App invariata rispetto ad afdb6a5.
Tag annotato **v0.1.0** creato e pushato sul sorgente
`afdb6a57e381c574b2df94e4d17446b90dc2dd39` (nessun force/retag).
Creata via gh release draft con APK e SHA256SUMS; asset riscaricato dal draft con hash
identico e firma V2/certificato verificati. Pubblicata come release normale latest,
non prerelease, il2026-10-17T19:31:05Z:
https://github.com/rosariomoscato/walktape/releases/tag/v0.1.0

Asset APK **walktape-universal-0.1.0.apk**,19.914.927byte; SHA256
`c1ccacb4632d39da11c4bd0344cbe092a90f1eca7d6badc253ca04be72668957`.
Secondo asset **SHA256SUMS.txt**,95byte, contenuto coerente col digest e nome APK.
Metadati GitHub confermano esattamente due asset uploaded, digest server coincidente.
API latest anonimaHTTP200/tagv0.1.0; primo download PowerShell rallentato oltre timeout
tool, ripetuto con curl senza autenticazione: HTTP200,19.914.927byte, hash identico.
Checksum pubblico verificato con WebFetch. Non confuso upload riuscito con disponibilità
pubblica: entrambi controllati separatamente. Nessun token/chiave/config locale pubblicati.

Avvio dopo cold reboot AOSP: am startCOLD Statusok/MainActivity resumed (26,336s sotto
carico), dump ancora coperto da ANR SystemUI. Non prova UI verde; l'installazione e
persistenza erano verificate prima del reboot, il crash DeadSystem nel log precedente
non è stato nascosto. Tentativo cleanup marker senza root dopo reboot rifiutato;
verifica/pulizia root mirata in corso prima dello spegnimento finale. Non ripetute suite
applicative senza cambi codice. Note finali e stato corrente aggiornati nel commit
documentale successivo alla pubblicazione; i collaudi Auto/hardware restano aperti.

### Chiusura verifica e cleanup della pubblicazione

Dopo boot completo AOSP (sys.boot_completed=1), verificata directory files/ dell'app
tramite su0: marker release presente, rimosso e assenza verificata. Il primo tentativo
senza root era stato rifiutato; una lettura anticipata prima di boot completo non era
stata considerata prova d'assenza. Nessun wipe. /data/local/tmp finale solo dalvik-cache,
sync prima di emu kill, adb vuoto verificato. Rimosse le sole tre copie binarie
temporanee dei download di verifica; APK/checksum pubblicati conservati in local/.

Handoff NEXT_PROMPT riscritto con stato release reale e archivio precedente preservato
in local/NEXT_PROMPT_PRE_RELEASE_ARCHIVE_20261017.md; bozza release conservata come
storico, checklist W11 con esiti404 precedenti preservati e due nuove prove post-release
non spuntate. W12D mantiene i riscontri precedenti e distingue hash debug da pubblico.
Nessuna nuova prova telefono attestata, nessun collaudo Auto/batteria chiuso. Ulteriori
versioni richiederanno versionName e code crescenti concordati, senza sostituire asset/tag.

## 2026-10-18 — Rimozione skill locale create-brand-kit

Richiesta esplicita dell'utente: rimuovere la skill dal progetto. Eliminati SKILL.md,
tre reference, uno script eval e cinque script sotto `.agents/skills/create-brand-kit`;
rimossa soltanto la voce corrispondente in `skills-lock.json` (JSON rimasto valido con
le due skill rimanenti review-an-app e start-an-app). Altre skill e configurazioni
preservate; il registro storico d'installazione del 2026-10-12 in WORKLOG resta nella
sua forma originale, come per la precedente rimozione deploy-an-app.

Controlli: directory della skill rimossa (verifica Test-Path), lockfile valido,
`git status --short` con le sole 10 eliminazioni dei file della skill e la modifica al
lockfile. Nessun cambio applicativo, nessuna build Android necessaria. PLAN e memoria
aggiornati; nessun commit/push richiesto o eseguito. Punto di ripresa funzionale
invariato (collaudi residui W10 Auto, W11 e hardware W05–W09/W12).

## 2026-10-18 — Review-an-app: revisione statica di WalkTape v0.1.0

Task: nessun task di PLAN; revisione su richiesta dell'utente tramite skill
`review-an-app` (lenti security/discoverability/drift adattate ad app Android nativa).
Modalità: **statica e read-only** — nessun build, emulatore, dispositivo, server
Navidrome contattato o APK riscaricato. HEAD `2557681` verificato identico a `origin/main`
e, per `app/`, al tag `v0.1.0`: il codice recensito è quello dell'APK pubblicato.
Evidence pack unico in temp per le tre lenti, senza segreti; brief separati per lente.

Risultato: **9 rilievi confermati** (1 broken, 2 at risk, 6 worth knowing), tutti
riverificati con comandi/grep dal coordinatore prima del report:
broken = INSTALL.md:50 nomina il controllo inesistente "Verifica e indicizza" (bottone
reale "Verifica e salva"; l'indicizzazione è azione manuale separata); at risk =
token+salt MD5 in URL su ogni richiesta con opt-in HTTP documentato (cracking offline
della password da parte di un osservatore LAN; remediation possibile: estensione
apiKey OpenSubsonic) e sezione "Permessi" di PRIVACY.md incompleta vs manifest
(mancano WAKE_LOCK e MODIFY_AUDIO_SETTINGS); worth knowing = usesCleartextTraffic
globale + updater che segue redirect cross-scheme/asset.url senza check di scheme
(installazione comunque gated da ApkVerifier, verificato UpdateScreen installa solo in
stato Verified), canale aggiornamenti affidato al solo TLS GitHub (SHA256SUMS pubblicato
ma non consultato dall'app), import backup che precompila login con URL+opt-in HTTP del
file, PlaybackService esportato con MEDIA_PLAY_FROM_SEARCH avviabile da altre app senza
passare dal blocco biometrico, etichetta "HTTP — rete locale / VPN" incondizionata
(nessun rilevamento di contesto nel codice), vocabolario README ("timer di spegnimento",
"crossfade") diverso dalle stringhe app ("Timer di ascolto", "Dissolvenza incrociata").
Lens discoverability: superficie pubblica coerente (tutti i link relativi/assoluti
risolvono; checksum c1ccacb4 verificato contro digest asset GitHub; nessun
sitemap/robots, corretto per app Android). Verificati positivamente da security:
parametrizzazione RawQuery, isolamento profilo/cascate, path traversal respinto,
credenziali assenti da log/backup/QR, redactor, allowBackup/dataExtractionRules coerenti.

Non eseguiti: advisory dipendenze (nessuna scansione disponibile), prove su
dispositivo/emulatore (gate biometrico, installer, Auto, Solo offline a runtime), link
developer.android.com (errori di transport del tool, non 404), certificato dell'APK
pubblicato non riattestato. Nessuna modifica applicativa; fix solo su futura richiesta.
Report consegnato in chat; dettaglio per l'utente. Punto di ripresa funzionale invariato.

## 2026-10-18 — Correzioni review-an-app: D42 apiKey, updater HTTPS+checksum, gate ricerca, docs

Task: nessun task di PLAN; correzione dei 9 rilievi della revisione su richiesta esplicita
dell'utente («risolvi in autonomia... tutte le autorizzazioni necessarie»). Ordine skill
Step 6: broken → at risk → worth knowing. Spec apiKey verificata su fonte ufficiale
opensubsonic.netlify.app (estensione `apiKeyAuthentication`; `apiKey` da sola, mai con
u/t/s [errore 43]; chiavi create/revocate fuori banda dalla UI del server; NON esiste
endpoint getApiKey — correzione dell'assunzione del lens).

Attività:

- **Broken INSTALL.md**: passo 3 nomina ora i controlli reali («Verifica e salva» +
  «Aggiorna libreria» per l'indice, con nota che il salvataggio profilo NON indicizza).
- **PRIVACY.md**: permessi WAKE_LOCK e MODIFY_AUDIO_SETTINGS aggiunti; GitHub row cita il
  file di checksum; credenziali = password o chiave API cifrate AES-GCM.
- **D42 apiKey (Room v13)**: `Credentials.usesApiKey` + builder `auth()` unico nel client
  (execute/coverArt/streamUrl/downloadUrl); `profile.usesApiKey` con migrazione 12→13 e
  schema 13.json esportato; repository addVerified/login/clientFor, limite secret 1500
  caratteri; UI toggle+field nei form aggiungi/login (prefill dal profilo, IT/EN); backup
  esporta solo il flag (mai la chiave) e import lo applica; Redactor già copre `apiKey=`.
  Server reale 0.62.0 non offre l'estensione (registro W01): percorso dormiente sul server
  attuale, verificato via fixture — non dichiarata protezione attiva sul server corrente.
- **Updater**: network interceptor HTTPS-only su ogni hop nel client GitHub dedicato +
  guardia `https://` su asset.url; `Checksums` (parsing sha256sum due-spazi/binario +
  SHA-256) e `verifyChecksum` (Ok/NotPublished/Mismatch/Unavailable) tra download e
  ApkVerifier; ViewModel rifiuta fail-closed Mismatch/Unavailable con motivo dedicato
  IT/EN; firma resta il gate di installazione.
- **Gate ricerca esterna**: `ExternalSearchGate` puro + `Graph.markAppUnlocked()` dal gate
  UI di MainActivity; PlaybackService rifiuta playFromSearch/prepareFromSearch con Blocco
  app attivo e processo non sbloccato (fail-closed dopo morte processo). Transport controls
  su coda già caricata invariati. Nota in ANDROID_AUTO.md.
- **Onestà HTTP**: etichetta «HTTP — connessione non cifrata» (IT/EN), help che espone la
  conseguenza di intercettazione, error_configuration senza "consenso locale/VPN";
  README/INSTALL riallineati (consenso esplicito, consiglio HTTPS/VPN/chiave API).
- **README vocabolario**: «timer di ascolto», «dissolvenza incrociata opzionale»,
  apiKey nei Profili, «solo HTTPS con checksum pubblicato e firma».

File principali: `core/net/{Connection,OpenSubsonicClient}.kt`, `core/db/{ProfileEntity,
WalkTapeDatabase}.kt`, `core/profiles/ProfileRepository.kt`, `ui/screens/profiles/*`,
`core/backup/{BackupModels,BackupManager}.kt`, `core/updates/{GitHubReleases,UpdateManager,
Checksums,ApkVerifier}.kt`, `ui/screens/updates/*`, `playback/{ExternalSearchGate,
PlaybackService}.kt`, `Graph.kt`, `MainActivity.kt`, stringhe it/en, schema 13.json,
test JVM/Android, README/INSTALL/PRIVACY/UPDATES/ANDROID_AUTO/ARCHITECTURE.

Verifiche (ambiente host come da prassi: JBR, in-process, max-workers2, log
`wt-review-fixes.log` in temp):

- Prima esecuzione fallita su 1 test (192 completati): `downloadText` rifiuta correttamente
  URL http:// e il test usava MockWebServer http per il fetch — test riformulato onestamente
  (https su porta rifiutata → null controllato), non indebolito il guard.
- Seconda esecuzione: `assembleDebug testDebugUnitTest assembleDebugAndroidTest lintDebug
  -PrealServerTest=true` **BUILD SUCCESSFUL 4m07s**; **JVM 192/192, 0 fail/0 skip**,
  compresi i 2 test col server reale (login reale riuscito con il nuovo codice) e i nuovi:
  3 apiKey client (ping/stream/download senza u/t/s, guardia RESERVED), 2 Checksums
  (parsing+vettore SHA-256), 3 trasporto updater (https-only su defaultClient, http
  rifiutato senza richieste, trasporto https fallito→null), 4 ExternalSearchGate, 1
  redactor apiKey, 2 backup (round-trip flag, assenza campo nei file vecchi).
- **Android walktape_aosp**: `ProfilesInstrumentedTest` **6/6 in 7,3s** — nuova migrazione
  12→13 (downgrade chirurgico della tabella profile a v12 con legacy_alter_table,
  user_version=12, riapertura Room: riga conservata, usesApiKey default off), nuovo profilo
  apiKey end-to-end (addVerified→richiesta con solo apiKey, vault, clientFor riapplica la
  modalità, remove) e 4 regressioni esistenti (migrazione shell, keystore tamper/cross,
  isolamento concorrente, real-server opt-in saltata per Assume senza env).
- Lint **0 errori / 46 warning** (baseline 45; nessun nuovo tipo). Schema `13.json`
  presente. Emulatore spento, adb vuoto verificato.

Non eseguiti: percorso updater runtime (checksum/https contro release reale: v0.1.0 è pari
versione e non offre download; serve una release maggiore), prova UI del toggle apiKey su
dispositivo, gate ExternalSearchGate su dispositivo (verificato JVM + statico del service),
collaudi hardware/Auto già aperti. Versione non incrementata: servono versionName>0.1.0 e
code>2 concordati per distribuire queste correzioni (RELEASING).

Stato: tutti e 9 i rilievi corretti e verificati come sopra; nessun commit/push/release
(eseguiti solo su richiesta). Prossima azione funzionale invariata: collaudi residui
W10 Auto, W11 telefono e hardware W05–W09/W12; su richiesta, commit e preparazione
  release 0.1.1+ con APK riallineato.

## 2026-10-18 — Pubblicazione v0.1.1 autorizzata

Richiesta esplicita: commit, push e pubblicazione v0.1.1. Commit locali 6227173
(rimozione skill) e b6e85e1 (correzioni review); incremento versionName 0.1.1/code3.
Schema Room 13 incluso nel commit di preparazione release. Verifiche precedenti:
192 test JVM senza failure/skip; la classe Android ha riportato OK (6 tests), ma il
test reale opt-in con Assume senza env non attesta una nuova prova server su emulatore.
Build finale assembleRelease/lintRelease: BUILD SUCCESSFUL in 12m41s. APK universal
com.walktape.app, 0.1.1/code3, quattro ABI, firma V2 verificata con certificato identico
alla v0.1.0 (60e9a71f…b178c); SHA256
4a6149aa38ca36b06aa673f442fb900666afd0cc73d1b645404df12cd4f250ed.
APK e checksum preparati sotto local/releases/v0.1.1 (ignorati). Note e link aggiornati;
precisato che un checksum non pubblicato non sostituisce il gate firma obbligatorio.
Pubblicazione e verifica download da registrare al termine. Nessun nuovo collaudo hardware.

### Pubblicazione v0.1.1 completata

Commit e614ea8 (preparazione release e schema13) e push main riusciti. Tag annotato
v0.1.1 sul sorgente e614ea869ce9da3c5afb2f007a7bb233e3ac3d51; SHA remoto verificato.
Release creata draft con due soli asset, APK riscaricato via gh e hash verificato,
quindi pubblicata normale latest il 2026-10-18T10:15:58Z:
https://github.com/rosariomoscato/walktape/releases/tag/v0.1.1
Download pubblico anonimo via curl riuscito: APK 19.917.839 byte e SHA256 identico
4a6149aa38ca36b06aa673f442fb900666afd0cc73d1b645404df12cd4f250ed.
Digest asset GitHub coincidente; SHA256SUMS.txt pubblico (95 byte) contiene esattamente
hash e nome APK; API latest anonima restituisce v0.1.1. Firma locale V2 verificata,
certificato stabile identico a v0.1.0. Nessuna sostituzione di tag/asset precedenti.
Aggiornamenti finali di memoria/piano/log pubblicati con commit documentale successivo.
Nessun aggiornamento installato sul telefono e nessun collaudo interattivo attestato:
prossimo passo utente, aggiornare in-place via checker o APK senza disinstallare.

## 2026-10-18 — Installazione skill di progetto regia-hyperframes

Task: TOOLS-T01 (manutenzione strumenti richiesta dall'utente).

- Sorgente consultata: https://github.com/DarioFontanel/regia-hyperframes,
  README e frontmatter della skill; installazione eseguita con
  `npx.cmd -y skills add https://github.com/DarioFontanel/regia-hyperframes --skill regia-hyperframes --agent opencode -y`.
- Installati `.agents/skills/regia-hyperframes/SKILL.md` e `CONSEGNA.md`;
  aggiornata solo la nuova voce in `skills-lock.json`, preservate le precedenti.
- Verifiche: installer riuscito, directory con entrambi i file;
  `npx.cmd -y skills list --agent opencode` mostra regia-hyperframes tra le
  Project Skills per OpenCode, insieme a review-an-app e start-an-app.
  Working tree inizialmente pulita; dopo installazione solo skill e lockfile.
- Aggiornati PLAN e PROJECT_MEMORY. Nessun test Android pertinente a questa
  manutenzione; workflow video non eseguito. Il README richiede anche le skill
  hyperframes/hyperframes-creative per la consegna video, assenti dall'elenco.

Stato: installazione completata a livello progetto, non committata.
Prossimo passo: riavviare OpenCode per caricare la skill; ripresa funzionale
v0.1.1/collaudi residui conservata.

## 2026-10-18 — Regia video WalkTape, blocchi 1–4 e direzioni visive

Task: VIDEO-T01 (richiesta video di 60 secondi sull'app).

- Consultati DESIGN, README, SPEC, memoria/log e icona vettoriale. L'utente ha
  delegato ogni blocco 1–4 con «fai tu»: fissati messaggio, pubblico, 9:16 italiano,
  materiali e arco narrativo. Decisioni salvate in
  `regia/walktape-la-tua-musica/DECISIONI.md`; nessuna delega globale presunta.
- Creato `direzioni.html`: A Oggetto notturno, B Etichetta di carta, C Blu in primo
  piano. Palette originale; Roboto e JetBrains Mono confermati nel riferimento
  ufficiale https://raw.githubusercontent.com/heygen-com/hyperframes/main/skills/hyperframes-creative/references/typography.md.
  Bozzetti esplicitamente distinti da screenshot reali, scelta ancora in attesa.
- Contrasti WCAG calcolati con Node per tutte le 7 coppie previste: 15,35 / 7,07 /
  10,93 / 15,73 / 11,22 / 5,60 / 7,07:1, tutti >=4,5. Tabella calcolata anche nell'HTML.
- Apertura con Start-Process riuscita. Playwright non avviabile: distribuzione Chrome
  richiesta assente; nessuna installazione browser eseguita. Ispezione visiva automatica
  e caricamento font nel browser non verificati. Nessuna prova Android o render video.

Stato: regia parziale, blocco 5 da scegliere; aggiornati piano e memoria.
Prossimo passo: scelta look e aggiornamento vincitrice/motivo nell'HTML, poi blocchi
6–9 e foglio completo da confermare. Acquisizioni reali e raccolta di prova restano
da preparare. Nessun commit/push.

## 2026-10-18 — Regia video, scelta look delegata

Task: VIDEO-T01. L'utente delega il blocco 5 con «fai tu»: adottate A Oggetto
notturno, acquisizioni reali senza cornice telefono, nessun elemento permanente e
nessun glitch/VHS/grana/aberrazione/particelle/rimbalzi. Vincitrice e motivo annotati
in direzioni.html; DECISIONI, PLAN e PROJECT_MEMORY aggiornati. Palette e font
coincidenti con la proposta A già verificata per contrasto. Nessun nuovo render o
collaudo browser/Android; produzione ancora da avviare. Prossimo passo: blocco 6.

## 2026-10-18 — Regia video, movimento delegato

Task: VIDEO-T01. Blocco 6 delegato con «fai tu»: adottate scelte consigliate
B/A/A/B/A (96 BPM, 30 fps, testi 6 frame/24 px con arresto netto, quiete durante
le azioni, tagli su elemento comune, rivelazione iniziale 2,5 s). Griglia ritmica
subordinata a lettura e durate narrative già approvate. DECISIONI, PLAN e memoria
aggiornati; verifica documentale dei valori rispetto alle opzioni proposte, nessun
render o audio prodotto. Prossimo passo: blocco 7, voce e suono.

## 2026-10-18 — Regia video, nessuna voce e proposta scene

Task: VIDEO-T01. Risposta «7.1 C, le altre fai tu»: nessuna voce per scelta
esplicita; delegate parole essenziali, nomi dell'app, elettronica calda 96 BPM e
un solo clic <=100 ms su Play. Sottotitoli di parlato e ducking non necessari
perché non c'è narrazione: adattamento coerente registrato. Titoli conservati per
fruizione muta. Sei scene proposte salvate in DECISIONI con tempi, fondo, idea,
azioni, titoli, suono e raccordi, ancora da confermare dall'utente.
Verifica documentale: somma 8+12+15+15+4+6=60 s, durate arco blocco 4 conservate,
titoli principali entro 8 parole e soste >=2,5 s. Scheda finale densa da valutare
nel controllo d'insieme, nessun asset/capture/render prodotto. PLAN e memoria
aggiornati. Prossimo passo: conferma scene blocco 8, poi lavorazione blocco 9.

## 2026-10-18 — Regia video, sequenza scene confermata

Task: VIDEO-T01. L'utente risponde «confermo» al blocco 8: approvati ordine,
contenuti e durate delle sei scene, totale 60 s. DECISIONI, memoria e piano
aggiornati; conferma limitata alle scene, foglio complessivo ancora da confermare.
Consultato brief-contract.md dal repository ufficiale heygen-com/hyperframes:
storyboard yes/no, flow automation/companion e conferma render finale verificati
per formulare blocco 9 con valori effettivamente ammessi. Nessuna installazione
HyperFrames o produzione video eseguita. Prossimo passo: scelte blocco 9.

## 2026-10-18 — Regia video, lavorazione e controllo d'insieme

Task: VIDEO-T01. «Fai tu» sul blocco 9: storyboard yes, flow automation;
mode collaborative derivato dal contratto ufficiale per revisione bozzetti.
Controllo integrato: 9:16 nel feed, assenza di voce e cinque elementi nella scheda
finale di 6 s aumentano densità di lettura. Proposta 10.1 A: rimuovere soltanto il
motto ripetuto dalla scena 6, lasciandolo nella scena 5 e mantenendo tempi/link/
requisito. Modifica non applicata perché scene già confermate. Alternative B
8 s finali con redistribuzione, C scheda invariata. DECISIONI/PLAN/memoria aggiornati;
verifica documentale della duplicazione e somma tempi alternativa 8+12+15+13+4+8=60 s.
Nessun render o test di lettura reale. Prossimo passo: decisione 10.1, foglio completo
da confermare, poi consegna secondo skill.

## 2026-10-18 — Regia video, chiusura semplificata e foglio finale

Task: VIDEO-T01. «Fai tu» al controllo d'insieme: adottata 10.1 A, motto mantenuto
solo nella scena 5 e rimosso dalla scheda 6. Durate 8/12/15/15/4/6 conservate,
totale 60 s; marchio/invito/URL/requisito mantenuti. DECISIONI aggiornato con
supersessione esplicita della ripetizione prevista in 4.5; piano e memoria aggiornati.
Foglio complessivo presentato distinguendo scelte dette, delegate e scene già
confermate. Stato: attesa conferma finale, nessun progetto HyperFrames inizializzato,
nessun render, capture o audio prodotto. Prossimo passo: conferma del foglio, poi
consegna secondo skill e verifica dei formati ufficiali/setup locale al progetto.

## 2026-10-18 — Regia confermata, consegna HyperFrames

Task: VIDEO-T01. Utente «confermo» sul foglio completo: regia chiusa, senza avvio
della produzione. Letti brief-format.md, design-spec.md, esempio FRAME.md ufficiali
e copie installate. Verificato dal sorgente CLI skills.ts che update installa
globalmente e che --dir limita solo il prune: scope progetto preservato usando
skills add per OpenCode senza --global e HYPERFRAMES_SKIP_SKILLS=1 per update/init.

- Installate 7 skill (general-video, hyperframes, core, creative, animation, audio,
  media-use), poi 4 core mancanti segnalati dal check (cli, keyframes, registry,
  studio). skills-lock aggiornato, voci precedenti preservate. Nessuna preferenza
  personale/globalizzata. Check finale `npx.cmd -y hyperframes@0.8.171 skills check
  --dir ".agents/skills" --json`: scope project, 11 current, 0 outdated,
  0 coreMissing, 0 removed, exit0; altri 10 workflow disponibili on demand.
- Init prima dei due file: `hyperframes@0.8.171 init videos/walktape-la-tua-musica
  --non-interactive --example=blank --skill=general-video --resolution=portrait`,
  riuscito. CLI fissata negli script package.json. File scaffold mantenuti;
  AGENTS locale integrato con scope e punto di ripresa, .gitignore media/output.
- Creati BRIEF.md e frame.md: regia completa, scene con tempi/testi/raccordi/
  apprendimento, token normativi, suono senza voce, revisione storyboard e gate
  render, fonti e prerequisiti reali. Aggiunto videos/README; aggiornati DECISIONI,
  PLAN e memoria.
- Verifica una tantum Node con parser YAML dalla cache npm (script nel temp
  approvato verify-walktape-regia.cjs): PASS campi canonici/frontmatter senza chiavi
  duplicate, sei scene contigue 0–60 s, 1800 frame, CTA finale senza motto duplicato,
  palette e font direzione A, percorsi asset/fonti esistenti, workflow e versione,
  copertura ID decisionali. Python non disponibile nel PATH; usato Node senza
  installare Python. Contrasti della proposta già verificati nell'incremento precedente.

Non eseguiti: produzione/capture Android, reperimento musica, check runtime/lint
del film, anteprima e render. index.html è ancora blank, non consegna video.
Stato: VIDEO-T01 regia e handoff completati; produzione separata da avviare.
Prossimo passo: riavviare OpenCode per nuove skill, poi
`/hyperframes esegui il brief in videos/walktape-la-tua-musica` con piano/bozzetti
da approvare. Nessun commit/push/pubblicazione.

## 2026-10-18 — VIDEO-T02, avvio produzione e piano da approvare

Richiesta: «esegui il brief in videos/walktape-la-tua-musica». Letti brief/frame,
memoria, piano, log e workflow general-video; review-loop distingue primo piano
testuale da successivo sketch pass, entrambi collaborativi. Non ripetuta regia.

- Usage JSON status unknown, reason unsupported_harness: quota/reset non noti,
  nessuna disponibilità presunta. Upgrade latest --project . --check conferma
  pin 0.8.171 già corrente. Skills check dalla radice: 11 current, 0 coreMissing/
  outdated/removed, scope progetto. Update con skip env rispetta gestione esterna.
- History begin opencode «VIDEO-T02 piano di produzione WalkTape»: ee72164c;
  history since mine non segnala modifiche esterne. Stato git iniziale conserva
  modifiche documentali e file skill/regia/video non tracciati del precedente incremento.
- Letti storyboard-format/review-loop/storyboard-recipe, house-style,
  video-composition, beat-direction/story-spine, composition-patterns e indici
  rules/blueprints. Consultati blueprint zoom-out-workspace-reveal,
  device-surface-showcase e titlecard-reveal. Catalogo live cercato per match cut:
  primitive con accelerazioni/moto o mockup telefono non adatte al brief fermo,
  previsti tagli semplici con crop allineati, nessun blocco aggiunto.
- Scritti STORYBOARD.md (6 frame outline, src di destinazione, inquadrature,
  coreografia, ruoli, titoli e raccordi; timing invariato) e PRODUCTION_STATUS.md.
  Non prodotta board prima del checkpoint piano. index.html blank conservato.
- ADB/Emulator fuori PATH ma presenti in Android SDK: devices -l vuoto,
  AVD walktape_aosp e walktape_test elencati; nessun avvio o modifica dispositivo.
  Ricerca mirata local immagini/media trova solo proposte icona, non capture reali.
  ffmpeg non trovato nel PATH, presenza altrove non verificata. Nessun provider
  autenticato usato; musica/capture/corsivo restano da preparare.
- Validazione Node/YAML PASS: sei frame outline, intervalli contigui 0–60 s,
  1800 frame, poster locali validi, destinazioni src e blueprint esistenti,
  mode collaborative e stato pending_approval. Non è prova di layout/render.

Stato: VIDEO-T02 parziale al checkpoint piano; aggiornati PLAN/memoria/stato
produzione. Prossimo passo: approvazione piano, poi bozzetti statici e relativa
board da rivedere; successivamente asset/build/anteprima/render su conferma.
Nessun test Android, capture, snapshot o render eseguito; nessun commit/push.

Chiusura incremento: history end riuscito, snapshot 6b50633e con i due nuovi
documenti di produzione; usage dopo il piano ancora unknown/unsupported_harness.
git diff --check senza errori (soli avvisi normalizzazione LF/CRLF).

## 2026-10-18 — VIDEO-T02, piano approvato e bozzetti statici

Utente «approvo» al checkpoint piano. Passaggio sketch previsto da review-loop:
sei pose statiche di layout, senza motion o media ancora da acquisire. Caricati
core/cli e letti contratti sub-compositions, determinism, snapshot. History begin
5d510fba, nessuna modifica esterna registrata; usage unknown/unsupported_harness.

- Sostituito blank index.html con master 60 s e sei mount coerenti con gli src
  STORYBOARD; creati compositions/frames/01–06. Root/timeline ID corrispondenti,
  template con style/script interni, dimensioni dal runtime. Palette e titoli reali;
  pannelli con annotazioni esplicite per capture mancanti, nessuna UI finta.
- Snapshot `--at 5.5,10,24,45,52,57 --no-end --describe false -o boards/stills`
  riuscito. Prima serie full-resolution ispezionata: fallback mono invece di
  JetBrains. Corretta dichiarazione font-family esplicita e ripetuta l'intera serie.
  Compiler seconda serie: Roboto + JetBrains Mono incorporati, 5 font caricati;
  snapshot browser GPU hardware AMD/ANGLE Direct3D11. Nessun Chrome MCP richiesto.
- Immagini finali e contact-sheet ispezionati, finale a piena risoluzione; buona
  separazione gerarchia e testo, requisito e URL nei margini. Creata board con sei
  elementi class frame, title/time e link alle PNG full-res; note chiariscono che
  annotazioni dei blocchi e icona placeholder saranno sostituite, non montate nel film.
- STORYBOARD plan approved, sketch pending_approval, frame built solo per pose
  statiche e layout_approved false; aggiornati BRIEF/AGENTS/status e piano/memoria.

Non eseguiti: lint/check/render come da eccezione esplicita del solo sketch pass;
nessuna capture Android, audio o animazione. Successivo checkpoint: approvazione
boards/storyboard.html o correzioni delle sole scene nominate, poi costruzione.

Chiusura bozzetti: board aperta nel browser predefinito con Start-Process.
Validazione Node una tantum nel temp approvato: PASS sei mount, ID/timeline
corrispondenti, totale 60 s, sei PNG collegati 1080×1920 e stati di revisione.
Primo tentativo inline non eseguito per quoting PowerShell, ripetuto con script
temp riuscito. git diff --check senza errori, soli avvisi LF/CRLF.
History end riuscito a5efc069 (+ parti precedenti del turno); usage dopo bozzetti
ancora unknown/unsupported_harness. Attesa approvazione layout, nessun render.

## 2026-10-18 — VIDEO-T02, bozzetti approvati e composizione reale pronta

Utente «approvo i bozzetti». History begin dfd78493, fonti/progetto preservati;
usage unknown/unsupported_harness. Auth status HeyGen signed-out riportato verbatim;
question per musica, scelta esplicita «Composizione locale (Recommended)».

- Creato tools/Generate-VideoAssets.cjs: base/clic originali deterministici 96 BPM,
  tre brani di prova e cover PNG originali. Nessun campione di terzi/provider pagato.
  MP3 con metadati e cover codificati via ffmpeg del container Navidrome già presente.
- Allestita istanza Docker separata walktape-video-demo (4534, volume dedicato),
  account effimero con segreti soltanto local/video-fixtures/server.env ignorato.
  Nessuna modifica al server personale4533. Creato profilo dimostrativo nell'AVD
  esistente senza eliminare UI check preesistente; login/indicizzazione 3brani reali.
- Riprese via ADB su walktape_aosp (override1080×1920/density320): album/libreria,
  player Play, coda/nome, creazione La mia mixtape, download completati 3×1,1MB,
  toggle Solo offline confermato true. Server4534 arrestato PRIMA della riproduzione
  playlist scaricata, stato In riproduzione/posizione avanzante acquisiti e registrati.
  Catture autentiche, attese sintetizzate con tagli; non nuovi test Motorola/Auto.
  Fallimenti intermedi uiautomator null/stale e tap form HTTP risolti con nuova
  lettura gerarchia; nessuna schermata con credenziali montata nel video.
- tools/prepare-media.cjs nel video produce crop/letterbox, due video muti 30fps
  1080×1400 e conversione meccanica SVG dell'icona Android. Fonte/provenienza in
  assets/PROVENANCE.md, raw in captures, derivati in media. Dipendenze video esatte
  ffmpeg-static/ffprobe-static e lockfile, nessuna installazione globale.
- Sei scene completate sui layout approvati, titoli alle finestre confermate,
  unico zoom1–2,5s, prima pressione Play/~0,8s con clic80ms, base fino60s e fade finale.
  Cinque assertion motion in index.motion.json. Lint iniziale0errori/2warning;
  primo check senza sidecar passato. Check con sidecar trova wrapperfinale fullheight
  +4px fuori canvas durante entrata: corretto gruppo contenuti intrinseco, assertion
  mantenuta. Check e snapshot concorrenti avevano lockhistory: finale in sequenza.
- Check finale CLI0.8.171 c817729f-df3b-43f8-997e-a0c4811179b1: oktrue,
  browserSkippedfalse, runtime/layout0, motion300campioni/0errori, contrast14/14.
  Warning revisionati: cinque tagli stessa scena, media offline startlocale10s;
  timeline verifica assoluto45–50s e continuità50–54s, nessun timing ambiguo reale.
- Snapshot9pose, contact sheet e primi30s ispezionati; finale57/59,95 ricontrollato.
  Keyframes camera e prova selettore ispezionati. Animation-map bootstrap prima
  fallito/nooutput; producer171 dipende da core171 non pubblicato (ETARGET).
  Helperproducer/core170 installati scoped con ignore-scripts, lock esatto, npm0vuln;
  mappa generata/revisionata33/60tween, warning di selettori generici/duplicati e
  soste deliberate confrontati con pixel/check. CLI/check rimangono171.
- Audio sorgente volumedetect:59,5s/44,1kHz stereo, mean−25,6dB/max−8,7dBFS;
  assenza clipping sorgente verificata, ascolto/mix codificato ancora da verificare
  dopo render. Design-adherence verificata: palette/font/layout, nessun effetto vietato.
- Preview --background ha dato errore harness ChildProcess.kill; --status conferma
  daemon19816 attivo, HTTP200 e apertura browser riusciti. URL Studio:
  http://127.0.0.1:3002/#project/walktape-la-tua-musica. Preview lasciata per revisione.
- Cleanup AVD: app fermata, wm size/density reset (fisici1080×2400/420), scale
  animazioni1, file wt-video-* noti rimossi, emu kill. Demo Docker fermo, servizi
  preesistenti restano soli attivi. Fixture profilo/download conservati solo in AVD.

Aggiornati STORYBOARD(animated/layoutapproved), BRIEF, AGENTS, QA, status,
PLAN/memoria. Stato: costruzione verificata, VIDEO-T02 attesa conferma render.
Nessun MP4 finale, commit/push o pubblicazione. Prossimo passo: render o correzioni
secondo risposta utente sull'anteprima; successiva verifica ffprobe/mix/frame decodificati.

Chiusura: git diff --check senza errori; ignore di server.env, node_modules e WAV
generati confermato. adb devices vuoto. Preview --status finale conferma daemon
19816 attivo. Usage ancora unknown/unsupported_harness. History end finale riporta
«Nothing changed in this turn» (le revisioni dei check erano già registrate);
nessuna nuova snapshot di turno dichiarata. Render in attesa di approvazione.

## 2026-10-18 — VIDEO-T03, feedback visivo e proposta immagini

Utente apprezza apertura/finale e tutte le sequenze con cassetta in riproduzione;
chiede sostituzione degli screenshot parziali e propone immagini generate.
Letta skill studio §0; verificata timeline con CLI. Proposta scritta in STORYBOARD:
preservare0–8,45–54 e firma54–60, sostituire8–20/20–35/35–45 con immagini per
raccolta/mixtape/musica da portare. Due look da definire (illustrazione locale
coerente al brand o still life fotorealistico da provider), mantenendo durata/audio.
Nessuna composizione modificata o immagine prodotta prima della scelta; aggiornata
memoria e piano, render precedente sospeso. Prossimo passo: scelta look, tre immagini
da revisionare, poi sostituzione mirata e verifiche. History begin e9aab61b.

## 2026-10-18 — VIDEO-T03, direzione A illustrata realizzata

Utente «A, seguo il tuo consiglio»: scelta illustrazioni originali locali.
History begin7ea548c1, controllo nessun cambiamento esterno. Usage unknown come
prima. Letti i tre frame interessati, frame.md e assertion; timeline verificata.

- Disegnati tre SVG originali (raccolta dischi/copertine, cassetta personale,
  cassetta+cuffie+mappa) nella palette originale, senza font/testi incorporati,
  fotografie, copertine di terzi o modelli AI. assets/illustrations comprende SVG,
  PNG1080×1400 e provenienza. Rasterizzatore tools/rasterize-illustrations.cjs.
- Primo tentativo Puppeteer senza Chrome155 fallito; Chrome153 completo timeout;
  headless-shell153 già presente riuscito, nessuna installazione browser/modello.
  Tre immagini ispezionate a risoluzione piena prima del montaggio.
- Sostituiti media in frame2/3 e prime10s frame4: singola illustrazione per scena
  con titoli esistenti e soste. Video player45–50 invariato. Assertion sostituite
  per i nuovi selettori, resto del check semantico conservato. Apertura/playerfinale/
  firma (frame1/5/6) identici per git hash-object prima/dopo (hash in QA.md).
- Creata boards/illustrations.html con le tre immagini affiancate e collegamento
  al montaggio aggiornato. Aggiornati STORYBOARD (trattamenti correnti2/3/4),
  BRIEF, frame.md e PROVENANCE per il nuovo perimetro visivo approvato.
- Check0.8.171 oktrue, browserSkippedfalse, runtime/layout/motion0errori,
  contrast14/14,300campioni motion, lint0/1. Warning unico startlocale10 del
  videooffline già verificato come45assoluto. Report non salvato per lockhistory
  preview19816, JSON completo letto; nessun artefatto report inventato.
- Snapshot iniziale fallita senza ffmpegPATH; ripetuta con binari locali del
  progetto nel solo processo: seiPNG5,5/10/24/39/52/57s in proofs/illustrated,
  contact sheet e dettagli ispezionati. Tipografia, colori e immagini leggibili.

Stato: revisione costruita/verificata, pronta a feedback finale, nessun renderMP4,
commit/push o pubblicazione. Piano/memoria/QA/status aggiornati. Prossimo passo:
revisione immagini e montaggio o conferma render sulla nuova versione.

Chiusura VIDEO-T03: history end7ea548c1 riuscito (+una parte precedente), preview
19816 confermata attiva e HTTP200, aperti gallery e Studio nel browser. git diff
--check senza errori (soli avvisi LF/CRLF). Nessun render avviato.

## 2026-10-18 — VIDEO-T04, nuova musica synth-pop anni80

Utente «va bene» sulle illustrazioni, richiede musica «più anni80» e «molto più
ritmata». History begin7189ab3a, nessun cambiamento esterno. Timelineaudio iniziale
96BPM, source0,8–60s, volume0,85 verificata. Prosegue produzione locale già scelta.

- Creato tools/compose-retro80.cjs nel video: base strumentale originale120BPM,
  cassa su ogni quarto, snare/clap a coda corta, hats16mi, basso in ottave,
  accordi detunati, sequencer, tema originale e variazioni; nessun campione/modello
  o brano altrui. Nuovo WAV59,2s/44100/stereo e retro80-provenance.json;
  sorgente picco−1,7/RMS−15,0dBFS. Vecchiasset96BPM non sovrascritti.
- In index.html cambiati solo src/gain della musica a0,9 e corrispondente lane;
  offset0,8/durata59,2/fade56,7–59,2 locali conservati, clic e visual immutati.
- Prova mix con FFmpeg di musica+clic (gain/lane/offset identici): WAV60s,
  mean−16,0/max−2,6dBFS senza clipping. FFprobe60,000000s,PCM16/stereo44100.
  Non è renderMP4 e non attesta ascolto estetico umano o futura codifica AAC.
- Check0.8.171 oktrue/browsereseguito, runtime/layout0, motion300campioni/0,
  contrast14/14, lint0/1warninglocaleofflinegiàvalutato. JSONverificato ma report
  non salvato per lockpreview19816. Nessuna nuova snapshot necessaria per cambio
  soloaudio. Pagina ascolto boards/music.html con prova mix completo e linkStudio.
- Aggiornati BRIEF/frame/STORYBOARD (120BPM come richiesta musicale corrente,
  nessun retimingvisivo), PROVENANCE/READMEaudio/QA/status, PLAN e memoria.

Stato: musica sostituita e verificata tecnicamente; prossimo passo ascolto utente
e conferma render o correzioni. Nessun servizioautenticato, renderMP4 o pubblicazione.

Chiusura VIDEO-T04: history end7189ab3a riuscito, paginaascolto e Studio aperti,
preview19816 attiva/HTTP200. git diff --check senza errori (soli avvisiLF/CRLF).

## 2026-10-18 — VIDEO-T05, render approvato e MP4 locale verificato

Utente risponde «ok, come funziona, devo scaricare io il video?» alla richiesta
di conferma render. Chiarito exportlocale e avviato. History begin8c0f8bcb,
nessun cambiamento esterno; usage unknown/unsupported_harness; upgradecheck
confermaCLI0.8.171giàcorrente. Nuovo output, nessun file preesistente sovrascritto.

- Comando: `npx.cmd -y hyperframes@0.8.171 render --quality delivery --fps 30
  --workers 2 --output renders/walktape-60s-retro80.mp4`, binariffmpeg/ffprobe
  locali nel PATH del solo processo. Riuscito4m55,2s,1800frame acquisiti/encodati.
  Screenshot capture/hardwareGPU; compile3,6/extract9,2/audio11,5/probe1/setup1,7/
  capture195,9/encode68,3/assemble1,8s. Nessun servizioesterno di rendering usato.
- Output4.155.158byte. FFprobe:60,000000s,1080×1920,30/1fps,1800frame,
  H264High/yuv420p/BT709, AAC-LC48000Hz/stereo. Creato tools/verify-render.cjs:
  assertion effettive PASS,metadata JSON e9frame decodificati in proofs/rendered.
- Contact sheet e dettagli0,4/5,5/10/24/39/47/52/57/59,95ispezionati; player reale,
  illustrazioni, testi e firma finale corrispondono all'anteprima campionata.
- AudioAAC del MP4 decodificato con volumedetect: mean−16,1/max−2,3dBFS,
  nessun clipping rilevato. Ascolto umano completo/output su telefono non eseguiti,
  non dichiarati superati. È verifica dell'esportazione, non collaudo Android app.
- Aggiornati stato/QA/BRIEF/STORYBOARD/AGENTS, PLAN e memoria. Il file è locale
  e ignorato da Git, nessun upload/pubblicazione o commit/push.

Stato: VIDEO-T05 completato, MP4 pronto da aprire/copiare dal computer. Prossimo
passo: consegnare il percorso; eventuali ulteriori revisioni solo su richiesta,
preservando l'artefatto verificato. Preview lasciata aperta per modifiche.

Chiusura VIDEO-T05: Explorer avviato sulla selezione del MP4; git diff --check
senza errori (soli avvisi LF/CRLF), ignore dell'artefatto confermato. Feedback
tecnico generico9/10 inviato senza nomi/percorsi di progetto; CLI risponde thanks
con avviso sul REPRO COMMAND mancante, nessun secondo report duplicato.
History end8c0f8bcb riuscito. Nessun upload del video o pubblicazione.

## 2026-10-18 — DOCS-T01, illustrazione della cassetta nel README

Utente chiede di usare nel README la stessa immagine della cassetta presente
nel video. Riutilizzata l'illustrazione originale della scena «La mia mixtape»:
videos/walktape-la-tua-musica/assets/illustrations/02-mixtape.png, già ispezionata
e disponibile. Inserita sotto il titolo README con allineamento centrale,
larghezza360px e testo alternativo italiano; nessuna copia o rigenerazione asset.
Verificati file immagine/percorso relativo e struttura del README; aggiornati
PLAN e PROJECT_MEMORY. Nessun test/build Android pertinente a questa modifica
documentale. Stato: completato localmente; nessun commit/push richiesto.

## 2026-10-18 — REPO-T01, preflight commit e push autorizzati

Utente «molto bene fai commit e push». Esaminati git status, diff/stat, ultimi10
commit, branch/remoto e lista completa file non tracciati. main/origin main su
9c7e92e, fetch origin riuscito senza aggiornamenti. Modifiche sono gli incrementi
skill/video/README/documentazione richiesti in questa sessione, nessun codice app.

Preflight scopre cache Studio .thumbnails/.waveform-cache non ignorate: aggiunte
al .gitignore video senza cancellarle. Vecchio ignore globale mp4/wav avrebbe
escluso media richiesti dall'HTML: aggiunte eccezioni solo per due video sorgente,
base120BPM, clic e prova audio della pagina ascolto. Renders/cache/deps/segreti e
local/ restano ignorati. Guida videos/README aggiornata per riaprire con npm ci e
binari FFmpeg scoped. Render e verifiche già eseguiti; controlli per commit in corso.
Stato REPO-T01 aperto fino a commit/push e riscontro remoto verificati.

Controlli dello staging REPO-T01:504file,423testuali e circa35,1MB complessivi;
scanner locale dei blob staged senza token/chiavi rilevati, nessun percorso
local/env/cache/node_modules/renders incluso, nessun blob >=50MiB. Tutti gli
asset src della composizione e l'immagine README presenti nello staging.
git diff --cached --check senza errori; nessun file app/ incluso. Verifiche video
e render precedenti restano applicabili, nessuna modifica applicativa da ricompilare.

Primo tentativo commit non creato: Git Author identity unknown. Ultimi3commit
concordano sull'identità pubblica del manutentore; usate variabili autore/committer
del solo processo per mantenerla. Nessuna git config globale/locale modificata.

## 2026-10-18 — REPO-T01, commit e primo push completati

Commit69ecace «Video di presentazione, illustrazione README e skill HyperFrames»:
504file,79092inserimenti, sorgenti/regia/illustrazioni/audio120BPM/media del
montaggio/skill di progetto e documentazione. Push ordinario9c7e92e..69ecace
riuscito su origin/main. SHA locale/remoto verificati:
69ecace1618554ec759c3f8930ca0682d6ac5035. Working tree pulita subito dopo il push.

API GitHub conferma READMEsha a9e20e4c2549aba33f08c8946706825a4128bc2b e
immagine02-mixtape.png sha0543c889fc7289c0a33d10d7ec39ee52ef3ab78a/124331byte.
Nessun segreto, cache, dipendenza installata, APK o MP4 finale incluso.
Aggiornati PLAN e memoria con operazione completata; queste note sono nel
successivo commit documentale. Nessuna nuova build Android o release necessaria.

## 2026-10-18 — Handoff B04, altre skin Walkman in nuova sessione

Task: preparazione B04-T01→T06, non implementazione. Utente chiede prompt per B04
dopo ranking del backlog, rinviando per ora audiolibri/Cast/DLNA. Primo incremento
consigliato una skin oltre al TPS-L2, ma modello/numero e look ancora da approvare.

Letti AGENTS, memoria aggiornata, SPEC completo, DESIGN, backlog e ultimi log;
git status inizialmente pulito su95f0400/main allineato al tracking. Scoperta baseline
più recente della conversazione: release0.1.1/code3 e Room13 con D42 (API key,
HTTPS/checksum updater, gate ricerca esterna),192JVM/lint0/46. NEXT_PROMPT precedente
ancora0.1.0/Room12: archiviato esatto in local/NEXT_PROMPT_PRE_B04_ARCHIVE_20261018.md
e riscritto per B04 con baseline corretta. Nessuna regressione suggerita su sorgenti o
release; video/README/skill e render delle altre sessioni preservati.

Ispezionati Materials/Color usage, PlayerScreen/Cassette/MechanicalKey e AppSettings,
DTO backup e collector impostazioni del servizio. Prompt specifica: approvazione modello
e anteprime, definizione skin centralizzata, TPS invariato/default, palette player separata
da tema globale, preferenza DataStore e backup compatibile senza Room migration per la
sola estetica. Identificata attenzione concreta: collector AppSettings del servizio
riapplica effetti audio anche per emissioni estetiche, da isolare/verificare nel cambio
skin futuro. Includere verifiche persistenza/fallback/contrasti e stato musicale durante
cambio, APK debug/checklist e aggiornamenti documentali. Nessun codice, nuova immagine,
video, build, test runtime, commit, push o release in questa attività.

PLAN aggiornato con sei ID stabili tutti aperti; PROJECT_MEMORY con ripresaB04-T01.
SPEC/DESIGN non modificati prima dell'approvazione delle scelte visive. Verifiche
documentali proporzionate superate: ID/riferimenti/versioni coerenti, ignore di prompt
e archivio confermati; git diff --check e no-index --check su NEXT_PROMPT senza errori.
Diff su app/videos/.agents/skills-lock.json vuoto; solo tre documenti tracciati modificati.
Prossimo passo: nuova sessione, proposte modello
con raccomandazione e conferma visiva, poi sviluppo autonomo nel perimetro concordato.

## 2026-10-18 — B04-T01, proposte skin e checkpoint di approvazione

Ripresa richiesta dall'utente; baseline HEAD95f0400/main tracking allineato,
v0.1.1/code3/Room13. Modifiche documentali preesistenti PLAN/PROJECT_MEMORY/WORKLOG
preservate. Letti integralmente AGENTS/PROJECT_MEMORY/NEXT_PROMPT/SPEC/DESIGN e
ARCHITECTURE, sezione B04 e log recenti; consultata guida BACKUP. D41/D42 conservate.

Verificate schede e fotografie primarie Sony Design Gallery per WM-2 (1981), WM-20
(1983), WM-F5 (1983). Sondaggio WM-DD Gallery404, candidato non usato. Proposte A
argento tecnico/WM-2, B argento-blu/WM-20, C giallo Sports/WM-F5 raccomandata per
distinzione visiva. Difficoltà/adattamenti esplicitati: niente tasti diagonali reali,
frontali chiusi o telescopia; finestra e disposizione accessibile WalkTape mantenute.

Creati solo artefatti locali originali `local/B04_SKIN_PROPOSALS.html`, PNG e
`local/B04_PREVIEW_QA.cjs`. Confronto quattro modelli su due temi, scala uniforme,
stato vuoto, marchio WalkTape, nessun dato musicale dimostrativo o foto terze incorporata.
MCP browser fallisce per Chrome mancante; usato Puppeteer già presente nel progetto
video con Edge installato, senza installazioni/modifiche video. QA: 8SVG, ID unici,
zero errori JS, zero overflow desktop1600/mobile390. PNG ispezionato, corretta direzione
icone precedente/successivo. Questa è verifica della tavola web, non Android/hardware.

PLAN/memoria/NEXT_PROMPT aggiornati al checkpoint. T01 resta [ ] in attesa di scelta,
ampiezza e approvazione look. SPEC/DESIGN/ARCHITECTURE applicativi attendono approvazione.
Nessun codice Android, build/test JVM/lint/strumentazione, APK, versione, commit/push o
release in questo incremento. Residui hardware/Auto precedenti intatti.

## 2026-10-18 — B04-T01 approvato, T02–T04 implementati, T05 in verifica

Utente sceglie esplicitamente **A WM-2 e C WM-F5 Sports** e chiede entrambe. Perimetro
ampliato a TPS-L2 predefinito più due skin, look della tavola rev1; WM-20 escluso.
SPEC/DESIGN aggiornati dopo approvazione. Nessuna versione/pubblicazione concordata.

Implementazione: PlayerModel con ID espliciti e fallback, PlayerSkin/SkinGradient
immutabili con registry unico e CompositionLocal limitato al player; Materials mantiene
alias alla skin default per i text-key dell'app. PlayerScreen/Cassette/MechanicalKey
condivisi; colori/bordi/raggi/dettagli centralizzati, motore e geometria TPS conservati.
Selettore radio accessibile IT/EN in Aspetto, miniature Canvas originali statiche;
DataStore per dispositivo e gate loaded. SettingsRepository accetta anche un DataStore
iniettabile per verificare riapertura reale del file senza toccare preferenze utente.

Audio: collector PlaybackService su proiezione AudioEffectSettings loaded/distinct
(6 campi effettivamente consumati), senza riapplicazioni per skin/tema/feedback/updater.
Individuato anche auto-check GitHub osservatore di tutte le preferenze: proiettato sui
soli due campi pertinenti per evitare check scaduti innescati da cambi estetici. Nessuna
modifica a sicurezza D42, route bassi D41, motore/deck/coda o Room13. Backup v1 con
playerModelId nullable sul wire, normalizzazione esplicita assente/null/ignoto in codec
e import diretto, esportazione ID e gate import-preferenze preesistente preservato.

Prime verifiche: build app+androidTest/JVM/lint riuscita (`wt-b04-build.log`,20m05s),
**197/197 JVM, zero skip**, lint0/46. JVM nuovo DataStore riaperto realmente, vecchi/
nuovi/null/ignoti backup e proiezione audio; contrasti su tutti i modelli/gradient stop.
Android AOSP prima esecuzione materiali+BackupStorage **6/6,8.295s**: raster dei quattro
gradienti TPS identico e backup import/export/opt-out/fallback verificati. Successiva
centralizzazione alias conserva nel test i valori pre-B04 indipendenti dal registry.

Test servizio locale corretto e passato **1/1,19.227s**: WAV fixture scaricato realmente,
Solo offline, 3 UUID/copie e shuffle/repeat, timer/volume, clock in avanzamento senza
seek/transizioni/play-state changes, contatore HTTP fermo e contatore audiofx invariato
per TPS↔WM-2↔Sports; cambio in pausa senza autoplay. Test ≠ Navidrome/hardware reali.
Regressioni separate **8/8,126.177s**: QueueStorage5, Keystore1, migrazione12→13D42 1,
SystemEffectsControllerD41 1. Nessuno skip in queste esecuzioni.

Failure intermedie conservate (non dichiarare unica suite sempre verde):
- Primo service test fallisce setup con cast ApiResult.Failure→Success: precedente
  profilo AVD video intenzionalmente Solo offline. Corretto il fixture: nuovo profilo
  locale con chiave Keystore propria, attivazione esplicita senza bypass dei gate;
  precedente profilo/preferenze ripristinati, fixture rimossa nel finally. Poi verde.
- Nuovo test UI inizialmente cerca selected sul radio, poi checked sullo stesso nodo
  testo: raw tree separa testo e antenato radio. Corretto lookup dell'antenato checked.
  Successiva misura sul nodo icona24dp non misura il target; aggiunto testTag alla vera
  chiave Play (stesso metodo library-tabs) per misurare il layout56–60dp corretto.
- Build `wt-b04-final-build` fallisce solo su test: ACTION_SHOW_ON_SCREEN appartiene a
  AccessibilityNodeInfo.AccessibilityAction, corretto riferimento .id. Build seguente
  `wt-b04-verified-build` verde7m34; `wt-b04-delivery-build` verde7m16 con gate loaded.
- Primo test raster movimento cattura vecchio frame libreria dopo layout nuovo: PNG
  before/after in `local/b04-motion` dimostrano frame SurfaceFlinger non ancora aggiornato,
  non bobine che girano in pausa. Aggiunta barriera di frame commit alle capture native,
  poi ripetere motion e matrice UI prima di chiuderle. Nessuna modifica alle regole bobine.
- Shell segnala ChildProcess.kill per avvii lunghi/detached: processi figli proseguono;
  esito build ricavato dai log completi, non dal solo ritorno di Start-Process. Prima
  precompilazione app timeout240s, poi entrambi APK compilati speed con successo.
  Per AGP Kotlin built-in aggiunto anche -Pkotlin.compiler.execution.strategy=in-process
  oltre al -D richiesto: osservato compilatore nel processo Gradle, senza daemon separato.

Checkpoint: `wt-b04-final-check` in corso dopo ultimi testTag/barriere; T05 aperto fino
ai risultati UI/motion e alle verifiche sull'APK finale. Checklist Motorola creata in
local/PHONE_TESTS_B04.md (tutte le voci reali da eseguire). README/ARCHITECTURE/BACKUP
riallineati distinguendo sorgenti B04 da release0.1.1 già pubblicata. Video, skill,
illustrazioni, render e file privati preesistenti conservati. Nessun commit/push/release.

## 2026-10-18 — B04-T05 software verificato, T06 APK e handoff consegnati

Finale dopo centralizzazione definitiva, gate loaded e testTag target Play:
`wt-b04-final-check.log` **BUILD SUCCESSFUL11m19s**. Comando app:assembleDebug,
assembleDebugAndroidTest,testDebugUnitTest,lintDebug con -PrealServerTest=true, JBR,
-D e -Pkotlin.compiler.execution.strategy=in-process, --max-workers=2. **197/197 JVM,
0failure/0skip**, durata1m11.23s; lint **0errori/46avvisi**, nessun aumento dalla baseline.
API key/HTTPS/checksum/firma/gate ricerca D42 nei test JVM preesistenti conservati.
Test DataStore legge/scrive e riapre realmente il file su JVM; non solo mapping enum.

APK app e test installati in-place e precompilati speed. Verifiche Android finali in
esecuzioni separate (i fallimenti intermedi della voce precedente restano nella storia):
- `PlayerSkinUiTest` **1/1 phone211.127s**, **1/1 landscape149.595s**, **1/1 tablet193.337s**.
  108capture=3skin×IT/EN×3temi×font100/200%×3viewport. Radiochecked sull'antenato testo,
  tag sul vero targetPlay e controllo56dp, non icona24dp. Viewport AOSP:1080×2400@420,
  2400×1080@420 e1600×1200@160. LocalConfiguration/LocalDensity del test esercitano
  stringhe/font dei componenti Compose; non sono un collaudo fisico o della proiezioneAuto.
- `PlayerSkinMotionTest` **1/1,45.128s**: raster cassetta con snapshot espliciti, per
  tutti i modelli; ferme in pausa e con sola intenzione playWhenReady/isPlayingfalse,
  pixel in movimento con isPlayingtrue, freeze con animazioni disabilitate runtime.
  Test del rendering, non dell'audio o del movimento percepito sul telefono.
- `PlayerSkinMaterialsTest` finale **1/1,0.660s**, confronto con valori pre-B04 fissati
  indipendentemente dagli alias: quattro gradienti pixelidentici. Non promette una
  golden screenshot integrale della UI precedente: geometria e ruoliTPS auditati nel diff.
- Restano validi gli esiti precedenti: materiali+backup6/6, servizio cambio skin1/1,
  regressioni coda/Keystore/migrazioneRoom13/effectsD41 8/8. Non sommare i rerun come casi
  unici né descrivere una sola suite combinata sempre verde. Nessuno skip in questi run.

La barriera frame commit ha risolto le catture stale (prima libreria, dopo cassetta),
senza modificare la logica delle bobine. Capture108 scaricate in local/b04-ui; 5campioni
portrait/200%/landscape/tablet ispezionati. L'harness UI monta direttamente il player e
non i normali inset della shell, quindi aggiunto smoke sulla navigazione vera dell'app:
avvioCOLDok, Impostazioni→Aspetto con miniature/radio, sceltaWM-2 eSports, apertura dalla
mini-bar, player con barre/inset corretti. Font Android reale200% esercitato su player
Sports e selettore (nomi a capo/scorrimento). Force-stop/riavvioCOLDok: Sports resta
checked, coda in pausa, nessun autoplay. `uiautomator` alcune prime letture nullroot:
ripetute, usando solo dump correnti per le azioni, senza wipe né modifiche al motore.
Capture vere di shell in local/B04_*_NATIVE.png e board **local/B04_ANDROID_PREVIEW.html**.
Musica visibile = raccolta di fixture video originale WalkTape Sessions già presente
nell'AVD, non libreria utente né nuova prova Navidrome reale. Foto/asset originali conservati.

Artefatto finale debug `app/build/outputs/apk/debug/app-debug.apk`, versione0.1.1/code3:
SHA256 **9F055A88F7CED880F9D01D502CEA863E766EFC7D7624177920E79FC1E605A0E9**,
ricalcolato identico alla fine. apksigner verify PASS, V2, certificato SHA256
60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c (stesso di0.1.1).
Checksum in local/B04_SHA256SUMS.txt; checklist local/PHONE_TESTS_B04.md con installazione
manuale in-place, tutte le voci hardware ancora aperte. Nessun version bump o artefatto
release rigenerato/pubblicato: pari versione non offerta dall'updater in-app.

Cleanup: TPS-L2 riselezionato (captureblu verificata), profilo/video fixture preservati,
font1.0, display1080×2400/density420 senza override; scalesanimator1/transition0/window0
come all'inizio. Rimossi solo PNG/XML/b04-ui/b04-motion remoti creati qui, dopo il pull;
force-stop app, sync, AVD spento e adbvuoto confermati. Env/chiavi/release/render locali
preesistenti intatti. Diff sui percorsi schema/versioni/gradle/video/skill/icona vuoto.
git diff --check PASS (soli avvisi normalizzazioneCRLF), nessun commit/push/tag/release.

Decisione **D43** registrata: due skin A/C approvate, solo player, tema indipendente,
TPS default, ID stabili/backupcompatibile/cambio estetico isolato. PLAN: T01–T04/T06[x],
T05[ ] per giudizio visivo Motorola/TalkBack/feedback reale. Aggiornati SPEC/DESIGN/
ARCHITECTURE/BACKUP/README, memoria e NEXT_PROMPT. Prossimo passo: utente installa APK
e compila la checklistB04; nessuna chiusura implicita dei residui hardware W05–W09,
AndroidAutoW10, W11 o W12. App/release complessiva non dichiarata completata da B04.

## 2026-10-18 — REL-B04-T01/T02, riscontro positivo e pubblicazione autorizzata

Utente «Funziona bene, quindi direi di fare commit, push, aggiornare il numero di
versione, rendere disponibile l'apk, fare tutto quello che c'è da fare». Registrato
come riscontro generale positivo B04 dopo consegna APK, senza inventare esiti separati
TalkBack/aptica/backup o hardware precedente. Autorizzati commit, push, incremento
versione, tag e GitHub Release; scelta0.2.0/code4 per le due nuove skin, comunicata
prima dell'esecuzione. Room13 e D41/D42 conservati, nessuna nuova funzione aggiunta.

Letti AGENTS/memoria/handoff/SPEC, B04 PLAN/log e guide RELEASING/RELEASE_NOTES/UPDATES/
INSTALL; DESIGN B04 consultato. Preflight git status/diff-stat/log10/remoti, fetch
origin riuscito e main allineato su95f0400; stato B04 locale noto, note documentali
preesistenti preservate. gh autenticato, latest0.1.1, asset/code3 e digest precedente
verificati, tag0.2.0 assente. Signing config locale presente/ignorata, segreti non letti
in output; vecchi tag e asset pubblicati non saranno modificati.

Versione aggiornata in app/build.gradle.kts; preparazione assembleRelease/lintRelease
con JBR e Kotlin in-process (-D e -P), max-workers2, log detached. Seguiranno verifica
package/versione/ABI/firma/digest, note pubbliche e commit dei soli file previsti.
Task rilascio aperti finché artefatto e pubblicazione non sono verificati.

Preflight staging REL-B04:43file,823809byte testuali, nessun percorso local/env/APK/
keystore/cache incluso, scanner dei blob staged senza pattern di segreti rilevati;
diff applicativo/test/risorse e docs revisionato, git diff --cached --check PASS.
Firma/env e NEXT_PROMPT restano ignorati. Versione è il solo cambio applicativo dopo
le prove B04 già verdi; JVM della build di rilascio è UP-TO-DATE197/197.
AGP incorpora il revision Git nel version-control-info: congelare ora il commit
sorgente, poi rigenerare quel metadato e il pacchetto release sul commit definitivo,
prima di calcolare checksum/tag/pubblicazione. Build release/lint iniziale ancora in corso.

## 2026-10-18 — REL-B04-T02→T04 completati, v0.2.0 pubblicata Latest

Commit sorgente **a02e728c5b56c6c5551bb397b407b95db7549e41**,43file,
«Skin WM-2 e Sports e preparazione release v0.2.0»,1520inserimenti/122rimozioni.
Identità per-processo uguale ai commit precedenti, nessuna git config modificata.
Build assembleRelease/lintRelease riuscita **28m49s**, lint **0errori/46avvisi**;
JVM UP-TO-DATE sul codice B04 già verificato **197/197,0skip**. Non rieseguite le
suite Android già verdi: solo versionName/code modificati dopo il collaudo B04.
Log completi wt-release-020-build.log/.err nel temp/opencode, nessun errore.

AGP aveva incorporato il precedente HEAD durante la prima build. Dopo congelamento
sorgenti rigenerati extractReleaseVersionControlInfo (--rerun, no-configuration-cache)
e assembleRelease in **29s**, log wt-release-020-package.log. Codice/dex invariati;
revision interno verificato **a02e728**, uguale al commit del tag. APK finale:
com.walktape.app,0.2.0/code4, non debuggable, APImin26/target36, quattroABI,
19.936.723byte, firmaV2 valida con lo stesso certificato delle release precedenti.
SHA256 **14319fe60dd45b63e88612171d8d6f220c8dbbbc64a5e9fe71bc7b0df9e78123**.
CertSHA25660e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c.

Push ordinario main95f0400→a02e728 riuscito. Tag annotato **v0.2.0** creato/pushato
sullo stesso commit (oggetto tag260aaee1d01e1eb5c264befa6c03d90acc0ff9eb);
SHA main/tag peeled remoti verificati. Draft creata con gh e due asset universalAPK+
SHA256SUMS95byte; download draft riscaricato, package/versione/cert/VCS/hash verificati.
Pubblicata come normale **Latest il2026-10-18T21:01:58Z**:
https://github.com/rosariomoscato/walktape/releases/tag/v0.2.0

Verifica pubblica **senza autenticazione** con curl HTTPS-only: APIlatestHTTP200,
tagv0.2.0/draftfalse/prereleasefalse, un solo APK+checksum uploaded. APK pubblicoHTTP200,
19.936.723byte e SHA256 identico; nuova verifica firmaV2/certificato, package/code4,
nondebuggable/ABI/revisionPASS sul download anonimo. SHA256SUMS pubblicoHTTP200/95byte,
digest e nomeAPK coerenti. Vecchie release/tag/asset non modificati. Il percorso
installer interattivo sul telefono non è stato esercitato in questa fase: disponibilità
pubblica e contratto updater verificati, non prova di installazione sul Motorola.

Artifact e note locali ignorati in local/releases/v0.2.0; NEXT_PROMPT/checklist aggiornati,
nessun segreto/APK in Git. Guide RELEASING/RELEASE_NOTES/ARCHITECTURE, PLAN/memoria e
DESIGN riallineati al pubblicato in questo commit documentale, senza modifiche app
rispetto al tag. Riscontro «Funziona bene» registrato come generale positivo;
B04-T05 puntuale e residui hardware/Auto precedenti restano aperti. Nuova azione utente:
aggiornamento in-place da Impostazioni→Aggiornamenti app oppure APKpubblico manuale,
senza disinstallare. Ulteriori modifiche/pubblicazioni soltanto su nuova richiesta.

## 2026-11-30 — Riascolto dalla cronologia

Task: UX01-T06

- **Attività** — Riprodotta sul sorgente l'assenza del comando di riproduzione. Il tocco
  sulla riga e il pulsante «Riproduci ora» avviano il brano senza chiudere il foglio.
  I brani assenti dalla libreria restano in sola lettura. Gli stati e «Riprova invio»
  continuano a usare i controlli e le risorse esistenti.
- **File e decisioni** — `ListeningHistorySheet.kt` recupera in blocco gli ID distinti
  dei 30 eventi del profilo e ripete la query se cambia l'insieme degli ID. `HistoryRow.kt`
  associa i brani conservando gli eventi nell'ordine ricevuto. `HistoryRowTest.kt` copre
  ordine, associazione, ascolti ripetuti, brani mancanti e lista vuota. La sonda di
  regressione è in `tools/Probe-UX01-T06.ps1`.
- **Verifiche** — Sonda sul sorgente: errore atteso (exit 1) su `ded7bdd`, pass (exit 0)
  con la correzione. Esecuzione congiunta di `:app:testDebugUnitTest`, `:app:lintDebug`
  e `:app:assembleDebug`: `BUILD SUCCESSFUL` in 45 min 58 s. JVM: 197 passati, inclusi
  i due nuovi test, 0 falliti e 2 test Navidrome opt-in saltati. Lint: 0 errori e
  53 avvisi. APK debug generato.
- **Stato** — Correzione pronta per la revisione. L'UI del foglio popolato richiede
  un collaudo manuale. Nessun test strumentato del foglio popolato preesistente e
  nessun emulatore già acceso. Riproduzione audio, TalkBack, layout a 360 dp e font al
  200%, screenshot IT/EN e retry su server restano da verificare manualmente.
- **Prossimo passo** — Revisione della PR e collaudo del foglio con fixture. Il merge
  spetta al proprietario.

## 2026-11-30 — Riproduzione dalla pagina artista

Task: UX01-T05

**Attività**

- Il probe `tools/Reproduce-UX01-T05.cjs` ha riprodotto l’assenza dei due comandi nel dettaglio artista.
- Aggiunti “Riproduci artista” e “Riproduci a caso” in italiano e inglese per gli artisti con brani indicizzati. Entrambi avviano la coda dalla prima posizione e usano il nome dell’artista per l’etichetta della cassetta.

**File/decisioni**

- `DetailScreens.kt` gestisce intestazione, disponibilità e permutazione della coda. `artist.xml` contiene le nuove etichette in `values/` e `values-en/`.
- `LibraryDao.artistAlbumSongs` è una query di sola lettura dedicata ai brani degli album mostrati nel dettaglio. Il nome `artistSongs` è già usato dalla query di Android Auto, che include le partecipazioni. Aggiunta un’osservazione della presenza di brani per mostrare i pulsanti.
- Aggiunti `ArtistAlbumSongsTest` e `ArtistPlaybackOrderTest`, con gli adattamenti al DAO finto JVM. Il diff di `app/schemas/` è vuoto.

**Verifiche**

- Probe statico fallito prima della correzione per entrambi i comandi assenti e passato dopo. Query SQL verificate anche su SQLite in memoria per ordine, anni mancanti e isolamento per profilo.
- `:app:testDebugUnitTest` riuscito con 197 test passati, inclusi i due nuovi casi, e 2 test con server reale saltati. `:app:lintDebug` riuscito con 0 errori e 53 avvisi.
- `:app:assembleDebug` e `:app:assembleDebugAndroidTest` riusciti. I quattro task Gradle sono terminati con `BUILD SUCCESSFUL` in 35m 46s. `git diff --check` passato.
- Test Room compilato e non eseguito. Nessun emulatore attivo rilevato. Restano da verificare il tocco e la coda con dati di prova, le catture IT/EN, il layout a 360dp con font al 200% e TalkBack.

**Stato**

- Correzione implementata e verifiche locali completate per la revisione della PR.

**Prossimo passo**

- Revisione indipendente della PR verso `main`. Il merge spetta al proprietario.

## 2026-11-30 — I brani di un genere si riproducono al tocco

Task: UX01-T02

- **Attività** — Nella pagina di un genere le righe rispondevano solo con il cuore.
  `SongRow` riceve un `onClick` separato da `onSelect`: con `onClick` il tocco riproduce e la
  pressione prolungata seleziona; con il solo `onSelect` resta identico a prima (tab
  «Brani»); senza entrambi la riga non è cliccabile. `GenreDetailScreen` passa
  `Graph.playback.playNow(listOf(song))`, la semantica esistente di «Riproduci ora»; il cuore
  resta un `IconButton` indipendente. Nessuna stringa nuova; `PlaybackConnection`, servizio
  di riproduzione ed entità Room invariati.
- **File/decisioni** — `LibraryScreen.kt` (solo `SongRow` più `songRowGestures`, che sceglie
  tocco e pressione prolungata), `DetailScreens.kt` (solo `GenreDetailScreen`),
  `SongRowGesturesTest.kt` (JVM, quattro combinazioni), `LibraryNavigationTest.kt` (nuovo
  `tappingASongInAGenrePagePlaysIt`), `tools/Probe-UX01-T02.ps1`. La pagina del genere è una
  destinazione separata e `testTagsAsResourceId` vale solo in `LibraryScreen`: lì
  `library-song-<id>` non arriva a UiAutomation, quindi il test legge la riga dal titolo.
- **Verifiche** — Sonda statica: `exit 1` sui sorgenti di `9c53e70`, `exit 0` con la
  correzione. Esecuzione congiunta di `:app:testDebugUnitTest`, `:app:lintDebug`,
  `:app:assembleDebug` e `:app:assembleDebugAndroidTest` (JBR, Kotlin in-process,
  `--max-workers=2`): `BUILD SUCCESSFUL` in 23 min 14 s. JVM: 205 passati, inclusi i quattro
  nuovi, 0 falliti, 2 test Navidrome opt-in saltati. Lint: 0 errori e 53 avvisi, nessuno nei
  file toccati. APK debug e di test generati; il nuovo test instrumentato è presente nell'APK
  di test. `git diff --check` passato.
- **Stato** — Correzione pronta per la revisione. Il test instrumentato è compilato e non
  eseguito: nessun emulatore acceso. Verifica brano corrente e richiesta di riproduzione con
  coda svuotata, non la resa audio. `QueueSelectionTest` è invariato e non eseguito. Restano
  da verificare con emulatore o telefono il tocco sulla riga, il cuore senza riproduzione,
  TalkBack, il layout a 360 dp con font al 200% e le catture IT/EN.
- **Prossimo passo** — Revisione della PR verso `main`; UX01-T03 dipende dal parametro
  `onClick` introdotto qui. Il merge spetta al proprietario.

## 2026-11-30 — Brani della ricerca «Tutti» riproducibili al tocco

Task: UX01-T01

- **Attività** — Riprodotto sul sorgente di v0.2.0: nella tab «Tutti» della libreria le righe di
  tipo Brano erano puro testo, senza azione al tocco, mentre album, artisti, generi e playlist
  aprivano il dettaglio (`SearchItems` usava `if (result.kind == "SONG") contents() else
  TextButton(...)`), contro «player raggiungibile da ogni schermata» di `SPEC.md`. Ora il tocco
  su una riga Brano avvia subito quel brano con la semantica esistente di «Riproduci ora»:
  con coda vuota la crea e avvia, con un brano in corso lo inserisce dopo il corrente e lo avvia,
  la coda esistente non viene sostituita. Il tocco non cambia tab, query o selezione. Nessuna
  pressione prolungata, selezione multipla, raggruppamento o nuova stringa (perimetro dell'issue).
- **File e decisioni** — `BrowseComponents.kt`, solo `SearchItems`: la riga Brano è un
  `TextButton` a tutta larghezza come gli altri tipi, stesso contenuto (titolo; «Brani • artista»
  con l'etichetta di tipo già usata, `library_tab_songs`) e icona `PlayArrow` decorativa a destra
  (`contentDescription = null`: TalkBack legge un unico pulsante con titolo, tipo e artista).
  Aggiunto `testTag` `library-search-song-<id>` sullo schema di `library-album-`/`library-song-`.
  Album, artisti, generi e playlist sono invariati. `LibraryViewModel.playNowResult(songId)`:
  ignora il tocco se una richiesta precedente è in corso (condivide `queueBusy` con le azioni da
  selezione), risolve il brano con `libraryDao().songsByIds(profileId, listOf(songId))`,
  ricontrolla il profilo attivo e chiama `Graph.playback.playNow(listOf(song))`; brano assente
  dall'indice → `queueError` true e nessuna riproduzione. `LibraryScreen.kt`: passa
  `viewModel::playNowResult` a `SearchItems` e mostra, solo nella tab «Tutti», il messaggio
  esistente `selection_queue_unavailable` quando `queueError` è attivo. Scostamento motivato
  dal file list: nel codice precedente quel messaggio era reso solo dentro il pannello della
  selezione multipla (tab Brani/Album con selezione non vuota), quindi il riuso di `queueError`
  richiesto dall'issue non sarebbe stato visibile dalla ricerca. L'errore si azzera al tocco
  successivo e al cambio di tab, query o filtro (`clearSelection` esistente). Invariati
  `PlaybackConnection`, servizio di riproduzione, entità Room, `app/schemas/**`, file di build.
- **Verifiche** — Prima esecuzione congiunta su `117ed99` (`9c53e70` + la correzione; JBR,
  Kotlin in-process con `-D` e `-P`, `--max-workers=2`, log `wt-ux01-t01-build-final.log` in
  temp/opencode, in parallelo alla build di un'altra sessione su un altro worktree):
  `:app:assembleDebug :app:assembleDebugAndroidTest :app:testDebugUnitTest :app:lintDebug` →
  `BUILD SUCCESSFUL in 33m 34s` (84 task, 81 eseguiti), JVM 201 test con 199 passati e 2 saltati,
  lint 0 errori/53 avvisi. Durante quella build `main` è avanzato a `e6e831d` (UX01-T02, che tocca
  `LibraryScreen.kt` e `LibraryNavigationTest.kt`, file modificati anche qui): la branch è stata
  ribasata — conflitti solo negli import del test (unione) e in coda a questo log (voci T02 e T01
  conservate entrambe) — e il gate è stato ripetuto sull'albero finale `84e78ea`: **`BUILD
  SUCCESSFUL in 9m 46s`** (84 task, 23 eseguiti e 61 up-to-date, log
  `wt-ux01-t01-build-rebased.log`). JVM: **205 test, 203 passati, 0 falliti, 0 errori**, 2 saltati =
  i due opt-in Navidrome (`RealServerTest`, `RealWave07ApiTest`) che si saltano senza
  `local/test-server.env`. Lint: **0 errori e 53 avvisi**, nessuno nei quattro file toccati.
  APK debug (28.719.068 byte) e androidTest (1.366.811 byte) generati; nelle dex dell'APK debug
  risultano `playNowResult` e `library-search-song-`, in quello di test la stringa del passo nuovo.
  `git diff --check` pulito; `app/schemas/**` invariato dopo le build.
  Test strumentato esteso in `LibraryNavigationTest.tabsDetailsSearchAndSelectionRemainUsable`,
  sezione ricerca unificata dopo `awaitText("Adele")`: chiude la tastiera solo se mostrata,
  prende la prima riga Brano visibile dal `testTag`, controlla che il pulsante contenga il titolo
  e la riga «Brani • artista», la tocca e attende con `Graph.playback.state` (pattern
  `awaitBridge` di `QueueSelectionTest`, 30 s) che quel brano sia l'occorrenza corrente e in
  riproduzione; poi mette in pausa senza svuotare la coda e verifica che query e risultati
  restino e che non esista una selezione. Richiede il seed manuale (`assumeTrue` come gli altri)
  e il server del profilo di controllo raggiungibile dall'emulatore per `isPlaying`.
  Compilato nel secondo APK ma **non eseguito**: nessun emulatore acceso (`adb devices` vuoto) e
  il seed richiede il Navidrome del proprietario, fuori perimetro. Prima della correzione la riga
  non aveva antenato cliccabile né il tag: il passo sarebbe fallito con «Expected UI element did
  not appear». Non verificati: riproduzione reale dal tocco (coda vuota e con brano in corso),
  brano assente con messaggio, TalkBack reale, layout a 360 dp e font al 200%, catture IT/EN.
- **Stato** — Correzione pronta per la revisione; il comportamento a runtime non è verificato su
  emulatore, solo compilato e coperto da un test strumentato non ancora eseguito.
- **Prossimo passo** — Revisione della PR; con l'emulatore del seed acceso e stabile, eseguire
  `LibraryNavigationTest` e collaudare a mano il tocco in «Tutti» (coda vuota, brano in corso,
  brano rimosso dall'indice). Il merge spetta al proprietario.

## 2026-11-30 — Riproduzione dei brani preferiti dalla Panoramica

Task: UX01-T03

- **Attività** — Confermata sul sorgente di `c250548` l'assenza del callback sulla
  riga. Il tocco usa «Riproduci ora». Con coda vuota avvia il brano, con una coda
  attiva lo inserisce dopo il corrente e passa alla nuova occorrenza.
- **File e decisioni** — In `HomeSections.kt` cambia solo il blocco `favoriteSongs`.
  Il parametro `SongRow.onClick` arriva da UX01-T02 (PR #10). Il cuore conserva
  `onToggleFavorite`. `LibraryNavigationTest.tappingAnOverviewFavoritePlaysItAndKeepsTheQueue`
  crea un profilo temporaneo su un'installazione di test senza profili, con
  MockWebServer e audio WAV sintetico. Usa `Graph.starRepository()` per preparare
  il preferito e lo rimuove insieme al profilo in `finally`. Il caso controlla
  le azioni accessibili separate e, tramite `Graph.playback.state`, la coda vuota,
  il brano corrente e gli ID delle occorrenze già in coda.
- **Verifiche** — Esecuzione congiunta di `:app:testDebugUnitTest`, `:app:lintDebug`,
  `:app:assembleDebug` e `:app:assembleDebugAndroidTest` con JBR e compilatore
  Kotlin in-process e `--max-workers=2`. Primo passaggio `BUILD SUCCESSFUL in 20m 48s`.
  La verifica incrementale sul diff finale ha dato `BUILD SUCCESSFUL in 5m 10s`.
  JVM 203 passati su 205, zero fallimenti ed errori, 2 test Navidrome opt-in
  saltati. Lint 0 errori e 53 avvisi, nessuno nei file toccati. Generati gli APK
  debug e androidTest. Controllati manifest e file DEX in entrambi gli APK, con
  il nuovo metodo di test presente nel DEX di androidTest. `git diff --check`
  passato.
- **Stato** — Regressione Android compilata. `adb devices` era vuoto, quindi
  il test non è stato eseguito. Restano da verificare su un emulatore di test
  il tocco, il cuore, l'audio, TalkBack e il layout a 360 dp con font al 200%.
- **Prossimo passo** — Revisione della PR verso `main`. Il merge spetta al
  proprietario.

## 2026-11-30 — Riproduzione di tutti i preferiti dalla Panoramica

Task: UX01-T04

- **Attività** — Su `origin/main` (`54a5d30`, PR #13) confermata l'anteprima
  limitata a otto brani e l'assenza di un comando per riprodurre tutti i preferiti.
  La sezione ora mostra «Riproduci preferiti» e «Riproduci a caso» quando il
  profilo ha brani preferiti. Entrambe le azioni sostituiscono la coda e
  riproducono dal primo brano, con l'origine «Preferiti» / «Favorites».
- **File e decisioni** — `HomeSections.kt` usa due `TextButton` da almeno 48 dp
  in una `FlowRow` e risorse IT/EN in `favorites.xml`. `LibraryViewModel.kt`
  riusa `queueBusy`, ricontrolla il profilo dopo la lettura e mostra l'errore
  esistente se la lista è diventata vuota. `BrowseDao.kt` aggiunge una sola
  query al tocco, ordinata per `starred DESC, id`. `PlaybackOrder.kt` condivide
  la permutazione già usata dalla pagina artista. La coda usa l'API
  `playQueue` esistente, che disattiva lo shuffle del player. Il diff lascia
  intatti il tocco sulle righe e il cuore della #4, il motore e lo schema Room.
- **Verifiche** — `gradlew.bat :app:testDebugUnitTest :app:lintDebug
  :app:assembleDebug :app:assembleDebugAndroidTest` con JBR, Kotlin in-process e
  `--max-workers=2` ha dato `BUILD SUCCESSFUL in 15m 20s`. JVM: 204 passati,
  0 fallimenti e 2 opt-in Navidrome saltati. `PlaybackOrderTest` verifica ordine,
  permutazione con seed e lista vuota. Lint: 0 errori e 53 avvisi. APK debug
  e androidTest generati. Una prova separata su SQLite in memoria ha verificato
  il risultato della query del DAO con dieci preferiti, limite di anteprima a
  otto, parità di data, profili isolati e lista vuota. `git diff --check` passato.
  Durante il gate `main` è avanzato a `70b59d7` con il solo workflow CI
  della #12. Dopo il fast-forward della branch, lo stesso gate ha dato
  `BUILD SUCCESSFUL in 10s` (1 task eseguito, 83 up-to-date).
- **Stato** — Pronto per revisione. `FavoriteSongsOrderTest` su Room in
  memoria è compilato. `adb devices -l` non mostrava dispositivi, quindi
  restano da eseguire il test instrumentato e il collaudo UI con fixture:
  coda e avvio, doppio tocco, cambio profilo, lista svuotata, cassetta IT/EN,
  TalkBack e layout a 360 dp con font al 200%.
- **Prossimo passo** — Revisione della PR della #5 verso `main` e collaudo
  Android su ambiente di test. Il merge spetta al proprietario.

## 2026-12-01 — Pubblicazione WalkTape v0.2.1

Task: REL-UX01-T01–T03.

- **Collaudo** — L'utente ha confermato l'aggiornamento da v0.2.0 sul telefono
  e UX01-T03 in Panoramica → Brani preferiti (titolo, cuore indipendente,
  coda preservata). Gli altri percorsi sul telefono e l'updater in-app restano
  da collaudare. L'AVD isolato si è fermato prima dell'installazione.
- **Sorgente e APK** — Autorizzata la pubblicazione degli stessi byte provati.
  Diff verificato da `2b91dd7c481fafc79ed961bad711d0b896e346c3`, solo
  `app/build.gradle.kts` (0.2.1/code 5). Push ordinario del commit
  `e05be745d71b6b5625d2fc6b306e23f9e62f537c` su main e tag annotato
  `v0.2.1` sullo stesso commit. L'APK contiene `NO_VALID_GIT_FOUND` come
  metadato VCS. Il legame è documentato con base, diff e digest.
- **Verifiche** — Build release del candidato riuscita con 204 JVM passati,
  2 opt-in saltati, lint 0 errori e 53 avvisi. Firma V2 identica alla v0.2.0,
  package `com.walktape.app`, variante non debuggable, quattro ABI e API 26
  minima verificati. APK e `SHA256SUMS.txt` riscaricati dalla bozza con hash
  uguali agli originali. Il 2026-12-01 alle 08:45:13 UTC la release è diventata
  latest stabile. Verifica anonima HTTP 200 della pagina, dell'API latest e
  dei due asset. SHA-256 APK pubblico
  `f2f4a9ded79c1f99bde78b8fc105d90336f10de5b9b957d65f82e254207f288e`.
- **Documentazione** — README, SPEC (solo riferimento pubblico), guide
  installazione, updater, firma e release notes, piano e memoria aggiornati in
  un commit documentale separato dal tag.

## 2026-12-01 — Ricerca raggruppata in Tutti

Task: UX02-T01 ([#17](https://github.com/rosariomoscato/walktape/issues/17)).

- **Base e perimetro** — worktree isolato inizialmente pulito su `d3ffc65`, poi
  riallineato a `origin/main` `8cdf16217f5fcd9670595fecd8fa6f63e8c82784` (merge
  della Vision #1, unico diff della base). Intervento manuale; `factory:hold` mantenuto.
- **Implementazione** — `BrowseQueries.kt` condivide i filtri parametrizzati esistenti.
  La prova SQLite conferma i limiti Unicode di `NOCASE`, `LIKE` e `lower()`.
  `LibrarySearch.kt` legge il cursore ordinato per titolo/ID su `Dispatchers.IO`,
  applica case folding ICU, decomposizione Unicode e rimozione dei segni combinanti,
  poi verifica tutti i token nei campi già ricercabili. La query testuale non entra
  nell'SQL. Le anteprime restituiscono fino a dieci risultati per tipo, le viste
  singole restituiscono pagine e il cursore può attraversare tutti i candidati
  quando i match sono rari. Nessuna modifica a Room 13, dipendenze o Android Auto.
- **Interfaccia** — `LibraryViewModel.kt`, `LibraryScreen.kt`, `BrowseComponents.kt`:
  campo immediato, debounce da 300 ms, risultati associati a profilo/query/filtri/tipo.
  Sezioni non vuote con titoli accessibili, chip Material3 da almeno 48 dp e stringhe
  IT/EN esistenti. Il tocco su un brano continua a usare Riproduci ora; gli altri tipi
  mantengono le rispettive destinazioni. La cancellazione ripristina la lista senza query.
- **Fixture** — Sullo SQLite dell'host, le query generate da `BrowseQueries.kt`
  hanno passato 40 combinazioni di tipo e filtri su 10.000 brani più 10 di un
  secondo profilo: equivalenza ai filtri precedenti, ordinamento a parità di titolo,
  offset, isolamento e argomenti letterali. Questo test misura solo SQL sull'host.
  Aggiunti `SearchCandidatesTest`, i casi Room/ICU su 10.000 brani e sui filtri in
  `BrowseInstrumentedTest`, e la regressione di tocco, query e cancellazione in
  `LibraryNavigationTest` con audio di prova su MockWebServer.
- **Gate finale** — `:app:assembleDebug :app:testDebugUnitTest :app:lintDebug
  :app:assembleDebugAndroidTest`, con JBR e Kotlin in-process: `BUILD SUCCESSFUL`
  in 10m45s. JVM: 205 passati, 2 opt-in Navidrome saltati. Lint: 0 errori,
  53 avvisi, nessuno nei file modificati. Verificata anche la presenza delle sei
  etichette IT/EN. Al primo tentativo la compilazione di androidTest ha rilevato
  che il DB Room non può essere chiuso con `use`; le fixture sono passate a
  `try/finally` prima del gate finale.
- **Residui** — Nessun AVD di test già avviato (`adb devices` vuoto); non eseguiti i test
  strumentati, il collaudo del cambio profilo durante la ricerca, i quattro tocchi
  di dettaglio o la prova UI/TalkBack a 360 dp/font 200% in IT/EN. Nessun telefono o
  Navidrome di proprietà utilizzato. UX02-T01 rimane aperto fino al collaudo Android.

## 2026-12-01 — Album omonimi contigui in «Riproduci artista»

Task: UX01-B01 ([#16](https://github.com/rosariomoscato/walktape/issues/16)).

- **Base** — Worktree pulito su `7d30c68`, verificato sul `main` remoto e
  come commit di merge della PR #18. Intervento manuale in OpenCode; issue
  `factory:hold`.
- **Riproduzione e verifica locale** — SQLite in memoria: prima della patch
  `artistAlbumSongs` restituiva `a1,b1,a2,b2` su due album omonimi dello stesso
  anno. Sullo schema Room 13 esportato, la fixture estesa ha riprodotto il
  difetto sulla query di base e confermato dopo la patch contiguità, disco/traccia,
  spareggio e stesso insieme di brani, con inserimento diretto e inverso,
  controllo del secondo profilo e del risultato vuoto.
- **Modifiche** — In `LibraryDao.kt` il solo `ORDER BY` di `artistAlbumSongs`
  aggiunge l'ID album dopo anno/titolo (anno nullo in coda, titolo `NOCASE`) e
  l'ID brano dopo disco/traccia. `ArtistAlbumSongsTest.kt` estende la regressione
  Room con album omonimi multidisco, tracce a pari posizione e isolamento per
  profilo/artista. Schema, dipendenze, player, shuffle e query Auto invariati.
- **Gate Gradle** — Primo avvio interrotto dal timeout di sessione dopo 120 s.
  Il secondo ha completato `assembleDebug` e `testDebugUnitTest` (205 superati,
  2 opt-in saltati); timeout a 20 minuti durante lint e packaging del test APK,
  dopo la compilazione dei sorgenti strumentati. Rilancio incrementale con tutti
  e quattro i task (`assembleDebug`, `testDebugUnitTest`, `lintDebug`,
  `assembleDebugAndroidTest`): `BUILD SUCCESSFUL` in 9m40s. Lint: 0 errori e
  53 avvisi, nessuno nei file modificati.
- **Collaudo aperto** — Suite strumentate e verifica della coda normale e casuale
  differite alla build Android cumulativa. Nessun dispositivo, AVD, server utente
  o credenziale di test utilizzato.

## 2026-12-01 — Collegamenti artista e album dai metadati

Task: UX02-T02 ([#19](https://github.com/rosariomoscato/walktape/issues/19)).

- **Base** — `origin/main` `28488f6c09c72f7e83c2a170ad1e47f8fdc9f655`,
  con #18 e #21. Presa in carico manuale con OpenCode, `factory:hold` mantenuto.
- **Identità** — `SongEntity.artistId` e `albumId` arrivano dai DTO traccia;
  l'artista dell'album usa `AlbumEntity.artistId`. I crediti compositi di
  `displayArtist` non sono collegati all'ID di un singolo artista. La coda
  usa l'ID brano dell'occorrenza per rileggere l'indice, anche per dati di coda
  salvati in precedenza. `LibraryDao` aggiunge solo un'osservazione per ID.
  Nessun ripiego per nome o titolo: i riferimenti assenti, non indicizzati
  o non verificabili restano testo. Controllo di profilo e destinazione al
  tocco; le pagine aperte dai nuovi link conservano il profilo di origine.
- **UI** — Azioni Material3 IT/EN con etichette distinte e target minimi
  48 dp (56 dp nel dettaglio brano). In coda sono nel menu dell'occorrenza.
  Nelle righe compatibili sono separate da play, selezione, preferiti e
  comandi playlist, e usano solo metadati già mostrati. In Ricerca/Tutti
  è disponibile solo il credito artista; in Dettaglio album → tracce e
  Panoramica → scaricati compare solo l'artista. Le righe di selezione
  nascondono i link. Il player mantiene il brano del dettaglio aperto e
  la posizione della lista della coda al ritorno; nel dettaglio le parole
  sincronizzate seguono il brano quando si passa ai testi.
- **Fixture** — `MetadataLinksTest` copre crediti compilation/compositi,
  ID omonimi, cambio profilo durante la risoluzione e destinazioni rimosse.
  Esteso il caso MockWebServer di `LibraryNavigationTest` con collegamenti
  ricerca/dettagli/coda, album e artisti omonimi, ritorno con query e coda
  intatte e destinazione rimossa mentre è aperta.
- **Gate finale su host** — `assembleDebug`, `testDebugUnitTest`, `lintDebug`
  e `assembleDebugAndroidTest` nello stesso avvio: `BUILD SUCCESSFUL` in
  14m28s (JBR, Kotlin in-process, due worker). JVM: 207 superati e 2 opt-in
  Navidrome saltati. Lint: 0 errori, 53 avvisi. La compilazione AndroidTest
  segnala anche l'uso deprecato di `AccessibilityNodeInfo.actions` nel
  nuovo helper di scorrimento. `git diff --check` e parità risorse IT/EN verificati.
- **Collaudo cumulativo aperto** — Eseguire il caso fixture su installazione
  pulita. Provare cambio profilo con destinazione aperta, coda compatta e
  affiancata, ritorno senza effetti su posizione/riproduzione, tocchi UX01
  e preferiti/selezione. Controllare TalkBack, target, layout a 360 dp/font
  200% e acquisire schermate IT/EN. Nessun dispositivo, emulatore o server
  personale utilizzato in questo incremento.

## 2026-12-01 — Mini-player tappabile

Task: UX02-T03 ([#20](https://github.com/rosariomoscato/walktape/issues/20)).

- **Base** — worktree pulito su `origin/main` verificato a
  `b333a8de3f2726c4d0deccb2b562aa5620a2acae`, con #18, #21 e #23.
  Presa in carico manuale con OpenCode, `factory:hold` mantenuto.
- **Interfaccia** — `PlaybackControls.kt` rende l'area titolo/artista un
  controllo cliccabile separato dal trasporto, alto almeno 48 dp. Usa
  `player_open` in IT/EN come etichetta dell'azione, lasciando titolo e artista
  nel testo accessibile. L'impaginazione esistente a una o due righe si applica
  anche con il rail. In `MainActivity.kt` freccia e metadati usano lo stesso
  callback, che legge la destinazione corrente al tocco per evitare una doppia
  apertura prima che la barra scompaia. Le condizioni di visibilità restano
  quelle esistenti.
- **Regressione** — il caso MockWebServer di `LibraryNavigationTest` ora
  verifica etichetta, metadati, dimensione del target, apertura con azione
  accessibile, ritorno alla ricerca con coda, posizione e stato invariati,
  visibilità e azioni Precedente/Successivo/Play/Pausa separate.
- **Gate su host** — `assembleDebug`, `testDebugUnitTest`, `lintDebug` e
  `assembleDebugAndroidTest` nello stesso avvio: `BUILD SUCCESSFUL` in 15m33s
  (JBR, Kotlin in-process, due worker). JVM: 207 superati e 2 opt-in Navidrome
  saltati. Lint: 0 errori e 53 avvisi, nessuno nei file modificati. APK debug
  e APK di test generati; `git diff --check` passato.
- **Collaudo cumulativo aperto** — la regressione strumentata (anche la prova
  sulla base senza azione cliccabile) è differita. Dopo il merge, eseguire il
  caso MockWebServer su installazione pulita e provare i tocchi singoli e rapidi
  su titolo/artista e freccia, anche durante l'ascolto. Verificare Indietro
  con un solo gesto, visibilità, TalkBack e layout a 360 dp/font 200% e con rail;
  acquisire schermate IT/EN. Nessun dispositivo, AVD o server personale
  utilizzato in questo incremento.

## 2026-12-01 — REL-UX02: preparazione v0.2.2

- `origin/main` e il debug privato provato dall'utente (0.2.1/code 5) coincidono
  alla base `acab8d86189f70f77d49cb5d507ff5ebf521b900`. Il preflight ha verificato
  v0.2.1 come latest e l'assenza del tag remoto v0.2.2. Root originale con
  modifiche preesistenti; lavoro nel solo worktree di sessione.
- Alle 14:36 l'utente ha riferito «mi sembra ok ma non ho fatto test 4»:
  riscontro generale positivo su ricerca raggruppata, collegamenti e mini-player
  sul debug privato. Il caso #16 (album omonimi) era già verificato su SQLite
  host e non era provabile con la sua libreria. Test strumentati compilati
  ma non eseguiti: l'AVD isolato non ha completato il boot. TalkBack e layout
  non attestati. #16/#17/#19/#20 restano aperte.
- Sorgente di build `443214b0b6513c74920164e0628dfafba84aafdc`: il diff
  applicativo è limitato a `versionName = "0.2.2"` e `versionCode = 6` in
  `app/build.gradle.kts`. Aggiunte le note v0.2.2 e aggiornati piano e memoria.
- Il riferimento pubblico v0.2.1, con hash APK coincidente con quello documentato,
  conferma firma v2 e SHA-256 certificato
  `60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c`.
  In assenza di `local/signing.env`, è stata verificata la keystore debug
  esistente risolta da Android: il certificato coincide con v0.2.1 e con il
  debug privato, anch'esso con firma v2 verificata. Il debug provato resta
  privato; nessuna prova su dispositivo, Navidrome o AVD in questa fase.
- `testDebugUnitTest`, `assembleDebug`, `lintRelease` e `assembleRelease`
  in un solo run Gradle: `BUILD SUCCESSFUL` in 19m01s. JVM: 207 passati, 2
  Navidrome opt-in saltati, 0 fallimenti. Lint release: 0 errori e 53 avvisi.
  Android debug (JVM, lint e build) verde sul primo head della PR #25
  ([run 46659690011](https://github.com/rosariomoscato/walktape/actions/runs/46659690011)).
- SHA-256 dell'output Gradle prima della firma:
  `524ecbb05f7a15a414283fd0fb164bd682664b498f5f124f9008ada815a11003`.
  Unico output release senza filtri. Allineamento `zipalign -c -P 16 4`
  verificato prima e dopo firma offline con la chiave esistente. `apksigner`
  conferma v2 e un solo firmatario con il certificato atteso; manifest
  `com.walktape.app`, 0.2.2/code 6, non debuggable, API minima 26 e target 36;
  ABI `arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64`. Il metadato AGP riporta
  `NO_VALID_GIT_FOUND` (revision non incorporata).
- Candidato locale `walktape-universal-0.2.2.apk` (20.031.714 byte) e
  `SHA256SUMS.txt` verificati, in `local/releases/v0.2.2/` ignorato:
  SHA-256 `799002806d8b33d6bcaadf1f0c5a3268eec67266af540b95711085e0e76a63a2`.
  Nessun collaudo utente sul candidato release, nessun tag, release o asset
  pubblicato. Dopo merge, verificare la revisione integrata e attendere il
  via del PM su quella revisione.

## 2026-12-01 — REL-UX02: pubblicazione v0.2.2

- PR #25 unita dal proprietario alle 14:14:37 UTC. Il commit integrato
  `d8ba9a2bb47b85939acd355edd02729eac7c1f7a` è figlio della base `acab8d8`
  e ha lo stesso albero `d36ecba48630c6f9a54bd72c70ffcb32f298ac6d` del head
  `541fdb8` verificato. Il diff dal sorgente di build `443214b` è solo
  documentale. [CI Android debug su main](https://github.com/rosariomoscato/walktape/actions/runs/46665149501)
  verde al primo tentativo. Dopo il via del PM, tag annotato sul commit
  integrato; riutilizzato lo stesso APK firmato già verificato.
- La bozza conteneva un solo APK universale e `SHA256SUMS.txt`. Entrambi
  riscaricati prima di pubblicare: digest, checksum e certificato v2
  coincidenti. [Release v0.2.2](https://github.com/rosariomoscato/walktape/releases/tag/v0.2.2)
  pubblicata come latest stabile alle 14:22:50 UTC.
- API latest, pagina e download dei due asset anonimi HTTP 200; SHA-256
  APK `799002806d8b33d6bcaadf1f0c5a3268eec67266af540b95711085e0e76a63a2`,
  i digest pubblici coincidono con i download. Firma v2 verificata di nuovo
  sul download pubblico con il certificato della v0.2.1. Nessuna nuova prova
  su dispositivo: regressioni strumentate, TalkBack e layout restano aperti
  in #16/#17/#19/#20.
