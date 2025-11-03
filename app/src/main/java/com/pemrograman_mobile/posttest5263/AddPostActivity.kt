package com.pemrograman_mobile.posttest5263


import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddPostActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etCaption: EditText
    private lateinit var imgPreview: ImageView
    private lateinit var btnPilih: Button
    private lateinit var btnSimpan: Button

    private var selectedImageUri: Uri? = null
    private val PICK_IMAGE_REQUEST = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        etUsername = findViewById(R.id.etUsername)
        etCaption = findViewById(R.id.etCaption)
        imgPreview = findViewById(R.id.imgPreview)
        btnPilih = findViewById(R.id.btnPilihGambar)
        btnSimpan = findViewById(R.id.btnSimpan)

        // Pilih gambar dari galeri
        btnPilih.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE_REQUEST)
        }

        // Simpan postingan
        btnSimpan.setOnClickListener {
            val username = etUsername.text.toString()
            val caption = etCaption.text.toString()

            if (username.isEmpty() || caption.isEmpty() || selectedImageUri == null) {
                Toast.makeText(this, "Lengkapi semua data dulu!", Toast.LENGTH_SHORT).show()
            } else {
                // Simpan ke SharedPreferences (sementara)
                val shared = getSharedPreferences("posts", MODE_PRIVATE)
                val edit = shared.edit()
                val oldData = shared.getStringSet("data", mutableSetOf())!!.toMutableSet()
                oldData.add("$username|$caption|$selectedImageUri")
                edit.putStringSet("data", oldData)
                edit.apply()

                Toast.makeText(this, "Postingan disimpan!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    // Hasil pemilihan gambar
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            selectedImageUri = data.data
            imgPreview.setImageURI(selectedImageUri)
        }
    }
}
