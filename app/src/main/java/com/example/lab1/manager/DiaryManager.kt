package com.example.lab1.manager

import com.example.lab1.model.DiaryEntry
import com.example.lab1.model.Emotion

object DiaryManager {
    private val entries = mutableListOf<DiaryEntry>()

    fun addEntry(entry: DiaryEntry) {
        entries.add(entry)
    }

    fun getAllEntries(): List<DiaryEntry> {
        return entries
    }

    fun removeEntry(id: Int) {
        entries.removeIf { it.id == id }
    }

    fun getEntriesByEmotion(emotion: Emotion): List<DiaryEntry> {
        return entries.filter { it.emotion == emotion }
    }

    fun getEntriesByEmotion(emotion: String): List<DiaryEntry> {
        return entries.filter { it.emotion.name == emotion.uppercase() }
    }

}