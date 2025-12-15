package com.fit2081.assignment3.ui.nutricoach

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.CardDefaults.cardElevation
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fit2081.assignment3.data.entities.GenAiTip

/**
 * The main UI for NutriCoach.
 *
 * - Shows current fruit HEIFA score.
 * - If below optimal, lets the user look up fruit details and request AI tips.
 * - If optimal, shows a random inspirational image instead.
 * - Always provides a button to view the history of AI tips.
 */
@Composable
fun NutriCoachScreen(
    uiState: NutriCoachUiState,
    onFruitNameChange: (String) -> Unit,
    onDetailsClicked: () -> Unit,
    onGenerateTip: () -> Unit,
    onLoadAllTips: () -> Unit,
) {
    var showAllDialog by remember { mutableStateOf(false) }

    Column(
        Modifier
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // — Fruit input + Details row —
        uiState.fruitScore.let { score ->
            Text(
                "Your fruit score: ${score.toInt()}/10",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(8.dp))
        }

        if (uiState.showFruitSection) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = uiState.fruitName,
                    onValueChange = { newText -> onFruitNameChange(newText) },
                    label = { Text("Fruit Name") },
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 56.dp)
                )
                Button(
                    onClick = onDetailsClicked,
                    modifier = Modifier.defaultMinSize(minHeight = 56.dp),
                    shape = RoundedCornerShape(50),
                    colors = buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("Details", color = MaterialTheme.colorScheme.onPrimary)
                }
            }

            // — Fruit info/errors —
            uiState.fruitError?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, color = MaterialTheme.colorScheme.error)
            }
            uiState.fruitInfo?.let { info ->
                Spacer(Modifier.height(16.dp))
                listOf(
                    "Family" to info.family,
                    "Calories" to info.nutritions.calories.toString(),
                    "Fat" to info.nutritions.fat.toString(),
                    "Sugar" to info.nutritions.sugar.toString(),
                    "Carbs" to info.nutritions.carbohydrates.toString(),
                    "Protein" to info.nutritions.protein.toString(),
                ).forEach { (label, value) ->
                    OutlinedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        ListItem(
                            headlineContent = { Text(label) },
                            trailingContent = { Text(value) }
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(Modifier.height(16.dp))

            Button(
                onClick = onGenerateTip,
                enabled = !uiState.isGenerating,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (uiState.isGenerating) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                } else {
                    Text("Motivational Message (AI)")
                }
            }

            uiState.aiTip?.let { Text(it, Modifier.padding(16.dp)) }
            uiState.error?.let {
                Text(
                    "Error: ${uiState.error}",
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    onLoadAllTips()
                    showAllDialog = true
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(50),
                colors = buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Show All Tips", color = MaterialTheme.colorScheme.onPrimary)
            }

            if (showAllDialog) {
                AlertDialog(
                    onDismissRequest = { showAllDialog = false },
                    shape = RoundedCornerShape(16.dp),
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 8.dp,

                    title = {
                        Text(
                            text = "AI Tips",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    },

                    text = {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 300.dp)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            uiState.allTips.forEach { tip: GenAiTip ->
                                Card(
                                    shape = RoundedCornerShape(8.dp),
                                    elevation = cardElevation(defaultElevation = 4.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = tip.tipText,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(16.dp)
                                    )
                                }
                            }
                        }
                    },

                    confirmButton = {
                        Button(
                            onClick = { showAllDialog = false },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            shape = RoundedCornerShape(50),
                            colors = buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text("Done", color = MaterialTheme.colorScheme.onPrimary)
                        }
                    }
                )
            }
        } else {
            Text(
                "Great job! Your fruit HEIFA score is already optimal.",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            AsyncImage(
                model = "https://picsum.photos/400/200?random=${uiState.userId}",
                contentDescription = "Fun fruit inspiration",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
        }
    }
}