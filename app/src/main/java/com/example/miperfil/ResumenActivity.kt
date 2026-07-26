package com.example.miperfil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResumenActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE = "extra_nombre"
        const val EXTRA_CORREO = "extra_correo"
        const val EXTRA_TELEFONO = "extra_telefono"
        const val EXTRA_FECHA = "extra_fecha"
        const val EXTRA_DIRECCION = "extra_direccion"
        const val EXTRA_CAMARA = "extra_camara"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumen)

        findViewById<TextView>(R.id.tvResumenNombre).text =
            getString(R.string.resumen_nombre, intent.getStringExtra(EXTRA_NOMBRE))
        findViewById<TextView>(R.id.tvResumenCorreo).text =
            getString(R.string.resumen_correo, intent.getStringExtra(EXTRA_CORREO))
        findViewById<TextView>(R.id.tvResumenTelefono).text =
            getString(R.string.resumen_telefono, intent.getStringExtra(EXTRA_TELEFONO))
        findViewById<TextView>(R.id.tvResumenFecha).text =
            getString(R.string.resumen_fecha, intent.getStringExtra(EXTRA_FECHA))
        findViewById<TextView>(R.id.tvResumenDireccion).text =
            getString(R.string.resumen_direccion, intent.getStringExtra(EXTRA_DIRECCION))
        findViewById<TextView>(R.id.tvResumenCamara).text =
            getString(R.string.resumen_camara, intent.getStringExtra(EXTRA_CAMARA))

        findViewById<Button>(R.id.btnRegresarInicio).setOnClickListener {
            val volverInicio = Intent(this, MainActivity::class.java)
            volverInicio.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(volverInicio)
            finish()
        }

        findViewById<Button>(R.id.btnNuevoPerfil).setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
            finish()
        }
    }
}
