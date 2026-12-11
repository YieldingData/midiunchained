package com.midiunchained.core

/**
 * Turns raw MIDI bytes into [MidiMessage]s.
 *
 * Handles running status, real-time bytes in the middle of other messages,
 * SysEx, and messages split across several calls. Malformed input is
 * ignored instead of throwing.
 */
class MidiParser {
    private var status = 0
    private val pending = ArrayList<Int>(2)
    private var sysex: ArrayList<Int>? = null

    fun parse(bytes: ByteArray, offset: Int = 0, count: Int = bytes.size - offset): List<MidiMessage> {
        val out = ArrayList<MidiMessage>()
        for (i in offset until offset + count) {
            feed(bytes[i].toInt() and 0xFF, out)
        }
        return out
    }

    /** Forget any half-received message, for example after a device reconnects. */
    fun reset() {
        status = 0
        pending.clear()
        sysex = null
    }

    private fun feed(b: Int, out: MutableList<MidiMessage>) {
        when {
            // Real-time bytes can appear anywhere and don't disturb other messages.
            b >= 0xF8 -> out.add(MidiMessage.Other(listOf(b)))
            b >= 0x80 -> handleStatus(b, out)
            else -> handleData(b, out)
        }
    }

    private fun handleStatus(b: Int, out: MutableList<MidiMessage>) {
        pending.clear()
        val current = sysex

        if (b == 0xF7) {
            if (current != null) {
                current.add(b)
                out.add(MidiMessage.Other(current.toList()))
            }
            sysex = null
            status = 0
            return
        }

        // Any other status byte abandons an unfinished SysEx.
        sysex = null

        when {
            b == 0xF0 -> {
                sysex = arrayListOf(b)
                status = 0
            }
            b >= 0xF1 -> {
                // System common messages don't use running status.
                if (dataLength(b) == 0) {
                    status = 0
                    if (b == 0xF6) out.add(MidiMessage.Other(listOf(b)))
                } else {
                    status = b
                }
            }
            else -> status = b
        }
    }

    private fun handleData(b: Int, out: MutableList<MidiMessage>) {
        val current = sysex
        if (current != null) {
            current.add(b)
            return
        }
        if (status == 0) return // stray data byte with no status, ignore

        pending.add(b)
        if (pending.size == dataLength(status)) {
            emit(out)
            pending.clear()
            if (status >= 0xF0) status = 0
        }
    }

    private fun emit(out: MutableList<MidiMessage>) {
        if (status >= 0xF0) {
            out.add(MidiMessage.Other(listOf(status) + pending))
            return
        }
        val channel = (status and 0x0F) + 1
        val d1 = pending[0]
        val d2 = if (pending.size > 1) pending[1] else 0
        val message = when (status and 0xF0) {
            0x80 -> MidiMessage.NoteOff(channel, d1, d2)
            0x90 -> MidiMessage.NoteOn(channel, d1, d2)
            0xA0 -> MidiMessage.PolyPressure(channel, d1, d2)
            0xB0 -> MidiMessage.ControlChange(channel, d1, d2)
            0xC0 -> MidiMessage.ProgramChange(channel, d1)
            0xD0 -> MidiMessage.ChannelPressure(channel, d1)
            0xE0 -> MidiMessage.PitchBend(channel, (d2 shl 7) or d1)
            else -> return
        }
        out.add(message)
    }

    private fun dataLength(s: Int): Int = when (s and 0xF0) {
        0xC0, 0xD0 -> 1
        0x80, 0x90, 0xA0, 0xB0, 0xE0 -> 2
        0xF0 -> when (s) {
            0xF1, 0xF3 -> 1
            0xF2 -> 2
            else -> 0
        }
        else -> 0
    }
}
