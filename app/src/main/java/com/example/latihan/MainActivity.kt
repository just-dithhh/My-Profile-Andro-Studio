package com.example.latihan

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val buttonHobbies: Button = findViewById(R.id.buttonHobbies)
        val buttonProjects: Button = findViewById(R.id.buttonProjects)
        val buttonWA: Button = findViewById(R.id.buttonWA)
        val buttonIG: Button = findViewById(R.id.buttonIG)

        // Pindah ke halaman Hobby
        buttonHobbies.setOnClickListener {
            val masukkehobby = Intent(this, HobbyActivities::class.java)
            startActivity(masukkehobby)
        }

        // Pindah ke halaman Projects
        buttonProjects.setOnClickListener {
            val masukkeproyek = Intent(this, ProjectsActivities::class.java)
            startActivity(masukkeproyek)
        }

        // Buka Instagram
        buttonIG.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com"))
            startActivity(intent)
        }

        // Buka WhatsApp
        buttonWA.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.whatsapp.com"))
            startActivity(intent)
        }
    }
}
