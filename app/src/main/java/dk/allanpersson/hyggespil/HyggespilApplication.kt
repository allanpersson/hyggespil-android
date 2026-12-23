package dk.allanpersson.hyggespil

import android.app.Application
import com.twelvetesters.sdk.TwelveTesters
import com.twelvetesters.sdk.TwelveTestersConfig
import com.twelvetesters.sdk.TwelveTestersEnvironment

/* TwelveTesters SDK bruges kun i den lukkede test, så testere kan linke appen
   med en engangskode og få automatiske daglige check-ins. SDK'et skal fjernes
   igen (sammen med JitPack-linjen og afhængigheden) før en produktionsudgivelse. */
class HyggespilApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        TwelveTesters.initialize(
            this,
            TwelveTestersConfig(
                TwelveTestersEnvironment.Production(
                    apiBaseUrl = "https://twelvetesters.com",
                    appKey = "tt_app_I67AgjgxOWHU29t0GVMKzMtJ",
                ),
            ),
        )
    }
}
