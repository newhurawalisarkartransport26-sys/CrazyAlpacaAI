package com.crazyalpaca.ai

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.app.Activity

class MainActivity : Activity() {
    private val captureRequest = 501
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(pad, pad, pad, pad)
        }
        val title = TextView(this).apply {
            text = "Crazy Alpaca AI"
            textSize = 26f
            gravity = Gravity.CENTER
        }
        status = TextView(this).apply {
            text = "Preview build • screen capture test"
            textSize = 16f
            setPadding(0, pad, 0, pad)
        }
        val capture = Button(this).apply {
            text = "START SCREEN CAPTURE"
            setOnClickListener { requestCapture() }
        }
        val accessibility = Button(this).apply {
            text = "ENABLE TAP PERMISSION"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }
        val stop = Button(this).apply {
            text = "STOP CAPTURE"
            setOnClickListener {
                stopService(Intent(this@MainActivity, ScreenCaptureService::class.java))
                status.text = "Capture stopped."
            }
        }
        val note = TextView(this).apply {
            text = "\nThis preview requests screen-sharing permission and checks that Android can capture the game. It does not yet recognise tiles or tap automatically. Never enable tapping unless you understand and trust the actions."
            textSize = 14f
        }
        layout.addView(title)
        layout.addView(status)
        layout.addView(capture)
        layout.addView(accessibility)
        layout.addView(stop)
        layout.addView(note)
        setContentView(layout)
    }

    private fun requestCapture() {
        val manager = getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        startActivityForResult(manager.createScreenCaptureIntent(), captureRequest)
    }

    @Deprecated("Legacy callback retained for broad Android compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == captureRequest && resultCode == Activity.RESULT_OK && data != null) {
            val service = Intent(this, ScreenCaptureService::class.java).apply {
                putExtra(ScreenCaptureService.EXTRA_RESULT_CODE, resultCode)
                putExtra(ScreenCaptureService.EXTRA_RESULT_DATA, data)
            }
            startForegroundService(service)
            status.text = "Screen capture permission granted. Capture service started."
            Toast.makeText(this, "Screen capture started", Toast.LENGTH_SHORT).show()
        } else if (requestCode == captureRequest) {
            status.text = "Screen capture permission was cancelled."
        }
    }
}
