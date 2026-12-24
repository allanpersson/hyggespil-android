"""Kopierer spillets filer ind i Android-appens assets.

Bruges både lokalt og i CI, så APK'en altid indeholder den nyeste version af spillet.

Play-udgaven indeholder ikke voksenafsnittet (18+). Ud over at erstatte
voksenpuljerne med tomme filer fjernes alle spor af afsnittet fra de øvrige
filer, så hverken data eller tekster findes i APK/AAB.

Kør:
    python tools/synk_spil.py [sti-til-hyggespil-repo]
"""
import os
import re
import shutil
import sys
import json

ROD = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SPIL = sys.argv[1] if len(sys.argv) > 1 else os.path.join(ROD, "..", "hyggespil-hacs")
KILDE = os.path.join(SPIL, "custom_components", "hyggespil", "www")
MÅL = os.path.join(ROD, "app", "src", "main", "assets", "www")

# Filer der hører til udvikleren eller brugeren og aldrig må med i en APK
UNDGÅ = {"extra.json", "ledger.json", "verify_state.json", "extra_pending.json",
         "hs-user-pools.js", "backup.js.local", "github.json", "secrets.json"}

if not os.path.isdir(KILDE):
    raise SystemExit(f"finder ikke spillets filer i {KILDE}")

shutil.rmtree(MÅL, ignore_errors=True)
os.makedirs(MÅL, exist_ok=True)

antal = 0
for base, mapper, filer in os.walk(KILDE):
    mapper[:] = [m for m in mapper if m not in {"__pycache__"}]
    for f in filer:
        if f in UNDGÅ or f.endswith(".pyc") or f.endswith(".bak"):
            continue
        src = os.path.join(base, f)
        rel = os.path.relpath(src, KILDE)
        dst = os.path.join(MÅL, rel)
        os.makedirs(os.path.dirname(dst), exist_ok=True)
        shutil.copy2(src, dst)
        antal += 1


def læs(rel):
    with open(os.path.join(MÅL, rel), encoding="utf-8") as h:
        return h.read()


def skriv(rel, tekst):
    with open(os.path.join(MÅL, rel), "w", encoding="utf-8", newline="\n") as h:
        h.write(tekst)


def kræv(tekst, gammel, ny, rel, antal=1):
    fundet = tekst.count(gammel)
    if fundet != antal:
        raise SystemExit(f"{rel}: forventede {antal} forekomster af {gammel[:70]!r}, fandt {fundet}")
    return tekst.replace(gammel, ny)


# ---- Play-udgaven: fjern voksenafsnittet (18+) helt ----

# Voksenpuljerne erstattes af tomme filer, så spillet stadig kan indlæse dem uden 404.
for voksenfil in ("p8.js", "p9.js"):
    skriv(voksenfil, "/* Tom i Android-udgaven. */\n")

# q9.js indeholder både voksenpuljer og en generel rettelse af lovtekster; behold kun rettelsen.
s = læs("q9.js")
i = s.find("PACK('")
if i < 0:
    raise SystemExit("q9.js: PACK-blok ikke fundet")
skriv("q9.js", s[:i].rstrip() + "\n")

# qa.js indeholder voksenpuljerne, «Grænseløs»-spillet og generelle rettelser (lovtekster,
# køn i Spillere-dialogen og stavefejl i mysterier). Behold kun de generelle dele.
s = læs("qa.js")
try:
    rp_slut = s.index("/* ---- Grænseløs:")
    køn_start = s.index("/* ---- spillernes køn")
    hard_start = s.index("/* ---- Grænseløs som eget spil ---- */")
    tryk_start = s.index("/* retter stavefejl i mysteriernes tekst")
    slut = s.rindex("})();")
except ValueError as fejl:
    raise SystemExit(f"qa.js: forventet struktur ikke fundet ({fejl})")
qa_renset = (
    s[:rp_slut]
    + "window.HS_FINISH=function(){f0&&f0();try{(DATA.law||[]).forEach(i=>{RP.forEach(p=>{"
    + "if(i.q)i.q=i.q.split(p[0]).join(p[1]);if(i.e)i.e=i.e.split(p[0]).join(p[1]);"
    + "i.o=i.o.map(o=>o.split(p[0]).join(p[1]))})})}catch(e){console.error('HS qa',e)}};\n\n"
    + s[køn_start:hard_start]
    + s[tryk_start:slut]
    + "})();\n"
)
skriv("qa.js", qa_renset)

# ex_daily.js: fjern voksenpakken A("xh", ...) (én komplet linje).
s = læs("ex_daily.js")
linjer = s.splitlines(keepends=True)
xh_linjer = [i for i, l in enumerate(linjer) if l.startswith('A("xh",')]
if len(xh_linjer) != 1:
    raise SystemExit(f'ex_daily.js: forventede 1 linje med A("xh", ...), fandt {len(xh_linjer)}')
del linjer[xh_linjer[0]]
skriv("ex_daily.js", "".join(linjer))

# ext.js: fjern voksenkortene, aldersporten, kodefunktionerne og velkomstkortet for voksne.
s = læs("ext.js")
s = kræv(s, "/* Hyggespil udvidelser v6 (nattens udgivelse 2026-11-16): ren tilfældig trækning, validering, pakker, nye spil, offline-kort, 🔞 */",
        "/* Hyggespil udvidelser v6: ren tilfældig trækning, validering, pakker, nye spil, offline-kort */", "ext.js")
s = kræv(s, ".xbtn{font-size:18px;padding:8px 14px}", "", "ext.js")
s = kræv(s, "const PLAIN=['never','likely','dare','deep','char','xr','xs','xh','xq','xn','julesjov','gamingleg'];",
        "const PLAIN=['never','likely','dare','deep','char','julesjov','gamingleg'];", "ext.js")
m = re.search(r"/\* ---- 🔞 XXX:.*?(?=/\* ---- første gangs start)", s, re.S)
if not m:
    raise SystemExit("ext.js: voksenblok ikke fundet")
s = s[:m.start()] + s[m.end():]
s = kræv(s,
        "/* ---- første gangs start: egen 🔞-kode + to spillere – ingen data fra udvikleren følger med ---- */\n"
        "const FMT='hs_forst';\n"
        "/* «første gang» styres af et eget mærke – 🔞-koden er valgfri og må ikke være\n"
        "   adgangsbillet til at komme i gang. */",
        "/* ---- første gangs start: to spillere – ingen data fra udvikleren følger med ---- */\n"
        "const FMT='hs_forst';", "ext.js")
m = re.search(r"\n \$\{UDEN_VOKSEN\?'':`<details class=\"onb-adult\">.*?</details>`\}\n </div>`;", s, re.S)
if not m:
    raise SystemExit("ext.js: velkomstkort for voksne ikke fundet")
s = s[:m.start()] + "\n </div>`;" + s[m.end():]
s = kræv(s, " if(d.querySelector('#fx'))d.querySelector('#fx').onclick=()=>{if(gem())gate()};\n", "", "ext.js")
skriv("ext.js", s)

# hs2.js: fjern gruppen «🔞 XXX» og det tilhørende «Random 🔞»-spil.
s = læs("hs2.js")
s = kræv(s, "const GRP_K='🧒 Børn & unge',GRP_X='🔞 XXX',GRP_R='🎲 Random';",
        "const GRP_K='🧒 Børn & unge',GRP_R='🎲 Random';", "hs2.js")
s = kræv(s, "(x.grp!==GRP_X&&x.grp!==GRP_K", "(x.grp!==GRP_K", "hs2.js")
s = kræv(s, ":mode==='mixkids'?x.grp===GRP_K:mode==='mixxxx'?x.grp===GRP_X:mode==='gamingmix'",
        ":mode==='mixkids'?x.grp===GRP_K:mode==='gamingmix'", "hs2.js")
s, n = re.subn(r"const XM=\{id:'mixxxx'[^\n]*\n", "", s)
if n != 1:
    raise SystemExit("hs2.js: XM-linjen blev ikke fundet præcis én gang")
s, n = re.subn(r"^function syncXMix\(\)\{[^\n]*\n", "", s, flags=re.M)
if n != 1:
    raise SystemExit("hs2.js: syncXMix blev ikke fundet præcis én gang")
s = kræv(s, " syncXMix();if(view==='home')MIX=null;", " if(view==='home')MIX=null;", "hs2.js")
s = kræv(s, "(undtagen 🔞 og børn)", "(undtagen børn)", "hs2.js")
skriv("hs2.js", s)

# hs5.js: fjern skjulningen af voksenknappen og omtalen i toppunktet.
s = læs("hs5.js")
s = kræv(s, "   - Er der en mindreårig (under 18) i gruppen, vises 🔞 slet ikke (og låses, hvis den var åben).\n", "", "hs5.js")
try:
    a = s.index("/* ---------- 🔞 vises aldrig")
    b = s.index("/* ---------- forsiden: børnespil")
except ValueError as fejl:
    raise SystemExit(f"hs5.js: forventet struktur ikke fundet ({fejl})")
s = s[:a] + s[b:]
skriv("hs5.js", s)

# index.html: fjern menupunktet «🔞 18+» og dets klik-håndtering.
s = læs("index.html")
s = kræv(s, "  +(window.hsVoksenSynlig&&hsVoksenSynlig()?'<button class=\"btn ghost\" data-m=\"voksen\">🔞 18+</button>':'')\n", "", "index.html")
s = kræv(s, "  else if(m==='voksen'&&window.hsVoksen)hsVoksen();\n", "", "index.html")
skriv("index.html", s)

# backup.js: fjern omtalen af voksenkoden og nøglen fra sikkerhedskopien.
s = læs("backup.js")
s = kræv(s, "   egne spørgsmål, glemte spil, 🔞-kode-kontrolsum). Kører helt udenfor nettet – teksten vises i et felt,",
        "   egne spørgsmål, glemte spil). Kører helt udenfor nettet – teksten vises i et felt,", "backup.js")
s = kræv(s, "const NØGLER=['hs_players','hs_own','hs_groups','hs_resume2','hs_xlock','hs_forst','hs_cfg','hs_feedback_sent','hs_errorlog'];",
        "const NØGLER=['hs_players','hs_own','hs_groups','hs_resume2','hs_forst','hs_cfg','hs_feedback_sent','hs_errorlog'];", "backup.js")
s = kræv(s, "💾 Alt sammen (spillere, point, sæsoner, egne spørgsmål, 🔞-kode) ligger kun på denne enhed.",
        "💾 Alt sammen (spillere, point, sæsoner, egne spørgsmål) ligger kun på denne enhed.", "backup.js")
skriv("backup.js", s)

# hs-cfg.js: kommentar uden omtale af voksenkoden.
s = læs("hs-cfg.js")
s = kræv(s, "/* Hyggespil: version, feedback-repo og SHA-256 (bruges til den selvvalgte 🔞-kode).",
        "/* Hyggespil: version, feedback-repo og SHA-256.", "hs-cfg.js")
skriv("hs-cfg.js", s)

# Spillet henter extra.json ved opstart; uden filen får man en 404 i loggen
with open(os.path.join(MÅL, "extra.json"), "w", encoding="utf-8") as h:
    json.dump({}, h)

# Appens egne flag: Android-appen kører lokalt og er Play-udgaven, så spillet
# skjuler Home Assistant- og Music Assistant-valg og links til køb uden for butikken.
with open(os.path.join(MÅL, "hs-app.js"), "w", encoding="utf-8") as h:
    h.write("window.HSA = { android: true, play: true };\n")

# ---- kontrol: der må ikke være spor af voksenafsnittet tilbage i Play-udgaven ----
FORBUDTE = [
    "\U0001F51E", "mixxxx", "hsVoksen", "hs_xlock", "XVOKSEN", "UDEN_VOKSEN",
    "udenVoksen", "Grænseløs", "Intime spørgsmål", "Kun for voksne", "For voksne (18+)",
    "PACK('xr'", "PACK('xs'", "PACK('xh'", "PACK('xq'", "PACK('xn'", 'A("xh"',
]
fundet = []
for base, mapper, filer in os.walk(MÅL):
    for f in filer:
        if not f.endswith((".js", ".html", ".json", ".txt")):
            continue
        p = os.path.join(base, f)
        with open(p, encoding="utf-8", errors="ignore") as h:
            tekst = h.read()
        for token in FORBUDTE:
            if token in tekst:
                fundet.append((os.path.relpath(p, MÅL), token))
if fundet:
    raise SystemExit("Play-udgaven indeholder stadig voksenindhold: "
                     + ", ".join(f"{f} ({t!r})" for f, t in fundet))

version = json.load(open(os.path.join(SPIL, "custom_components", "hyggespil", "manifest.json"),
                        encoding="utf-8"))["version"]
with open(os.path.join(ROD, "version.txt"), "w", encoding="utf-8") as h:
    h.write(version + "\n")

print(f"kopierede {antal} filer fra {KILDE} til assets/www (spilversion {version})")
