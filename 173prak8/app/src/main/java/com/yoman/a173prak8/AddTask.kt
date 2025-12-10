package com.yoman.a173prak8

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.firebase.database.FirebaseDatabase
import com.yoman.a173prak8.databinding.DialogAddTaskBinding

class AddTask : AppCompatActivity() {

    private lateinit var binding: DialogAddTaskBinding
    private val db = FirebaseDatabase.getInstance().getReference("tasks")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DialogAddTaskBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener {
            val title = binding.etTask.text.toString()
            val date = binding.etDate.text.toString()
            val desc = binding.etDesc.text.toString()

            if (title.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Isi judul dan deadline!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val id = db.push().key.toString()

            val task = Task(title, date, desc)

            db.child(id).setValue(task).addOnSuccessListener {
                Toast.makeText(this, "Berhasil Disimpan", Toast.LENGTH_SHORT).show()
                finish()
            }.addOnFailureListener {
                Toast.makeText(this, "Gagal: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
