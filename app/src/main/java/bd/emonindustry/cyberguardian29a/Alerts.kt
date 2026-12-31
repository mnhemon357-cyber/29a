package bd.emonindustry.cyberguardian29a

import android.Manifest
import android.accessibilityservice.AccessibilityServiceInfo
import android.app.Activity
import android.app.KeyguardManager
import android.app.admin.DevicePolicyManager
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.provider.Settings
import android.view.accessibility.AccessibilityManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.InetAddress
import java.net.URL
import java.security.cert.X509Certificate
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import javax.net.ssl.HttpsURLConnection

private data class Check(val title: String, val warn: Boolean, val now: String, val next: String, val settings: String)

private fun checks(c: Context): List<Check> {
    val out = mutableListOf<Check>()
    fun add(t: String, warn: Boolean, now: String, next: String, s: String) { out += Check(t, warn, now, next, s) }
    fun global(k: String) = Settings.Global.getInt(c.contentResolver, k, 0) == 1

    val locked = c.getSystemService(KeyguardManager::class.java).isDeviceSecure
    add("Screen lock", !locked, if (locked) "Set" else "Not set", "Set a strong PIN or password.", Settings.ACTION_SECURITY_SETTINGS)
    val adb = global(Settings.Global.ADB_ENABLED)
    add("USB debugging (ADB)", adb, if (adb) "ON" else "Off", "Turn off when not developing.", Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS)
    val age = runCatching { ChronoUnit.DAYS.between(LocalDate.parse(Build.VERSION.SECURITY_PATCH), LocalDate.now()) }.getOrNull()
    add("Security patch", age == null || age > 90, "${Build.VERSION.SECURITY_PATCH} (${age ?: "?"} days old)", "Check for a system update.", Settings.ACTION_SETTINGS)
    val acc = c.getSystemService(AccessibilityManager::class.java)
        .getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)
        .map { it.resolveInfo.loadLabel(c.packageManager).toString() }
    add("Who can read the screen", acc.isNotEmpty(), if (acc.isEmpty()) "No accessibility service" else acc.joinToString(), "Disable any you do not recognise.", Settings.ACTION_ACCESSIBILITY_SETTINGS)
    val admins = c.getSystemService(DevicePolicyManager::class.java).activeAdmins.orEmpty().map { it.packageName }
    add("Who administers this device", admins.isNotEmpty(), if (admins.isEmpty()) "No active device admin" else admins.joinToString(), "Verify each one is expected.", Settings.ACTION_SECURITY_SETTINGS)
    val cm = c.getSystemService(ConnectivityManager::class.java)
    val net = cm.activeNetwork
    val caps = net?.let { cm.getNetworkCapabilities(it) }
    val valid = caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true
    add("Internet path", !valid, if (valid) "Validated" else "Offline or unvalidated", "Avoid sign-ins on unknown or captive Wi-Fi.", Settings.ACTION_WIFI_SETTINGS)
    if (Build.VERSION.SDK_INT >= 28) {
        val dns = net?.let { cm.getLinkProperties(it) }?.isPrivateDnsActive == true
        add("Private DNS", !dns, if (dns) "Active" else "Not active", "Enable Private DNS in network settings.", Settings.ACTION_WIRELESS_SETTINGS)
    }
    return out
}

private fun trace(host: String): String = try {
    val ips = InetAddress.getAllByName(host).joinToString("\n") { "  ${it.hostAddress}" }
    val con = URL("https://$host/").openConnection() as HttpsURLConnection
    con.connectTimeout = 8000
    con.readTimeout = 8000
    con.requestMethod = "HEAD"
    con.instanceFollowRedirects = false
    try {
        val code = con.responseCode
        val cert = con.serverCertificates.first() as X509Certificate
        "ADDRESSES\n$ips\n\nHTTPS $code\nISSUED TO  ${cert.subjectX500Principal.name}\nISSUED BY  ${cert.issuerX500Principal.name}\nEXPIRES  ${cert.notAfter}\n\nA valid certificate does not prove a site is honest."
    } finally { con.disconnect() }
} catch (e: Exception) {
    "WARNING: check failed (${e.javaClass.simpleName}). Do not enter passwords until you know why."
}

@Composable
fun AlertsPanel(context: Context, refresh: Int) {
    var local by remember { mutableIntStateOf(0) }
    val list = remember(refresh, local) { runCatching { checks(context) }.getOrDefault(emptyList()) }
    val warnings = list.count { it.warn }
    val amber = Color(0xFFFFB454)
    val mint = Color(0xFF49E0B1)
    val tone = if (warnings == 0 && list.isNotEmpty()) mint else amber
    var domain by rememberSaveable { mutableStateOf("") }
    var result by rememberSaveable { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Column(Modifier.fillMaxWidth().background(Color.Black).padding(14.dp)) {
            Text("EMON INDUSTRY · DOMAIN TRACE", fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
            Text("29A Network Forensics", fontFamily = FontFamily.Monospace, fontSize = 12.sp)
        }
        Text(if (list.isEmpty()) "STATUS UNAVAILABLE" else "$warnings warning(s) in ${list.size} checks", color = tone, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        LinearProgressIndicator(progress = { if (list.isEmpty()) 0f else (list.size - warnings).toFloat() / list.size }, color = tone, modifier = Modifier.fillMaxWidth().height(10.dp))
        Text("Next move: " + (list.firstOrNull { it.warn }?.next ?: "Refresh regularly and keep apps updated."))
        TextButton(onClick = { local++ }) { Text("Re-check now") }
        list.sortedByDescending { it.warn }.forEach { k ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text((if (k.warn) "▲ REVIEW  " else "● OK  ") + k.title, color = if (k.warn) amber else mint, fontWeight = FontWeight.Bold)
                    Text(k.now, fontSize = 13.sp)
                    if (k.warn) {
                        Text(k.next, fontSize = 12.sp)
                        TextButton(onClick = { runCatching { context.startActivity(Intent(k.settings)) } }) { Text("Open settings") }
                    }
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 31) OutlinedButton(onClick = {
            (context as? Activity)?.requestPermissions(arrayOf(Manifest.permission.BLUETOOTH_CONNECT), 7)
        }) { Text("Allow Bluetooth status") }
        OutlinedTextField(domain, { domain = it }, label = { Text("Domain, e.g. example.com") }, singleLine = true, modifier = Modifier.fillMaxWidth())
        Button(enabled = !busy, onClick = {
            val host = domain.trim().lowercase()
            if (!Regex("^([a-z0-9-]+\\.)+[a-z0-9-]{2,}$").matches(host)) result = "Enter a plain domain name."
            else {
                busy = true
                scope.launch {
                    result = withContext(Dispatchers.IO) { trace(host) }
                    busy = false
                }
            }
        }) { Text(if (busy) "Tracing…" else "Trace domain") }
        if (result.isNotEmpty()) Text(result, fontFamily = FontFamily.Monospace, fontSize = 12.sp)
    }
}
