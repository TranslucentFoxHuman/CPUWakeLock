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

import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.IBinder
import android.os.PowerManager
import androidx.core.app.NotificationCompat

class WakeService: Service() {
    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    companion object {
        @Volatile var isRunning = false
    }

    private lateinit var wakelock: PowerManager.WakeLock

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        val backToMainIntent = Intent(this, MainActivity::class.java).let {
            PendingIntent.getActivity(this, 0, it, PendingIntent.FLAG_IMMUTABLE)
        }
        var notifBuilder = NotificationCompat.Builder(this, "net.tlfoxhuman.cpuwakelock.notif.fgservice")
            .setSmallIcon(R.drawable.ic_launcher_monochrome)
            .setContentTitle(getString(R.string.notif_fgsvc_title))
            .setContentText(getString(R.string.notif_fgsvc_desc))
            .setContentIntent(backToMainIntent)
            .setPriority(NotificationCompat.PRIORITY_MIN).build()

        startForeground(1,notifBuilder)

        isRunning = true
        wakelock = (getSystemService(Context.POWER_SERVICE) as PowerManager).newWakeLock(PowerManager.PARTIAL_WAKE_LOCK,"StressService::StressTestRunning")
        wakelock.acquire()


        return START_NOT_STICKY
    }

    override fun onDestroy() {
        wakelock.release()
        isRunning = false
        super.onDestroy()
    }
    override fun onCreate() {
        super.onCreate()
    }
}