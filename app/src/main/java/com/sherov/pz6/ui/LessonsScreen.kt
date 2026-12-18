package com.sherov.pz6.ui

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sherov.pz6.logic.EvenOdd
import com.sherov.pz6.ui.theme.Pz6Theme

private const val TAG = "Recomposition"

@Composable
fun LessonsScreen(
    counter: State<Int>,
    onCounterClick: () -> Unit,
    uppercase: State<Boolean>,
    onUppercaseChange: (Boolean) -> Unit,
    name: State<String>,
    onNameChange: (String) -> Unit
) {
    val counterValue = counter.value
    Log.d(TAG, "LessonsScreen $counterValue")

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Состояние в Compose", style = MaterialTheme.typography.headlineMedium)

            Lesson("Урок 6. State") {
                ClickCounter(counter = counter, onCounterClick = onCounterClick)
            }
            Lesson("Урок 7. Checkbox и TextField") {
                CheckboxRow(checked = uppercase.value, onCheckedChange = onUppercaseChange)
                OutlinedTextField(
                    value = name.value,
                    onValueChange = onNameChange,
                    label = { Text("Ваше имя") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text("Привет, ${name.value.ifBlank { "гость" }}!")
            }
            Lesson("Урок 8. Recomposition") {
                Text("Нажатий: $counterValue")
                InfoText(text = if (counterValue < 3) "Нажмите ещё" else "Хватит")
                Text(
                    "Какие функции перезапустились, видно в Logcat по тегу $TAG",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Lesson("Урок 9. remember") {
                EvenOddText(uppercase = uppercase.value, counterValue = counterValue)
            }
            Lesson("Урок 10. remember + mutableStateOf") {
                MoreDetails()
            }
        }
    }
}

@Composable
private fun Lesson(title: String, content: @Composable () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}

@Composable
private fun ClickCounter(counter: State<Int>, onCounterClick: () -> Unit) {
    val counterValue = counter.value
    Log.d(TAG, "ClickCounter $counterValue")
    Text(
        text = "Нажмите на меня. Нажатий: $counterValue",
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.clickable(onClick = onCounterClick)
    )
}

@Composable
private fun CheckboxRow(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { onCheckedChange(!checked) }
    ) {
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
        Text("Писать чётность большими буквами")
    }
}

@Composable
private fun InfoText(text: String) {
    Log.d(TAG, "InfoText $text")
    Text(text, color = MaterialTheme.colorScheme.tertiary)
}

@Composable
private fun EvenOddText(uppercase: Boolean, counterValue: Int) {
    val evenOdd = remember(uppercase) { EvenOdd(uppercase) }
    Text("Число $counterValue — ${evenOdd.check(counterValue)}")
    Text("Объект EvenOdd: ${evenOdd.hashCode()}", style = MaterialTheme.typography.bodySmall)
}

@Composable
private fun MoreDetails() {
    var checked by remember { mutableStateOf(false) }
    var likes by remember { mutableIntStateOf(0) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text("Подробнее")
    }
    if (checked) {
        Text("remember сохраняет значение между перезапусками функции, а mutableStateOf сообщает Compose, что значение изменилось и экран нужно перерисовать.")
        Text(
            text = "Понравилось: $likes (нажмите)",
            modifier = Modifier.clickable { likes++ },
            color = MaterialTheme.colorScheme.secondary
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun LessonsScreenPreview() {
    Pz6Theme {
        LessonsScreen(
            counter = remember { mutableIntStateOf(2) },
            onCounterClick = {},
            uppercase = remember { mutableStateOf(false) },
            onUppercaseChange = {},
            name = remember { mutableStateOf("Альхам") },
            onNameChange = {}
        )
    }
}
