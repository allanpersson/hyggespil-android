# 🎲 Hygge Games til Android

Den officielle Android-app til [Hygge Games](https://github.com/allanpersson/hyggespil) - det
hyggelige selskabsspil til familie og venner, med en international engelsk sektion og en særskilt
dansk sektion. Spil derhjemme eller tag det med på farten.

**Hygge** er den danske kunst at være sammen i et roligt tempo - uden præstationspres, med tid til
hinanden og plads til at grine. Hygge Games er bygget op om netop det: én skærm, alle kan være med,
og samværet er vigtigere end pointene.

App'en er en let WebView-container omkring spillet og indeholder **spillets filer direkte i APK'en**,
så den kan spilles uden forbindelse til Home Assistant.

**Versionen følger spillet:** Android-udgivelsen har samme hovednummer som spillet (fx `0.2.174`).
Rettelser, der kun vedrører Android-appen, får et fjerde tal (`0.2.174.3`). CI tjekker jævnligt, om
der er en ny spilversion, den skal bygge.

**Seneste version:** `0.2.175.1` (versionCode `37501`).

## Google Play

Appen er oprettet i Google Play Console som den gratis app **Hygge Games**:

- **Pakkenavn:** `dk.allanpersson.hyggespil`
- **App-id i Play Console:** `4974273949173264374`
- **Kategori:** Spil › Trivia
- **Butiksside:** engelsk (standard) og dansk i `fastlane/metadata/android/`
- **Privatlivspolitik:** https://allanpersson.github.io/hyggespil/privacy.html (dansk: `privacy-da.html`)
- **Status:** Lukket test (Closed testing – Alpha) med 0.2.175.1 og 178 lande/regioner. Produktion
  kræver, at testsporet har mindst **12 tilmeldte testere i 14 dage**. Appen er også listet på
  gratis tester-boards: https://12apptesters.eu/app.php?id=81,
  https://indiedevtest.com/apps/cmxxjljg900g801pb2fln1yb8-hygge-games,
  https://www.androidtester.io/board/hygge-games-free-danish-party-game-quiz-riddles-word-games-needs-p668
  og https://twelvetesters.com/apps/cmxxk51xy10bqn12sfv5xkc29. Testerne skal melde sig ind i
  Google-gruppen https://groups.google.com/g/hygge-games-testere og derefter tilmelde sig via
  https://play.google.com/apps/testing/dk.allanpersson.hyggespil.

Play-udgaven indeholder **slet ikke voksenafsnittet eller 🔞-kategorien**. Ved bygningen renser
`tools/synk_spil.py` spillets filer, før de lægges i APK/AAB:

- `p8.js` og `p9.js` erstattes af tomme filer.
- `q9.js` og `qa.js` beholder kun generelle rettelser (lovtekster, køn i Spillere-dialogen og
  stavefejl); voksenpuljerne og «Grænseløs»-spillet fjernes.
- Voksenpakken `A("xh", …)` fjernes fra `ex_daily.js`.
- Voksenkortene, aldersporten, kodefunktionerne, menupunktet «🔞 18+» og omtalen af voksenkoden
  fjernes fra `ext.js`, `hs2.js`, `hs5.js`, `index.html`, `backup.js` og `hs-cfg.js`.

Både `synk_spil.py` og CI-workflowene (`apk.yml`, `validering.yml`) stopper bygningen, hvis der
stadig findes 🔞-tekster eller voksenpuljer i assets. Home Assistant-udgaven har fortsat
voksenafsnittet, låst bag aldersbekræftelse og en kode, brugeren selv vælger.

### Automatiske check-ins i den lukkede test (TwelveTesters SDK)

Closed-testing-builds indeholder **TwelveTesters Android SDK 0.6.1** fra JitPack
(`com.github.twelvetesters:twelvetesters-android-sdk:0.6.1`). Det initialiseres i
`HyggespilApplication.kt` med den offentlige app-nøgle fra Twelve Testers. Testere kan linke appen
med en engangskode og derefter få automatiske daglige check-ins efter 15 sekunders brug af appen;
screenshot-check-ins virker fortsat som alternativ. SDK'et bruger kun appens eksisterende
`INTERNET`-tilladelse og tager ikke skærmbilleder eller overvåger andre apps.

SDK'et er **kun til closed testing** og skal fjernes før produktion: afhængigheden i
`app/build.gradle.kts`, JitPack-linjen i `settings.gradle.kts`, `HyggespilApplication.kt` og
`android:name` i `AndroidManifest.xml`. Data safety i Play Console og privatlivspolitikken oplyser om
SDK'ets dataindsamling (App activity › App interactions, App info and performance › Diagnostics og
Device or other IDs, formål App functionality).

### Annoncer

Android-appen er gratis og viser **ét AdMob-banner nederst på forsiden** – aldrig under et spil.
Der vises ingen popup-, video- eller belønningsannoncer.

- **AdMob-app-id:** `ca-app-pub-5955032566285392~3725057665`
- **Banner-enhed:** `ca-app-pub-5955032566285392/2005102682`
- ID'erne sættes som GitHub-secrets `ADMOB_APP_ID` og `ADMOB_BANNER_ID` i dette repo og læses ind i
  manifestet og `BuildConfig` ved bygningen.
- Uden secrets bruges Googles officielle test-id'er, så udviklingsbyg ikke kan give indtjening.
- Google UMP (User Messaging Platform) indlæses før annoncer, og annoncer startes kun, når
  `canRequestAds()` er sand.
- Play-udgaven har tilladelsen `com.google.android.gms.permission.AD_ID`, og Data safety-erklæringen
  dækker AdMobs indsamling (omtrentlig placering, appinteraktioner, crash logs, diagnostik samt
  enheds-id'er).

## Hent og installer

### Google Play

Efter godkendelse af den lukkede test modtager testerne et link fra Play Console. Når appen er
tilgængelig i butikken, findes den på:

https://play.google.com/store/apps/details?id=dk.allanpersson.hyggespil

### Selvinstallation

1. Åbn [Releases](https://github.com/allanpersson/hyggespil-android/releases/latest).
2. Hent `hyggespil-x.y.z.apk`.
3. Åbn filen på telefonen og tillad «installér fra denne kilde», hvis Android spørger.

Hver release bygger både APK og AAB. AAB'en bruges til Google Play.

## Hvad virker

- Alle spil, puljer og opdateringer fra hovedprojektet
- Dansk oplæsning via telefonens egen **tekst-til-tale** (en bro til Androids TTS, da WebView ikke har stemmer)
- Indstillinger tilpasset telefonen: Music Assistant og Home Assistant-højttalere er skjult
- Musik, bip og spil-logik som i browseren
- Hardware- og gestus-tilbage går tilbage i appen, før appen lukkes
- Alt indhold ombrydes inden for skærmens bredde; musik kan altid slås fra
- Samtykkedialog til annoncer i EØS/UK/Schweiz via Google UMP samt et lille «Annonceindstillinger»-link på forsiden, så samtykket kan ændres
- Automatiske daglige check-ins i den lukkede test via TwelveTesters SDK (engangskode og 15 sekunders brug pr. dag; fjernes før produktion)

Home Assistant-funktioner (lys-automation, fælles rum, sensor) kræver, at spillet kører i Home
Assistants panel. App'en her er den **lokale** udgave til telefon og tablet.

## Byg selv

```bash
python tools/synk_spil.py ../hyggespil-hacs   # kopiér spillets filer ind i assets
gradle assembleRelease -PversionName=0.2.175.1   # APK
gradle bundleRelease -PversionName=0.2.175.1     # AAB til Play
```

CI gør det samme automatisk (`.github/workflows/apk.yml`) og lægger begge filer på en release med
spillets versionsnummer. Workflowet kræver Kotlin 2.4/AGP 8.13 og henter AdMob-id'er fra secrets.

Play-materialet (tekster, ikon, feature-graphic og seks telefonskærmsbilleder i 1080×1920) ligger i
`fastlane/metadata/android/en-US` og `fastlane/metadata/android/da-DK`. Se også
[docs/play-store.md](docs/play-store.md) for den samlede Play-vejledning.

## Links

- **Spillet:** https://github.com/allanpersson/hyggespil
- **Hovedprojektets README:** https://github.com/allanpersson/hyggespil#readme
- **Fejl og ønsker:** https://github.com/allanpersson/hyggespil/issues
- **Privatlivspolitik:** https://allanpersson.github.io/hyggespil/privacy.html

Licens: MIT · Udvikler: Allan Persson
