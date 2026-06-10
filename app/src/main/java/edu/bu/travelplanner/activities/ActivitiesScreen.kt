@file:OptIn(ExperimentalMaterial3Api::class)

package edu.bu.travelplanner.activities

import androidx.compose.foundation.background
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
import androidx.compose.ui.text.style.TextAlign
import androidx.hilt.navigation.compose.hiltViewModel
import edu.bu.travelplanner.R
import edu.bu.travelplanner.data.Activity
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun ActivitiesScreen(
    onAddActivity: () -> Unit,
    onSelectActivity: (Activity) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ActivitiesViewModel = hiltViewModel(),
) {
    Scaffold (
        modifier = modifier
            .fillMaxWidth()
            .padding(dimensionResource(id = R.dimen.common_padding)),
        floatingActionButton = {
            FloatingActionButton(onClick = onAddActivity) {
                Icon(Icons.Filled.Add, contentDescription = "Add Activity")
            }
        }
    ){
            paddingValues ->

        // collect value emitted by uiState from the viewModel
        val uiState by viewModel.uiStateFlow.collectAsState()


        ActivityList(uiState.activities,
            onSelectActivity,
            onDeleteActivity = { viewModel.deleteActivity(it) },
            modifier = Modifier
                .padding(paddingValues))
    }
}


@Composable
fun ActivityList (
    activities: List<Activity>,
    onSelectActivity: (Activity) -> Unit,
    onDeleteActivity: (String) -> Unit,
    modifier: Modifier
)  {
    Column(modifier = modifier
        .fillMaxWidth()
        .padding(horizontal = dimensionResource(id = R.dimen.common_padding))
    ){
        Text(text = stringResource(id = R.string.itenerary_header),
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(id = R.dimen.common_padding)),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge
        )
        HorizontalDivider(modifier= Modifier)
        if (activities.isEmpty()){
            Text(text = stringResource(id = R.string.no_activities),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(id = R.dimen.common_padding)),
                textAlign = TextAlign.Center)
        }
        else {
            LazyColumn {
                itemsIndexed(
                    items = activities,
                    key = { _, activity -> activity.id }
                ) { _, activity ->
                    ActivityCard(
                        activity = activity,
                        onClick = onSelectActivity,
                        onDelete = onDeleteActivity
                    )
                }
            }
        }
    }
}

@Composable
fun ActivityCard(
    activity: Activity,
    onClick: (Activity) -> Unit,
    onDelete: (String)-> Unit,
){
    val dateFormatter = remember { SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(id = R.dimen.common_padding))
    ) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(activity) }
            .background(activity.color)
        ) {
            Column(modifier = Modifier) {
                Text(
                    text = activity.name,
                    color = Color.Black,
                    modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding))
                )
                Row( modifier = Modifier) {
                    Text(
                        text = dateFormatter.format(activity.activityDate),
                        color = Color.Black,
                        modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding))
                    )
                    Text(
                        text = activity.time,
                        color = Color.Black,
                        modifier = Modifier.padding(dimensionResource(id = R.dimen.common_padding))
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            IconButton(
                onClick = {onDelete(activity.id)}
            ) {
                Icon(Icons.Filled.Delete, stringResource(id = R.string.del_activity))
            }
        }
    }
}
