
package com.nrt.camera

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), 10)
        }

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setBackgroundColor(0xFF080808.toInt())

        val title = TextView(this)
        title.text = "NRT CAMERA PRO"
        title.textSize = 24f
        title.setTextColor(0xFFFFD700.toInt())
        layout.addView(title)

        val preview = PreviewView(this)
        layout.addView(preview, LinearLayout.LayoutParams(-1, 0, 1f))

        val button = Button(this)
        button.text = "PHOTO"
        layout.addView(button)

        setContentView(layout)

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED) {
            val provider = ProcessCameraProvider.getInstance(this)
            provider.addListener({
                val cameraProvider = provider.get()
                val cameraPreview = Preview.Builder().build()
                cameraPreview.surfaceProvider = preview.surfaceProvider
                cameraProvider.bindToLifecycle(
                    this,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    cameraPreview
                )
            }, ContextCompat.getMainExecutor(this))
        }
    }
}
