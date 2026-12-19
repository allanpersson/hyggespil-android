package dk.allanpersson.hyggespil

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.webkit.WebViewAssetLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import java.util.Locale

class MainActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var web: WebView
    private lateinit var root: LinearLayout
    private var annonce: AdView? = null
    private var privatlivKnap: TextView? = null
    private var hjem = true
    private var annoncerStartet = false
    private var tts: TextToSpeech? = null
    private var taleKlar = false

    /* Kun disse https-sider må åbnes uden for appen. Alt andet blokeres,
       så en fejl i indholdet ikke kan sende brugeren videre til ukendte sider. */
    private val tilladteVaerter = setOf("github.com", "buymeacoffee.com", "allanpersson.github.io")

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        /* Kant-til-kant: på Android 15+ tegnes siden under status- og
           navigationslinjen. Vi lægger selv sikkerhedsmargenen på rodlayoutet,
           så hverken topkort, fod eller annoncebanner forsvinder under systemlinjerne. */
        WindowCompat.setDecorFitsSystemWindows(window, false)
        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xFF0F0A24.toInt())
        }
        web = WebView(this)
        root.addView(web, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
        setContentView(root)

        /* Tilbageknappen (både hardware og gestus): spillet får først lov at lukke
           en dialog eller gå hjem fra et spil. Først hvis det ikke kan, lukkes appen. */
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                web.evaluateJavascript("(window.hsTilbage && window.hsTilbage()) ? '1' : '0'") { res ->
                    if (res != "1" && res != "\"1\"") finish()
                }
            }
        })
        web.setBackgroundColor(0xFF0F0A24.toInt())
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val b = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(b.left, b.top, b.right, b.bottom)
            insets
        }
        web.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            mediaPlaybackRequiresUserGesture = false
            allowFileAccess = false
            allowContentAccess = false
            allowFileAccessFromFileURLs = false
            allowUniversalAccessFromFileURLs = false
            javaScriptCanOpenWindowsAutomatically = false
            setSupportMultipleWindows(false)
            mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) safeBrowsingEnabled = true
            builtInZoomControls = false
            displayZoomControls = false
            textZoom = 100
        }
        WebView.setWebContentsDebuggingEnabled(BuildConfig.DEBUG)

        val loader = WebViewAssetLoader.Builder()
            .addPathHandler("/assets/", WebViewAssetLoader.AssetsPathHandler(this))
            .build()

        web.webViewClient = object : WebViewClient() {
            override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest) =
                loader.shouldInterceptRequest(request.url)

            override fun onPageFinished(view: WebView, url: String) {
                super.onPageFinished(view, url)
                indsætTaleBro()
                indsætAnnonceBro()
            }

            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                val u = request.url
                if (u.host == "appassets.androidplatform.net") return false
                /* Eksterne links åbnes kun, når de er https og på listen. */
                if (u.scheme == "https" && tilladteVaerter.contains(u.host)) {
                    startActivity(Intent(Intent.ACTION_VIEW, u))
                }
                return true
            }
        }

        web.addJavascriptInterface(this, "AndroidVaerktoej")
        web.loadUrl("https://appassets.androidplatform.net/assets/www/hs.html")

        startSamtykke()
    }

    /* Google UMP: spørger om samtykke (GDPR/EEA med mere), før annoncer startes.
       Uden samtykke vises ingen annoncer. */
    private fun startSamtykke() {
        val params = ConsentRequestParameters.Builder()
            .setTagForUnderAgeOfConsent(false)
            .build()
        val info = UserMessagingPlatform.getConsentInformation(this)
        info.requestConsentInfoUpdate(
            this,
            params,
            {
                UserMessagingPlatform.loadAndShowConsentFormIfRequired(this) {
                    if (info.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED) {
                        runOnUiThread { visPrivatlivsindstillinger() }
                    }
                    if (info.canRequestAds()) startAnnoncer()
                }
            },
            {
                if (info.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED) {
                    runOnUiThread { visPrivatlivsindstillinger() }
                }
                if (info.canRequestAds()) startAnnoncer()
            }
        )
    }

    /* I EØS/UK/Schweiz skal brugeren kunne ændre eller trække sit samtykke tilbage.
       Den lille tekstknap vises kun på forsiden og kun, når UMP kræver det. */
    private fun visPrivatlivsindstillinger() {
        if (privatlivKnap != null || isFinishing || isDestroyed) return
        val dansk = Locale.getDefault().language == "da"
        val knap = TextView(this).apply {
            text = if (dansk) "Annonceindstillinger" else "Ad settings"
            textSize = 12f
            setTextColor(0xFFB9B4D6.toInt())
            gravity = Gravity.CENTER
            setPadding(16, 6, 16, 10)
            setOnClickListener {
                UserMessagingPlatform.showPrivacyOptionsForm(this@MainActivity) { _ -> }
            }
        }
        val lp = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        root.addView(knap, lp)
        privatlivKnap = knap
        opdaterAnnonce()
    }

    private fun startAnnoncer() {
        if (annoncerStartet) return
        annoncerStartet = true
        val konfig = RequestConfiguration.Builder()
            .setMaxAdContentRating(RequestConfiguration.MAX_AD_CONTENT_RATING_PG)
            .build()
        MobileAds.setRequestConfiguration(konfig)
        MobileAds.initialize(this) {
            runOnUiThread { opretAnnonce() }
        }
    }

    /* Minimalt forstyrrende: én banner nederst, kun når spillet viser forsiden.
       Under selve spillet skjules den, så den ikke dækker spillefladen. */
    private fun opretAnnonce() {
        if (annonce != null || isFinishing || isDestroyed) return
        val adView = AdView(this)
        adView.adUnitId = BuildConfig.ADMOB_BANNER_ID
        adView.setAdSize(AdSize.BANNER)
        adView.loadAd(AdRequest.Builder().build())
        val lp = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        lp.gravity = Gravity.CENTER_HORIZONTAL
        root.addView(adView, lp)
        annonce = adView
        opdaterAnnonce()
    }

    private fun opdaterAnnonce() {
        val synlig = if (hjem) View.VISIBLE else View.GONE
        annonce?.visibility = synlig
        privatlivKnap?.visibility = synlig
    }

    @JavascriptInterface
    fun setHjem(erHjem: Boolean) {
        hjem = erHjem
        runOnUiThread { opdaterAnnonce() }
    }

    /* Android kan tale dansk, også hvor WebView'en ikke kan. Broen giver spillet
       en speechSynthesis, så oplæsningen virker uden Home Assistant. */
    private fun indsætTaleBro() {
        web.evaluateJavascript(
            """
            (function(){
              if (window.__androidTale) return; window.__androidTale = true;
              if (window.speechSynthesis && window.speechSynthesis.speak) return;
              window.SpeechSynthesisUtterance = window.SpeechSynthesisUtterance || function(t){ this.text=t; this.lang='da-DK'; this.rate=1; this.pitch=1; };
              window.speechSynthesis = {
                speak: function(u){ try { AndroidVaerktoej.tal(String((u&&u.text)||'')); } catch(e){} },
                cancel: function(){ try { AndroidVaerktoej.stopTale(); } catch(e){} },
                pause: function(){}, resume: function(){},
                getVoices: function(){ return []; },
                speaking: false, pending: false, paused: false
              };
            })();
            """.trimIndent(), null
        )
    }

    /* Fortæller Android, om spillskærmen viser forsiden (hvor banneret må vises)
       eller et spil (hvor det skjules). Wrapper render(), så det følger med uden
       ændringer i selve spillet. */
    private fun indsætAnnonceBro() {
        web.evaluateJavascript(
            """
            (function(){
              if (window.__androidAnnonceBro) return; window.__androidAnnonceBro = true;
              function opdater(){
                try { AndroidVaerktoej.setHjem(!!(window.hsSpil && window.hsSpil.view === 'home')); } catch(e){}
              }
              if (typeof window.render === 'function') {
                var r = window.render;
                window.render = function(){ opdater(); return r.apply(this, arguments); };
              }
              opdater();
            })();
            """.trimIndent(), null
        )
    }

    @JavascriptInterface
    fun tal(tekst: String) {
        if (!taleKlar || tekst.isBlank()) return
        tts?.speak(tekst, TextToSpeech.QUEUE_FLUSH, null, "hyggespil")
    }

    @JavascriptInterface
    fun stopTale() {
        tts?.stop()
    }

    override fun onInit(status: Int) {
        taleKlar = status == TextToSpeech.SUCCESS
        if (taleKlar) {
            tts?.language = Locale("da", "DK")
            tts?.setSpeechRate(1.0f)
        }
    }

    override fun onPause() {
        tts?.stop()
        super.onPause()
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        annonce?.destroy()
        annonce = null
        web.destroy()
        super.onDestroy()
    }
}
