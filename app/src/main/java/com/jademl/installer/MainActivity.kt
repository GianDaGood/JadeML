
package com.jademl.installer

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Gold = Color(0xFFFFB000)
private val Dark = Color(0xFF090909)
private val Panel = Color(0xFF191919)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                InstallerScreen {
                    Toast.makeText(
                        this,
                        "Download server not connected yet!",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}

@Composable
fun InstallerScreen(onDownload: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF211307), Dark)
                )
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "JADE ML",
            color = Gold,
            fontSize = 18.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 4.sp
        )

        Spacer(Modifier.height(20.dp))

        Text(
            "MLBB",
            color = Gold,
            fontSize = 58.sp,
            fontWeight = FontWeight.Black
        )

        Text(
            "GAME INSTALLER",
            color = Color.White,
            fontSize = 21.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(Modifier.height(30.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Panel)
                .border(1.dp, Gold, RoundedCornerShape(18.dp))
                .padding(20.dp)
        ) {
            Text(
                "GAME RESOURCES",
                color = Gold,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Required storage", color = Color.LightGray)
                Text("10GB+", color = Gold, fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(20.dp))

            LinearProgressIndicator(
                progress = { 0f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(9.dp)
                    .clip(RoundedCornerShape(20.dp)),
                color = Gold,
                trackColor = Color.DarkGray
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "Waiting to download...",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }

        Spacer(Modifier.height(25.dp))

        Button(
            onClick = onDownload,
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Gold,
                contentColor = Color.Black
            )
        ) {
            Text(
                "DOWNLOAD GAME",
                fontSize = 17.sp,
                fontWeight = FontWeight.Black
            )
        }

        Spacer(Modifier.height(12.dp))

        InstallerButton("EXTRACT FILES")
        InstallerButton("VERIFY FILES")
        InstallerButton("INSTALL / LAUNCH")

        Spacer(Modifier.height(25.dp))

        Text(
            "POWERED BY JADEML",
            color = Gold,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun InstallerButton(label: String) {
    OutlinedButton(
        onClick = {},
        enabled = false,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .height(48.dp)
    ) {
        Text(label)
    }
}
