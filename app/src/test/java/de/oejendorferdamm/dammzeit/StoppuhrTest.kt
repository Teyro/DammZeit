package de.oejendorferdamm.dammzeit

import de.oejendorferdamm.dammzeit.stoppuhr.Stoppuhr
import de.oejendorferdamm.dammzeit.stoppuhr.formatStoppzeit
import org.junit.Assert.assertEquals
import org.junit.Test

class StoppuhrTest {
    @Test fun wanduhrSprungAendertNichts() {
        // Start um 10:00 Wanduhr, monoton bei 5 000 ms seit Geräte-Start
        val u = Stoppuhr().umgeschaltet(mono = 5_000, wand = 1_000_000_000)
        // 30 s später – die Wanduhr wurde inzwischen per Zeitserver um eine Stunde vorgestellt
        assertEquals(30_000L, u.zeitMs(mono = 35_000, wand = 1_000_000_000 + 30_000 + 3_600_000))
        // und um 10 Minuten zurück
        assertEquals(30_000L, u.zeitMs(mono = 35_000, wand = 1_000_000_000 + 30_000 - 600_000))
    }

    @Test fun anhaltenUndWeiter() {
        var u = Stoppuhr().umgeschaltet(1_000, 0)
        u = u.umgeschaltet(11_000, 0)               // 10 s gelaufen, angehalten
        assertEquals(10_000L, u.zeitMs(99_999, 0))  // steht still
        u = u.umgeschaltet(50_000, 0)               // weiter
        assertEquals(15_000L, u.zeitMs(55_000, 0))
    }

    @Test fun nachNeustartWanduhr() {
        // gespeicherter Stand ohne gültigen monotonen Wert (Gerät neu gestartet): Rückfall auf die Wanduhr
        val u = Stoppuhr(laeuft = true, startUm = 1_000_000, bisherMs = 2_000, startMono = 0)
        assertEquals(62_000L, u.zeitMs(mono = 500, wand = 1_060_000))
    }

    @Test fun format() {
        assertEquals("0:59,9", formatStoppzeit(59_999))
        assertEquals("1:00:00,0", formatStoppzeit(3_600_000))
    }
}
