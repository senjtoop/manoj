package com.example.encryptfull.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.encryptfull.data.DefaultMappings

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val mappings = DefaultMappings.list
    val encMap = mappings.associate { it.first to it.second }
    val decMap = mappings.associate { it.second to it.first }

    var input by remember { mutableStateOf("") }
    var output by remember { mutableStateOf("") }
    var mode by remember { mutableStateOf("Encrypt") }

    fun process(text: String, map: Map<String,String>): String {
        var out = text
        val keys = map.keys.sortedByDescending { it.length }
        for (k in keys) out = out.replace(k, map[k] ?: k)
        return out
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Mode: $mode")
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { mode = "Encrypt" }) { Text("Encrypt") }
            Button(onClick = { mode = "Decrypt" }) { Text("Decrypt") }
        }
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Input") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            output = if (mode == "Encrypt") process(input, encMap) else process(input, decMap)
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Process")
        }
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = output, onValueChange = {}, label = { Text("Output") }, modifier = Modifier.fillMaxWidth(), readOnly = true)
    }
}
