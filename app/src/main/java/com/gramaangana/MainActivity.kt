package com.gramaangana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gramaangana.data.model.Complaint
import com.gramaangana.data.model.ComplaintDraft
import com.gramaangana.data.model.ComplaintStatus
import com.gramaangana.data.model.GramBotMessage
import com.gramaangana.data.model.Severity
import com.gramaangana.data.model.UserRole
import com.gramaangana.data.repository.GramaAnganaRepository
import java.time.format.DateTimeFormatter

private val ForestGreen = Color(0xFF00450D)
private val PanchayatGreen = Color(0xFF1B5E20)
private val HarvestGold = Color(0xFFFDC003)
private val SoftSurface = Color(0xFFF7F8F6)
private val TextMuted = Color(0xFF596157)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GramaAnganaApp() }
    }
}

private enum class Screen {
    Splash,
    Language,
    Phone,
    Otp,
    Role,
    CitizenHome,
    SubmitComplaint,
    Success,
    MyComplaints,
    ComplaintDetail,
    GramBot,
    Projects,
    OfficialDashboard,
    AdminPanel
}

@Composable
private fun GramaAnganaApp() {
    val repo = remember { GramaAnganaRepository() }
    var screen by remember { mutableStateOf(Screen.Splash) }
    var selectedRole by remember { mutableStateOf(UserRole.Citizen) }
    var selectedComplaint by remember { mutableStateOf<Complaint?>(repo.complaints().first()) }
    var latestSubmitted by remember { mutableStateOf<Complaint?>(null) }

    MaterialTheme(
        colorScheme = androidx.compose.material3.lightColorScheme(
            primary = ForestGreen,
            secondary = HarvestGold,
            surface = Color.White,
            background = SoftSurface
        )
    ) {
        Surface(Modifier.fillMaxSize(), color = SoftSurface) {
            when (screen) {
                Screen.Splash -> SplashScreen(onContinue = { screen = Screen.Language })
                Screen.Language -> LanguageScreen(onContinue = { screen = Screen.Phone })
                Screen.Phone -> PhoneScreen(onOtp = { screen = Screen.Otp })
                Screen.Otp -> OtpScreen(onVerified = { screen = Screen.Role })
                Screen.Role -> RoleScreen(
                    onCitizen = {
                        selectedRole = UserRole.Citizen
                        screen = Screen.CitizenHome
                    },
                    onOfficial = {
                        selectedRole = UserRole.Official
                        screen = Screen.OfficialDashboard
                    }
                )
                Screen.CitizenHome -> CitizenHomeScreen(
                    repo = repo,
                    onReport = { screen = Screen.SubmitComplaint },
                    onComplaints = { screen = Screen.MyComplaints },
                    onProjects = { screen = Screen.Projects },
                    onChat = { screen = Screen.GramBot },
                    onComplaint = {
                        selectedComplaint = it
                        screen = Screen.ComplaintDetail
                    },
                    onAdminDemo = { screen = Screen.AdminPanel },
                    onOfficialDemo = { screen = Screen.OfficialDashboard }
                )
                Screen.SubmitComplaint -> SubmitComplaintScreen(
                    onBack = { screen = Screen.CitizenHome },
                    onSubmit = {
                        latestSubmitted = repo.submitComplaint(it)
                        selectedComplaint = latestSubmitted
                        screen = Screen.Success
                    }
                )
                Screen.Success -> SuccessScreen(
                    complaint = latestSubmitted,
                    onTrack = { screen = Screen.ComplaintDetail },
                    onAnother = { screen = Screen.SubmitComplaint },
                    onHome = { screen = Screen.CitizenHome }
                )
                Screen.MyComplaints -> ComplaintListScreen(
                    complaints = repo.complaints(),
                    onBack = { screen = Screen.CitizenHome },
                    onOpen = {
                        selectedComplaint = it
                        screen = Screen.ComplaintDetail
                    }
                )
                Screen.ComplaintDetail -> ComplaintDetailScreen(
                    complaint = selectedComplaint ?: repo.complaints().first(),
                    onBack = { screen = Screen.MyComplaints }
                )
                Screen.GramBot -> GramBotScreen(repo = repo, onBack = { screen = Screen.CitizenHome })
                Screen.Projects -> ProjectsScreen(repo = repo, onBack = { screen = Screen.CitizenHome })
                Screen.OfficialDashboard -> OfficialDashboardScreen(
                    repo = repo,
                    onBack = { screen = if (selectedRole == UserRole.Official) Screen.Role else Screen.CitizenHome }
                )
                Screen.AdminPanel -> AdminPanelScreen(onBack = { screen = Screen.CitizenHome })
            }
        }
    }
}

@Composable
private fun SplashScreen(onContinue: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(PanchayatGreen)
            .clickable { onContinue() }
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Icon(Icons.Default.Business, contentDescription = null, tint = HarvestGold, modifier = Modifier.size(92.dp))
            Text("Grama-Angana", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text("ಗ್ರಾಮ ಅಂಗಣ", color = Color.White, fontSize = 20.sp)
            Text("Building smarter, transparent villages", color = HarvestGold, fontStyle = FontStyle.Italic)
            Spacer(Modifier.height(24.dp))
            Text("Tap to start", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
        }
    }
}

@Composable
private fun LanguageScreen(onContinue: () -> Unit) {
    var selected by remember { mutableStateOf("English") }
    val languages = listOf(
        "ಕನ್ನಡ" to "Kannada",
        "हिन्दी" to "Hindi",
        "தமிழ்" to "Tamil",
        "తెలుగు" to "Telugu",
        "मराठी" to "Marathi",
        "English" to "English"
    )
    AppScaffold(title = "Select Language") {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Select Your Language", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestGreen)
            Text("Choose the language used across the app.", color = TextMuted)
            languages.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    row.forEach { language ->
                        SelectCard(
                            title = language.first,
                            subtitle = language.second,
                            selected = selected == language.second,
                            modifier = Modifier.weight(1f),
                            onClick = { selected = language.second }
                        )
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            Button(onClick = onContinue, colors = primaryButtonColors(), modifier = Modifier.fillMaxWidth()) {
                Text("Continue")
            }
        }
    }
}

@Composable
private fun PhoneScreen(onOtp: () -> Unit) {
    var phone by remember { mutableStateOf("") }
    AppScaffold(title = "Phone Login", onBack = null) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            HeaderIcon(Icons.Default.AccountCircle)
            Text("Enter Mobile Number", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestGreen)
            Text("We will send you a verification code. Demo mode accepts any valid number.", color = TextMuted)
            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it.filter(Char::isDigit).take(10) },
                label = { Text("+91 mobile number") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = onOtp,
                enabled = phone.length == 10 && (phone.firstOrNull()?.let { it in listOf('6', '7', '8', '9') } == true),
                colors = primaryButtonColors(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Send OTP")
            }
            Text("By continuing, you agree to the Terms and Privacy Policy.", color = TextMuted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun OtpScreen(onVerified: () -> Unit) {
    var otp by remember { mutableStateOf("") }
    AppScaffold(title = "Verify OTP", onBack = null) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Text("Verify OTP", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestGreen)
            Text("Enter the 6-digit code sent to your phone. Use 123456 in demo mode.", color = TextMuted)
            OutlinedTextField(
                value = otp,
                onValueChange = {
                    otp = it.filter(Char::isDigit).take(6)
                    if (otp.length == 6) onVerified()
                },
                label = { Text("OTP") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = onVerified, enabled = otp.length == 6, colors = primaryButtonColors(), modifier = Modifier.fillMaxWidth()) {
                Text("Verify")
            }
            TextButton(onClick = { otp = "" }) { Text("Resend OTP") }
        }
    }
}

@Composable
private fun RoleScreen(onCitizen: () -> Unit, onOfficial: () -> Unit) {
    AppScaffold(title = "Choose Role") {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("How will you use Grama-Angana?", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestGreen)
            RoleCard("I am a Citizen", "Report infrastructure issues in my village", Icons.Default.Home, ForestGreen, Color.White, onCitizen)
            RoleCard("I am a Panchayat Official", "Manage complaints and village projects", Icons.Default.Business, HarvestGold, ForestGreen, onOfficial)
            Text("Official accounts require Panchayat ID verification before production access.", color = TextMuted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun CitizenHomeScreen(
    repo: GramaAnganaRepository,
    onReport: () -> Unit,
    onComplaints: () -> Unit,
    onProjects: () -> Unit,
    onChat: () -> Unit,
    onComplaint: (Complaint) -> Unit,
    onAdminDemo: () -> Unit,
    onOfficialDemo: () -> Unit
) {
    val user = repo.user()
    val complaints = repo.complaints()
    Scaffold(
        topBar = { GreenTopBar("Grama-Angana", actions = {
            IconButton(onClick = {}) { Icon(Icons.Default.Notifications, null, tint = Color.White) }
            IconButton(onClick = {}) { Icon(Icons.Default.Language, null, tint = Color.White) }
        }) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                NavigationBarItem(selected = false, onClick = onReport, icon = { Icon(Icons.Default.AddCircle, null) }, label = { Text("Report") })
                NavigationBarItem(selected = false, onClick = onComplaints, icon = { Icon(Icons.Default.List, null) }, label = { Text("Complaints") })
                NavigationBarItem(selected = false, onClick = onChat, icon = { Icon(Icons.Default.Chat, null) }, label = { Text("Chat") })
            }
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                HeroCard(
                    title = "Namaskara, ${user.name}",
                    subtitle = "${user.village}, ${user.panchayat}\n${complaints.count { it.status != ComplaintStatus.Resolved }} open complaints near you"
                )
            }
            item {
                GoldCard(
                    title = "Gram-Bot Alert",
                    body = "Heavy rain is expected this week. Report drainage blockages early with photo and GPS evidence.",
                    action = "Ask Gram-Bot",
                    onAction = onChat
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickAction("Report", Icons.Default.CameraAlt, onReport, Modifier.weight(1f))
                    QuickAction("Mine", Icons.Default.Assignment, onComplaints, Modifier.weight(1f))
                    QuickAction("Projects", Icons.Default.Business, onProjects, Modifier.weight(1f))
                    QuickAction("Chat", Icons.Default.Chat, onChat, Modifier.weight(1f))
                }
            }
            item { SectionHeader("Nearby Complaints", "View all", onComplaints) }
            items(complaints.take(3)) { complaint -> ComplaintCard(complaint, onClick = { onComplaint(complaint) }) }
            item { SectionHeader("Government Projects", "View all", onProjects) }
            items(repo.projects().take(2)) { project ->
                AppCard {
                    Text(project.title, fontWeight = FontWeight.Bold, color = ForestGreen)
                    Text("${project.status} - ${project.budget}", color = TextMuted)
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(progress = project.progress, color = ForestGreen, trackColor = Color(0xFFDCE8DA), modifier = Modifier.fillMaxWidth())
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TextButton(onClick = onOfficialDemo, modifier = Modifier.weight(1f)) { Text("Official demo") }
                    TextButton(onClick = onAdminDemo, modifier = Modifier.weight(1f)) { Text("Admin demo") }
                }
            }
        }
    }
}

@Composable
private fun SubmitComplaintScreen(onBack: () -> Unit, onSubmit: (ComplaintDraft) -> Unit) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Road/Pothole") }
    var severity by remember { mutableStateOf(Severity.Medium) }
    val categories = listOf("Road/Pothole", "Water Supply", "Streetlight", "Drainage/Sewage", "Public Building", "Waste/Sanitation")
    AppScaffold(title = "Report an Issue", onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                DashedPhotoBox()
            }
            item {
                Button(onClick = { description = "Spoken complaint transcript will appear here." }, colors = primaryButtonColors()) {
                    Icon(Icons.Default.Mic, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Speak your complaint")
                }
            }
            item {
                Text("Category", fontWeight = FontWeight.Bold)
                categories.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                        row.forEach {
                            FilterChip(selected = category == it, onClick = { category = it }, label = { Text(it) }, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
            item {
                Text("How urgent is this?", fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                    Severity.entries.forEach {
                        FilterChip(selected = severity == it, onClick = { severity = it }, label = { Text(it.label) })
                    }
                }
            }
            item {
                OutlinedTextField(value = title, onValueChange = { title = it.take(100) }, label = { Text("Brief title") }, modifier = Modifier.fillMaxWidth())
            }
            item {
                OutlinedTextField(value = description, onValueChange = { description = it.take(500) }, label = { Text("Describe the problem") }, minLines = 4, modifier = Modifier.fillMaxWidth())
            }
            item {
                AppCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, null, tint = ForestGreen)
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text("GPS location detected", fontWeight = FontWeight.Bold)
                            Text("Ward 04, Hesaraghatta - 13.1395, 77.4783", color = TextMuted)
                        }
                    }
                }
            }
            item {
                GoldCard(
                    title = "AI Analysis",
                    body = "Suggested category: $category. Priority score: ${if (severity == Severity.High) 9 else 6}.",
                    action = "Accept suggestion",
                    onAction = {}
                )
            }
            item {
                Button(
                    onClick = { onSubmit(ComplaintDraft(title, description, category, severity)) },
                    enabled = title.isNotBlank() && description.isNotBlank(),
                    colors = primaryButtonColors(),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Submit Complaint") }
            }
        }
    }
}

@Composable
private fun SuccessScreen(complaint: Complaint?, onTrack: () -> Unit, onAnother: () -> Unit, onHome: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.CheckCircle, null, tint = ForestGreen, modifier = Modifier.size(96.dp))
        Text("Complaint Submitted!", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = ForestGreen)
        Text("Your complaint ID: ${complaint?.complaintId ?: "GA-2026-00000"}", fontWeight = FontWeight.Bold, color = ForestGreen)
        Text("Panchayat officials have been notified. You will receive updates via push notification.", color = TextMuted, textAlign = TextAlign.Center)
        Spacer(Modifier.height(20.dp))
        AppCard {
            Text(complaint?.category ?: "Road/Pothole", fontWeight = FontWeight.Bold)
            Text(complaint?.title ?: "Submitted issue", color = TextMuted)
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = onTrack, colors = primaryButtonColors(), modifier = Modifier.fillMaxWidth()) { Text("Track Complaint") }
        TextButton(onClick = onAnother) { Text("Submit Another") }
        TextButton(onClick = onHome) { Text("Go to Home") }
    }
}

@Composable
private fun ComplaintListScreen(complaints: List<Complaint>, onBack: () -> Unit, onOpen: (Complaint) -> Unit) {
    AppScaffold(title = "My Complaints", onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("All", "Pending", "In progress", "Resolved").forEach {
                        AssistChip(onClick = {}, label = { Text(it) })
                    }
                }
            }
            items(complaints) { complaint -> ComplaintCard(complaint, onClick = { onOpen(complaint) }) }
        }
    }
}

@Composable
private fun ComplaintDetailScreen(complaint: Complaint, onBack: () -> Unit) {
    AppScaffold(title = complaint.complaintId, onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item {
                HeroCard(complaint.title, "${complaint.status.label} - Priority ${complaint.priorityScore}/10")
            }
            item {
                AppCard {
                    Text("Details", fontWeight = FontWeight.Bold, color = ForestGreen)
                    Text(complaint.description, color = TextMuted)
                    Spacer(Modifier.height(8.dp))
                    Text("${complaint.gpsAddress} (${complaint.gpsLat}, ${complaint.gpsLng})", color = TextMuted)
                }
            }
            item { Text("Activity Timeline", fontWeight = FontWeight.Bold, color = ForestGreen) }
            items(complaint.timeline) { log ->
                AppCard {
                    Text(log.title, fontWeight = FontWeight.Bold)
                    Text(log.body, color = TextMuted)
                    Text(log.at.format(DateTimeFormatter.ofPattern("dd MMM, h:mm a")), color = TextMuted, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun GramBotScreen(repo: GramaAnganaRepository, onBack: () -> Unit) {
    val messages = remember {
        mutableStateListOf(GramBotMessage("Namaskara. Ask me about complaint status, projects, or SLA rules.", false))
    }
    var input by remember { mutableStateOf("") }
    Scaffold(
        topBar = { GreenTopBar("Gram-Bot", onBack = onBack) },
        bottomBar = {
            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(value = input, onValueChange = { input = it }, modifier = Modifier.weight(1f), label = { Text("Ask Gram-Bot") })
                IconButton(onClick = {
                    if (input.isNotBlank()) {
                        messages.add(GramBotMessage(input, true))
                        messages.add(GramBotMessage(repo.botReply(input), false))
                        input = ""
                    }
                }) { Icon(Icons.Default.Send, null, tint = ForestGreen) }
            }
        }
    ) { padding ->
        LazyColumn(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(messages) { msg ->
                Row(horizontalArrangement = if (msg.fromUser) Arrangement.End else Arrangement.Start, modifier = Modifier.fillMaxWidth()) {
                    Card(colors = CardDefaults.cardColors(containerColor = if (msg.fromUser) ForestGreen else Color.White)) {
                        Text(msg.text, color = if (msg.fromUser) Color.White else Color.Black, modifier = Modifier.padding(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun ProjectsScreen(repo: GramaAnganaRepository, onBack: () -> Unit) {
    AppScaffold(title = "Projects", onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(repo.projects()) { project ->
                AppCard {
                    Text(project.title, fontWeight = FontWeight.Bold, color = ForestGreen)
                    Text("${project.village} - ${project.budget}", color = TextMuted)
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(progress = project.progress, color = ForestGreen, modifier = Modifier.fillMaxWidth())
                    Text("${(project.progress * 100).toInt()}% complete - ${project.status}", color = TextMuted)
                }
            }
        }
    }
}

@Composable
private fun OfficialDashboardScreen(repo: GramaAnganaRepository, onBack: () -> Unit) {
    val complaints = repo.complaints()
    AppScaffold(title = "Official Dashboard", onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatCard("Pending", complaints.count { it.status == ComplaintStatus.Pending }.toString(), Modifier.weight(1f))
                    StatCard("Active", complaints.count { it.status == ComplaintStatus.InProgress }.toString(), Modifier.weight(1f))
                    StatCard("Resolved", complaints.count { it.status == ComplaintStatus.Resolved }.toString(), Modifier.weight(1f))
                }
            }
            item {
                GoldCard("SLA Alert", "1 high-priority complaint needs review before escalation.", "Generate AI report", onAction = {})
            }
            items(complaints.sortedByDescending { it.priorityScore }) { complaint -> ComplaintCard(complaint, onClick = {}) }
        }
    }
}

@Composable
private fun AdminPanelScreen(onBack: () -> Unit) {
    AppScaffold(title = "Admin Panel", onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { HeroCard("State Administration", "Cross-panchayat analytics, approvals, SLA policy, and audit exports.") }
            items(listOf("Official approvals", "SLA policy configuration", "Escalated complaints", "Village and ward registry", "Audit exports")) {
                AppCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Assignment, null, tint = ForestGreen)
                        Spacer(Modifier.width(10.dp))
                        Text(it, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppScaffold(title: String, onBack: (() -> Unit)? = null, content: @Composable () -> Unit) {
    Scaffold(topBar = { GreenTopBar(title, onBack = onBack) }) { padding ->
        Box(Modifier.padding(padding)) { content() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GreenTopBar(title: String, onBack: (() -> Unit)? = null, actions: @Composable () -> Unit = {}) {
    CenterAlignedTopAppBar(
        title = { Text(title, color = Color.White, fontWeight = FontWeight.Bold) },
        navigationIcon = {
            if (onBack != null) IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) }
        },
        actions = { actions() },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = ForestGreen)
    )
}

@Composable
private fun AppCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, Color(0xFFE0E5DD))
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp), content = content)
    }
}

@Composable
private fun HeroCard(title: String, subtitle: String) {
    Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Column(
            Modifier
                .background(Brush.linearGradient(listOf(ForestGreen, PanchayatGreen)))
                .padding(18.dp)
        ) {
            Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Color.White.copy(alpha = 0.9f))
        }
    }
}

@Composable
private fun GoldCard(title: String, body: String, action: String, onAction: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = HarvestGold), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, color = ForestGreen, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(body, color = Color(0xFF3F3300))
            TextButton(onClick = onAction) { Text(action, color = ForestGreen, fontWeight = FontWeight.Bold) }
        }
    }
}

@Composable
private fun SelectCard(title: String, subtitle: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(92.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = if (selected) HarvestGold else Color.White),
        border = BorderStroke(1.dp, if (selected) HarvestGold else ForestGreen)
    ) {
        Column(Modifier.fillMaxSize().padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = if (selected) ForestGreen else Color.Black)
            Text(subtitle, color = TextMuted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun RoleCard(title: String, subtitle: String, icon: ImageVector, background: Color, foreground: Color, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().height(132.dp).clickable(onClick = onClick), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = background)) {
        Row(Modifier.fillMaxSize().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = foreground, modifier = Modifier.size(50.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, color = foreground, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text(subtitle, color = foreground.copy(alpha = 0.86f))
            }
        }
    }
}

@Composable
private fun QuickAction(label: String, icon: ImageVector, onClick: () -> Unit, modifier: Modifier) {
    Column(modifier.clickable(onClick = onClick), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(56.dp).clip(CircleShape).background(ForestGreen), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = Color.White)
        }
        Text(label, fontSize = 12.sp, color = ForestGreen, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ComplaintCard(complaint: Complaint, onClick: () -> Unit) {
    AppCard {
        Column(Modifier.clickable(onClick = onClick)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(complaint.category, color = ForestGreen, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                StatusChip(complaint.status)
            }
            Text(complaint.title, fontWeight = FontWeight.Bold)
            Text(complaint.gpsAddress, color = TextMuted)
            Text("Priority ${complaint.priorityScore}/10 - ${complaint.severity.label}", color = TextMuted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun StatusChip(status: ComplaintStatus) {
    val color = when (status) {
        ComplaintStatus.Resolved -> Color(0xFFD8F3DC)
        ComplaintStatus.Pending -> Color(0xFFFFF2B8)
        ComplaintStatus.Escalated -> Color(0xFFFFDAD6)
        else -> Color(0xFFDCEBFF)
    }
    Text(status.label, modifier = Modifier.clip(CircleShape).background(color).padding(horizontal = 10.dp, vertical = 4.dp), fontSize = 12.sp)
}

@Composable
private fun SectionHeader(title: String, action: String, onAction: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = ForestGreen, modifier = Modifier.weight(1f))
        TextButton(onClick = onAction) { Text(action) }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier) {
    AppCard(modifier = modifier) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, color = ForestGreen, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(label, color = TextMuted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun HeaderIcon(icon: ImageVector) {
    Box(Modifier.size(68.dp).clip(CircleShape).background(Color(0xFFE7F2E4)), contentAlignment = Alignment.Center) {
        Icon(icon, null, tint = ForestGreen, modifier = Modifier.size(38.dp))
    }
}

@Composable
private fun DashedPhotoBox() {
    Card(
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, ForestGreen.copy(alpha = 0.45f)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth().height(190.dp)
    ) {
        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Icon(Icons.Default.CameraAlt, null, tint = ForestGreen, modifier = Modifier.size(48.dp))
            Text("Tap to add photo (required)", color = ForestGreen, fontWeight = FoantWeight.Bold)
            Text("Camera and gallery hooks are ready for production wiring.", color = TextMuted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun primaryButtonColors() = ButtonDefaults.buttonColors(containerColor = ForestGreen, contentColor = Color.White)
