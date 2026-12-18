package com.sherov.pz6.logic

class EvenOdd(private val uppercase: Boolean) {
    fun check(value: Int): String {
        val result = if (value % 2 == 0) "чётное" else "нечётное"
        return if (uppercase) result.uppercase() else result
    }
}
