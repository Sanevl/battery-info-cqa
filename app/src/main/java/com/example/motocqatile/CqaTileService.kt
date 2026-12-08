package com.example.motocqatile

import android.content.ComponentName
import android.content.Intent
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.widget.Toast

class CqaTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        qsTile?.apply {
            label = "CQA Battery"
            state = Tile.STATE_INACTIVE
            updateTile()
        }
    }

    override fun onClick() {
        super.onClick()

        // Common Motorola CQATest package. Availability and launchability
        // vary by model, region, Android version and firmware.
        val cqaPackage = "com.motorola.motocit"
        val launchIntent = packageManager.getLaunchIntentForPackage(cqaPackage)

        if (launchIntent == null) {
            Toast.makeText(
                this,
                "Motorola CQATest was not found or cannot be launched.",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        try {
            startActivityAndCollapse(launchIntent)
        } catch (_: Exception) {
            try {
                startActivity(launchIntent)
            } catch (_: Exception) {
                Toast.makeText(this, "Could not open CQATest on this device.", Toast.LENGTH_LONG).show()
            }
        }
    }
}
