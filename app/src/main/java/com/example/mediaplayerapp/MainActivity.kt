package com.example.mediaplayerapp

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mediaplayerapp.ui.theme.MediaPlayerAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MediaPlayerAppTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    MediaPlayerUI()
                }
            }
        }
    }
}

@Composable
fun MediaPlayerUI() {
    val context = LocalContext.current
    val mediaPlayer = remember {
        MediaPlayer.create(context, R.raw.audio)
    }

    var isPlaying by remember { mutableStateOf(false) }
    var isPaused by remember { mutableStateOf(false) }

    mediaPlayer.setOnCompletionListener {
        Toast.makeText(context, "Reproducción finalizada", Toast.LENGTH_SHORT).show()
        isPlaying = false
        isPaused = false
        mediaPlayer.seekTo(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(id = R.string.app_title),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 48.dp)
        )

        Button(
            onClick = {
                mediaPlayer.start()
                isPlaying = true
                isPaused = false
                Toast.makeText(context, "Reproducción iniciada", Toast.LENGTH_SHORT).show()
            },
            enabled = !isPlaying,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(bottom = 16.dp)
        ) {
            Text(text = stringResource(id = R.string.btn_iniciar))
        }

        Button(
            onClick = {
                mediaPlayer.pause()
                isPaused = true
                Toast.makeText(context, "Reproducción pausada", Toast.LENGTH_SHORT).show()
            },
            enabled = isPlaying && !isPaused,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(bottom = 16.dp)
        ) {
            Text(text = stringResource(id = R.string.btn_pausar))
        }

        Button(
            onClick = {
                mediaPlayer.start()
                isPaused = false
                Toast.makeText(context, "Reproducción continuada", Toast.LENGTH_SHORT).show()
            },
            enabled = isPaused,
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text(text = stringResource(id = R.string.btn_continuar))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MediaPlayerAppTheme {
        MediaPlayerUI()
    }
}
