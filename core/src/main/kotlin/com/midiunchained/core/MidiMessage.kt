package com.midiunchained.core

/**
 * A parsed MIDI message. Channels are 1 to 16, as users see them.
 */
sealed class MidiMessage {
    data class NoteOff(val channel: Int, val note: Int, val velocity: Int) : MidiMessage()

    /** A NoteOn with velocity 0 is kept as-is. Many devices use it to mean "note off". */
    data class NoteOn(val channel: Int, val note: Int, val velocity: Int) : MidiMessage()

    data class PolyPressure(val channel: Int, val note: Int, val pressure: Int) : MidiMessage()
    data class ControlChange(val channel: Int, val controller: Int, val value: Int) : MidiMessage()
    data class ProgramChange(val channel: Int, val program: Int) : MidiMessage()
    data class ChannelPressure(val channel: Int, val pressure: Int) : MidiMessage()

    /** Pitch bend value from 0 to 16383. The centre position is 8192. */
    data class PitchBend(val channel: Int, val value: Int) : MidiMessage()

    /** Anything else (SysEx, clock, start/stop, and so on), kept as raw bytes. */
    data class Other(val bytes: List<Int>) : MidiMessage()
}
