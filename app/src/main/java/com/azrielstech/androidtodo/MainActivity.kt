package com.azrielstech.androidtodo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.azrielstech.androidtodo.ui.theme.AndroidToDoTheme
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.TextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidToDoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting( modifier: Modifier = Modifier) {
    var angka1 by remember { mutableStateOf("")}
    var angka2 by remember { mutableStateOf("")}

    var hasil by remember { mutableStateOf(0f)}

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Android Calculator",
            style = TextStyle(
                color = Color.Red,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic,
                fontFamily = FontFamily.SansSerif
            )
        )

        TextField(
            value = angka1,
            onValueChange = { angka1 = it },
            label = { Text("Masukkan Angka Pertama") }
        )
        TextField(
            value = angka2,
            onValueChange = { angka2 = it },
            label = { Text("Masukkan Angka Kedua") }
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    val intangka1 = angka1.toFloat()
                    val intangka2 = angka2.toFloat()

                    hasil = intangka1 + intangka2
                },
                modifier = Modifier.width(80.dp)
            ) {
                Text("+")
            }

            Button(
                onClick = {
                    val intangka1 = angka1.toFloat()
                    val intangka2 = angka2.toFloat()

                    hasil = intangka1 - intangka2
                },
                modifier = Modifier.width(80.dp)
            ) {
                Text("-")
            }
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    val intangka1 = angka1.toFloat()
                    val intangka2 = angka2.toFloat()

                    hasil = intangka1 * intangka2
                },
                modifier = Modifier.width(80.dp)
            ) {
                Text("*")
            }

            Button(
                onClick = {
                    val intangka1 = angka1.toFloat()
                    val intangka2 = angka2.toFloat()

                    hasil = intangka1 / intangka2
                },
                modifier = Modifier.width(80.dp)
            ) {
                Text("/")
            }
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = {
                angka1 = ""
                angka2 = ""
                hasil = 0f
            },
            modifier = Modifier.width(180.dp)
        ) {
            Text("RESET")
        }
        if (hasil != 0f){
            Text(
                text = "Hasilnya $hasil"
            )
        }
    }
}