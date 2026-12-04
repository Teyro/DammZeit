package de.oejendorferdamm.dammzeit.ui

import android.os.Build
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Leistung je Board (wie im DammLauncher): ab Android 10 volle Darstellung, darunter sparsam –
 * keine Animationen und Schatten, kein Verlauf, kein rieselnder Sand, die Uhr zeichnet nur
 * viermal pro Sekunde statt in jedem Bild neu. In den Einstellungen (Leistung) festlegbar.
 */
object Leistung {
    const val AUTO = "auto"
    const val VOLL = "voll"
    const val SPAR = "spar"

    // gemeinsam in damm-core: Android < 10, wenig Speicher oder < 2,5 GB RAM
    val automatischSparsam: Boolean get() = de.oejendorferdamm.core.leistung.Leistungsstufe.automatischSparsam

    fun sparsam(wahl: String): Boolean = when (wahl) {
        VOLL -> false
        SPAR -> true
        else -> automatischSparsam
    }
}

/** true = Sparmodus; an der Wurzel aus der Einstellung gesetzt, sonst die Automatik */
val LokalSparsam = staticCompositionLocalOf { Leistung.automatischSparsam }
