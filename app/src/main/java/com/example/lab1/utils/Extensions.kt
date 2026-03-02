package com.example.lab1.utils

import com.example.lab1.model.DiaryEntry
import com.example.lab1.manager.DiaryManager

fun String.capitalizeFirstLetter(): String {
    return this.replaceFirstChar { it.uppercase() }
}

fun DiaryEntry.isLongEntry(): Boolean {
    return this.content.length > 100
}

fun DiaryManager.totalEntries(): Int{
    return this.getAllEntries().size
}