package com.example.myapplication23_25

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.Room
import com.example.myapplication23_25.Entity.Lamp
import com.example.myapplication23_25.Repository.LampRepository
import com.example.myapplication23_25.Viewmodel.LampViewModel
import com.example.myapplication23_25.ui.theme.MyApplication2325Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            LampDatabase::class.java,
            "lamp_db"
        ).build()

        val lampRepository = LampRepository(db.lampDao())

        enableEdgeToEdge()
        setContent {
            MyApplication2325Theme {
                val lampViewModel = remember { LampViewModel(lampRepository) }
                LampApp(lampViewModel)
            }
        }
    }
}

@Composable
fun LampApp(lampViewModel: LampViewModel) {
    val lamps by lampViewModel.allLamps.observeAsState(listOf())
    var lampName by remember { mutableStateOf("") }
    var lampPrice by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        // Поля для добавления новой лампы
        OutlinedTextField(
            value = lampName,
            onValueChange = { lampName = it },
            label = { Text("Название лампы") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = lampPrice,
            onValueChange = { lampPrice = it },
            label = { Text("Цена") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            if (lampName.isNotEmpty() && lampPrice.toDoubleOrNull() != null) {
                lampViewModel.insertLump(
                    Lamp(name = lampName, price = lampPrice.toDouble())
                )
                lampName = ""
                lampPrice = ""
            }
        }) {
            Text("Добавить лампу")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Список ламп
        LazyColumn {
            items(lamps) { lamp ->
                LampItem(lamp = lamp, onDelete = { lampViewModel.deleteLump(lamp) })
            }
        }
    }
}

@Composable
fun LampItem(lamp: Lamp, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = "Название: ${lamp.name}", style = MaterialTheme.typography.titleMedium)
                Text(text = "Цена: ${lamp.price}", style = MaterialTheme.typography.bodyMedium)
            }
            Button(onClick = onDelete) {
                Text("Удалить")
            }
        }
    }
}
