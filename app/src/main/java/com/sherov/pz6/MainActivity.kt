package com.sherov.pz6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import com.sherov.pz6.ui.LessonsScreen
import com.sherov.pz6.ui.theme.Pz6Theme

class MainActivity : ComponentActivity() {

    private val counter = mutableIntStateOf(0)
    private val uppercase = mutableStateOf(false)
    private val name = mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pz6Theme {
                LessonsScreen(
                    counter = counter,
                    onCounterClick = { counter.intValue++ },
                    uppercase = uppercase,
                    onUppercaseChange = { uppercase.value = it },
                    name = name,
                    onNameChange = { name.value = it }
                )
            }
        }
    }
}
