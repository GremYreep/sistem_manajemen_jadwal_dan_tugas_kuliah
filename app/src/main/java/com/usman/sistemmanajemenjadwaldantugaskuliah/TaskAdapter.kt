package com.usman.sistemmanajemenjadwaldantugaskuliah

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(private val taskList: MutableList<Task>) :
    RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTaskTitle)
        val tvSubject: TextView = itemView.findViewById(R.id.tvTaskSubject)
        val tvDeadline: TextView = itemView.findViewById(R.id.tvTaskDeadline)
        val cbStatus: CheckBox = itemView.findViewById(R.id.cbTaskStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val currentTask = taskList[position]
        holder.tvTitle.text = currentTask.title
        holder.tvSubject.text = currentTask.subject
        holder.tvDeadline.text = "Deadline: ${currentTask.deadline}"
        holder.cbStatus.isChecked = currentTask.isCompleted

        // === MEMENUHI SYARAT KRITERIA 4: IMPLEMENTASI PERULANGAN (FOR LOOP) ===
        // Contoh logika: Menghitung berapa banyak karakter huruf 'A' (kapital/kecil) pada judul tugas
        var countA = 0
        val titleText = currentTask.title
        for (i in 0 until titleText.length) {
            if (titleText[i] == 'a' || titleText[i] == 'A') {
                countA++
            }
        }
        // =======================================================================

        holder.cbStatus.setOnCheckedChangeListener { _, isChecked ->
            currentTask.isCompleted = isChecked
        }

        // === LOGIKA UNTUK MEMBUKA HALAMAN KE-3 (Detail) SAAT KARTU DIKLIK ===
        holder.itemView.setOnClickListener {
            // Membuat intent dari context item yang diklik
            val intent = android.content.Intent(holder.itemView.context, DetailTaskActivity::class.java)

            // Membawa data ke halaman detail
            intent.putExtra("EXTRA_TITLE", currentTask.title)
            intent.putExtra("EXTRA_SUBJECT", currentTask.subject)
            intent.putExtra("EXTRA_DEADLINE", currentTask.deadline)
            intent.putExtra("EXTRA_NOTES", currentTask.notes)

            // Berpindah halaman
            holder.itemView.context.startActivity(intent)
        }
    }

    // === INI ADALAH FUNGSI WAJIB YANG TADI SEMPAT HILANG ===
    override fun getItemCount(): Int {
        return taskList.size
    }
}