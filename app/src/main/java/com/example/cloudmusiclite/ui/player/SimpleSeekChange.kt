package com.example.cloudmusiclite.ui.player

import android.widget.SeekBar

class SimpleSeekChange(
    private val onStop: (Int) -> Unit
) : SeekBar.OnSeekBarChangeListener {
    override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) = Unit
    override fun onStartTrackingTouch(seekBar: SeekBar?) = Unit
    override fun onStopTrackingTouch(seekBar: SeekBar?) {
        onStop(seekBar?.progress ?: 0)
    }
}
