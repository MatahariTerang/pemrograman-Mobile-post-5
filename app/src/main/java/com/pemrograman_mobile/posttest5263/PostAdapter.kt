package com.pemrograman_mobile.posttest5263

import android.content.Context
import android.view.LayoutInflater
import android.view.MenuInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(
    private val context: Context,
    private val posts: MutableList<Post>,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<PostAdapter.ViewHolder>() {

    interface OnItemClickListener {
        fun onEdit(position: Int)
        fun onDelete(position: Int)
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvUsername: TextView = view.findViewById(R.id.tvUsername)
        val tvCaption: TextView = view.findViewById(R.id.tvCaption)
        val imgPost: ImageView = view.findViewById(R.id.imgPost)
        val btnMore: ImageView = view.findViewById(R.id.btnMore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = posts.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val post = posts[position]
        holder.tvUsername.text = post.username
        holder.tvCaption.text = post.caption
        holder.imgPost.setImageResource(post.imageResId)

        holder.btnMore.setOnClickListener {
            val popup = PopupMenu(context, holder.btnMore)
            val inflater: MenuInflater = popup.menuInflater
            inflater.inflate(R.menu.menu_post_options, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_edit -> {
                        listener.onEdit(position)
                        true
                    }
                    R.id.action_delete -> {
                        listener.onDelete(position)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }
}
