package com.fit2081.assignment3.ui.questionnaire

import android.annotation.SuppressLint
import android.app.TimePickerDialog
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fit2081.assignment3.R

/**
 * The form UI for collecting the user's food categories, persona, and timings.
 *
 * Shows a loading spinner until data is loaded, then:
 * 1. Checkboxes for food categories
 * 2. Buttons + dropdown for a “persona”
 * 3. Time pickers for meal/sleep/wake times
 * 4. A save button at the bottom
 *
 * All user actions are forwarded to the provided callbacks.
 */
@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun QuestionnaireScreen(
    uiState: QuestionnaireUiState,
    onToggleCategory: (String, Boolean) -> Unit,
    onPersonaSelected: (String) -> Unit,
    onMealTimeChanged: (String) -> Unit,
    onSleepTimeChanged: (String) -> Unit,
    onWakeUpTimeChanged: (String) -> Unit,
    onSave: () -> Unit
) {
    if (uiState.isLoading) {
        Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val selectedFoodCategories = uiState.selectedCategories
    val selectedPersona       = uiState.selectedPersona
    val mealTime              = uiState.mealTime
    val sleepTime             = uiState.sleepTime
    val wakeUpTime            = uiState.wakeUpTime

    var personaDropdownExpanded by remember { mutableStateOf(false) }
    var showPersonaInfo        by remember { mutableStateOf(false) }
    var personaTitle           by remember { mutableStateOf("") }
    var personaImage           by remember { mutableIntStateOf(0) }
    var personaDescription     by remember { mutableStateOf("") }

    val personaDetails = mapOf(
        "Health Devotee"      to (R.drawable.health_devotee      to "I'm passionate about healthy eating & health plays a big part in my life. I may buy superfoods or follow a specific diet. I like to think I am super healthy."),
        "Mindful Eater"       to (R.drawable.mindful_eater       to "I try to make healthy choices, but also enjoy my favorite treats in moderation."),
        "Wellness Striver"    to (R.drawable.wellness_striver    to "I am actively working towards improving my diet and overall health."),
        "Balance Seeker"      to (R.drawable.balance_seeker      to "I believe in a balanced diet and eating in moderation."),
        "Health Procrastinator" to (R.drawable.health_procrastinator to "I want to eat better, but I haven't made any major changes yet."),
        "Food Carefree"       to (R.drawable.food_carefree       to "I eat whatever I want without worrying too much about nutrition.")
    )
    val personaList = personaDetails.keys.toList()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Food Intake Questionnaire",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(16.dp))

        // --- Food categories checkboxes ---
        Text("Tick all the food categories you can eat:", fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        Column {
            val foodOptions = listOf(
                "Fruits", "Vegetables", "Grains", "Red Meat",
                "Seafood", "Poultry", "Fish", "Eggs", "Nuts/Seeds"
            )
            foodOptions.chunked(3).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    rowItems.forEach { category ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = selectedFoodCategories.contains(category),
                                onCheckedChange = { checked ->
                                    onToggleCategory(category, checked)
                                }
                            )
                            Text(category)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // --- Persona buttons & dropdown ---
        Text("Your Persona", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(
            "Click any button below to view details, then select which best fits you.",
            fontSize = 14.sp
        )
        Spacer(Modifier.height(8.dp))
        personaList.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                row.forEach { persona ->
                    OutlinedButton(onClick = {
                        val (img, desc) = personaDetails[persona]!!
                        personaTitle = persona
                        personaImage = img
                        personaDescription = desc
                        showPersonaInfo = true
                    }) {
                        Text(
                            text = persona,
                            color = Color.Black
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
        }

        ExposedDropdownMenuBox(
            expanded = personaDropdownExpanded,
            onExpandedChange = { personaDropdownExpanded = !personaDropdownExpanded }
        ) {
            OutlinedTextField(
                value = selectedPersona,
                onValueChange = { /* readOnly */ },
                label = { Text("Which persona best fits you?", color = Color.Black) },
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = personaDropdownExpanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                textStyle = TextStyle(color = Color.Black),
            )
            ExposedDropdownMenu(
                expanded = personaDropdownExpanded,
                onDismissRequest = { personaDropdownExpanded = false }
            ) {
                personaList.forEach { persona ->
                    DropdownMenuItem(
                        text = { Text(persona) },
                        onClick = {
                            personaDropdownExpanded = false
                            onPersonaSelected(persona)
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // --- Time pickers ---
        Text("Timings", fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        TimePickerField(
            label = "Biggest meal time?",
            selectedTime = mealTime,
            onTimeSelected = onMealTimeChanged,
        )
        Spacer(Modifier.height(8.dp))
        TimePickerField(
            label = "Sleep time?",
            selectedTime = sleepTime,
            onTimeSelected = onSleepTimeChanged
        )
        Spacer(Modifier.height(8.dp))
        TimePickerField(
            label = "Wake-up time?",
            selectedTime = wakeUpTime,
            onTimeSelected = onWakeUpTimeChanged
        )

        Spacer(Modifier.height(24.dp))

        // --- Save button ---
        Button(
            onClick = onSave,
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Save & Continue", fontSize = 18.sp)
        }
    }

    // --- Persona info dialog (UI-only state) ---
    if (showPersonaInfo) {
        AlertDialog(
            onDismissRequest = { showPersonaInfo = false },
            title = { Text(personaTitle) },
            text = {
                Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = personaImage),
                        contentDescription = null
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(personaDescription)
                }
            },
            confirmButton = {
                TextButton(onClick = { showPersonaInfo = false }) {
                    Text("Dismiss")
                }
            }
        )
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun TimePickerField(
    label: String,
    selectedTime: String,
    onTimeSelected: (String) -> Unit
) {
    val context = LocalContext.current
    val (hour, minute) = selectedTime
        .split(":")
        .map { it.toIntOrNull() ?: 0 }
        .let { it[0] to it[1] }

    val timePicker = remember {
        TimePickerDialog(context, { _, h, m ->
            onTimeSelected(String.format("%02d:%02d", h, m))
        }, hour, minute, false)
    }

    OutlinedTextField(
        value = selectedTime,
        onValueChange = {},
        readOnly = true,
        label = { Text(label,color = Color.Black) },
        modifier = Modifier.fillMaxWidth(),
        textStyle = TextStyle(color = Color.Black),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        trailingIcon = {
            IconButton(onClick = { timePicker.show() }) {
                Icon(Icons.Default.AccessTime, contentDescription = null)
            }
        }
    )
}