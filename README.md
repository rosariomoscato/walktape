# WalkTape

<p align="center">
  <img src="videos/walktape-la-tua-musica/assets/illustrations/02-mixtape.png" alt="Illustrazione originale della cassetta musicale WalkTape, usata nel video di presentazione" width="360">
</p>

Player Android nativo per [Navidrome](https://www.navidrome.org), con un'identità visiva ispirata al Sony Walkman TPS-L2: scocca blu, tasti meccanici, cassetta con bobine che girano solo quando suona.

Open source (licenza MIT), nessuna pubblicità, nessuna telemetria, nessun account aggiuntivo: la tua musica resta sul tuo server.

**Versione corrente: [v0.2.2](https://github.com/rosariomoscato/walktape/releases/tag/v0.2.2)** (`versionCode 6`, pubblicata il 1 dicembre 2026)
— [Scarica APK universal](https://github.com/rosariomoscato/walktape/releases/download/v0.2.2/walktape-universal-0.2.2.apk)
· [Novità e verifiche](docs/RELEASE_NOTES.md)

## Cos'è

WalkTape riproduce la libreria del tuo server Navidrome sul telefono (e in Android Auto) con:

- **Profili multipli** con credenziali protette (Android Keystore): password, oppure chiave API
  OpenSubsonic (estensione `apiKeyAuthentication`) sui server che la supportano; dati e download isolati per profilo.
- **Libreria completa**: album, artisti, brani, generi, playlist, preferiti, testi; ordinamenti persistenti.
- **Ricerca locale**: in Tutti i risultati sono raggruppati per tipo (artisti, album, brani, generi e playlist), con chip per accedere agli elenchi paginati. La ricerca ignora maiuscole e accenti, richiede tutte le parole digitate in qualsiasi ordine e attende 300 ms dopo la digitazione prima di aggiornare i risultati.
- **Navigazione e ascolto rapidi**: un tocco avvia un brano nei risultati di ricerca, nei generi, nei preferiti della Panoramica e nella cronologia (se ancora in libreria), senza sostituire la coda. Dalla pagina artista e dall'elenco di tutti i brani preferiti si può avviare la riproduzione in ordine o casuale. In Riproduci artista le tracce di album omonimi dello stesso anno restano raggruppate per album.
- **Collegamenti ai metadati**: accesso alle pagine di artista e album dai metadati mostrati, anche dalla coda, quando gli ID corrispondenti sono disponibili e verificabili nell'indice del profilo. Un tocco su titolo o artista nel mini-player apre il player completo.
- **Tre modelli del player**: TPS-L2 predefinito, WM-2 Argento tecnico e WM-F5 Sports giallo; scelta persistente in Impostazioni → Aspetto, indipendente dal tema e dalla riproduzione. Coda con occorrenze distinte, shuffle/ripetizione, timer di ascolto, dissolvenza incrociata opzionale, ReplayGain, equalizzatore, effetto cassetta (tutti inizialmente spenti: suono pulito predefinito).
- **Rinforzo bassi** opzionale per cuffie: sospeso su altoparlante o uscita non rilevata, con avviso e preferenza conservata; resa dipendente dal dispositivo, nessuna compensazione automatica del volume.
- **Offline reale**: download di brani/album/playlist, cache limitata, modifiche offline a playlist/preferiti con recupero e gestione dei conflitti.
- **Ascolti** inviati a Navidrome con deduplica locale e recupero offline; nessuna garanzia exactly-once se il server accetta l'evento ma la risposta si perde.
- **Android Auto** nell'interfaccia prevista dalla piattaforma.
- **Backup/trasferimento** senza credenziali né audio, diagnostica esportabile con oscuramento dei dati sensibili, aggiornamenti da GitHub Releases solo in HTTPS con verifica del checksum pubblicato e della firma.
- Italiano/inglese, chiaro/scuro/sistema, accessibilità (TalkBack, font ingranditi, movimento ridotto), telefono e tablet.

## Requisiti

- Android 8.0 (API 26) o successivo; collaudi hardware su Motorola G55 con Android 16.
- Un server [Navidrome](https://www.navidrome.org) raggiungibile dal telefono:
  - in **LAN** (stessa rete Wi-Fi), oppure
  - via **[Tailscale](https://tailscale.com)** o altra VPN: WalkTape non configura la VPN, la usa se già attiva.
- HTTPS supportato; HTTP è possibile solo con consenso esplicito per profilo (l'app indica
  il tipo di connessione). Su HTTP chi intercetta il traffico può catturare un dato
  equivalente alla password: preferisci HTTPS, una VPN come Tailscale o, dove il server la
  supporta, una chiave API revocabile.
- Compatibilità dichiarata: **solo Navidrome** (API Subsonic/OpenSubsonic).

## Installazione

WalkTape non è su Google Play. L'APK firmato è distribuito tramite
[GitHub Releases](https://github.com/rosariomoscato/walktape/releases).

1. Scarica l'APK universale firmato [walktape-universal-0.2.2.apk](https://github.com/rosariomoscato/walktape/releases/download/v0.2.2/walktape-universal-0.2.2.apk). Il relativo hash SHA-256 è nel file [SHA256SUMS.txt](https://github.com/rosariomoscato/walktape/releases/download/v0.2.2/SHA256SUMS.txt) della stessa release.
2. Aprilo sul telefono e conferma l'installazione (Android può chiedere il permesso di installare app sconosciute al browser o al gestore file usato).
3. Al primo avvio: aggiungi il profilo con URL, utente e password Navidrome (o scansiona il QR generato da un altro dispositivo).

**Avviso firme**: ogni APK è firmato con la stessa chiave. Un aggiornamento installato sopra una versione precedente deve avere firma e package identici: l'app verifica tutto questo prima di proporti l'installazione. Se in passato hai installato una build di sviluppo con firma diversa, Android richiederà la disinstallazione (con perdita dei dati dell'app, mai della musica sul server).

Guida dettagliata: [docs/INSTALL.md](docs/INSTALL.md).

**Per chi usa già una versione ufficiale precedente**, la v0.2.2
(`versionCode 6`) è disponibile su GitHub Releases. Usa Impostazioni → Aggiornamenti app →
Controlla aggiornamenti, oppure apri l'APK e installalo sopra la versione esistente.
Il download pubblico, il checksum e la firma dell'APK sono stati verificati;
l'installazione del nuovo APK e il percorso di aggiornamento in-app sul telefono restano da verificare.

## Limiti

- Solo Navidrome (nessun altro server OpenSubsonic dichiarato/verificato).
- Nessun Play Store, nessun servizio cloud WalkTape, nessuna sincronizzazione automatica tra telefoni.
- I download vivono nella memoria privata dell'app: disinstallare significa rimuoverli (per questo il backup contiene la lista, non i file).
- File locali indipendenti e Cast/DLNA restano nel [backlog](PLAN.md). Le due skin aggiuntive sono disponibili dalla v0.2.0.
- Per ricerca raggruppata, collegamenti e mini-player il collaudo cumulativo debug sul telefono ha ricevuto un riscontro generale positivo. Il raggruppamento degli album omonimi è stato verificato con SQLite su host, ma non sul telefono. I test strumentati Android sono stati compilati ma non eseguiti per mancato avvio dell'emulatore; restano da verificare TalkBack, layout e parte dei percorsi di ascolto introdotti nella versione precedente.
- Restano collaudi aperti su Android Auto in auto/DHU e parti della matrice hardware,
  batteria, accessibilità e trasferimento backup: dettaglio nelle [note di rilascio](docs/RELEASE_NOTES.md).

## Documentazione

- [Installazione e Tailscale](docs/INSTALL.md)
- [Android Auto](docs/ANDROID_AUTO.md)
- [Backup e trasferimento](docs/BACKUP.md)
- [Aggiornamenti](docs/UPDATES.md)
- [Diagnostica](docs/DIAGNOSTICS.md)
- [Privacy](docs/PRIVACY.md)
- [Note di rilascio e verifiche](docs/RELEASE_NOTES.md)
- [Firma, checksum e processo di pubblicazione](docs/RELEASING.md)
- [Architettura](docs/ARCHITECTURE.md) e [design system](DESIGN.md)

## Privacy in breve

Nessuna telemetria, nessun invio automatico di diagnostica, nessun tracker. L'app comunica
con il server Navidrome configurato (anche per sincronizzazione e ascolti) e con GitHub
per gli aggiornamenti, manualmente o con controllo automatico facoltativo. Diagnostica
e backup escludono password/token. Dettagli: [docs/PRIVACY.md](docs/PRIVACY.md).

## Sviluppo

Kotlin, Jetpack Compose, Media3/ExoPlayer, Room, WorkManager. Build con Android Studio / Gradle:

```powershell
.\gradlew.bat :app:assembleDebug
```

Stato del progetto, wave e verifiche: [PLAN.md](PLAN.md), [WORKLOG.md](WORKLOG.md).

Il modello del lettore è una preferenza di dispositivo inclusa nei backup manuali.
I backup precedenti e gli ID di modello sconosciuti usano TPS-L2; il cambio modello
conserva coda, posizione e impostazioni audio.

## Licenza

[MIT](LICENSE) — © 2026 Rosario Moscato - handcrafted by a human, upgraded by agents.
