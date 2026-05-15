package com.example.nammaplatform

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nammaplatform.data.*
import java.util.*

// Specific colors from screenshots
val RailBlue = Color(0xFF0038A8)
val RailYellow = Color(0xFFFFD700)
val RailDark = Color(0xFF002060)
val RailBg = Color(0xFFF9FAFB)

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {
    private lateinit var tts: TextToSpeech
    private lateinit var speechRecognizer: SpeechRecognizer
    private var isListeningState = mutableStateOf(false)
    private var currentSearchTerm = mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        setupSpeechRecognizer()

        setContent {
            val navController = rememberNavController()
            MaterialTheme {
                NavHost(navController = navController, startDestination = "login") {
                    composable("login") { LoginScreen(navController) }
                    composable("home") { HomeScreen(navController) }
                    composable("station/{stationId}") { backStackEntry ->
                        val stationId = backStackEntry.arguments?.getString("stationId")
                        StationTrainsScreen(navController, stationId)
                    }
                }
            }
        }
    }

    private fun setupSpeechRecognizer() {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)
        speechRecognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) { isListeningState.value = true }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() { isListeningState.value = false }
            override fun onError(error: Int) { isListeningState.value = false }
            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                if (!matches.isNullOrEmpty()) {
                    currentSearchTerm.value = matches!![0]
                }
                isListeningState.value = false
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
    }

    private fun startListening() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), 1)
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "kn-IN")
        }
        speechRecognizer.startListening(intent)
    }

    private fun speak(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale("kn", "IN")
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        speechRecognizer.destroy()
        super.onDestroy()
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun LoginScreen(navController: NavController) {
        var mobile by remember { mutableStateOf("") }
        var error by remember { mutableStateOf("") }

        Box(modifier = Modifier.fillMaxSize().background(RailBlue), contentAlignment = Alignment.Center) {
            // Background Circle decoration
            Box(modifier = Modifier.align(Alignment.TopEnd).offset(x = 100.dp, y = (-50).dp).size(280.dp).background(Color.White.copy(alpha = 0.1f), CircleShape))
            
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                // Main Logo
                Surface(
                    color = RailYellow,
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.size(80.dp).shadow(10.dp, RoundedCornerShape(24.dp))
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Train, contentDescription = null, modifier = Modifier.size(48.dp), tint = RailBlue)
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                Text("NAMMA-", color = Color.White, fontSize = 56.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center)
                Text("PLATFORM", color = Color.White, fontSize = 56.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, modifier = Modifier.offset(y = (-16).dp))
                Text("RURAL STATION ASSISTANT", color = RailYellow, fontSize = 14.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                
                Spacer(modifier = Modifier.height(48.dp))
                
                Card(
                    shape = RoundedCornerShape(32.dp), 
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth().shadow(20.dp, RoundedCornerShape(32.dp)),
                    border = androidx.compose.foundation.BorderStroke(4.dp, RailYellow)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Login / ಲಾಗಿನ್", fontWeight = FontWeight.Black, fontSize = 24.sp, color = RailBlue)
                        Text("ENTER DETAILS TO START", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.Gray)
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        OutlinedTextField(
                            value = mobile,
                            onValueChange = { if (it.length <= 10) mobile = it },
                            placeholder = { Text("7676309811") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = RailBlue,
                                unfocusedBorderColor = RailBlue.copy(alpha = 0.5f)
                            )
                        )
                        
                        if (error.isNotEmpty()) {
                            Text(error, color = Color.Red, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp), fontWeight = FontWeight.Bold)
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Button(
                            onClick = {
                                if (mobile.matches(Regex("^\\d{10}$"))) {
                                    navController.navigate("home")
                                } else {
                                    error = "ERROR: Please enter 10 digits"
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = RailDark)
                        ) {
                            Text("LOG IN / ಲಾಗಿನ್", fontWeight = FontWeight.Black, fontSize = 16.sp)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                Text("SIMULATED PIXEL 6 EXPERIENCE", color = Color.White.copy(alpha = 0.3f), fontSize = 10.sp, fontWeight = FontWeight.Black)
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun HomeScreen(navController: NavController) {
        val search = currentSearchTerm.value
        val isListening = isListeningState.value
        val stations = StationData.STATIONS.filter { it.name.contains(search, true) || it.kannada.contains(search) }

        Column(modifier = Modifier.fillMaxSize().background(RailBlue)) {
            // Header
            Row(modifier = Modifier.fillMaxWidth().padding(24.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("STATION / ನಿಲ್ದಾಣ", color = Color.White.copy(alpha = 0.7f), fontSize = 10.sp, fontWeight = FontWeight.Black)
                    Text("Select Station", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Black)
                }
                Surface(
                    onClick = { navController.navigate("login") },
                    color = Color.White.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.ChevronLeft, null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("BACK", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Black)
                    }
                }
            }
            
            // Content
            Column(modifier = Modifier.fillMaxSize().background(Color.White, RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)).padding(24.dp)) {
                // Search Bar
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TextField(
                        value = search,
                        onValueChange = { currentSearchTerm.value = it },
                        placeholder = { Text("SEARCH STATIONS BY NAME", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.LightGray) },
                        modifier = Modifier.weight(1f).shadow(8.dp, RoundedCornerShape(20.dp)),
                        shape = RoundedCornerShape(20.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = RailBg,
                            unfocusedContainerColor = RailBg,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        leadingIcon = { Icon(Icons.Default.Search, null, tint = Color.LightGray) }
                    )
                    
                    Surface(
                        onClick = { startListening() },
                        modifier = Modifier.size(56.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = if(isListening) Color.Red else RailBg,
                        shadowElevation = 4.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(if(isListening) Icons.Default.MicOff else Icons.Default.Mic, contentDescription = null, tint = if(isListening) Color.White else RailBlue)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(stations) { station ->
                        StationCard(station) {
                            currentSearchTerm.value = ""
                            navController.navigate("station/${station.id}")
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun StationCard(station: Station, onClick: () -> Unit) {
        Surface(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth().height(100.dp).shadow(6.dp, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            color = Color.White
        ) {
            Row(modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
                // Side Accent
                Box(modifier = Modifier.width(8.dp).fillMaxHeight().background(RailBlue, RoundedCornerShape(topStart = 20.dp, bottomStart = 20.dp)))
                
                Row(modifier = Modifier.padding(horizontal = 20.dp).weight(1f), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(station.kannada, fontWeight = FontWeight.Black, fontSize = 24.sp, color = RailBlue)
                        Text(station.name.uppercase(), fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.LightGray, letterSpacing = 1.sp)
                    }
                    Icon(Icons.Default.ArrowForward, contentDescription = null, tint = RailYellow, modifier = Modifier.size(32.dp))
                }
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun StationTrainsScreen(navController: NavController, stationId: String?) {
        val station = StationData.STATIONS.find { it.id == stationId } ?: return
        val search = currentSearchTerm.value
        val isListening = isListeningState.value
        val trains = TrainData.TRAINS.filter { it.name.contains(search, true) || it.number.contains(search) || it.kannadaName.contains(search) }

        Column(modifier = Modifier.fillMaxSize().background(RailBlue)) {
            // Header
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 24.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { navController.popBackStack() }, 
                        modifier = Modifier.size(40.dp).background(Color.White.copy(alpha = 0.15f), CircleShape)
                    ) {
                        Icon(Icons.Default.ChevronLeft, null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("STATION / ನಿಲ್ದಾಣ", color = Color.White.copy(alpha = 0.6f), fontSize = 10.sp, fontWeight = FontWeight.Black)
                        Text(station.kannada, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Black)
                    }
                }
                Box(modifier = Modifier.background(RailYellow, RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 6.dp)) {
                    Text("LIVE", color = RailBlue, fontWeight = FontWeight.Black, fontSize = 11.sp)
                }
            }
            
            // Content
            Column(modifier = Modifier.fillMaxSize().background(Color.White, RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp)).padding(24.dp)) {
                // Search
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TextField(
                        value = search,
                        onValueChange = { currentSearchTerm.value = it },
                        placeholder = { Text("SEARCH TRAINS BY NR/NAME", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.LightGray) },
                        modifier = Modifier.weight(1f).shadow(4.dp, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = RailBg,
                            unfocusedContainerColor = RailBg,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        )
                    )
                    IconButton(
                        onClick = { startListening() },
                        modifier = Modifier.size(50.dp).background(RailBg, RoundedCornerShape(16.dp)).shadow(2.dp, RoundedCornerShape(16.dp))
                    ) {
                        Icon(Icons.Default.Mic, null, tint = RailBlue)
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                Text("NEXT 3 TRAINS", fontSize = 12.sp, fontWeight = FontWeight.Black, color = Color.LightGray, letterSpacing = 2.sp)
                Spacer(modifier = Modifier.height(16.dp))
                
                LazyColumn(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    items(trains) { train ->
                        TrainCard(train)
                    }
                }
            }
        }
    }

    @Composable
    fun TrainCard(train: Train) {
        var showLayout by remember { mutableStateOf(false) }

        Surface(
            modifier = Modifier.fillMaxWidth().shadow(12.dp, RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            color = Color.White
        ) {
            Column {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.width(8.dp).height(85.dp).background(RailBlue, RoundedCornerShape(4.dp)))
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(train.kannadaName, fontWeight = FontWeight.Black, fontSize = 15.sp, color = RailBlue)
                        Text(train.number, fontWeight = FontWeight.Black, fontSize = 24.sp, color = Color.Black)
                        Text("• " + train.time, fontWeight = FontWeight.Black, fontSize = 24.sp, color = Color.Black)
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.background(RailBg, RoundedCornerShape(16.dp)).padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Text("PLAT.", fontSize = 9.sp, fontWeight = FontWeight.Black, color = Color.LightGray)
                        Text(train.platform, fontSize = 32.sp, fontWeight = FontWeight.Black, color = RailBlue)
                    }
                }
                
                Row(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = { showLayout = !showLayout },
                        modifier = Modifier.weight(1f).height(56.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = RailBg, contentColor = RailBlue),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("ಲೇಔಟ್ ನೋಡಿ", fontSize = 15.sp, fontWeight = FontWeight.Black)
                    }
                    Surface(
                        onClick = { announce(train) },
                        modifier = Modifier.size(64.dp),
                        color = RailYellow,
                        shape = RoundedCornerShape(14.dp),
                        shadowElevation = 4.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.VolumeUp, null, modifier = Modifier.size(32.dp), tint = RailBlue)
                        }
                    }
                }

                if (showLayout) {
                    Column(modifier = Modifier.padding(20.dp).fillMaxWidth()) {
                        // Status Header in Card
                        Surface(
                            modifier = Modifier.fillMaxWidth().height(80.dp),
                            color = RailBg.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Column {
                                    Text("STATUS", fontSize = 10.sp, fontWeight = FontWeight.Black, color = RailBlue)
                                    Text("${train.time} Arrival", fontSize = 18.sp, fontWeight = FontWeight.Black, color = RailDark)
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Text("PLATFORM", fontSize = 10.sp, fontWeight = FontWeight.Black, color = Color.Gray)
                                    Text(train.platform, fontSize = 28.sp, fontWeight = FontWeight.Black, color = RailBlue)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))
                        Text("COACH POSITION / ಭೋಗಿ ಮಾಹಿತಿ:", fontSize = 12.sp, fontWeight = FontWeight.Black, color = RailBlue)
                        Spacer(modifier = Modifier.height(16.dp))
                        LazyRow(contentPadding = PaddingValues(end = 40.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(train.coaches) { coach ->
                                val coachPrefix = coach.takeWhile { !it.isDigit() }
                                val info = TrainData.COACH_TYPES[coachPrefix] ?: TrainData.COACH_TYPES[coach] ?: CoachInfo("Gen", "#475569")
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Box(
                                        modifier = Modifier.size(width = 75.dp, height = 65.dp).background(Color(android.graphics.Color.parseColor(info.color)), RoundedCornerShape(12.dp)).border(2.dp, RailYellow, RoundedCornerShape(12.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(coach, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Black)
                                            Text(info.name, color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                        
                        Text("Scroll to see more coaches", color = Color.Gray, fontSize = 10.sp, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic, modifier = Modifier.fillMaxWidth().padding(top = 8.dp), textAlign = TextAlign.Center)

                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Announcement Box
                        Surface(
                            modifier = Modifier.fillMaxWidth().border(1.dp, RailYellow.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
                            color = RailYellow.copy(alpha = 0.05f),
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                                Surface(shape = CircleShape, color = RailYellow, modifier = Modifier.size(40.dp)) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Default.Mic, null, tint = RailBlue, modifier = Modifier.size(20.dp))
                                    }
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Text(
                                    "\"ರೈಲು ಸಂಖ್ಯೆ ${train.number}, ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ ${train.platform} ಕ್ಕ್ಕೆ ಬರಲಿದೆ\"",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = RailDark
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Large Assist Button
                        Button(
                            onClick = { announce(train) },
                            modifier = Modifier.fillMaxWidth().height(64.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = RailYellow)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.VolumeUp, null, tint = RailBlue, modifier = Modifier.size(28.dp))
                                Spacer(modifier = Modifier.width(12.dp))
                                Text("ವಿವರ ತಿಳಿಸಿ (ASSIST)", color = RailBlue, fontSize = 18.sp, fontWeight = FontWeight.Black)
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))
                        
                        // Coach Legend
                        Surface(
                            modifier = Modifier.fillMaxWidth().border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(20.dp)),
                            color = RailBg,
                            shape = RoundedCornerShape(20.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.CheckCircle, null, tint = RailBlue, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("COACH LEGEND / ಕೋಚ್ ವಿವರ", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.Gray)
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    TrainData.COACH_TYPES.values.distinctBy { it.name }.forEach { info ->
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(modifier = Modifier.size(24.dp, 24.dp).background(Color(android.graphics.Color.parseColor(info.color)), RoundedCornerShape(6.dp)))
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Text(info.name, fontSize = 13.sp, fontWeight = FontWeight.Black, color = RailDark)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }

    private fun announce(train: Train) {
        val timeParts = train.time.split(" ")
        val clock = timeParts[0].split(":")
        val period = if(timeParts[1] == "AM") "ಬೆಳಿಗ್ಗೆ" else "ಸಂಜೆ"
        val hWord = getKannadaNumberWord(clock[0].toInt())
        val mWord = if(clock[1].toInt() == 0) "" else getKannadaNumberWord(clock[1].toInt())
        
        val announcement = "${train.kannadaName}, ರೈಲು ಸಂಖ್ಯೆ ${numberToKannada(train.number)}, $period $hWord ಗಂಟೆ $mWord ನಿಮಿಷಕ್ಕೆ, ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ ಸಂಖ್ಯೆ ${numberToKannada(train.platform)} ಕ್ಕೆ ಬರಲಿದೆ."
        speak(announcement)
    }

    private fun numberToKannada(numStr: String): String {
        val digits = mapOf('0' to "ಸೊನ್ನೆ", '1' to "ಒಂದು", '2' to "ಎರಡು", '3' to "ಮೂರು", '4' to "ನಾಲ್ಕು", '5' to "ಐದು", '6' to "ಆರು", '7' to "ಏಳು", '8' to "ಎಂಟು", '9' to "ಒಂಬತ್ತು")
        return numStr.map { digits[it] ?: it }.joinToString(" ")
    }

    private fun getKannadaNumberWord(num: Int): String {
        val words = mapOf(1 to "ಒಂದು", 2 to "ಎರಡು", 3 to "ಮೂರು", 4 to "ನಾಲ್ಕು", 5 to "ಐದು", 6 to "ಆರು", 7 to "ಏಳು", 8 to "ಎಂಟು", 9 to "ಒಂಬತ್ತು", 10 to "ಹತ್ತು", 11 to "ಹನ್ನೊಂದು", 12 to "ಹನ್ನೆರಡು", 13 to "ಹದಿಮೂರು", 14 to "ಹದಿನಾಲ್ಕು", 15 to "ಹದಿನೈದು", 16 to "ಹದಿನಾರು", 17 to "ಹದಿನೇಳು", 18 to "ಹದಿನೆಂಟು", 19 to "ಹತ್ತೊಂಬತ್ತು", 20 to "ಇಪ್ಪತ್ತು", 30 to "ಮೂವತ್ತು", 40 to "ನಲವತ್ತು", 50 to "ಐವತ್ತು")
        if (words.containsKey(num)) return words[num]!!
        if (num in 21..59) {
            val ten = (num / 10) * 10
            val unit = num % 10
            return "${words[ten]} ${words[unit]}"
        }
        return num.toString()
    }
}
