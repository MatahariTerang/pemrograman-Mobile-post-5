package com.pemrograman_mobile.posttest5263

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity(), PostAdapter.OnItemClickListener {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PostAdapter
    private lateinit var postList: MutableList<Post>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewPosts)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Isi data contoh
        postList = mutableListOf(
            Post("A1", "Deskripsi postingan pertama", R.drawable.sample_image),
            Post("Budi", "Deskripsi kedua", R.drawable.sample_image)
        )

        // Kirim 'this' sebagai listener
        adapter = PostAdapter(this, postList, this)
        recyclerView.adapter = adapter
    }

    // Implementasi listener
    override fun onEdit(position: Int) {
        val post = postList[position]
        Toast.makeText(this, "Edit: ${post.username}", Toast.LENGTH_SHORT).show()
    }

    override fun onDelete(position: Int) {
        val post = postList[position]
        postList.removeAt(position)
        adapter.notifyItemRemoved(position)
        Toast.makeText(this, "Hapus: ${post.username}", Toast.LENGTH_SHORT).show()
    }
}
