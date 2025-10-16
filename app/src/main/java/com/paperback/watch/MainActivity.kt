package com.paperback.watch

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.livedata.observeAsState

import androidx.compose.material3.ButtonDefaults



class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        StopWatchApp()
        }
    }
}


@Composable
fun DrawCircle(
    time: String,
    onStart: () -> Unit,
    onStop: () -> Unit,
    onReset: () -> Unit,
    onResume: () -> Unit,
    isRunning: Boolean,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center,

    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(300.dp)
                .clip(CircleShape)
                .background(Color(0xFF292938)),

            ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Stopwatch time
                Text(
                    text = time,
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )


            }
        }
            // Buttons at bottom
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                Button(
                    onClick = onStart,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF292938),
                        contentColor = Color.White
                    )
                ) { Text("Start") }
                Spacer(modifier = Modifier.width(8.dp))


                Button(
                    onClick = { if (isRunning) onStop() else onResume() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF292938),
                        contentColor = Color.White
                    )
                ) {
                    Text(if (isRunning) "Pause" else "Resume")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = onReset,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF292938),
                        contentColor = Color.White
                    )) { Text("Reset") }
            }
        }
    }


@Composable
fun StopWatchApp(viewModel: ClockViewModel = viewModel()){
    val time by viewModel.time.observeAsState("00:00:00:00")
    val isRunning by viewModel.isRunning.observeAsState(false)

    DrawCircle(
        time = time,
        isRunning = isRunning,           // pass Boolean, not LiveData
        onResume = { viewModel.resume() },
        onStop = { viewModel.stop() },
        onReset = { viewModel.reset() },
        onStart = {viewModel.start()}
    )

}

@Preview(showSystemUi  = true)
@Composable
fun MyPreview(){
    DrawCircle(
        "00:00:00:00", {}, {}, {}, {},
        isRunning = false
    )

}