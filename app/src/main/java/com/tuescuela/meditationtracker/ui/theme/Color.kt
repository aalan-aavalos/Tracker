package com.tuescuela.meditationtracker.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val MeditationColor = Color(0xFF9C27B0)
val BreathingColor = Color(0xFF2196F3)
val YogaColor = Color(0xFF4CAF50)
val JournalingColor = Color(0xFFFF9800)
val GratitudeColor = Color(0xFFE91E63)

val MoodVeryBad = Color(0xFFD32F2F)
val MoodBad = Color(0xFFFF6F00)
val MoodNeutral = Color(0xFFFFC107)
val MoodGood = Color(0xFF689F38)
val MoodExcellent = Color(0xFF388E3C)

fun getColorForSessionType(type: com.tuescuela.meditationtracker.data.database.SessionType): Color {
    return when(type) {
        com.tuescuela.meditationtracker.data.database.SessionType.MEDITATION -> MeditationColor
        com.tuescuela.meditationtracker.data.database.SessionType.BREATHING -> BreathingColor
        com.tuescuela.meditationtracker.data.database.SessionType.YOGA -> YogaColor
        com.tuescuela.meditationtracker.data.database.SessionType.JOURNALING -> JournalingColor
        com.tuescuela.meditationtracker.data.database.SessionType.GRATITUDE -> GratitudeColor
    }
}

fun getColorForMood(mood: Int): Color {
    return when(mood) {
        1 -> MoodVeryBad
        2 -> MoodBad
        3 -> MoodNeutral
        4 -> MoodGood
        5 -> MoodExcellent
        else -> MoodNeutral
    }
}