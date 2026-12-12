
package com.ayla.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AylaApp()
        }
    }
}

@Composable
fun AylaApp() {
    var message by remember {
        mutableStateOf("Hello! I am AYLA.")
    }

    var listening by remember {
        mutableStateOf(false)
    }

    val background = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF071525),
            Color(0xFF020812),
            Color(0xFF000000)
        )
    )

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "AYLA AI",
                    color = Color(0xFF35E5FF),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "YOUR PERSONAL AI ASSISTANT",
                    color = Color.LightGray,
                    fontSize = 11.sp
                )

                Spacer(modifier = Modifier.height(55.dp))

                Box(
                    modifier = Modifier
                        .size(180.dp)
                        .background(
                            Color(0xFF063D55),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(145.dp)
                            .background(
                                Color(0xFF087FA0),
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "A",
                            color = Color.White,
                            fontSize = 85.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(35.dp))

                Text(
                    text = if (listening)
                        "Listening..."
                    else
                        "Ready to assist you",
                    color = Color(0xFF35E5FF),
                    fontSize = 17.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        listening = !listening
                        message = if (listening)
                            "AYLA is ready to listen."
                        else
                            "Hello! I am AYLA."
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF087FA0)
                    ),
                    shape = RoundedCornerShape(30.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp)
                ) {
                    Text(
                        text = if (listening)
                            "STOP"
                        else
                            "ACTIVATE AYLA",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    text = message,
                    color = Color.White,
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(55.dp))

                Text(
                    text = "BENGALI  •  HINDI  •  ENGLISH",
                    color = Color.Gray,
                    fontSize = 11.sp
                )
            }
        }
    }
}
