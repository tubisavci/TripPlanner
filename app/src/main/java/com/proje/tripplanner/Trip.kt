package com.proje.tripplanner

data class Trip(

    val title: String,

    val location: String,

    val date: String,

    val note: String,

    var weather: String = "f7aabbd1b3787040593e9460b6abe2a2",

    var isFavorite: Boolean = false,

    var isCompleted: Boolean = false
)