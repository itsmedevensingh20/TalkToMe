package org.talktome

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        var currentTime by remember { mutableLongStateOf(0L) }

        LaunchedEffect(key1 = true) {
            currentTime = getEpochTime()
            delay(10L)
        }

        Box(modifier = Modifier.fillMaxSize()) {
            Text(
                text = currentTime.toString(), modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}