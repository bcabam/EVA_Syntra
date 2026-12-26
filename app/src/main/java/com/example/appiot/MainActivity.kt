package com.example.appiot

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import cn.pedant.SweetAlert.SweetAlertDialog
import com.example.appiot.activities.DevelopersActivity
import com.example.appiot.activities.LoginActivity
import com.example.appiot.activities.SensorsActivity
import com.example.appiot.activities.UserManagementActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private lateinit var syncManager: SyncManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        syncManager = SyncManager(this)

        val welcome = findViewById<TextView>(R.id.tvWelcome)
        val subtitleWelcome = findViewById<TextView?>(R.id.tvSubtitleWelcome)

        val cardUsers = findViewById<LinearLayout>(R.id.cardUsers)
        val cardSensors = findViewById<LinearLayout>(R.id.cardSensors)
        val cardDevelopers = findViewById<LinearLayout>(R.id.cardDevelopers)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        val prefs = getSharedPreferences("syntra_prefs", Context.MODE_PRIVATE)
        val userName = intent.getStringExtra("user_name")
            ?.takeIf { it.isNotBlank() }
            ?: prefs.getString("usuario_nombre_completo", null)
                ?.takeIf { it.isNotBlank() }
            ?: prefs.getString("usuario_nombre", null)
                ?.takeIf { it.isNotBlank() }
            ?: "usuario"

        val saludo = obtenerSaludoPorHora()
        welcome.text = "$saludo, $userName"
        subtitleWelcome?.text = "Te damos la bienvenida a SYNTRA"

        // Gestión de usuarios
        cardUsers.setOnClickListener {
            val intent = Intent(this, UserManagementActivity::class.java)
            startActivity(intent)
        }

        // Sensores IoT
        cardSensors.setOnClickListener {
            val intent = Intent(this, SensorsActivity::class.java)
            startActivity(intent)
        }

        // Información de desarrolladores
        cardDevelopers.setOnClickListener {
            val intent = Intent(this, DevelopersActivity::class.java)
            startActivity(intent)
        }

        // Cerrar sesión
        btnLogout.setOnClickListener {
            SweetAlertDialog(this, SweetAlertDialog.WARNING_TYPE)
                .setTitleText("Cerrar sesión")
                .setContentText("¿Deseas salir de tu cuenta?")
                .setConfirmText("Sí, salir")
                .setCancelText("Cancelar")
                .setConfirmClickListener { dialog ->
                    dialog.dismiss()

                    prefs.edit().clear().apply()

                    val intent = Intent(this, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK

                    startActivity(intent)
                    finish()
                }
                .show()
        }
    }

    override fun onResume() {
        super.onResume()
        syncManager.sincronizarSiHayConexion { enviados, _ ->
            if (enviados > 0) {
                Toast.makeText(
                    this,
                    "Sincronizados $enviados cambio(s) pendiente(s) con el servidor.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun obtenerSaludoPorHora(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 5..11 -> "Buenos días"
            in 12..19 -> "Buenas tardes"
            else -> "Buenas noches"
        }
    }

    private fun showMessage(title: String, message: String) {
        SweetAlertDialog(this, SweetAlertDialog.NORMAL_TYPE)
            .setTitleText(title)
            .setContentText(message)
            .show()
    }
}