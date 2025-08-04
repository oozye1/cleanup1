package com.example.cleanup

data class VideoItem(
    val name: String,
    val uri: android.net.Uri
)

data class VideoMonthGroup(
    val title: String,
    val videos: List<VideoItem>
)
