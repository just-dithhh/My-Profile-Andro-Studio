package com.example.latihan

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button // Pastikan Button diimpor
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProjectsActivities : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_projects_activities)

        // Inisialisasi root view untuk WindowInsets
        val mainView = findViewById<android.view.View>(R.id.main) // Atau ID root layout Anda
        ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Deklarasi dan inisialisasi buttonBack
        val buttonBack: Button = findViewById(R.id.buttonBack) // Pastikan R.id.buttonBack ada di layout

        buttonBack.setOnClickListener {
            finish() // Metode finish() akan menutup Activity saat ini dan kembali ke Activity sebelumnya.
        }

        // Deklarasi dan inisialisasi buttonFigma
        val buttonFigma: Button = findViewById(R.id.buttonFigma) // Tambahkan baris ini

        buttonFigma.setOnClickListener {
            val figmaUrl = "https://www.figma.com"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(figmaUrl))
            startActivity(intent)
        }
    }
}
