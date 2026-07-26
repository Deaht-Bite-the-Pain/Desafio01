package com.example.miperfil

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.text.SimpleDateFormat
import java.util.Locale

class RegistroActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCorreo: EditText
    private lateinit var etTelefono: EditText
    private lateinit var etFechaNacimiento: EditText
    private lateinit var etDireccion: EditText
    private lateinit var tvEstadoCamara: TextView

    private var permisoCamaraConcedido = false

    private val solicitarPermisoCamara = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        permisoCamaraConcedido = concedido
        tvEstadoCamara.text = if (concedido) {
            getString(R.string.camara_concedida)
        } else {
            getString(R.string.camara_denegada)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        etNombre = findViewById(R.id.etNombre)
        etCorreo = findViewById(R.id.etCorreo)
        etTelefono = findViewById(R.id.etTelefono)
        etFechaNacimiento = findViewById(R.id.etFechaNacimiento)
        etDireccion = findViewById(R.id.etDireccion)
        tvEstadoCamara = findViewById(R.id.tvEstadoCamara)

        findViewById<Button>(R.id.btnTomarFoto).setOnClickListener {
            pedirPermisoCamara()
        }

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            guardarPerfil()
        }
    }

    private fun pedirPermisoCamara() {
        val yaConcedido = ContextCompat.checkSelfPermission(
            this, Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED

        if (yaConcedido) {
            permisoCamaraConcedido = true
            tvEstadoCamara.text = getString(R.string.camara_concedida)
        } else {
            solicitarPermisoCamara.launch(Manifest.permission.CAMERA)
        }
    }

    private fun guardarPerfil() {
        val nombre = etNombre.text.toString().trim()
        val correo = etCorreo.text.toString().trim()
        val telefono = etTelefono.text.toString().trim()
        val fecha = etFechaNacimiento.text.toString().trim()
        val direccion = etDireccion.text.toString().trim()

        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty() ||
            fecha.isEmpty() || direccion.isEmpty()
        ) {
            Toast.makeText(this, R.string.error_campos_vacios, Toast.LENGTH_SHORT).show()
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.error = getString(R.string.error_correo)
            return
        }

        if (!telefono.matches(Regex("^[0-9]{8,15}$"))) {
            etTelefono.error = getString(R.string.error_telefono)
            return
        }

        if (!esFechaValida(fecha)) {
            etFechaNacimiento.error = getString(R.string.error_fecha)
            return
        }

        val estadoCamara = if (permisoCamaraConcedido) {
            getString(R.string.camara_concedida)
        } else {
            getString(R.string.camara_denegada)
        }

        val intent = Intent(this, ResumenActivity::class.java).apply {
            putExtra(ResumenActivity.EXTRA_NOMBRE, nombre)
            putExtra(ResumenActivity.EXTRA_CORREO, correo)
            putExtra(ResumenActivity.EXTRA_TELEFONO, telefono)
            putExtra(ResumenActivity.EXTRA_FECHA, fecha)
            putExtra(ResumenActivity.EXTRA_DIRECCION, direccion)
            putExtra(ResumenActivity.EXTRA_CAMARA, estadoCamara)
        }
        startActivity(intent)
        finish()
    }

    private fun esFechaValida(fecha: String): Boolean {
        val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        formato.isLenient = false
        return try {
            formato.parse(fecha)
            true
        } catch (e: Exception) {
            false
        }
    }
}
