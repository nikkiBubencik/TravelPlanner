package edu.bu.travelplanner.tripAddEdit

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import edu.bu.travelplanner.R
import edu.bu.travelplanner.activities.ActivitiesScreen
import edu.bu.travelplanner.data.Activity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TripAddEdit( onViewJournalEntries: () -> Unit,
                 backBtn: () -> Unit,
                isAdd: Boolean,
                onAdd: () -> Unit,
                onAddActivity: () -> Unit,
                onSelectActivity: (Activity) -> Unit,
                viewModel: TripViewModel = hiltViewModel(),
){
    val uiState by viewModel.uiStateFlow.collectAsState()
    var canEdit by remember{mutableStateOf(isAdd)}

    val dateFormatter = remember { SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()) }
    var showStartDatePicker by remember { mutableStateOf(false) }
    var showEndDatePicker by remember { mutableStateOf(false) }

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
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = backBtn) {
                Text("Back")
            }
            Spacer(Modifier.weight(1f))
            if(!canEdit) {
                Button(onClick = onViewJournalEntries) {
                    Text("Journal")
                }
                Spacer(Modifier.weight(1f))
            }
            Button(
                onClick = {
                    if (canEdit) {
                        if (isAdd) {
                            viewModel.addTrip(
                                uiState.destination,
                                uiState.startDate,
                                uiState.endDate,
                                uiState.hotel,
                                uiState.notes,
                                uiState.airline
                            )
                            onAdd() // Navigate back after adding
                        } else {
                            viewModel.updateTrip(
                                uiState.destination,
                                uiState.startDate,
                                uiState.endDate,
                                uiState.hotel,
                                uiState.notes,
                                uiState.airline
                            )
                            canEdit = false
                        }
                    } else {
                        canEdit = true
                    }
                },
            ) {
                Text(if (canEdit) "Submit" else "Edit")
            }
        }

        Column {
                TextField(
                    value = uiState.destination,
                    onValueChange = { viewModel.updateDestination(it) },
                    textStyle = TextStyle(
                        color = Color.Blue,
                        fontSize = 36.sp
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            text = stringResource(id = R.string.destination),
                        )
                    },
                    readOnly = !canEdit,
                    colors = transparentTextFieldColors
                )
                HorizontalDivider()
                Spacer(Modifier.fillMaxWidth().size(32.dp))
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically)
                {
                    Text(
                        text = "From: ",
                        textAlign = TextAlign.Left,
                        fontWeight = FontWeight.Bold
                    )
                    TextField(
                        value = uiState.startDate,
                        onValueChange = { },
                        textStyle = TextStyle(
                            fontSize = 18.sp,
                            color = Color.Black
                        ),
                        placeholder = {
                            Text(
                                text = stringResource(id = R.string.startDate),
                            )
                        },
                        readOnly = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = canEdit) { showStartDatePicker = true },
                        enabled = false,
                        colors = transparentTextFieldColors
                    )
                }

                if (showStartDatePicker && canEdit) {
                    val initialDate = try {
                        dateFormatter.parse(uiState.startDate)?.time
                    } catch (e: Exception) {
                        null
                    } ?: System.currentTimeMillis()

                    val datePickerState = rememberDatePickerState(
                        initialSelectedDateMillis = initialDate
                    )
                    DatePickerDialog(
                        onDismissRequest = { showStartDatePicker = false },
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
                                    viewModel.updateStartDate(dateFormatter.format(localCalendar.time))
                                }
                                showStartDatePicker = false
                            }) {
                                Text("OK")
                            }
                        },
                        dismissButton = {
                            Button(onClick = { showStartDatePicker = false }) {
                                Text("Cancel")
                            }
                        }
                    ) {
                        DatePicker(state = datePickerState)
                    }
                }

                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically)
                {
                    Text(
                        text = "To: ",
                        textAlign = TextAlign.Left,
                        fontWeight = FontWeight.Bold
                    )
                    TextField(
                        value = uiState.endDate,
                        onValueChange = { },
                        textStyle = TextStyle(
                            fontSize = 18.sp,
                            color = Color.Black
                        ),
                        placeholder = {
                            Text(
                                text = stringResource(id = R.string.endDate),
                            )
                        },
                        readOnly = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = canEdit) { showEndDatePicker = true },
                        enabled = false,
                        colors = transparentTextFieldColors
                    )
                }

                if (showEndDatePicker && canEdit) {
                    val initialDate = try {
                        dateFormatter.parse(uiState.endDate)?.time
                    } catch (e: Exception) {
                        null
                    } ?: System.currentTimeMillis()

                    val datePickerState = rememberDatePickerState(
                        initialSelectedDateMillis = initialDate
                    )
                    DatePickerDialog(
                        onDismissRequest = { showEndDatePicker = false },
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
                                    viewModel.updateEndDate(dateFormatter.format(localCalendar.time))
                                }
                                showEndDatePicker = false
                            }) {
                                Text("OK")
                            }
                        },
                        dismissButton = {
                            Button(onClick = { showEndDatePicker = false }) {
                                Text("Cancel")
                            }
                        }
                    ) {
                        DatePicker(state = datePickerState)
                    }
                }

                Spacer(modifier = Modifier.padding(8.dp))
                if (uiState.hotel != "" || canEdit) {
                    TextField(
                        value = uiState.hotel,
                        onValueChange = { viewModel.updateHotel(it) },
                        textStyle = TextStyle(
                            fontSize = 18.sp
                        ),
                        placeholder = {
                            Text(
                                text = stringResource(id = R.string.hotel),
                            )
                        },
                        readOnly = !canEdit,
                        modifier = Modifier.fillMaxWidth(),
                        colors = transparentTextFieldColors
                    )
                    Spacer(modifier = Modifier.padding(8.dp))
                }
                if (uiState.airline != "" || canEdit) {
                    TextField(
                        value = uiState.airline,
                        onValueChange = { viewModel.updateAirline(it) },
                        textStyle = TextStyle(
                            fontSize = 18.sp
                        ),
                        placeholder = {
                            Text(
                                text = stringResource(id = R.string.airline),
                            )
                        },
                        readOnly = !canEdit,
                        modifier = Modifier.fillMaxWidth(),
                        colors = transparentTextFieldColors
                    )
                    Spacer(modifier = Modifier.padding(8.dp))
                }
                if (uiState.notes != "" || canEdit) {
                    TextField(
                        value = uiState.notes,
                        onValueChange = { viewModel.updateNotes(it) },
                        textStyle = TextStyle(
                            fontSize = 18.sp
                        ),
                        placeholder = {
                            Text(
                                text = stringResource(id = R.string.notes),
                            )
                        },
                        readOnly = !canEdit,
                        modifier = Modifier.fillMaxWidth(),
                        colors = transparentTextFieldColors
                    )
                }
                Spacer(modifier = Modifier.padding(8.dp))
            }

            if (!canEdit) {
                ActivitiesScreen(
                    onAddActivity,
                    onSelectActivity,
                )
            }

    }
}
