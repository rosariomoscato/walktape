# WalkTape — firma e pubblicazione APK

## Artefatto v0.2.2

| Campo | Valore |
| --- | --- |
| Tag / commit integrato | `v0.2.2` / `d8ba9a2bb47b85939acd355edd02729eac7c1f7a` |
| Sorgente di build | `443214b0b6513c74920164e0628dfafba84aafdc` |
| Package / versione / code | `com.walktape.app` / `0.2.2` / `6` |
| Asset / dimensione | `walktape-universal-0.2.2.apk` / 20.031.714 byte |
| Tipo / Android minimo e target | release non debuggable / API 26 e 36 |
| ABI | arm64-v8a, armeabi-v7a, x86, x86_64 |
| SHA-256 APK | `799002806d8b33d6bcaadf1f0c5a3268eec67266af540b95711085e0e76a63a2` |
| SHA-256 certificato | `60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c` |

Il commit di build differisce dal tag solo per documentazione. L'albero del
tag coincide con quello della PR #25 verificata in CI; [Android debug su main](https://github.com/rosariomoscato/walktape/actions/runs/46665149501)
è riuscito prima della pubblicazione. AGP riporta `NO_VALID_GIT_FOUND`.
L'APK è stato allineato e firmato offline con la chiave debug locale già
approvata; il certificato coincide con v0.2.1. Nessuna ricompilazione dopo il merge.

[Release v0.2.2](https://github.com/rosariomoscato/walktape/releases/tag/v0.2.2)
stabile latest dal 2026-12-01 14:22:50 UTC. APK e `SHA256SUMS.txt` riscaricati
dalla bozza e poi senza autenticazione: digest e firma v2 coincidenti. API
latest, pagina e due asset pubblici hanno risposto HTTP 200.

## Artefatto v0.2.1

| Campo | Valore |
| --- | --- |
| Tag / commit sorgente | `v0.2.1` / `e05be745d71b6b5625d2fc6b306e23f9e62f537c` |
| Base della build | `2b91dd7c481fafc79ed961bad711d0b896e346c3` più il solo incremento di versione |
| Package / versione / code | `com.walktape.app` / `0.2.1` / `5` |
| Asset / dimensione | `walktape-universal-0.2.1.apk` / 19.954.899 byte |
| Tipo / Android minimo e target | release non debuggable / API 26 e 36 |
| ABI | arm64-v8a, armeabi-v7a, x86, x86_64 |
| SHA-256 APK | `f2f4a9ded79c1f99bde78b8fc105d90336f10de5b9b957d65f82e254207f288e` |
| SHA-256 certificato | `60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c` |

Il candidato approvato dopo il collaudo sul telefono è stato pubblicato byte per byte.
Il diff del commit rispetto alla base coincide con quello della build e cambia
esclusivamente `versionName` e `versionCode` in `app/build.gradle.kts`.
Il metadato VCS interno, `META-INF/version-control-info.textproto`, riporta
`NO_VALID_GIT_FOUND`. Per questa release il legame con la sorgente è documentato
dal diff verificato e dallo SHA-256 dell'APK provato. Un rebuild avrebbe cambiato
l'artefatto approvato.

Build release riuscita, 204 test JVM passati e due test Navidrome opt-in saltati.
Lint release con 0 errori e 53 avvisi. Firma V2, package, variante, versione e ABI
verificati. APK e checksum riscaricati dalla bozza e verificati. La release è
stabile latest dal 2026-12-01 08:45:13 UTC. Pagina, API latest, APK e checksum
hanno risposto HTTP 200 senza autenticazione. Il digest pubblico è identico
all'originale. [Release v0.2.1](https://github.com/rosariomoscato/walktape/releases/tag/v0.2.1).

## Artefatto v0.2.0

| Campo | Valore |
| --- | --- |
| Tag / commit sorgente | `v0.2.0` / `a02e728c5b56c6c5551bb397b407b95db7549e41` |
| Package | `com.walktape.app` |
| Versione / code | `0.2.0` / `4` |
| Asset | `walktape-universal-0.2.0.apk` |
| Tipo / dimensione | release non debuggable, minify disabilitato / 19.936.723 byte |
| Android minimo / target | API26 / API36 |
| ABI | arm64-v8a, armeabi-v7a, x86, x86_64 |
| SHA256 APK | `14319fe60dd45b63e88612171d8d6f220c8dbbbc64a5e9fe71bc7b0df9e78123` |
| Certificato SHA256 | `60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c` |

Build assembleRelease/lintRelease riuscita28m49s, lint0errori/46avvisi; JVM del codice
B04 invariato197/197 (task UP-TO-DATE). Dopo congelamento del commit, metadato VCS
e pacchetto rigenerati in29s: il revision incorporato nell'APK coincide con il commit
del tag. Manifest, quattro ABI, firmaV2 e certificato verificati sul file finale,
sul download draft e sul download pubblico anonimo. Room13 invariato.

[Release v0.2.0](https://github.com/rosariomoscato/walktape/releases/tag/v0.2.0)
pubblicata come normale latest il2026-10-18T21:01:58Z, due asset APK+SHA256SUMS.txt.
API latest anonimaHTTP200/tag0.2.0; APK pubblicoHTTP200 e digest identico alla tabella,
checksum pubblico coerente. L'installer interattivo sul telefono resta una prova
distinta; nessun aggiornamento forzato o disinstallazione necessari.

## Artefatto v0.1.1 (storico)

| Campo | Valore |
| --- | --- |
| Tag / sorgente | `v0.1.1` (commit identificato dal tag) |
| Package | `com.walktape.app` |
| Versione / code | `0.1.1` / `3` |
| Asset | `walktape-universal-0.1.1.apk` |
| SHA256 APK | `4a6149aa38ca36b06aa673f442fb900666afd0cc73d1b645404df12cd4f250ed` |
| Certificato SHA256 | `60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c` |

Build `assembleRelease lintRelease` riuscita in 12m41s; package/versione/code,
quattro ABI e firma V2 verificati sull'APK finale. Certificato identico alla v0.1.0:
aggiornamento in-place, senza disinstallare. Schema Room 13 incluso nei sorgenti.
Gli esiti di pubblicazione e download sono registrati in WORKLOG.md.

## Artefatto v0.1.0 (storico)

| Campo | Valore |
| --- | --- |
| Tag | `v0.1.0` |
| Commit sorgente | `afdb6a57e381c574b2df94e4d17446b90dc2dd39` |
| Package | `com.walktape.app` |
| Versione / code | `0.1.0` / `2` |
| Tipo | release, non debuggable, minify disabilitato |
| Android minimo / target | API26 / API36 |
| ABI incluse | `arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64` |
| Asset | `walktape-universal-0.1.0.apk` |
| SHA256 APK | `c1ccacb4632d39da11c4bd0344cbe092a90f1eca7d6badc253ca04be72668957` |
| Certificato SHA256 | `60e9a71f990819c44b2a07a6fc9254925a0d87414c36495f85feb9ffde7b178c` |

L'APK include splash, tasti ridistribuiti e gestione bassi per uscita D41. Il precedente
candidato locale con hash `139A391A…` non è l'artefatto di questa pubblicazione.
Il codice applicativo è quello del commit sorgente; gli aggiornamenti documentali della
pubblicazione sono successivi su `main`.

## Verifiche della distribuzione v0.1.0 (storico)

Release normale latest pubblicata il2026-10-17T19:31:05Z; API latest senza autenticazione
HTTP200 e tagv0.1.0, due soli asset APK+checksum. APK riscaricato pubblicamente:
HTTP200,19.914.927byte e SHA256 identico alla tabella. Checksum pubblico coerente;
firma/certificato verificati anche sul download precedente alla pubblicazione.
Passaggio debugcode2→releasecode2 installato sull'AOSP con marker dati conservato e
digest base.apk identico. Il dumpUI non è attestato come smoke completamente verde
per ANR di sistema dell'AVD: fallimenti e cleanup registrati nel WORKLOG.

## Chiave e configurazione locale

Per scelta dell'utente si riusa la chiave delle build debug iniziali come firma stabile,
così gli aggiornamenti in-place conservano i dati. Il certificato mostra `CN=Android Debug`;
la verifica d'identità usa il digest riportato sopra, non il nome del certificato.

`app/build.gradle.kts` legge facoltativamente **`local/signing.env`**, escluso da Git:

- `WALKTAPE_KEYSTORE`: percorso della keystore locale;
- `WALKTAPE_KEYSTORE_PASSWORD`, `WALKTAPE_KEY_ALIAS`, `WALKTAPE_KEY_PASSWORD`.

Keystore e password non vanno in documenti, log o repository. Conservare un backup
privato esterno al repository della keystore e della configurazione: perdere la chiave
impedisce gli aggiornamenti con la stessa identità. Una copia del solo APK non è un
backup della chiave. Le build eseguite altrove con una nuova chiave debug non sono
automaticamente compatibili con gli APK ufficiali.

## Build verificata

Toolchain e versioni fissate sono in [ARCHITECTURE.md](ARCHITECTURE.md).
Da PowerShell nella radice del progetto, con la configurazione locale pronta:

```powershell
$env:JAVA_HOME = "C:\Program Files\Android\Android Studio\jbr"
.\gradlew.bat :app:assembleRelease :app:lintRelease "-Dkotlin.compiler.execution.strategy=in-process" -Pkotlin.compiler.execution.strategy=in-process --max-workers=2 --console=plain

$apk = "app\build\outputs\apk\release\app-release.apk"
Get-FileHash $apk -Algorithm SHA256
& "$env:LOCALAPPDATA\Android\Sdk\build-tools\37.0.0\apksigner.bat" verify --verbose --print-certs $apk
```

Controllare package/versione, firma e variante release prima di distribuire; senza
configurazione firma non considerare pubblicabile un APK unsigned. Registrare il
commit sorgente e l'hash dell'artefatto effettivo, senza confonderli con build precedenti.
Congelare il commit sorgente prima della build: AGP incorpora il revision Git nell'APK.
Se il commit è stato creato dopo la prima build, rigenerare il metadato e il pacchetto
senza cambiare i sorgenti, poi ricalcolare l'hash e controllare il revision incorporato:

```powershell
.\gradlew.bat --no-configuration-cache :app:extractReleaseVersionControlInfo --rerun :app:assembleRelease "-Dkotlin.compiler.execution.strategy=in-process" -Pkotlin.compiler.execution.strategy=in-process --max-workers=2 --console=plain
```

## Pubblicazione del manutentore

Commit, push, tag, release e upload richiedono richiesta esplicita dell'utente.
Procedura della prima versione:

1. Congelare il commit sorgente, eseguire build e verifiche e preparare l'APK universal.
2. Preparare `SHA256SUMS.txt` (hash SHA256 e nome file) e aggiornare le note di rilascio.
3. Creare/pushare il tag sul commit sorgente; caricare APK e checksum in una release draft.
4. Riscaricare l'asset e confrontarne il digest, quindi pubblicare come release normale
   latest. L'API `/releases/latest` esclude draft e prerelease: usarle non rende
   automaticamente disponibile la release al controllo in-app.
5. Verificare URL pubblico, metadati e download; registrare gli esiti e fare commit/push
   della documentazione aggiornata.

Caricare **un solo APK universal** per release: più APK ambigui vengono rifiutati
dall'update checker. Il checksum `.txt` non interferisce con la selezione APK.
Non sostituire silenziosamente un APK già distribuito sotto lo stesso tag: per correggere
il pacchetto creare una nuova versione.

## Versioni successive

Incrementare **sia versionName sia versionCode** oltre quelli della release stabile e mantenere il
certificato delle release esistenti, come descritto in [UPDATES.md](UPDATES.md).
Un nuovo nome versione con code non crescente verrebbe comunque rifiutato dal verifier.

La pubblicazione non chiude i collaudi Auto/hardware residui: [note di rilascio](RELEASE_NOTES.md).
