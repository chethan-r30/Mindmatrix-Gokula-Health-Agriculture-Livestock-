package com.gokulahealth.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class VaccineAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        // Simple reminder toast. In production use NotificationManager.
        Toast.makeText(context, "Vaccine due — check your cattle.", Toast.LENGTH_LONG).show()
    }
}
