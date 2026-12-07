package ai.bossai1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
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

private val Ink = Color(0xFF090B12)
private val Panel = Color(0xFF151925)
private val Gold = Color(0xFFFFC247)
private val Red = Color(0xFFB51F32)
private val Blue = Color(0xFF35C8FF)
private val Muted = Color(0xFF9AA4B5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BossTheme { BossApp() } }
    }
}

@Composable
private fun BossTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Ink, surface = Panel, primary = Gold,
            secondary = Blue, onBackground = Color.White, onSurface = Color.White
        ),
        content = content
    )
}

private data class ChatMessage(val text: String, val fromUser: Boolean)

@Composable
private fun BossApp() {
    var selected by remember { mutableStateOf("Chat") }
    var input by remember { mutableStateOf("") }
    var language by remember { mutableStateOf("தமிழ்") }
    val messages = remember {
        mutableStateListOf(
            ChatMessage("வணக்கம்! நான் KETTVAN. உங்கள் BOSS AI உதவியாளர். என்ன செய்யலாம்?", false)
        )
    }

    Scaffold(
        containerColor = Ink,
        bottomBar = {
            NavigationBar(containerColor = Panel, contentColor = Gold) {
                listOf("Chat", "Studio", "Tools", "Settings").forEach { item ->
                    NavigationBarItem(
                        selected = selected == item,
                        onClick = { selected = item },
                        icon = {
                            Icon(
                                when (item) {
                                    "Chat" -> Icons.Default.Chat
                                    "Studio" -> Icons.Default.Code
                                    "Tools" -> Icons.Default.Terminal
                                    else -> Icons.Default.Settings
                                }, contentDescription = item
                            )
                        },
                        label = { Text(item) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Gold, selectedTextColor = Gold,
                            indicatorColor = Red, unselectedIconColor = Muted,
                            unselectedTextColor = Muted
                        )
                    )
                }
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier.size(42.dp).background(Red, CircleShape),
                    contentAlignment = Alignment.Center
                ) { Text("♛", color = Gold, fontSize = 25.sp) }
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("BOSS AI", color = Gold, fontWeight = FontWeight.Black, fontSize = 20.sp)
                    Text("POWERED BY KETTVAN", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
                }
                TextButton(onClick = {
                    language = if (language == "தமிழ்") "English" else if (language == "English") "Tanglish" else "தமிழ்"
                }) { Text(language, color = Blue) }
            }
            Spacer(Modifier.height(18.dp))
            when (selected) {
                "Chat" -> {
                    Text("உங்கள் AI உதவியாளர்", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Ask. Build. Create.", color = Muted, fontSize = 13.sp)
                    Spacer(Modifier.height(14.dp))
                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(messages) { msg -> MessageBubble(msg) }
                    }
                    Row(
                        Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(22.dp)).padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BasicTextField(
                            value = input, onValueChange = { input = it },
                            modifier = Modifier.weight(1f).padding(8.dp),
                            textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.White),
                            decorationBox = { inner ->
                                if (input.isEmpty()) Text("உங்கள் செய்தியை எழுதுங்கள்...", color = Muted)
                                inner()
                            }
                        )
                        IconButton(onClick = { /* TODO: integrate Android SpeechRecognizer */ }) {
                            Icon(Icons.Default.Mic, contentDescription = "Voice input", tint = Blue)
                        }
                        IconButton(onClick = {
                            if (input.isNotBlank()) {
                                messages.add(ChatMessage(input.trim(), true))
                                messages.add(ChatMessage("இது UI prototype பதில். AI Provider / AntiGem Core இணைப்பு அடுத்த கட்டத்தில் தேவை.", false))
                                input = ""
                            }
                        }) {
                            Icon(Icons.Default.Send, contentDescription = "Send", tint = Gold)
                        }
                    }
                }
                "Studio" -> ModulePage("Coding Studio", listOf("Code Editor", "Project Files", "Build APK", "Build Logs", "GitHub"))
                "Tools" -> ModulePage("Developer Tools", listOf("Linux Terminal", "AI Agents", "MCP Servers", "Browser Preview", "Backups"))
                else -> ModulePage("Settings", listOf("Language & Voice", "AI Providers", "Appearance", "Privacy & Security", "About BOSS AI"))
            }
        }
    }
}

@Composable
private fun MessageBubble(message: ChatMessage) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (message.fromUser) Arrangement.End else Arrangement.Start) {
        Surface(
            color = if (message.fromUser) Color(0xFF3A2430) else Panel,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.widthIn(max = 310.dp)
        ) {
            Text(message.text, Modifier.padding(14.dp), color = Color.White, fontSize = 14.sp)
        }
    }
}

@Composable
private fun ModulePage(title: String, items: List<String>) {
    Text(title, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
    Text("இந்த பகுதி Core Integration-க்கு தயாரான UI அமைப்பு.", color = Muted, fontSize = 13.sp)
    Spacer(Modifier.height(16.dp))
    items.forEach { item ->
        Surface(
            color = Panel, shape = RoundedCornerShape(14.dp),
            modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp)
        ) {
            Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(item, color = Color.White, modifier = Modifier.weight(1f))
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Gold)
            }
        }
    }
}
