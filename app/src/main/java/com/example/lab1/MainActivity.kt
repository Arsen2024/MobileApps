package com.example.lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab1.model.DiaryEntry
import com.example.lab1.model.Emotion
import com.example.lab1.ui.theme.Lab1Theme
import com.example.lab1.manager.DiaryManager
import com.example.lab1.utils.isLongEntry
import com.example.lab1.utils.totalEntries
import com.example.lab1.utils.capitalizeFirstLetter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val entry1 = DiaryEntry(
            id = DiaryEntry.generateId(),
            title = "Мій перший запис",
            content = "Сьогодні вивчав Kotlin та Android Studio!",
            date = "26-02-2026",
            emotion = Emotion.HAPPY
        )

        val entry2 = DiaryEntry(
            id = DiaryEntry.generateId(),
            title = "Сумний момент",
            content = "Сьогодні загубив ключі",
            emotion = Emotion.SAD
        )

        val entry3 = DiaryEntry(
            id = DiaryEntry.generateId(),
            title = "Спокійний день",
            content = "Відпочивав вдома, дивився фільми, без планів.",
            photoPath = "/storage/emulated/0/Pictures/movies.png"
        )

        DiaryManager.addEntry(entry1)
        DiaryManager.addEntry(entry2)
        DiaryManager.addEntry(entry3)

        println("Всі записи щоденника")
        DiaryManager.getAllEntries().forEach { entry ->
            entry.displayInfo()
            entry.printSummary()
            println("Короткий зміст: ${entry.getShortContent()}")
            entry.photoPath?.let { println("Довжина шляху до фото: ${it.length}") }

        }

        val happyFilter: (DiaryEntry) -> Boolean = {entry -> entry.emotion == Emotion.HAPPY}

        val happyEntries = DiaryManager.getAllEntries().filter(happyFilter)

        println("Кількість щасливих записів: ${happyEntries.size}")

        println("Чи довгий запис entry1? ${entry1.isLongEntry()}")
        println("Загальна кількість записів у менеджері: ${DiaryManager.totalEntries()}")

        enableEdgeToEdge()
        setContent {
            Lab1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lab1Theme {
        Greeting("Android")
    }
}