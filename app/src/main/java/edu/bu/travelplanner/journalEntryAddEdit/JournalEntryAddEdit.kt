package edu.bu.travelplanner.journalEntryAddEdit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import edu.bu.travelplanner.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JournalEntryAddEdit(    backBtn: () -> Unit,
                        isAdd: Boolean,
                        viewModel: JournalEntryViewModel = hiltViewModel(),
){
    val uiState by viewModel.uiStateFlow.collectAsState()

    var expanded by remember { mutableStateOf(false) }
    val selectedTrip = uiState.allTrips.find { it.id == uiState.tripId }

    val dateFormatter = remember { SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()) }
    var showDatePicker by remember { mutableStateOf(false) }

    var showError by remember { mutableStateOf(false) }

    val transparentTextFieldColors = TextFieldDefaults.colors(
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent,
        disabledContainerColor = Color.Transparent,
        errorContainerColor = Color.Transparent,
        focusedIndicatorColor = Color.Transparent,
        unfocusedIndicatorColor = Color.Transparent,
        disabledIndicatorColor = Color.Transparent
    )

    Column(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ){
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = backBtn) {
                Text("Back")
            }
            Spacer(Modifier.weight(1f))
            Button(
                onClick = {
                        if (isAdd) {
                            if (selectedTrip == null) {
                                showError = true

                            }
                            else {
                                viewModel.addJournalEntry(
                                    selectedTrip?.id ?: "",
                                    uiState.entryDate,
                                    uiState.entryText
                                )
                                backBtn();
                            }

                        } else {
                            viewModel.updateJournalEntry(
                                selectedTrip?.id ?: "",
                                uiState.entryDate,
                                uiState.entryText
                            )
                            backBtn()
                        }
                },
            ) {
                Text("Submit")
            }
        }
        TextField(
            value = dateFormatter.format(uiState.entryDate),
            onValueChange = {  },
            textStyle = TextStyle(
                color = Color.Blue,
                fontSize = 36.sp
            ),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = true) { showDatePicker = true },

            placeholder = {
                Text(
                    text = stringResource(id = R.string.date),
                )
            },
            enabled = false,
            colors = transparentTextFieldColors
        )
        HorizontalDivider()
        Spacer(Modifier.fillMaxWidth().size(32.dp))
        if (showError) {
            Text(
                text = "Please select a trip",
                color = Color.Red,
                modifier = Modifier.padding(8.dp)
            )
        }
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            TextField(
                value = selectedTrip?.destination ?: "Select Trip",
                onValueChange = {},
                readOnly = true,
                label = { Text("Trip") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                },
                modifier = Modifier.menuAnchor(),
                enabled = true
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth()
            ) {
                uiState.allTrips.forEach { trip ->
                    DropdownMenuItem(
                        text = { Text(trip.destination) },
                        onClick = {
                            viewModel.updateTripId(trip.id)
                            expanded = false
                        }

                    )
                }
            }
        }

        if (showDatePicker ) {
            val datePickerState = rememberDatePickerState(
                initialSelectedDateMillis = uiState.entryDate.time
            )
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    Button(onClick = {
                        datePickerState.selectedDateMillis?.let {
                            val calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                            calendar.timeInMillis = it
                            val localCalendar = Calendar.getInstance()
                            localCalendar.set(
                                calendar.get(Calendar.YEAR),
                                calendar.get(Calendar.MONTH),
                                calendar.get(Calendar.DAY_OF_MONTH)
                            )
                            viewModel.updateEntryDate(localCalendar.time)
                        }
                        showDatePicker = false
                    }) {
                        Text("OK")
                    }
                },
                dismissButton = {
                    Button(onClick = { showDatePicker = false }) {
                        Text("Cancel")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        Spacer(modifier = Modifier.padding(8.dp))
            TextField(
                value = uiState.entryText,
                onValueChange = { viewModel.updateEntryText(it) },
                textStyle = TextStyle(
                    fontSize = 18.sp
                ),
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.entryText),
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                colors = transparentTextFieldColors
            )

    }
}
