package net.tlfoxhuman.cpuwakelock

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import kotlin.system.exitProcess

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            val permissionReq = registerForActivityResult(ActivityResultContracts.RequestPermission(),) {}
            permissionReq.launch(Manifest.permission.POST_NOTIFICATIONS)
            finish()
            exitProcess(0)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
            "net.tlfoxhuman.cpuwakelock.notif.fgservice",
            getString(R.string.notif_channel_name),
            NotificationManager.IMPORTANCE_NONE
            ).apply {
                description = getString(R.string.notif_channel_description)
            }
            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
        if(!WakeService.isRunning) {
            startService(Intent(application, WakeService::class.java))
            Toast.makeText(getApplicationContext(), "WakeLock Enabled!", Toast.LENGTH_SHORT).show()
        } else {
            stopService(Intent(application, WakeService::class.java))
            Toast.makeText(getApplicationContext(), "WakeLock Disabled!", Toast.LENGTH_SHORT).show()
        }
        finish()
    }
}