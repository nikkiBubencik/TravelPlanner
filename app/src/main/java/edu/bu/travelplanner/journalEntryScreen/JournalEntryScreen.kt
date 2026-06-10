@file:OptIn(ExperimentalMaterial3Api::class)

package edu.bu.travelplanner.journalEntryScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import edu.bu.travelplanner.R
import edu.bu.travelplanner.data.JournalEntry
import edu.bu.travelplanner.data.Trip
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun JournalEntryScreen(
    backBtn: () -> Unit,
    onAddJournalEntry: () -> Unit,
    onSelectJournalEntry: (JournalEntry) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: JournalEntriesViewModel = hiltViewModel(),
) {
    Scaffold (
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(onClick = onAddJournalEntry) {
                Icon(Icons.Filled.Add, contentDescription = "Add Journal Entry")
            }
        }
    ){
            paddingValues ->

        // collect value emitted by uiState from the viewModel
        val uiState by viewModel.uiStateFlow.collectAsState()

        Column(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
        ) {
            Button(
                onClick = backBtn,
                modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding))
            ) {
                Text("Back")
            }
            JournalEntryList(
                journalEntries = uiState.journalEntries,
                trips = uiState.trips,
                onSelectJournalEntry = onSelectJournalEntry,
                onDeleteJournalEntry = { viewModel.deleteJournalEntry(it) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}


@Composable
fun JournalEntryList (
    journalEntries: List<JournalEntry>,
    trips: List<Trip>,
    onSelectJournalEntry: (JournalEntry) -> Unit,
    onDeleteJournalEntry: (String) -> Unit,
    modifier: Modifier = Modifier
)  {
    Column(modifier = modifier
        .fillMaxWidth()
        .padding(horizontal = dimensionResource(id = R.dimen.common_padding))
    ){
        Text(text = stringResource(id = R.string.journal_entry_header),
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.common_padding)),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge
        )
        HorizontalDivider(modifier= Modifier)
        LazyColumn(modifier = Modifier.weight(1f)){
            itemsIndexed(
                items = journalEntries,
                key = { _, entry -> entry.id }
            ) { _, journalEntry ->
                JournalEntryCard(
                    journalEntry = journalEntry,
                    trips = trips,
                    onClick = onSelectJournalEntry,
                    onDelete = onDeleteJournalEntry)
            }
        }
    }
}

@Composable
fun JournalEntryCard(
    journalEntry: JournalEntry,
    trips: List<Trip>,
    onClick: (JournalEntry) -> Unit,
    onDelete: (String)-> Unit,
){
    val dateFormatter = remember { SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()) }
    val tripDestination = trips.find { it.id == journalEntry.tripId }?.destination ?: "Unknown Trip"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(id = R.dimen.common_padding))
    ) {
        Column(modifier = Modifier) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(journalEntry) }
            ) {
                Column(modifier = Modifier) {
                    Text(
                        text = dateFormatter.format(journalEntry.entryDate),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding)),
                    )
                    Text(
                        text = tripDestination,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Blue,
                        modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding))
                    )
                }



                Spacer(modifier = Modifier.weight(1f))
                IconButton(
                    onClick = { onDelete(journalEntry.id) }
                ) {
                    Icon(Icons.Filled.Delete, stringResource(id = R.string.del_journal_entry))
                }
            }
            Text(
                text = journalEntry.entryText,
                modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding))
            )
        }
    }
}
