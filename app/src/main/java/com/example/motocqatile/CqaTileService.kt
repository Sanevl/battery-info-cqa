package com.example.motocqatile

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

        val launchIntent =
            packageManager.getLaunchIntentForPackage("com.motorola.motocit")

        if (launchIntent == null) {
            Toast.makeText(
                this,
                "CQATest is not installed or has no launchable entry on this phone.",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        launchIntent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
        try {
            startActivityAndCollapse(launchIntent)
        } catch (_: Exception) {
            Toast.makeText(
                this,
                "Could not launch CQATest on this device.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
