package bd.emonindustry.cyberguardian29a

import android.app.Activity
import android.os.Bundle
import android.os.Build
import android.content.Intent
import android.net.Uri
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.JavascriptInterface
import java.security.MessageDigest
import org.json.JSONObject

class DreamyDashboardActivity : Activity() {
    private lateinit var web: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.allowFileAccess = true
        web.settings.allowContentAccess = true
        web.settings.allowFileAccessFromFileURLs = false
        web.settings.allowUniversalAccessFromFileURLs = false
        web.webViewClient = WebViewClient()
        web.addJavascriptInterface(Bridge(), "Android")

        setContentView(web)
        web.loadUrl("file:///android_asset/29a-dashboard/index.html")
    }

    inner class Bridge {
        @JavascriptInterface
        fun deviceInfo(): String {
            val obj = JSONObject()
            obj.put("manufacturer", Build.MANUFACTURER)
            obj.put("model", Build.MODEL)
            obj.put("android", Build.VERSION.RELEASE)
            obj.put("sdk", Build.VERSION.SDK_INT)
            obj.put("device", Build.DEVICE)
            obj.put("brand", Build.BRAND)
            return obj.toString()
        }

        @JavascriptInterface
        fun pickApk() {
            runOnUiThread {
                val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "application/vnd.android.package-archive"
                }
                startActivityForResult(intent, 2901)
            }
        }
    }

    @Deprecated("Legacy activity result API")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode != 2901 || resultCode != RESULT_OK) return
        val uri: Uri = data?.data ?: return

        try {
            contentResolver.openInputStream(uri)?.use { input ->
                val digest = MessageDigest.getInstance("SHA-256")
                val buffer = ByteArray(8192)

                while (true) {
                    val count = input.read(buffer)
                    if (count <= 0) break
                    digest.update(buffer, 0, count)
                }

                val hash = digest.digest().joinToString("") {
                    "%02x".format(it)
                }

                val result = JSONObject()
                result.put("name", uri.lastPathSegment ?: "Selected APK")
                result.put("sha256", hash)

                web.evaluateJavascript(
                    "window.onApkResult(${JSONObject.quote(result.toString())})",
                    null
                )
            }
        } catch (e: Exception) {
            web.evaluateJavascript(
                "window.onApkError(${JSONObject.quote(e.message ?: "Read error")})",
                null
            )
        }
    }

    @Deprecated("Legacy back handling")
    override fun onBackPressed() {
        if (::web.isInitialized && web.canGoBack()) {
            web.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
