package com.example.motocqatile

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val message = TextView(this).apply {
            text = "Moto CQA Battery Quick Tile\n\n" +
                "Add the CQA Battery tile from Android Quick Settings edit mode.\n\n" +
                "Tap the tile to launch Motorola CQATest if it is installed. " +
                "Opening the Battery page directly depends on your phone's firmware."
            textSize = 18f
            setPadding(32, 48, 32, 32)
        }
        setContentView(message)
    }
}
