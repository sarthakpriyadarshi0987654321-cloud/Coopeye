package com.coopeye.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CoopeyeApp() }
    }
}

@Composable
private fun CoopeyeApp() {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF8BC34A),
            secondary = Color(0xFFB7D889),
            background = Color(0xFF101510),
            surface = Color(0xFF1A241B)
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF101510)
        ) {
            var address by remember { mutableStateOf("opsurvivalx.aternos.me:16900") }
            var savedAddress by remember { mutableStateOf("opsurvivalx.aternos.me:16900") }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF101510))
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("COOPEYE", fontSize = 27.sp, fontWeight = FontWeight.Black, color = Color(0xFFB7E879))
                Text("Your Minecraft server companion", color = Color(0xFFB9C5B7))
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1A241B)),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("SERVER STATUS", fontWeight = FontWeight.Bold, color = Color(0xFFB7E879))
                            Text("NOT CHECKED", color = Color(0xFFE5C46A), fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(14.dp))
                        Text(savedAddress, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(8.dp))
                        Text("Connect monitoring to see live status and player data.", color = Color(0xFFB9C5B7))
                    }
                }
                Text("Server address", fontWeight = FontWeight.Bold, color = Color.White)
                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Java server address") }
                )
                Button(
                    onClick = { savedAddress = address.trim() },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = address.isNotBlank()
                ) { Text("Save server") }
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1A241B)),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("V1 BUILD", color = Color(0xFFB7E879), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        Text("This first build establishes the Android app and server profile. Live monitoring, accounts, history and widgets will be connected in the next build.", color = Color(0xFFB9C5B7))
                    }
                }
                Spacer(Modifier.weight(1f))
                Text("Coopeye • Version 1.0.0", color = Color(0xFF718071), fontSize = 12.sp)
            }
        }
    }
}
