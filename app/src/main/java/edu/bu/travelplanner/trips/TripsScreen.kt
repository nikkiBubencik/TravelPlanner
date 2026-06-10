@file:OptIn(ExperimentalMaterial3Api::class)

package edu.bu.travelplanner.trips

import androidx.compose.material3.Text
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import edu.bu.travelplanner.R
import edu.bu.travelplanner.data.Trip

@Composable
fun TripsScreen(
    onViewJournalEntries: () -> Unit,
    onAddTrip: () -> Unit,
    onSelectTrip: (Trip) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TripsViewModel = hiltViewModel(),
) {
    Scaffold (
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text ("")},
                navigationIcon = {},
                actions = {
                    Button(onClick = onViewJournalEntries) {
                        Text("Journal")
                    }
                }
            )
        },
        modifier = modifier
            .fillMaxWidth()
            .padding(dimensionResource(id = R.dimen.common_padding)),
        floatingActionButton = {
            FloatingActionButton(onClick = onAddTrip) {
                Icon(Icons.Filled.Add, contentDescription = "Add Journal Entry")
            }
        }
    ){
            paddingValues ->

        // collect value emitted by uiState from the viewModel
        val uiState by viewModel.uiState.collectAsState()


        TripList(uiState.trips,
            onSelectTrip,
            onDeleteTrip = { viewModel.deleteTrip(it) },
            modifier = Modifier
                .padding(paddingValues))
    }
}


@Composable
fun TripList (
    trips: List<Trip>,
    onSelectTrip: (Trip) -> Unit,
    onDeleteTrip: (String) -> Unit,
    modifier: Modifier
)  {
    Column(modifier = modifier
        .fillMaxWidth()
        .padding(horizontal = dimensionResource(id = R.dimen.common_padding))
    ){
        Text(text = stringResource(id = R.string.app_header),
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.common_padding)),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge
        )
        HorizontalDivider(modifier= Modifier)
        if (trips.isEmpty()){
            Text(text = stringResource(id = R.string.no_trips),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(id = R.dimen.common_padding)),
                textAlign = TextAlign.Center)
        }
        else {
            LazyColumn {
                itemsIndexed(
                    items = trips,
                    key = { _, trip -> trip.id }
                ) { index, trip ->
                    TripCard(
                        index,
                        trip = trip,
                        onClick = onSelectTrip,
                        onDelete = onDeleteTrip
                    )
                }
            }
        }
    }
}

@Composable
fun TripCard(
    index: Int,
    trip: Trip,
    onClick: (Trip) -> Unit,
    onDelete: (String)-> Unit,
){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(id = R.dimen.common_padding))
    ) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(trip) }
        ) {
            Text(text = (index+1).toString(),
                modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding)))
            Text(text = trip.destination,
                modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding)))
            Spacer(modifier = Modifier.weight(1f))
            IconButton(
                onClick = {onDelete(trip.id)}
            ) {
                Icon(Icons.Filled.Delete, stringResource(id = R.string.del_trip))
            }
        }
    }
}
