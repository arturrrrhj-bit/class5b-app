package com.example.class5b

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class NewsItem(val title: String, val text: String, val date: String)
data class Contact(val name: String, val role: String, val info: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { ClassApp() } }
    }
}

@Composable
fun ClassApp() {
    val news = listOf(
        NewsItem("С Днём знаний!", "Поздравляем всех с началом учебного года.", "1 сентября")
    )
    val contacts = listOf(
        Contact("Татьяна Борисовна", "Классный руководитель", "Связь через классный чат или после уроков в кабинете 204."),
        Contact("Амели Раджабли", "Вожатая", "Помогает с мероприятиями, походами и праздниками.")
    )
    val schedule = listOf(
        "Понедельник — русский, математика, литература, физкультура",
        "Вторник — математика, английский, история, технология",
        "Среда — русский, биология, ИЗО, музыка",
        "Четверг — математика, английский, география, физкультура",
        "Пятница — русский, литература, история, классный час"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("5 «Б» — это мы", fontSize = 26.sp)
            Text("Учебный год 2026–2027", fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
        }

        item { Text("Новости класса", fontSize = 20.sp) }
        items(news) { n ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text(n.date, fontSize = 12.sp)
                    Text(n.title, fontSize = 16.sp)
                    Text(n.text, fontSize = 14.sp)
                }
            }
        }

        item { Text("Расписание", fontSize = 20.sp) }
        items(schedule) { line -> Text("• $line", fontSize = 14.sp) }

        item { Text("Звонки", fontSize = 16.sp) }
        item {
            Text("1: 8:30–9:15 · 2: 9:25–10:10 · 3: 10:20–11:05 · 4: 11:25–12:10 · 5: 12:20–13:05", fontSize = 13.sp)
        }

        item { Text("Контакты", fontSize = 20.sp) }
        items(contacts) { c ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text(c.name, fontSize = 16.sp)
                    Text(c.role, fontSize = 13.sp)
                    Text(c.info, fontSize = 13.sp)
                }
            }
        }
    }
}
