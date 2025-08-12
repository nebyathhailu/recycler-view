package com.bigminds.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
//import androidx.compose.ui.semantics.text
import androidx.recyclerview.widget.RecyclerView


class CommentRecycleAdapter(private var comments: List<Comment>) :
    RecyclerView.Adapter<CommentRecycleAdapter.CommentViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.comment_list_item, parent, false)
        return CommentViewHolder(view)
    }

    override fun onBindViewHolder(holder: CommentViewHolder, position: Int) {
        val comment = comments[position]
        holder.bind(comment)
    }

    override fun getItemCount(): Int = comments.size

    fun updateComments(newComments: List<Comment>) {
        comments = newComments
        notifyDataSetChanged()
    }

    inner class CommentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.tvCommentName)
        private val emailTextView: TextView = itemView.findViewById(R.id.tvCommentEmail)
        private val bodyTextView: TextView = itemView.findViewById(R.id.tvCommentBody)

        fun bind(comment: Comment) {
            nameTextView.text = comment.name
            emailTextView.text = comment.email
            bodyTextView.text = comment.body
        }
    }
}