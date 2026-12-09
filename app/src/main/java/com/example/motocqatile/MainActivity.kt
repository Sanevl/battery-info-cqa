package com.example.motocqatile

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val message = TextView(this).apply {
            text = "Moto CQA Battery Quick Tile\n\n" +
                "Pull down Quick Settings twice, tap Edit, then add CQA Battery. " +
                "Tap the tile to try launching Motorola CQATest.\n\n" +
                "Direct access to the Battery sub-menu depends on your phone firmware."
            textSize = 18f
            setPadding(32, 48, 32, 32)
        }
        setContentView(message)
    }
}
