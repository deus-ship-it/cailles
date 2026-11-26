package fr.lesamoureuxdescailles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val FarmGreen = Color(0xFF496B45)
private val Cream = Color(0xFFFFF8E9)
private val SoftGreen = Color(0xFFE8F0DF)
private val Ink = Color(0xFF293328)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = FarmGreen, background = Cream, surface = Color.White,
                onBackground = Ink, onSurface = Ink
            )) { HomeScreen() }
        }
    }
}

@Composable
private fun HomeScreen() {
    Surface(Modifier.fillMaxSize(), color = Cream) {
        Column(
            Modifier.fillMaxSize().padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("🐤  NOTRE PETIT ÉLEVAGE", color = FarmGreen,
                fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text("Les cailles\ndes amoureux", fontSize = 32.sp,
                lineHeight = 36.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("Un carnet à deux, pour prendre soin de chaque œuf et de chaque poussin.",
                color = Ink.copy(alpha = .75f), fontSize = 16.sp)
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = SoftGreen)) {
                Column(Modifier.padding(18.dp)) {
                    Text("🌿  NOTRE COUVÉE", color = FarmGreen, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("La première couvée", fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
                    Text("Le suivi de notre aventure commence ici.",
                        color = Ink.copy(alpha = .75f))
                }
            }
            Text("LE CARNET", color = FarmGreen, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            FeatureCard("🥚", "Incubation", "Dates, température, humidité et mirages")
            FeatureCard("🐣", "Naissances", "Éclosions et bilan de la couvée")
            FeatureCard("🌱", "Suivi des poussins", "Croissance, observations et soins")
            Spacer(Modifier.weight(1f))
            Text("Version de départ • Synchronisation à configurer",
                color = Ink.copy(alpha = .55f), fontSize = 12.sp)
        }
    }
}

@Composable
private fun FeatureCard(emoji: String, title: String, subtitle: String) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            Text(emoji, fontSize = 25.sp)
            Column {
                Text(title, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text(subtitle, fontSize = 13.sp, color = Ink.copy(alpha = .68f))
            }
        }
    }
}
