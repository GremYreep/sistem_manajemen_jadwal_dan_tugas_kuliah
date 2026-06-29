package com.usman.sistemmanajemenjadwaldantugaskuliah

data class Task(
    val id: Int,
    val title: String,
    val subject: String,
    val deadline: String,
    val notes: String = "", // TAMBAHKAN BARIS INI
    var isCompleted: Boolean = false
)