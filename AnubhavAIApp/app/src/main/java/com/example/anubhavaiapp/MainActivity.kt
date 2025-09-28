package com.example.anubhavaiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.example.anubhavaiapp.ui.theme.AnubhavAIAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AnubhavAIAppTheme {
                GenerateInfoScreen()
            }
        }
    }
}

@Composable
fun GenerateInfoScreen() {
    var generatedInfo by remember { mutableStateOf("") }
    var isLoadingInfo by remember { mutableStateOf(false) }
    var showInfoDialog by remember { mutableStateOf(false) }
    var customPrompt by remember { mutableStateOf("") }
    var useCustomPrompt by remember { mutableStateOf(false) }
    val aiService = remember { AIService() }
    val coroutineScope = rememberCoroutineScope()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Anubhav AI App",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Text(
            text = "Generate AI-powered information about various topics",
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        // Toggle between random topics and custom prompt
        Row(
            modifier = Modifier.padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Random Topics", fontSize = 14.sp)
            Switch(
                checked = useCustomPrompt,
                onCheckedChange = { useCustomPrompt = it },
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            Text("Custom Prompt", fontSize = 14.sp)
        }
        
        // Custom prompt input field
        if (useCustomPrompt) {
            OutlinedTextField(
                value = customPrompt,
                onValueChange = { customPrompt = it },
                label = { Text("Enter your question or topic") },
                placeholder = { Text("e.g., What is quantum computing?") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                maxLines = 3
            )
        }
        
        Button(
            onClick = {
                coroutineScope.launch {
                    isLoadingInfo = true
                    try {
                        generatedInfo = if (useCustomPrompt && customPrompt.isNotBlank()) {
                            aiService.generateCustomInfo(customPrompt)
                        } else {
                            aiService.generateGeneralInfo()
                        }
                        showInfoDialog = true
                    } catch (e: Exception) {
                        generatedInfo = "Error generating information: ${e.message}"
                        showInfoDialog = true
                    } finally {
                        isLoadingInfo = false
                    }
                }
            },
            modifier = Modifier.padding(bottom = 16.dp),
            enabled = !isLoadingInfo && (!useCustomPrompt || customPrompt.isNotBlank())
        ) {
            if (isLoadingInfo) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(if (isLoadingInfo) "Generating..." else "Generate Info")
        }
        
        Text(
            text = if (useCustomPrompt) {
                "Enter your question above and click Generate Info!"
            } else {
                "Click the button above to generate interesting AI-powered information!"
            },
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
    
    // AI Info Dialog
    if (showInfoDialog) {
        AlertDialog(
            onDismissRequest = { showInfoDialog = false },
            title = {
                Text("AI Generated Information")
            },
            text = {
                Text(generatedInfo)
            },
            confirmButton = {
                TextButton(onClick = { showInfoDialog = false }) {
                    Text("Close")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    AnubhavAIAppTheme {
        GenerateInfoScreen()
    }
}