package com.example.first_kmp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App()
        }
    }
}

@Composable
fun App() {
    MaterialTheme {
        var imageVisible by remember { mutableStateOf(true) }
        Column(Modifier.fillMaxSize().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            AnimatedVisibility(imageVisible) {
                Image(
                    painter = painterResource(id = android.R.drawable.ic_dialog_info),
                    contentDescription = "Sample Image",
                    modifier = Modifier.size(100.dp)
                )
            }
            Button(onClick = { imageVisible = !imageVisible }) {
                Text(if (imageVisible) "Hide Image" else "Show Image")
            }
            AnimatedVisibility(!imageVisible) {
                Text("Image is hidden!")
            }
        }
    }
}