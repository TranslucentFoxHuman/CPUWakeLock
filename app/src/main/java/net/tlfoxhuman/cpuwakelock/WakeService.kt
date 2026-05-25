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