package com.pemrograman_mobile.posttest5263

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EditPostActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_post)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val btnSave = findViewById<Button>(R.id.btnSave)

        etUsername.setText(intent.getStringExtra("username"))
        etDescription.setText(intent.getStringExtra("description"))

        btnSave.setOnClickListener {
            // Di sini kamu bisa simpan perubahan ke database / list
            finish()
        }
    }
}
