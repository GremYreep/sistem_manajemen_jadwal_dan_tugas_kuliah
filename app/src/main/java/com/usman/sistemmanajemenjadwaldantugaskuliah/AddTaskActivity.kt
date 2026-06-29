package com.usman.sistemmanajemenjadwaldantugaskuliah

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        // 1. Mengenalkan komponen UI dari XML ke dalam Kotlin
        val etTitle = findViewById<EditText>(R.id.etTaskTitle)
        val etSubject = findViewById<EditText>(R.id.etTaskSubject)
        val etDeadline = findViewById<EditText>(R.id.etTaskDeadline)
        val etNotes = findViewById<EditText>(R.id.etTaskNotes)
        val btnSave = findViewById<Button>(R.id.btnSaveTask)

        // 2. Memberikan aksi ketika tombol "SIMPAN TUGAS" diklik
        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val subject = etSubject.text.toString().trim()
            val deadline = etDeadline.text.toString().trim()
            val notes = etNotes.text.toString().trim()

            if (title.isEmpty() || subject.isEmpty() || deadline.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Membuat Intent khusus untuk menampung data yang akan dikirim balik
            val resultIntent = android.content.Intent()
            resultIntent.putExtra("task_title", title)
            resultIntent.putExtra("task_subject", subject)
            resultIntent.putExtra("task_deadline", deadline)
            resultIntent.putExtra("task_notes", notes)

            // Menyatakan bahwa proses berhasil (RESULT_OK) dan menempelkan datanya
            setResult(android.app.Activity.RESULT_OK, resultIntent)

            Toast.makeText(this, "Tugas berhasil disimpan!", Toast.LENGTH_SHORT).show()
            finish() // Menutup halaman form
        }
    }
}