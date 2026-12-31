package bd.emonindustry.cyberguardian29a

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.security.MessageDigest
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import java.util.Locale

private val Ink = Color(0xFF07111B)
private val Panel = Color(0xFF101F2B)
private val Mint = Color(0xFF49E0B1)
private val Muted = Color(0xFF9CB0BE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GuardianApp(this) }
    }
}

@Composable
private fun GuardianApp(context: Context) {
    var selected by remember { mutableStateOf("Command Center") }
    var report by remember { mutableStateOf("Ready. Run a local check to collect evidence.") }
    var checks by remember { mutableIntStateOf(0) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Mint,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Panel) {
                listOf("Home", "Device", "Network", "Academy", "Evidence").forEach { item ->
                    NavigationBarItem(
                        selected = selected == item,
                        onClick = { selected = item },
                        icon = {
                            Icon(
                                when(item) {
                                    "Home" -> Icons.Default.Dashboard
                                    "Device" -> Icons.Default.PhoneAndroid
                                    "Network" -> Icons.Default.Hub
                                    "Academy" -> Icons.Default.School
                                    else -> Icons.Default.FactCheck
                                }, contentDescription = item
                            )
                        },
                        label = { Text(item, fontSize = 10.sp) }
                    )
                }
            }
        }) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 20.dp, bottom = 24.dp)
            ) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("EMON INDUSTRY  /  29A", color = Mint, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text("CYBER GUARDIAN", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                            Text("Mobile Defence & Security Operations", color = Muted, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.Shield, null, tint = Mint, modifier = Modifier.size(42.dp))
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("LOCAL SECURITY OVERVIEW", color = Muted, fontSize = 11.sp, modifier = Modifier.weight(1f))
                                Text("V3.0", color = Mint, fontWeight = FontWeight.Bold)
                            }
                            Text("Defence workspace ready", fontSize = 19.sp, fontWeight = FontWeight.Bold)
                            Text("Checks run: $checks  •  No cloud upload", color = Muted, fontSize = 12.sp)
                            LinearProgressIndicator(progress = { if (checks == 0) 0.12f else 0.35f },
                                modifier = Modifier.fillMaxWidth(), color = Mint, trackColor = Ink)
                        }
                    }
                }
                item {
                    Text(if (selected == "Home") "Security modules" else "$selected workspace",
                        fontSize = 17.sp, fontWeight = FontWeight.Bold)
                }
                item {
                    ModuleCard("Certificate Guardian", "Inspect bundled CA metadata and SHA-256 fingerprint", "Run certificate check") {
                        report = inspectCertificate(context); checks++
                    }
                }
                item {
                    ModuleCard("Network Intelligence", "Read Android connectivity and system proxy properties", "Inspect network state") {
                        report = inspectNetwork(context); checks++
                    }
                }
                item {
                    ModuleCard("Device Security", "Check selected local device security indicators", "Run device checks") {
                        report = inspectDevice(); checks++
                    }
                }
                item {
                    ModuleCard("Evidence & Audit", "View latest local assessment output", "Refresh evidence view") { checks++ }
                }
                if (selected == "Academy") {
                    item { Text("PROFESSIONAL FRAMEWORKS & LABS", color = Mint, fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                    item { ModuleCard("Offensive Security Learning", "Authorised penetration-testing methodology, lab notes, scope and evidence tracking.", "Open learning module") { report = "Offensive Security learning module selected. Use only authorised lab targets." } }
                    item { ModuleCard("Threat Detection — Darktrace-inspired", "Behavioural analytics concepts, anomaly triage, baselining and explainable alert review. No Darktrace product integration is claimed.", "Open detection module") { report = "Behavioural detection concepts selected. This is an educational implementation, not a Darktrace connector." } }
                    item { ModuleCard("CISSP Knowledge Map", "Eight-domain security knowledge map: risk, asset security, architecture, networks, IAM, assessment, operations and software security.", "Open CISSP map") { report = "CISSP knowledge map selected. Educational content; no certification or endorsement." } }
                    item { ModuleCard("CISA Audit & Assurance", "IS audit planning, governance, systems acquisition, operations, resilience and protection of information assets.", "Open CISA map") { report = "CISA audit map selected. Educational content; no certification or endorsement." } }
                    item { ModuleCard("CompTIA Learning Track", "Security+, Network+ and Linux+ study areas, practical checkpoints and revision tracking.", "Open CompTIA track") { report = "CompTIA study track selected. Educational content; no certification or endorsement." } }
                    item { ModuleCard("Red Hat Enterprise Linux Lab", "RHEL administration practice: users, permissions, SELinux, firewalld, systemd, journald, SSH and patching.", "Open RHEL lab") { report = "RHEL lab selected. Run exercises in an isolated VM or authorised lab." } }
                    item { ModuleCard("Linux Foundation Lab", "Linux command-line, networking, containers, cloud-native and system administration practice.", "Open Linux Foundation track") { report = "Linux Foundation learning track selected. Educational content; no affiliation or certification." } }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                        Column(Modifier.padding(14.dp)) {
                            Text("LATEST LOCAL RESULT", color = Mint, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Spacer(Modifier.height(8.dp))
                            Text(report, color = Color(0xFFD7E3EA), fontSize = 12.sp, lineHeight = 18.sp)
                        }
                    }
                }
                item {
                    Text("Scope: this device and networks you own or are authorised to assess. Findings are indicators, not proof of compromise.",
                        color = Muted, fontSize = 10.sp, lineHeight = 15.sp)
                }
            }
        }
    }
}

@Composable
private fun ModuleCard(title: String, detail: String, action: String, onClick: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(detail, color = Muted, fontSize = 12.sp)
            Button(onClick = onClick, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF173D3A))) {
                Text(action, color = Mint, fontSize = 12.sp)
            }
        }
    }
}

private fun inspectCertificate(context: Context): String = try {
    val bytes = context.assets.open("cyber_guardian_root_ca.der").use { it.readBytes() }
    val cert = CertificateFactory.getInstance("X.509")
        .generateCertificate(bytes.inputStream()) as X509Certificate
    val sha = MessageDigest.getInstance("SHA-256").digest(bytes)
        .joinToString(":") { "%02X".format(it) }
    """
    BUNDLED CERTIFICATE — STATIC INSPECTION
    Subject: ${cert.subjectX500Principal.name}
    Issuer: ${cert.issuerX500Principal.name}
    Valid from: ${cert.notBefore}
    Valid until: ${cert.notAfter}
    CA basic constraints: ${cert.basicConstraints}
    SHA-256 (DER file): $sha
    Signature algorithm: ${cert.sigAlgName}
    Note: bundled does not mean installed or trusted by Android.
    """.trimIndent()
} catch (e: Exception) { "Certificate inspection failed: ${e.javaClass.simpleName}: ${e.message}" }

private fun inspectNetwork(context: Context): String = try {
    val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val network = cm.activeNetwork
    val caps = network?.let { cm.getNetworkCapabilities(it) }
    val transport = when {
        caps?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true -> "Wi-Fi"
        caps?.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) == true -> "Cellular"
        caps?.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) == true -> "Ethernet"
        else -> "Unknown / disconnected"
    }
    val host = System.getProperty("http.proxyHost").orEmpty().ifBlank { "not set" }
    val port = System.getProperty("http.proxyPort").orEmpty().ifBlank { "not set" }
    """
    NETWORK STATE — PASSIVE LOCAL CHECK
    Active transport: $transport
    Internet capability: ${caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true}
    Validated capability: ${caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true}
    Java HTTP proxy host: $host
    Java HTTP proxy port: $port
    Limit: this does not inspect all VPN, per-app, DNS, or packet-level traffic.
    """.trimIndent()
} catch (e: Exception) { "Network inspection unavailable: ${e.message}" }

private fun inspectDevice(): String {
    val testPaths = listOf("/system/xbin/su", "/system/bin/su", "/sbin/su")
    val indicators = testPaths.filter { java.io.File(it).exists() }
    return """
    DEVICE SECURITY — LIMITED INDICATOR CHECK
    Android release: ${android.os.Build.VERSION.RELEASE}
    SDK: ${android.os.Build.VERSION.SDK_INT}
    Manufacturer: ${android.os.Build.MANUFACTURER}
    Model: ${android.os.Build.MODEL}
    Build fingerprint: ${android.os.Build.FINGERPRINT}
    Common su paths present: ${indicators.isNotEmpty()}
    Paths: ${indicators.ifEmpty { listOf("none found") }.joinToString()}
    Warning: absence of su files does not prove the device is unrooted.
    """.trimIndent()
}
