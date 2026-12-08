package com.example.motocqatile

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val message = TextView(this).apply {
            text = "Moto CQA Battery Quick Tile\n\n" +
                "1. Pull down Quick Settings twice.\n" +
                "2. Tap Edit (pencil).\n" +
                "3. Add the CQA Battery tile.\n" +
                "4. Tap the tile to try opening Motorola CQATest.\n\n" +
                "Note: Directly opening the Battery sub-menu depends on " +
                "the activity exposed by your Motorola firmware."
            textSize = 18f
            setPadding(32, 48, 32, 32)
        }
        setContentView(message)
    }
}
