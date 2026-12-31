package bd.emonindustry.cyberguardian29a

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.os.Bundle
import android.hardware.Sensor
import android.hardware.SensorManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Ink = Color(0xFF07111B)
private val Panel = Color(0xFF101F2B)
private val Mint = Color(0xFF49E0B1)
private val Muted = Color(0xFF9CB0BE)
private const val STATUS_CHANNEL = "guardian_status"
private const val STATUS_NOTIFICATION_ID = 29031

class MainActivity : ComponentActivity() {
    private val notificationPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) showStatusNotification(this, "Visible status notifications enabled.")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createStatusChannel(this)
        setContent {
            GuardianApp(
                context = this,
                onEnableNotifications = {
                    if (Build.VERSION.SDK_INT >= 33 &&
                        checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                    ) {
                        notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        showStatusNotification(this, "Cyber Guardian status notification enabled.")
                    }
                }
            )
        }
    }
}

@Composable
private fun GuardianApp(context: Context, onEnableNotifications: () -> Unit) {
    var selected by remember { mutableStateOf("Alerts") }
    var refresh by remember { mutableIntStateOf(0) }
    var report by remember { mutableStateOf("Ready. Refresh to inspect Android-exposed status.") }
    val network = remember(refresh) { networkStatus(context) }
    val bluetooth = remember(refresh) { bluetoothStatus(context) }
    val sensors = remember(refresh) { sensorStatus(context) }
    val now = remember(refresh) { SimpleDateFormat("yyyy-MM-dd HH:mm:ss z", Locale.getDefault()).format(Date()) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Mint,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Panel) {
                listOf("Alerts", "Home", "Device", "Network", "Sensors", "Evidence").forEach { item ->
                    NavigationBarItem(
                        selected = selected == item,
                        onClick = { selected = item },
                        icon = {
                            Icon(when(item) {
                                "Alerts" -> Icons.Default.Warning
                                "Home" -> Icons.Default.Dashboard
                                "Device" -> Icons.Default.PhoneAndroid
                                "Network" -> Icons.Default.Hub
                                "Sensors" -> Icons.Default.Sensors
                                else -> Icons.Default.FactCheck
                            }, contentDescription = item)
                        },
                        label = { Text(item, fontSize = 10.sp) }
                    )
                }
            }
        }) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(top = 18.dp, bottom = 24.dp)
            ) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("EMON INDUSTRY  /  29A", color = Mint, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text("CYBER GUARDIAN", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                            Text("Beyond future • Open Security Community • v3.2", color = Muted, fontSize = 11.sp)
                        }
                        Icon(Icons.Default.Shield, null, tint = Mint, modifier = Modifier.size(42.dp))
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(R.drawable.developer_profile),
                                contentDescription = "Developer profile photo",
                                modifier = Modifier.size(76.dp).clip(CircleShape)
                            )
                            Spacer(Modifier.width(14.dp))
                            Column {
                                Text("DEVELOPER PROFILE", color = Mint, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Text("MD EMON RAHMAN PRODHAN", fontSize = 15.sp, fontWeight = FontWeight.Bold)
                                Text("Managing Director • EMON INDUSTRY", color = Muted, fontSize = 11.sp)
                                Text("Beyond future", color = Muted, fontSize = 10.sp)
                            }
                        }
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("DEVICE STATUS SNAPSHOT", color = Muted, fontSize = 10.sp, modifier = Modifier.weight(1f))
                                Text("LOCAL ONLY", color = Mint, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                            }
                            Text("Security workspace ready", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text("Updated: $now", color = Muted, fontSize = 10.sp)
                            Text("Wi-Fi / network: $network", color = Color(0xFFD7E3EA), fontSize = 12.sp)
                            Text("Bluetooth: $bluetooth", color = Color(0xFFD7E3EA), fontSize = 12.sp)
                            Text("Sensors exposed: ${sensors.first}", color = Color(0xFFD7E3EA), fontSize = 12.sp)
                            Button(onClick = { refresh++ }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF173D3A))) {
                                Icon(Icons.Default.Refresh, null, tint = Mint)
                                Spacer(Modifier.width(6.dp))
                                Text("Refresh current status", color = Mint)
                            }
                        }
                    }
                }
                if (selected == "Alerts") {
                    item { AlertsPanel(context, refresh) }
                }
                if (selected == "Home" || selected == "Network") {
                    item { StatusCard("Network & Wi-Fi", network, "Android active-network capabilities only") }
                    item { StatusCard("802.11p / DSRC", "Not verified / not exposed by this device API", "Requires compatible vehicular radio hardware and driver support.") }
                    item { StatusCard("Network topology", "Limited visibility", "Android does not expose a complete LAN topology or all peer traffic to an ordinary app.") }
                    item { StatusCard("Bluetooth", bluetooth, "Adapter state only unless the user grants nearby-device permission.") }
                }
                if (selected == "Home" || selected == "Sensors" || selected == "Device") {
                    item { StatusCard("Android sensor inventory", sensors.second, "Lists sensor names and vendor metadata exposed by SensorManager.") }
                    item { StatusCard("Device identity", "${Build.MANUFACTURER} ${Build.MODEL} • Android ${Build.VERSION.RELEASE} • SDK ${Build.VERSION.SDK_INT}", "Build metadata; not a malware verdict.") }
                    item { StatusCard("Malware / ransomware", "Not scanned", "This build does not claim antivirus detection or file-system-wide access.") }
                    item { StatusCard("Spyware / bloatware", "Inventory module not yet implemented", "App inventory and permission review require package visibility and user-authorised access.") }
                }
                if (selected == "Home" || selected == "Evidence") {
                    item {
                        ModuleCard("Visible status notification", "Post a user-visible notification. Android may require notification permission.", "Enable notification", onEnableNotifications)
                    }
                    item {
                        ModuleCard("Evidence & audit", "Create a local note of the current capability snapshot.", "Record snapshot") {
                            report = "Snapshot recorded locally at $now\nNetwork: $network\nBluetooth: $bluetooth\nSensors: ${sensors.first}\nNo packet contents or other users' communications collected."
                        }
                    }
                    item { StatusCard("Latest local result", report, "No cloud upload.") }
                }
                item {
                    Text(
                        "Privacy and capability boundary: no covert network interception, no credential capture and no claim of full-device antivirus protection. Only this device and authorised networks.",
                        color = Muted, fontSize = 10.sp, lineHeight = 15.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun StatusCard(title: String, value: String, detail: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(15.dp)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title.uppercase(Locale.getDefault()), color = Mint, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            Text(value, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(detail, color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
private fun ModuleCard(title: String, detail: String, action: String, onClick: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(15.dp)) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(detail, color = Muted, fontSize = 11.sp)
            Button(onClick = onClick, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF173D3A))) {
                Text(action, color = Mint, fontSize = 12.sp)
            }
        }
    }
}

private fun networkStatus(context: Context): String = try {
    val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val caps = cm.activeNetwork?.let { cm.getNetworkCapabilities(it) }
    when {
        caps == null -> "Disconnected / unavailable"
        caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "Wi-Fi connected (SSID/BSSID not collected)"
        caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> "Cellular connected"
        caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> "Ethernet connected"
        caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN) -> "VPN transport"
        else -> "Other / unknown transport"
    } + " • validated=${caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) == true}"
} catch (e: Exception) { "Unavailable: ${e.javaClass.simpleName}" }

private fun bluetoothStatus(context: Context): String {
    return try {
        if (Build.VERSION.SDK_INT >= 31 &&
            context.checkSelfPermission(Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED
        ) {
            "Permission not granted; adapter state hidden"
        } else {
            val manager = context.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
            val adapter: BluetoothAdapter? = manager.adapter
            when {
                adapter == null -> "No Bluetooth adapter reported"
                adapter.isEnabled -> "Enabled"
                else -> "Disabled"
            }
        }
    } catch (e: Exception) { "Unavailable: ${e.javaClass.simpleName}" }
}

private fun sensorStatus(context: Context): Pair<Int, String> {
    val manager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    val list = manager.getSensorList(Sensor.TYPE_ALL)
    val names = list.take(30).joinToString("\n") { "• ${it.name} — ${it.vendor}" }
    return list.size to if (names.isBlank()) "No sensors exposed" else names
}

private fun createStatusChannel(context: Context) {
    if (Build.VERSION.SDK_INT >= 26) {
        val channel = NotificationChannel(STATUS_CHANNEL, "Cyber Guardian status", NotificationManager.IMPORTANCE_LOW)
        channel.description = "Visible local security workspace status"
        context.getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }
}

private fun showStatusNotification(context: Context, message: String) {
    createStatusChannel(context)
    if (Build.VERSION.SDK_INT >= 33 &&
        context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
    ) return
    val notification = if (Build.VERSION.SDK_INT >= 26) {
        android.app.Notification.Builder(context, STATUS_CHANNEL)
            .setSmallIcon(android.R.drawable.ic_lock_lock)
            .setContentTitle("29A Cyber Guardian")
            .setContentText(message)
            .setAutoCancel(true)
            .build()
    } else {
        @Suppress("DEPRECATION")
        android.app.Notification.Builder(context)
            .setSmallIcon(android.R.drawable.ic_lock_lock)
            .setContentTitle("29A Cyber Guardian")
            .setContentText(message)
            .setAutoCancel(true)
            .build()
    }
    context.getSystemService(NotificationManager::class.java).notify(STATUS_NOTIFICATION_ID, notification)
}

class BootStatusReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // A visible reminder only; it does not start a hidden scanner or collect traffic.
            showStatusNotification(context, "Device restarted. Open the app to refresh security status.")
        }
    }
}
