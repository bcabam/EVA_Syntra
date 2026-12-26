package com.example.appiot.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.ViewFlipper
import androidx.appcompat.app.AppCompatActivity
import com.example.appiot.R

class DevelopersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_developers)

        val benjamin = findViewById<ImageView>(R.id.ivBenjamin)
        val silvana = findViewById<ImageView>(R.id.ivSilvana)
        val btnGithubBenjamin = findViewById<Button>(R.id.btnGithubBenjamin)
        val btnGithubSilvana = findViewById<Button>(R.id.btnGithubSilvana)

        // Elementos del carrusel
        val viewFlipper = findViewById<ViewFlipper>(R.id.viewFlipperDevelopers)
        val btnPrev = findViewById<ImageButton>(R.id.btnPrev)
        val btnNext = findViewById<ImageButton>(R.id.btnNext)

        // Cargar fotografías
        benjamin.setImageResource(R.drawable.benjamon)
        silvana.setImageResource(R.drawable.silvane)

        // Animaciones del carrusel (efecto fade suave)
        viewFlipper.setInAnimation(this, android.R.anim.fade_in)
        viewFlipper.setOutAnimation(this, android.R.anim.fade_out)

        // Lógica de los botones del carrusel
        btnPrev.setOnClickListener {
            viewFlipper.showPrevious()
        }

        btnNext.setOnClickListener {
            viewFlipper.showNext()
        }

        // Enlaces de GitHub
        btnGithubBenjamin.setOnClickListener {
            val url = "https://github.com/bcabam"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        btnGithubSilvana.setOnClickListener {
            val url = "https://github.com/silvana-bast"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}