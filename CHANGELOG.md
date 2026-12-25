# Ændringslog – Hygge Games til Android

## 0.2.181 (25. december 2026)

- Enhed (fx km, kg eller meter) vises nu på frie spørgsmål i Spil sammen og sammen med facit.
- «Tættest på» og «Fugl, fisk eller midtimellem» er nu fælles gæt-spil, hvor alle svarer samtidig fra hver sin telefon. Når alle har gættet – eller værten trykker «Afslør nu» – vises facit, og den tætteste får point.
- Release 0.2.181 (versionCode `38100`, bygget på spilversion `0.2.181`) med TwelveTesters SDK 0.6.2 er bygget, verificeret og uploadet til den lukkede test og sendt til gennemgang 25. december 2026.

## 0.2.180 (25. december 2026)

- Frie svar i Spil sammen: den spiller, hvis tur det er, får nu et svarfelt og en «Svar»-knap. Rigtigt eller forkert svar vises med point.
- «Næste →» virker igen. Tidligere blev selve klik-hændelsen sendt videre som puljenavn, så spillet sagde «Puljen er tom».
- Frie svar understøttes nu også i Home Assistant-rummet.
- Release 0.2.180 (versionCode `38000`, bygget på spilversion `0.2.180`) med TwelveTesters SDK 0.6.2 er bygget, verificeret og uploadet til den lukkede test og sendt til gennemgang 25. december 2026.

## 0.2.179 (24. december 2026)

- Spil sammen virker igen: forbindelsen bruger nu åbne ntfy-kompatible servere med automatisk reserveserver og viser forståelige fejl i stedet for «Failed to fetch».
- Nemmere rum: opret eller deltag med kode, kopiér koden, live deltagerliste, og værten vælger spil direkte fra det normale spiloverblik i stedet for en dropdown i rummet.
- Rummet er koblet til grupper og personer: værtsnavn vælges fra gruppens spillere, gæster kan vælge kendte personer, og deltagerne deler spørgsmålshistorik på navnet.
- Opdateret privatlivspolitik og dokumentation til de åbne beskedtjenester.
- Release 0.2.179 (versionCode `37900`, bygget på spilversion `0.2.179`) med TwelveTesters SDK 0.6.2 er bygget, verificeret og uploadet til den lukkede test og sendt til gennemgang 24. december 2026.

## 0.2.178 (24. december 2026)

- Ny første-gangs onboarding: vælg gruppe, spillere med valgfri alder samt læs-op- og lydindstillinger. Sprog kan vælges med det samme, og udkast bevares ved sprogskift.
- Grupper: ny gruppe oprettes nu i en sikker visning med «Tilbage», så intet oprettes ved et uheld. Spillerne fra den nuværende gruppe er valgt på forvejen, og den nuværende gruppe kan slettes, hvis der er flere grupper.
- Spillere: tydeligere spillervindue med «Spillere i gruppen», «Opret ny person» og «Kendte personer – tilføj til gruppen». Samme person kan være i flere grupper, og spørgsmålshistorikken deles på navnet.
- Opdateret synkronisering til Android, så den nye onboarding også fjerner voksenafsnittet helt i Play-bygget.
- Release 0.2.178 (versionCode `37800`, bygget på spilversion `0.2.178`) med TwelveTesters SDK 0.6.2 er bygget, verificeret og uploadet til den lukkede test og sendt til gennemgang 24. december 2026.

## 0.2.177 (24. december 2026)

- Rettet talformat i gæt-spillene: både komma og punktum accepteres som decimal (fx 42,195 og 42.195), så 42.195 ikke længere tolkes som 42195 (toogfyrre tusind).
- Spørgsmål i talpuljen gentages ikke længere på tværs af «Tættest på» og «Fugl, fisk eller midtimellem», før puljen er tom; nære dubletter i tal- og børnepuljerne er fjernet.
- Alle tal-spørgsmål har nu en enhed, som vises tydeligt under spørgsmålet og i inputfeltet; årstal og atomnumre har fået enhed.
- Rettet planet-spørgsmålene, så Mars og Merkur bruger «jorddage» i stedet for «dage».
- Spilskærmen er gjort mere kompakt på telefoner, så indholdet passer uden unødig scroll, og Android-statusområdet bruger mindre plads.
- Release 0.2.177 (versionCode `37700`, bygget på spilversion `0.2.177`) med TwelveTesters SDK 0.6.2 er bygget, verificeret og uploadet til den lukkede test og sendt til gennemgang 24. december 2026.

## 0.2.176 (24. december 2026)

- Rettet værktøjslinjen, der kunne dække første linje af et spørgsmål: kortet placeres nu altid lige under den faste bjælke.
- Engelsk tilstand: indstillingsdialogen er nu helt oversat (overskrift, knapper, hjælpetekster, lyde, toasts og værktøjstip), og True/false-spillet beholder engelske labels, «Reveal!», resultattekster og «Next →» efter omfordeling.
- Release 0.2.176 (versionCode `37600`, bygget på spilversion `0.2.176`) med TwelveTesters SDK 0.6.2 er bygget, verificeret og uploadet til den lukkede test og sendt til gennemgang 24. december 2026.

## 0.2.175.2 (24. december 2026)

- TwelveTesters Android SDK opdateret fra 0.6.1 til **0.6.2**: henter en remote usage-sync-konfiguration fra `/api/sdk/v1/config` (cachet med ETag), som kun anvendes på usage-upload efter check-in; daglige check-ins på 15 sekunder er uændrede, og der faldes tilbage til indbyggede standarder, hvis konfigurationen ikke er tilgængelig. App-nøgle, API-adresse og initialisering er uændrede.
- Release 0.2.175.2 (versionCode `37502`, bygget på spilversion `0.2.175`) er uploadet til den lukkede test og sendt til gennemgang 24. december 2026.
- Overvågningsworkflowet `overvaag.yml` tjekker nu dagligt GitHub for en nyere TwelveTesters SDK-version og fejler, hvis appen ikke bruger den nyeste.

## 0.2.175.1 (23. december 2026)

- TwelveTesters Android SDK 0.6.1 tilføjet til closed-testing-builds: `HyggespilApplication` initialiserer SDK'et med den offentlige app-nøgle, og JitPack/dependency er tilføjet. Testere kan linke appen med en engangskode og få automatiske daglige check-ins efter 15 sekunders brug; screenshot-check-ins virker fortsat.
- SDK'et bruger kun `INTERNET`-tilladelsen og er kun til closed testing – det skal fjernes igen før produktion.
- Privatlivspolitik (engelsk og dansk) og `PRIVACY.md` opdateret med SDK'ets dataindsamling; Data safety i Play Console opdateres med App activity › App interactions, App info and performance › Diagnostics og Device or other IDs (formål App functionality).
- Release 0.2.175.1 (versionCode `37501`, bygget på spilversion `0.2.175`) er uploadet til den lukkede test 23. december 2026 sammen med den opdaterede Data safety-erklæring og sendt til gennemgang.
- Butiksbeskrivelser og testerlister opdateret 24. december 2026 med en international profil, en særskilt dansk sektion og en forklaring af begrebet hygge – målrettet både engelsksprogede og danske spillere.

## 0.2.174.7 (21. december 2026)

- 🔞-kategorien er nu fjernet helt fra Play-udgaven – ikke blot slået fra: voksenpuljerne i `ex_daily.js`, `p8.js`, `p9.js`, `q9.js` og `qa.js`, voksenkortene og aldersporten i `ext.js`, menupunktet «🔞 18+» i `index.html` samt rester i `hs2.js`, `hs5.js`, `backup.js` og `hs-cfg.js` renses væk ved bygningen.
- `tools/synk_spil.py` og CI-workflowene (`apk.yml`, `validering.yml`) kontrollerer, at ingen 🔞-tekster eller voksenpuljer findes i assets; bygningen stopper, hvis noget slipper igennem.
- Generelle rettelser fra `q9.js` og `qa.js` (lovtekster, køn i Spillere-dialogen og stavefejl i mysterier) bevares i Play-udgaven.
- Release 0.2.174.7 (versionCode `37407`) med 🔞-kategorien helt fjernet uploades til den lukkede test. (0.2.174.5 og 0.2.174.6 var automatiske mellembyg uden nye Play-ændringer.)

## 0.2.174.4 (19. december 2026)

- Tilføjet «Annonceindstillinger»/«Ad settings»-link på forsiden, når Google UMP kræver det, så samtykket kan ændres eller trækkes tilbage. Linket skjules under spil ligesom banneret.
- Release 0.2.174.4 (versionCode `37404`) med rigtige AdMob-id'er sendt til gennemgang i den lukkede test.

## 0.2.174.3 (19. december 2026)

- Rigtige AdMob-id'er sat via GitHub-secrets (app-id `ca-app-pub-5955032566285392~3725057665` og banner `ca-app-pub-5955032566285392/2005102682`); test-id'er bruges kun uden secrets.
- Play-udgaven sender ikke voksentekster med: voksenafsnittet er slået fra, og `p8.js`, `p9.js`, `q9.js` og `qa.js` erstattes af tomme stumper ved bygning.
- Opdateret README, Play-vejledning og fastlane-metadata på engelsk og dansk med ikon, feature-graphic og seks skærmsbilleder.
- Lukket test på Google Play med 178 lande/regioner sendt til gennemgang.

## 0.2.174.2 (18. december 2026)

- Første Play-egnede byg med AdMob-banner på forsiden, Google UMP-samtykke, tilbageknap og fjernelse af voksenafsnittet i Play-udgaven.
- Android-uploadnøgle sat som GitHub-secrets; AAB bygges og signeres i CI.
- Kotlin 2.4.21, AGP 8.13.2 og play-services-ads 25.6.0 med UMP 4.0.0.
- Play Console: app-content-erklæringer (annoncer, annoncerings-id, datasikkerhed, aldersvurdering, målgruppe, privatlivspolitik), butiksside og lukket test klargjort.

## 0.2.174 (15. december 2026)

- Første offentlige udgivelse af spillets version 0.2.174 til Android (APK/AAB).
