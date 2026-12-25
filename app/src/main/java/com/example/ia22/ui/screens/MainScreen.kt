package com.example.ia22.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ia22.data.AiModule
import com.example.ia22.data.ModuleRepository
import com.example.ia22.ui.theme.*
import com.example.ia22.viewmodel.AiViewModel
import com.example.ia22.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(viewModel: AiViewModel) {
    val context = LocalContext.current
    var inputCommand by remember { mutableStateOf("") }
    var showAi23nDialog by remember { mutableStateOf(false) }
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Build,
                            contentDescription = "NetSecure Logo",
                            tint = PrimaryCyber,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("IA22 NetSecurePro AI23N", fontWeight = FontWeight.Bold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkSurface,
                    titleContentColor = TextLight
                ),
                actions = {
                    IconButton(onClick = { showAi23nDialog = true }, modifier = Modifier.testTag("ai23n_exec_button")) {
                        Icon(Icons.Default.Settings, contentDescription = "AI23N Exec PKG", tint = AccentGreen)
                    }
                }
            )
        },
        containerColor = DarkBackground
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Header Info Banner
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "AI23N – BUILD HTML EXEC & ZÉRO TRUST",
                            style = MaterialTheme.typography.titleLarge,
                            color = PrimaryCyber
                        )
                        Text(
                            text = "Écosystème officiel NetSecurePro IA & Script Complet Indépendant",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextLight
                        )
                        Divider(color = Color.DarkGray, thickness = 1.dp)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Zoubirou Mohammed Ilyes",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = TextLight
                                )
                                Text(
                                    text = "ORCID: 0009-0007-7571-3178",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = AccentGreen
                                )
                            }
                            TextButton(
                                onClick = {
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://orcid.org/0009-0007-7571-3178"))
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.testTag("orcid_button")
                            ) {
                                Text("ORCID", color = PrimaryCyber)
                            }
                        }
                    }
                }
            }

            // AI Console Section
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "AI Console",
                                tint = AccentGreen,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Console de logique AI23N & Build HTML",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextLight,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        OutlinedTextField(
                            value = inputCommand,
                            onValueChange = { inputCommand = it },
                            placeholder = { Text("Tape ta commande AI23N / script HTML ici...", color = TextMuted) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_ia_field"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PrimaryCyber,
                                unfocusedBorderColor = Color.DarkGray,
                                focusedTextColor = TextLight,
                                unfocusedTextColor = TextLight
                            ),
                            shape = RoundedCornerShape(8.dp),
                            minLines = 2
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { viewModel.runIA(inputCommand) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("run_ia_button"),
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryCyber),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Lancer AI23N", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                            OutlinedButton(
                                onClick = { viewModel.runIA("BUILD_HTML_EXEC: " + (inputCommand.ifBlank { "default_payload" })) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("build_html_button"),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text("Build HTML Exec", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = AccentGreen)
                            }
                        }

                        // Result Box
                        when (val state = uiState) {
                            is UiState.Loading -> {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(DarkBackground, RoundedCornerShape(8.dp))
                                        .padding(12.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(20.dp),
                                            color = PrimaryCyber,
                                            strokeWidth = 2.dp
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("🧠 AI23N Exécution Zéro Trust en cours...", color = TextLight)
                                    }
                                }
                            }
                            is UiState.Success -> {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(DarkBackground, RoundedCornerShape(8.dp))
                                        .padding(12.dp)
                                        .testTag("result_ia_box")
                                ) {
                                    Text(
                                        text = state.text,
                                        color = AccentGreen,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                            is UiState.Error -> {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(DarkBackground, RoundedCornerShape(8.dp))
                                        .padding(12.dp)
                                ) {
                                    Text(
                                        text = state.message,
                                        color = MaterialTheme.colorScheme.error,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                            is UiState.Idle -> {
                                // Nothing displayed
                            }
                        }
                    }
                }
            }

            // Modules IA intégrés Header
            item {
                Text(
                    text = "Modules AI23N & NetSecurePro IA intégrés",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextLight,
                    fontWeight = FontWeight.Bold
                )
            }

            // Modules Cards
            items(ModuleRepository.modules) { module ->
                ModuleCard(module = module)
            }
        }
    }

    if (showAi23nDialog) {
        AlertDialog(
            onDismissRequest = { showAi23nDialog = false },
            containerColor = DarkSurface,
            title = { Text("AI23N ExecPKG & JSON Prompt", color = PrimaryCyber) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("JSON Prompt Config & Zero-Trust Native Script Execution:", color = TextLight, fontWeight = FontWeight.Bold)
                    Text("{\n  \"engine\": \"AI23N\",\n  \"mode\": \"zero_trust_native\",\n  \"build\": \"HTML_EXEC\",\n  \"author\": \"Zoubirou Mohammed Ilyes\",\n  \"orcid\": \"0009-0007-7571-3178\"\n}", color = AccentGreen, fontSize = 13.sp)
                }
            },
            confirmButton = {
                TextButton(onClick = { showAi23nDialog = false }) {
                    Text("Fermer", color = PrimaryCyber)
                }
            }
        )
    }
}

@Composable
fun ModuleCard(module: AiModule) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("module_card_${module.name}"),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = module.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = PrimaryCyber,
                    fontWeight = FontWeight.Bold
                )
                Surface(
                    color = AccentGreen.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = module.status,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = AccentGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Text(
                text = module.description,
                style = MaterialTheme.typography.bodyMedium,
                color = TextLight
            )
        }
    }
}
