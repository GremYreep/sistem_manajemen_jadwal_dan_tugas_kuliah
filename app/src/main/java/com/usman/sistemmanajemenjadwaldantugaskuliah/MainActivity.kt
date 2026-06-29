package com.usman.sistemmanajemenjadwaldantugaskuliah

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var rvTasks: RecyclerView
    private lateinit var taskAdapter: TaskAdapter
    private lateinit var taskList: MutableList<Task>

    // 1. Membuat Launcher untuk menangkap hasil dari AddTaskActivity
    private val addTaskLauncher = registerForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data

            // Ambil data string yang dikirim oleh AddTaskActivity
            val title = data?.getStringExtra("task_title") ?: ""
            val subject = data?.getStringExtra("task_subject") ?: ""
            val deadline = data?.getStringExtra("task_deadline") ?: ""
            val notes = data?.getStringExtra("task_notes") ?: ""

            // Buat objek Task baru (ID disimulasikan secara acak untuk sementara)
            val newTask = Task((100..999).random(), title, subject, deadline, notes)

            taskList.add(newTask)
            taskAdapter.notifyItemInserted(taskList.size - 1)
            rvTasks.scrollToPosition(taskList.size - 1)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvTasks = findViewById(R.id.rvTasks)
        val fabAddTask: FloatingActionButton = findViewById(R.id.fabAddTask)

        // Data awal (Mockup)
        taskList = mutableListOf(
            Task(1, "Laporan Normalisasi Database 3NF", "Sistem Basis Data", "30/6/2026"),
            Task(2, "Revisi Pitch Deck UnivFood", "Kewirausahaan", "2/7/2026"),
            Task(3, "Kumpul Divisi Data Science", "AMCC", "4/7/2026"),
            Task(4, "Implementasi C++ RPG Game", "Praktikum Algoritma", "10/7/2026")
        )

        taskAdapter = TaskAdapter(taskList)
        rvTasks.adapter = taskAdapter

        // FITUR SWIPE TO DELETE (Geser untuk hapus)
        val itemTouchHelperCallback = object : ItemTouchHelper.SimpleCallback(
            0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                // Return false karena kita tidak membuat fitur geser atas-bawah (drag & drop)
                return false
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                // Ambil posisi item yang digeser
                val position = viewHolder.adapterPosition

                // Hapus data dari list
                taskList.removeAt(position)

                // Beri tahu adapter agar memperbarui tampilan dengan animasi
                taskAdapter.notifyItemRemoved(position)

                Toast.makeText(this@MainActivity, "Tugas dihapus", Toast.LENGTH_SHORT).show()
            }
        }

        // Tempelkan aturan sentuh tersebut ke RecyclerView
        val itemTouchHelper = ItemTouchHelper(itemTouchHelperCallback)
        itemTouchHelper.attachToRecyclerView(rvTasks)

        // 2. Ubah aksi tombol FAB menggunakan launcher
        fabAddTask.setOnClickListener {
            val intent = Intent(this@MainActivity, AddTaskActivity::class.java)
            addTaskLauncher.launch(intent) // Membuka halaman menggunakan launcher
        }
    }
}