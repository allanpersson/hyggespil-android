# Google Play – Hygge Games

Status pr. 24. december 2026.

## App og konto

| | |
|---|---|
| Udviklerkonto | Pepe Software (personlig konto, id `8820945240247995778`) |
| App | **Hygge Games** |
| App-id i Play Console | `4974273949173264374` |
| Pakkenavn | `dk.allanpersson.hyggespil` |
| Type / pris | Spil / gratis |
| Kategori | Spil › Trivia |
| Standardsprog | Engelsk (USA), dansk oversættelse tilføjet |
| Privatlivspolitik | https://allanpersson.github.io/hyggespil/privacy.html (dansk: `privacy-da.html`) |

## Første udgivelse – lukket test

Den personlige Play-konto kræver en lukket test med mindst **12 testere i 14 dage**, før der kan
ansøges om produktion.

- Spor: **Closed testing – Alpha** (`tracks/4698815585199844341`)
- Lande/regioner: alle 178
- Feedbackkanal: https://github.com/allanpersson/hyggespil/issues
- Release: **0.2.181** (versionCode `38100`, spilversion `0.2.181`) med TwelveTesters SDK 0.6.2
  og enheder ved frie svar samt samtidige talgæt i «Tættest på» og «Fugl, fisk eller midtimellem» er
  uploadet til den lukkede test og sendt til gennemgang 25. december 2026. Forrige release var
  **0.2.180** (versionCode `38000`), som blev godkendt og udgivet på sporet 25. december 2026, samt
  **0.2.179** (versionCode `37900`), **0.2.178** (versionCode `37800`), **0.2.177** (versionCode
  `37700`) og **0.2.176** (versionCode `37600`), som blev godkendt og udgivet på sporet 24.–25.
  december 2026. Før det var **0.2.175.2**
  (versionCode `37502`, spilversion `0.2.175`) med SDK 0.6.2, som blev uploadet 24. december
  2026. Før det var **0.2.175.1** (versionCode `37501`) med SDK 0.6.1, som blev uploadet
  23. december 2026 sammen med den opdaterede Data safety-erklæring og verificeret fra Google
  Play på en rigtig telefon. Før det var **0.2.174.7**
  (versionCode `37407`) med 🔞-kategorien helt fjernet, godkendt og udgivet på sporet 21. december
  2026 sammen med Google-gruppen `twelvetesters--closed-testing@googlegroups.com`. 0.2.174.5,
  0.2.174.6 og 0.2.175 var automatiske mellembyg og blev ikke uploadet til Play.
- Testere: e-mail-listen **Hygge Games testere** har 1 bruger (`allanpersson81@gmail.com`).
  Derudover er Google-gruppen **Hygge Games testere** (`hygge-games-testere@googlegroups.com`,
  https://groups.google.com/g/hygge-games-testere) oprettet med «Alle kan deltage» og valgt som
  testerliste (Google Groups) i Play Console. Status 21. december 2026: **3 medlemmer** (ejer,
  Timo og endnu et medlem tilmeldt 20. december). Testerne skal være medlem af gruppen og derefter
  tilmelde sig via opt-in-linket: https://play.google.com/apps/testing/dk.allanpersson.hyggespil

### Testerkanaler (gratis)

- **12apptesters.eu**: https://12apptesters.eu/app.php?id=81 (offentlig side) og
  https://12apptesters.eu/listing.php?id=81 (administration). Oprettet 19. december 2026; status
  21. december 2026: **1 af 12 testere** (Timo tilmeldt 19. december 2026, dag 14 er 2. januar 2027).
  Testere skal være medlem af Google-gruppen, tilmelde sig testen, installere appen og uploade et
  skærmbillede; udvikleren bekræfter skærmbilledet i «My area» på 12apptesters.
- **IndieDevTest**: https://indiedevtest.com/apps/cmxxjljg900g801pb2fln1yb8-hygge-games (oprettet
  21. december 2026 med logo og fem skærmbilleder). Gratis gensidig testning: første gennemførte test
  af en anden apps app giver 4 point, nok til 2 testere; derefter 2 point pr. test. Indtil der er 2
  point, står listen som «Open for testing», men er skjult fra Browse; del derfor gerne det direkte
  link.
- **AndroidTester.io**: https://www.androidtester.io/board/hygge-games-free-danish-party-game-quiz-riddles-word-games-needs-p668
  (gratis Board-post publiceret 21. december 2026 med egen Google Group som adgang). Ingen credits
  eller betaling nødvendig for selve posten.
- **Twelve Testers**: https://twelvetesters.com/apps/cmxxk51xy10bqn12sfv5xkc29 (oprettet 21.
  december 2026). Kræver gensidig testning og at gruppen
  `twelvetesters--closed-testing@googlegroups.com` er tilføjet til closed-testing-sporet i Play
  Console; ændringen er sendt til gennemgang sammen med 0.2.174.7. Allan er også meldt ind i deres
  Google Group. Status 23. december 2026: **5 aktive testere** på Hygge Games, **2 check-ins i dag**
  og **3 testere uden installation endnu** (Design Agency LLC, LucidBlur og MurtApps har fået en
  påmindelse via Twelve Testers); Allan tester fortsat partner-apps i gensidige sessioner. Daglige
  screenshot-check-ins er stadig påkrævet for partner-apps uden SDK’et; der findes ingen
  tester-side-automatik, og falske check-ins er i strid med reglerne.
- **TwelveTesters Android SDK**: godkendt og aktiveret 23. december 2026. SDK v0.6.2 (MIT, kun
  `INTERNET`-tilladelse) måler 15 sekunders forgrundstid pr. dag og erstatter testernes daglige
  screenshot-check-ins for den app, der har SDK’et indbygget. App-nøglen er oprettet under
  **Connect the SDK** og indbygget i `HyggespilApplication.kt` sammen med JitPack-repository og
  dependency i Gradle. 0.2.175.1 (SDK 0.6.1, versionCode 37501) blev verificeret fra Google Play på
  en rigtig telefon, og **Turn on SDK check-ins for testers** blev slået til 23. december 2026; SDK-
  siden viste 3 aktive linkede testere og 7 min. 29 sek. samlet tid 24. december 2026. SDK 0.6.2 er
  en valgfri opdatering, der henter en remote usage-sync-konfiguration (cachet med ETag) til brug
  efter check-in; daglige check-ins og app-nøgle/API/initialisering er uændrede. Den er indbygget i
  **0.2.175.2** (versionCode 37502) og videreført uændret i **0.2.176** (versionCode 37600),
  **0.2.177** (versionCode 37700), **0.2.178** (versionCode 37800), **0.2.179** (versionCode
  37900), **0.2.180** (versionCode 38000) og **0.2.181** (versionCode 38100); 0.2.181 er uploadet
  og sendt til gennemgang 25. december 2026.
  Data safety og privatlivspolitik
  (engelsk, dansk og `PRIVACY.md`) er opdateret med App activity › App interactions, App info and
  performance › Diagnostics og Device or other IDs (formål App functionality). SDK’et skal fjernes
  igen før en produktionsudgivelse.
- **Kræver Android-app/credits (ikke oprettet)**: Testers Community (gratis community-app, tjen
  credits ved at teste andres apps), Closed Test Pro (companion-app, test 12 apps for 60 credits),
  Get12Testers (test 3 apps = 60 credits), TestHiveClub (200 point), AndroidTesters.today (gratis
  bord, men kræver verificeringskode sendt til gruppeejeradressen; koden kom ikke frem 21. december).
  Reddit r/AndroidTesterBoard har en ugentlig «Weekly swap thread», som kræver en Reddit-konto.

## Erklæringer og butiksside (udfyldt)

- **Annoncer:** Ja, appen indeholder annoncer (AdMob-banner på forsiden, aldrig under spil)
- **Annoncerings-id:** Ja; formål: appfunktionalitet, analyse, annoncering/marketing, sikkerhed og
  svindelforebyggelse. Tilladelsen `com.google.android.gms.permission.AD_ID` er i manifestet.
- **Datasikkerhed:** Indsamles/deles: omtrentlig placering, appinteraktioner, crash logs,
  diagnostik samt enheds-id'er. Krypteret under overførsel. Ingen kontooprettelse.
  Formål: annoncering/marketing, analyse, svindelforebyggelse og sikkerhed. Med TwelveTesters
  SDK'et i closed-testing-builds indsamles desuden App activity › App interactions, App info and
  performance › Diagnostics og Device or other IDs (ikke delt, ikke behandlet kortvarigt, påkrævet)
  til formålet **App functionality**. Data slettes ikke automatisk efter 90 dage via en særlig
  slettefunktion; brugeren sletter lokale spildata ved at rydde appens data eller afinstallere.
- **Indholdsklassificering (IARC):** spørgeskemaet udfyldt ud fra Play-udgaven uden voksenafsnit.
  ESRB Teen, PEGI 12, USK 12, ACB Uegnet for børn (genereret af IARC).
- **Målgruppe:** 13-15, 16-17, 18+ (13+ og ældre)
- **Loginoplysninger:** ingen dele er begrænset af login (alt indhold kan tilgås uden konto)
- **Offentlige myndigheder, finansielle funktioner og sundhed:** Nej / ingen
- **Indhold:** voksenafsnittet og hele 🔞-kategorien er helt fjernet fra Play-bygget; kun Home
  Assistant-udgaven har voksenafsnittet (låst bag aldersbekræftelse og kode).

## Annoncer (AdMob)

- AdMob-kontoen er oprettet med betalingsprofil; kontoen afventer Googles godkendelse.
- App i AdMob: **Hygge Games** (Android), internt id `3725057665`
- App-id: `ca-app-pub-5955032566285392~3725057665`
- Bannerenhed «Hygge Games banner - hjem»: `ca-app-pub-5955032566285392/2005102682`
- ID'erne er sat som GitHub-secrets i `allanpersson/hyggespil-android` og bruges ved CI-byg.
- Google UMP viser samtykkedialog før annoncer; når UMP kræver det, vises linket «Annonceindstillinger»
  (engelsk: «Ad settings») på forsiden, så samtykket kan ændres eller trækkes tilbage.
- Efter Play-godkendelse: link AdMob-appen til butikssiden under **Appindstillinger → Oplysninger
  om appbutikker → Tilføj** og afvent AdMobs app-gennemgang.
- Byg uden secrets bruger Googles test-id'er og giver ingen indtjening.

## Byg og udgiv

```bash
gh workflow run "Android APK" -R allanpersson/hyggespil-android -f tving=true
```

Workflowet kopierer spillet fra `allanpersson/hyggespil`, renser alle spor af voksenafsnittet
(`p8.js`/`p9.js` erstattes af tomme filer, `ex_daily.js`, `ext.js`, `hs2.js`, `hs5.js`,
`index.html`, `backup.js` og `hs-cfg.js` renses, og rester af `q9.js`/`qa.js` beholdes kun som
generelle rettelser), indlæser AdMob-id'er fra secrets, bygger APK + AAB og lægger dem på
GitHub-releases. Både `tools/synk_spil.py` og en CI-kontrol stopper bygningen, hvis der findes
🔞-tekster eller voksenpuljer i assets.

Play-materialet ligger i `fastlane/metadata/android/en-US` og `da-DK` (tekster, ikon, feature-graphic
og seks skærmbilleder i 1080×1920). 24. december 2026 blev kort- og langbeskrivelserne på både
engelsk og dansk samt testerlisterne på 12apptesters, IndieDevTest, AndroidTester.io og Twelve
Testers opdateret med en international profil, en særskilt dansk sektion, en forklaring af ordet
hygge og invitationen til familiehygge derhjemme og på farten.

## Næste skridt

1. Følg Googles gennemgang af 0.2.181 (SDK 0.6.2), som er sendt til gennemgang 25. december 2026. Når den er godkendt: installer og åbn den én gang på telefonen, og lad testerne opdatere.
2. Følg op på testerne, så de installerer den nye version og linker SDK’et med engangskoden.
3. Få mindst 12 testere tilmeldt via Google-gruppen og testerkanalerne, og sørg for at de er aktive i 14 sammenhængende dage.
4. Overvåg nye SDK-versioner: `overvaag.yml` tjekker nu dagligt GitHub-repoet `twelvetesters/twelvetesters-android-sdk` og fejler, hvis en nyere version end den i `app/build.gradle.kts` findes (senest 0.6.2, 24. december 2026).
5. Link AdMob-appen til butikssiden og få AdMobs app-gennemgang.
6. Ansøg om produktion i Play Console, når 12 testere har været tilmeldt i 14 dage. **Fjern TwelveTesters SDK’et før produktionsudgivelsen.**
7. Efter produktion: overvåg anmeldelser, nedbrud og indtjening i Play Console og AdMob.
