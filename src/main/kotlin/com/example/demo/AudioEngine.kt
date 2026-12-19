package com.example.demo

import javax.sound.midi.MidiChannel
import javax.sound.midi.MidiSystem
import javax.sound.midi.Synthesizer

object AudioEngine {
    private var synthesizer: Synthesizer? = null
    private var channel: MidiChannel? = null

    init {
        try {
            synthesizer = MidiSystem.getSynthesizer().apply { open() }
            channel = synthesizer?.channels?.get(0)
            channel?.programChange(0) // 0 = Рояль (Acoustic Grand Piano)
        } catch (e: Exception) {
            println("Ошибка инициализации MIDI-синтезатора: ${e.message}")
        }
    }

    /**
     * Проиграть ноту по её MIDI-номеру (например, 60 = До первой октавы)
     */
    fun playNote(midiNote: Int, velocity: Int = 100) {
        channel?.noteOn(midiNote, velocity)
    }

    /**
     * Остановить звучание ноты
     */
    fun stopNote(midiNote: Int) {
        channel?.noteOff(midiNote)
    }

    /**
     * Сменить инструмент (0 - рояль, 4 - электропиано, 19 - орган)
     */
    fun setInstrument(program: Int) {
        channel?.programChange(program)
    }
}
