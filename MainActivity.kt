package com.royaldang.bussimulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BusGameDemo() }
    }
}

@Composable
fun BusGameDemo() {
    var speed by remember { mutableIntStateOf(0) }
    var passengers by remember { mutableIntStateOf(12) }
    var mirrors by remember { mutableStateOf(false) var steering by remember { mutableStateOf("CENTER") }}
    val dark = Color(0xFF15171B)
    val red = Color(0xFFD71920)
    MaterialTheme {
        Column(Modifier.fillMaxSize().background(dark).padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("ROYAL DANG", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Black)
            Text("BUS SIMULATOR", color = Color(0xFFFFC857), fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(18.dp))
            Box(Modifier.fillMaxWidth().weight(1f).background(Color(0xFF303A35), RoundedCornerShape(18.dp)), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🇳🇵  NEPAL HIGHWAY  🇳🇵", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(22.dp))
                    Text("🚌", fontSize = 100.sp)
                    Text("LUXURY COACH", color = Color.White, fontWeight = FontWeight.Bold)
                    Text("MISSION: NEPALGUNJ  →  GHORAHI", color = Color(0xFFFFD166), fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(14.dp))
            Text("SPEED  $speed km/h     PASSENGERS  $passengers / 60", color = Color.White, fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { speed = (speed + 5).coerceAtMost(100) }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = red)) { Text("ACCELERATE") }
                Button(onClick = { speed = (speed - 5).coerceAtLeast(0) }, modifier = Modifier.weight(1f)) { Text("BRAKE") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { passengers = (passengers + 1).coerceAtMost(60) }, modifier = Modifier.weight(1f)) { Text("＋ Passenger") }
                OutlinedButton(onClick = { mirrors = !mirrors }, modifier = Modifier.weight(1f)) { Text(if (mirrors) "Hide mirrors" else "Show mirrors") }
            }
            Text(if (mirrors) Row(
    Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(12.dp)
) {
    Button(
        onClick = { steering = "LEFT" },
        modifier = Modifier.weight(1f)
    ) {
        Text("◀ LEFT")
    }

    Button(
        onClick = { steering = "RIGHT" },
        modifier = Modifier.weight(1f)
    ) {
        Text("RIGHT ▶")
    }
}

Text(
    "STEERING: $steering",
    color = Color.White,
    fontSize = 17.sp,
    fontWeight = FontWeight.Bold
)"LEFT MIRROR     |     RIGHT MIRROR" else "Steering controls: ◀     ▶", color = Color.LightGray, modifier = Modifier.padding(8.dp))
        }
    }
}
