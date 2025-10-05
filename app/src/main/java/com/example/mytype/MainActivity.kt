package com.example.mytype

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var btnStartPersonality: Button
    private lateinit var btnStartInterest: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Memuat layout menu utama (yang memiliki CardView)
        setContentView(R.layout.activity_main)

        // Inisialisasi tombol dari layout menu
        // Pastikan ID ini ada di activity_main.xml (layout CardView)
        btnStartPersonality = findViewById(R.id.btn_start_personality)
        btnStartInterest = findViewById(R.id.btn_start_interest)

        // Listener untuk tombol Tes Kepribadian
        btnStartPersonality.setOnClickListener {
            // Pindah ke QuizActivity yang menampung logika kuis
            val intent = Intent(this, QuizActivity::class.java)
            startActivity(intent)
        }

        // Listener untuk tombol Minat (Fitur Dinonaktifkan)
        btnStartInterest.setOnClickListener {
            Toast.makeText(this, "Fitur Minat sedang dikembangkan.", Toast.LENGTH_SHORT).show()
        }
    }
}