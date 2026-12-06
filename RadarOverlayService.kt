
package pl.eldermt2.radar

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.TextView

class RadarOverlayService : Service() {

    private lateinit var windowManager: WindowManager
    private var radar: TextView? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        radar = TextView(this).apply {
            text = "⬆\nMETIN RADAR"
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(Color.GREEN)
            setBackgroundColor(Color.argb(210, 20, 25, 30))
            setPadding(20, 15, 20, 15)
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.START
        params.x = 100
        params.y = 250

        var startX = 0
        var startY = 0
        var touchX = 0f
        var touchY = 0f

        radar?.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    startX = params.x
                    startY = params.y
                    touchX = event.rawX
                    touchY = event.rawY
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    params.x = startX + (event.rawX - touchX).toInt()
                    params.y = startY + (event.rawY - touchY).toInt()
                    windowManager.updateViewLayout(view, params)
                    true
                }
                else -> true
            }
        }

        windowManager.addView(radar, params)
    }

    override fun onDestroy() {
        radar?.let { windowManager.removeView(it) }
        radar = null
        super.onDestroy()
    }
}
