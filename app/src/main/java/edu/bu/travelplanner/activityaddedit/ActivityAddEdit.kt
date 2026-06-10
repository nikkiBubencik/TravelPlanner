package edu.bu.travelplanner.activityaddedit

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
fun ActivityAddEdit(    backBtn: () -> Unit,
                        tripId: String,
                        isAdd: Boolean,
                    viewModel: ActivityViewModel = hiltViewModel(),
){
    val uiState by viewModel.uiStateFlow.collectAsState()
    var canEdit by remember{mutableStateOf(isAdd)}
    
    val dateFormatter = remember { SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()) }
    var showDatePicker by remember { mutableStateOf(false) }

    val transparentTextFieldColors = TextFieldDefaults.colors(
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent,
        disabledContainerColor = Color.Transparent,
        errorContainerColor = Color.Transparent,
        focusedIndicatorColor = Color.Transparent,
        unfocusedIndicatorColor = Color.Transparent,
        disabledIndicatorColor = Color.Transparent
    )

    val colorOptions = listOf(
        Color(0xFFBBDEFB),
        Color(0xFFC8E6C9),
        Color(0xFFFFE0B2),
        Color(0xFFFFCDD2),
        Color(0xFFD1C4E9),
        Color(0xFFB2EBF2)
    )

    Column(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxWidth(),
    ){
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(onClick = backBtn) {
                Text("Back")
            }
            Spacer(Modifier.weight(1f))
            Button(
                onClick = {
                    if (canEdit) {
                        if (isAdd) {
                            viewModel.addActivity(
                                tripId,
                                uiState.name,
                                uiState.activityDate,
                                uiState.time,
                                uiState.location,
                                uiState.company,
                                uiState.notes,
                                uiState.color
                            )
                        } else {
                            viewModel.updateActivity(
                                tripId,
                                uiState.name,
                                uiState.activityDate,
                                uiState.time,
                                uiState.location,
                                uiState.company,
                                uiState.notes,
                                uiState.color
                            )
                        }
                        canEdit = false
                    } else {
                        canEdit = true
                    }
                },
            ) {
                Text(if (canEdit) "Submit" else "Edit")
            }
        }
        TextField(
            value = uiState.name,
            onValueChange = { viewModel.updateName(it) },
            textStyle = TextStyle(
                color = Color.Blue,
                fontSize = 36.sp
            ),
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text(
                    text = stringResource(id = R.string.activityName),
                )
            },
            readOnly = !canEdit,
            colors = transparentTextFieldColors
        )
        HorizontalDivider()
        Spacer(Modifier.fillMaxWidth().size(32.dp))
        Row(modifier = Modifier.fillMaxWidth()){
            //color selection
            colorOptions.forEach { color ->
                val isSelected = uiState.color == color
                Box(
                    modifier = Modifier
                        .size(35.dp)
                        .background(color, CircleShape)
                        .clickable { viewModel.updateColor(color) }
                        .border(
                            width = if (isSelected) 3.dp else 1.dp,
                            color = if (isSelected) Color.Black else Color.Transparent,
                            shape = CircleShape
                        )
                )
                Spacer(Modifier.size(8.dp))
            }
        }
        Spacer(modifier = Modifier.padding(8.dp))
        Row  (verticalAlignment = androidx.compose.ui.Alignment.CenterVertically)
        {
            
            TextField(
                value = dateFormatter.format(uiState.activityDate),
                onValueChange = { },
                textStyle = TextStyle(
                    fontSize = 18.sp,
                    color = Color.Black
                ),
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.activityDate),
                    )
                },
                readOnly = true,
                modifier = Modifier
                    .width(150.dp)
                    .clickable(enabled = canEdit) { showDatePicker = true },
                enabled = false,
                colors = transparentTextFieldColors
            )
            TextField(
                value = uiState.time,
                onValueChange = { viewModel.updateTime(it) },
                textStyle = TextStyle(
                    fontSize = 18.sp,
                    color = Color.Black
                ),
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.time),
                    )
                },
                readOnly = !canEdit,
                colors = transparentTextFieldColors
            )
        }
        
        if (showDatePicker && canEdit) {
            val datePickerState = rememberDatePickerState(
                initialSelectedDateMillis = uiState.activityDate.time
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
                            viewModel.updateDate(localCalendar.time)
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
        if(uiState.location != "" || canEdit) {
            TextField(
                value = uiState.location,
                onValueChange = { viewModel.updateLocation(it) },
                textStyle = TextStyle(
                    fontSize = 18.sp
                ),
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.location),
                    )
                },
                readOnly = !canEdit,
                modifier = Modifier.fillMaxWidth(),
                colors = transparentTextFieldColors
            )
            Spacer(modifier = Modifier.padding(8.dp))
        }
        if(uiState.company != "" || canEdit) {
            TextField(
                value = uiState.company ?: "",
                onValueChange = { viewModel.updateCompany(it) },
                textStyle = TextStyle(
                    fontSize = 18.sp
                ),
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.comapny),
                    )
                },
                readOnly = !canEdit,
                modifier = Modifier.fillMaxWidth(),
                colors = transparentTextFieldColors
            )
            Spacer(modifier = Modifier.padding(8.dp))
        }
        if(uiState.notes != "" || canEdit) {
            TextField(
                value = uiState.notes ?: "",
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

    }
}
