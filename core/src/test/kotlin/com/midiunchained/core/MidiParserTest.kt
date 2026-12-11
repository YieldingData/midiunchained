package com.midiunchained.core

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class MidiParserTest {
    private fun bytes(vararg v: Int) = ByteArray(v.size) { v[it].toByte() }

    @Test
    fun parsesNoteOn() {
        val result = MidiParser().parse(bytes(0x90, 60, 100))
        assertEquals(listOf<MidiMessage>(MidiMessage.NoteOn(1, 60, 100)), result)
    }

    @Test
    fun parsesControlChangeOnChannel3() {
        val result = MidiParser().parse(bytes(0xB2, 20, 64))
        assertEquals(listOf<MidiMessage>(MidiMessage.ControlChange(3, 20, 64)), result)
    }

    @Test
    fun parsesProgramChangeWithOneDataByte() {
        val result = MidiParser().parse(bytes(0xC0, 5))
        assertEquals(listOf<MidiMessage>(MidiMessage.ProgramChange(1, 5)), result)
    }

    @Test
    fun parsesPitchBendCentre() {
        val result = MidiParser().parse(bytes(0xE0, 0x00, 0x40))
        assertEquals(listOf<MidiMessage>(MidiMessage.PitchBend(1, 8192)), result)
    }

    @Test
    fun handlesRunningStatus() {
        val result = MidiParser().parse(bytes(0x90, 60, 100, 62, 90))
        assertEquals(
            listOf<MidiMessage>(
                MidiMessage.NoteOn(1, 60, 100),
                MidiMessage.NoteOn(1, 62, 90),
            ),
            result,
        )
    }

    @Test
    fun realTimeByteInTheMiddleDoesNotBreakMessage() {
        val result = MidiParser().parse(bytes(0x90, 60, 0xF8, 100))
        assertEquals(
            listOf<MidiMessage>(
                MidiMessage.Other(listOf(0xF8)),
                MidiMessage.NoteOn(1, 60, 100),
            ),
            result,
        )
    }

    @Test
    fun parsesSysEx() {
        val result = MidiParser().parse(bytes(0xF0, 0x7E, 0x01, 0xF7))
        assertEquals(
            listOf<MidiMessage>(MidiMessage.Other(listOf(0xF0, 0x7E, 0x01, 0xF7))),
            result,
        )
    }

    @Test
    fun ignoresStrayDataBytes() {
        val result = MidiParser().parse(bytes(60, 100))
        assertTrue(result.isEmpty())
    }

    @Test
    fun handlesMessageSplitAcrossCalls() {
        val parser = MidiParser()
        assertTrue(parser.parse(bytes(0x90, 60)).isEmpty())
        val result = parser.parse(bytes(100))
        assertEquals(listOf<MidiMessage>(MidiMessage.NoteOn(1, 60, 100)), result)
    }
}
