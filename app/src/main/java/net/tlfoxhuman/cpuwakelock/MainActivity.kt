/*
 * CPUWakeLock
 * Copyright (C) 2026 TLFoxHuman (TlFoxHuman, TranslucentFoxHuman,半狐,半透明狐人間)
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the “Software”), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED “AS IS”, WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 *
 */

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