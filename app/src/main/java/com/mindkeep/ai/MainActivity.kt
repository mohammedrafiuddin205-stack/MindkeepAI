package com.mindkeep.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAlarm
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mindkeep.ai.data.MemoryDatabase
import com.mindkeep.ai.data.MemoryItem
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = MemoryDatabase.getInstance(applicationContext)
        val scope = kotlinx.coroutines.CoroutineScope(
            kotlinx.coroutines.SupervisorJob() + kotlinx.coroutines.Dispatchers.IO
        )

        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                MindkeepHome(
                    onSaveMemory = { text ->
                        scope.launch {
                            db.memoryDao().insert(
                                MemoryItem(content = text, createdAt = System.currentTimeMillis())
                            )
                        }
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MindkeepHome(onSaveMemory: (String) -> Unit) {
    var input by remember { mutableStateOf("") }
    var saved by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("MINDKEEP AI")
                        Text(
                            "Your private offline companion",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card {
                Column(
                    Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Memory, contentDescription = null)
                    Text("Your memory starts here", style = MaterialTheme.typography.titleLarge)
                    Text("Save a thought, a person, or an important detail. Your first version stores it locally on this phone.")
                }
            }

            OutlinedTextField(
                value = input,
                onValueChange = {
                    input = it
                    saved = false
                },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("What should I remember?") },
                minLines = 3
            )

            Button(
                onClick = {
                    if (input.isNotBlank()) {
                        onSaveMemory(input.trim())
                        input = ""
                        saved = true
                    }
                },
                enabled = input.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save to my memory")
            }

            if (saved) {
                Text("Saved locally.", color = MaterialTheme.colorScheme.primary)
            }

            HorizontalDivider()

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AddAlarm, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Reminders and alarms", style = MaterialTheme.typography.titleMedium)
            }
            Text("Next module: natural-language reminders with Android notifications.")

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Mic, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Offline voice assistant")
            }
            Text("Next module: local speech recognition and expressive speech output.")

            Spacer(Modifier.weight(1f))
            Text("Version 0.1 • Local-first foundation", style = MaterialTheme.typography.labelSmall)
        }
    }
}
