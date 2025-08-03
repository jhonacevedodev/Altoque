package com.altoque.app

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MediaProjectionActivity : AppCompatActivity() {

    private lateinit var mediaProjectionManager: MediaProjectionManager

    companion object {
        private const val MEDIA_PROJECTION_REQUEST_CODE = 1000
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        mediaProjectionManager = getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        
        // Solicitar permiso de captura de pantalla
        val captureIntent = mediaProjectionManager.createScreenCaptureIntent()
        startActivityForResult(captureIntent, MEDIA_PROJECTION_REQUEST_CODE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        
        if (requestCode == MEDIA_PROJECTION_REQUEST_CODE) {
            if (resultCode == Activity.RESULT_OK && data != null) {
                val mediaProjection = mediaProjectionManager.getMediaProjection(resultCode, data)
                
                // Enviar el MediaProjection al servicio
                val serviceIntent = Intent(this, FloatingButtonService::class.java)
                serviceIntent.putExtra("media_projection_result_code", resultCode)
                serviceIntent.putExtra("media_projection_data", data)
                
                // Obtener la instancia del servicio y establecer el MediaProjection
                // Esto es una simplificación - en una implementación real usarías un mecanismo más robusto
                FloatingButtonServiceHolder.setMediaProjection(mediaProjection)
            }
        }
        
        // Cerrar esta actividad
        finish()
    }
}

// Clase auxiliar para mantener la referencia al servicio
object FloatingButtonServiceHolder {
    private var service: FloatingButtonService? = null
    
    fun setService(service: FloatingButtonService) {
        this.service = service
    }
    
    fun setMediaProjection(mediaProjection: android.media.projection.MediaProjection) {
        service?.setMediaProjection(mediaProjection)
    }
}