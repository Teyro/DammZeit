package de.oejendorferdamm.dammzeit

import de.oejendorferdamm.dammzeit.model.ZeitTimer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

/** Timer/Sanduhr: Stellen der Uhrzeit darf die Restzeit nicht verändern */
class TimerUhrTest {
    @Test fun uhrEineStundeVorgestellt() {
        // gestartet bei Wanduhr 1_000_000 / mono 50_000 mit 10 min
        val t = ZeitTimer(dauerMs = 600_000, endeUm = 1_600_000, endeMono = 650_000)
        // 2 min später stellt der Launcher die Uhr eine Stunde vor
        val neu = t.nachgestellt(mono = 170_000, wand = 1_120_000 + 3_600_000)
        assertEquals(480_000, neu.restMs(1_120_000 + 3_600_000))
    }

    @Test fun ohneSprungUnveraendert() {
        val t = ZeitTimer(endeUm = 1_600_000, endeMono = 650_000)
        assertSame(t, t.nachgestellt(170_000, 1_120_000))
        val alt = ZeitTimer(endeUm = 1_600_000)   // alter Stand ohne monotonen Wert
        assertSame(alt, alt.nachgestellt(170_000, 9_999_999))
    }
}
