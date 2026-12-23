# Google Play – Hygge Games

Status pr. 23. december 2026.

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
- Release: **0.2.174.7** (versionCode `37407`) med 🔞-kategorien helt fjernet er uploadet og sendt
  til gennemgang 21. december 2026; senest uploadede release før den var 0.2.174.4 (versionCode
  `37404`). 0.2.174.5 og 0.2.174.6 var automatiske mellembyg efter dokumentationsændringer og blev
  ikke uploadet til Play. Ændringen «Add 1 Google Group: twelvetesters--closed-testing@googlegroups.com»
  blev sendt sammen med releasen, så begge dele gennemgås samlet.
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
  Google Group. Status 23. december 2026: **3 aktive testere** på Hygge Games (LucidBlur, MurtApps
  og Marketpro) og **3 gensidige sessioner**, hvor Allan tester Marketpros, MurtApps’ og LucidBlurs
  apps; dagens check-ins var klaret.
- **TwelveTesters Android SDK**: SDK v0.6.1 (MIT, kun `INTERNET`-tilladelse) måler 15 sekunders
  forgrundstid pr. dag og kan erstatte testernes daglige screenshot-check-ins for den app, der har
  SDK’et indbygget. SDK’et er dog **«Coming Soon»** og kræver ventelisteadgang. Hygge Games er
  tilmeldt ventelisten 23. december 2026 (Kotlin) med ønske om automatiske check-ins både for
  testere af Hygge Games og – hvis muligt – når Allan tester partner-apps. Når adgangen åbnes, skal
  appKey hentes under **Connect the SDK**, SDK’et bygges ind i et nyt closed-testing-build (og
  fjernes igen før produktion), og Data safety + privatlivspolitik opdateres med App activity › App
  interactions, App info and performance › Diagnostics og Device or other IDs (formål App
  functionality). Indtil da er daglige screenshot-check-ins stadig påkrævet for partner-apps uden
  SDK’et; der findes ingen tester-side-automatik, og falske check-ins er i strid med reglerne.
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
  Formål: annoncering/marketing, analyse, svindelforebyggelse og sikkerhed. Ikke behandlet
  kortvarigt. Data slettes ikke automatisk efter 90 dage via en særlig slettefunktion; brugeren
  sletter lokale spildata ved at rydde appens data eller afinstallere.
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
og seks skærmbilleder i 1080×1920).

## Næste skridt

1. Få mindst 12 testere tilmeldt via Google-gruppen og 12apptesters (eller andre gratis testerkanaler), og sørg for at de er aktive i 14 sammenhængende dage.
2. Upload 0.2.174.7 (uden 🔞-kategorien) til den lukkede test og afvent gennemgang.
3. Link AdMob-appen til butikssiden og få AdMobs app-gennemgang.
4. Ansøg om produktion i Play Console, når 12 testere har været tilmeldt i 14 dage.
5. Efter produktion: overvåg anmeldelser, nedbrud og indtjening i Play Console og AdMob.
