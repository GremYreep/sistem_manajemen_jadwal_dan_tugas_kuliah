package com.usman.sistemmanajemenjadwaldantugaskuliah

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_task)

        // Mengenalkan view
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvSubject = findViewById<TextView>(R.id.tvDetailSubject)
        val tvDeadline = findViewById<TextView>(R.id.tvDetailDeadline)
        val tvNotes = findViewById<TextView>(R.id.tvDetailNotes)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Menerima data dari halaman utama (Intent)
        val title = intent.getStringExtra("EXTRA_TITLE")
        val subject = intent.getStringExtra("EXTRA_SUBJECT")
        val deadline = intent.getStringExtra("EXTRA_DEADLINE")
        val notes = intent.getStringExtra("EXTRA_NOTES")

        // Menampilkan data ke layar
        tvTitle.text = title
        tvSubject.text = "Mata Kuliah: $subject"
        tvDeadline.text = "Deadline: $deadline"
        tvNotes.text = if (notes.isNullOrEmpty()) "Tidak ada catatan." else notes

        // Tombol kembali
        btnBack.setOnClickListener {
            finish() // Menutup halaman detail
        }
    }
}