# Ændringslog – Hygge Games til Android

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
