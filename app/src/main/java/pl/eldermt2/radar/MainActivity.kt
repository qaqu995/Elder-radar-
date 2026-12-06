
package pl.eldermt2.radar

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var info: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.rgb(20, 25, 30))
        }

        val title = TextView(this).apply {
            text = "ELDERMT2 METIN RADAR"
            textSize = 25f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        info = TextView(this).apply {
            text = "\nWykrywacz Metinów\n\n" +
                "Metiny 10 lvl\n" +
                "Metiny 20 lvl\n" +
                "Pozostałe Metiny\n\n" +
                "Radar: gotowy do konfiguracji"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "WŁĄCZ RADAR"

            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                } else {
                    val serviceIntent = Intent(
                        this@MainActivity,
                        RadarOverlayService::class.java
                    )

                    startService(serviceIntent)
                    info.text = "Uruchomiono usługę radaru!"
                }
            }
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(button)

        setContentView(layout)
    }
}

