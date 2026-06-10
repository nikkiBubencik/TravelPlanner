package edu.bu.travelplanner.data

import androidx.compose.ui.graphics.Color
import java.util.Date

class Activity (val id: String, val tripId: String, var name: String, var activityDate: Date, var time: String, var location: String, var company: String?, var notes: String?, var color: Color)