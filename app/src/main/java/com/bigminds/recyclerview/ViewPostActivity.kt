package com.bigminds.recyclerview

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ViewPostActivity : AppCompatActivity() {
    private var postId = 0 // Variable to hold the post ID
    private lateinit var tvPostTitleDetail: TextView
    private lateinit var tvPostBodyDetail: TextView
    private lateinit var rvComments: RecyclerView
    private lateinit var commentsAdapter: CommentRecycleAdapter
    private var commentsList = listOf<Comment>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_post_activity)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvPostTitleDetail = findViewById(R.id.tvPostTitleDetail)
        tvPostBodyDetail = findViewById(R.id.tvPostBodyDetail)
        rvComments = findViewById(R.id.rvComments)

        rvComments.layoutManager = LinearLayoutManager(this)
        commentsAdapter = CommentRecycleAdapter(commentsList)
        rvComments.adapter = commentsAdapter

        postId = intent.extras?.getInt("POST_ID", 0) ?: 0
        if (postId != 0) {
            fetchCommentsForPost(postId)
        } else {
            Toast.makeText(this, "No Post ID found", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun fetchCommentsForPost(postIdToFetch: Int) {
        val apiClient = ApiClient.buildApiClient(ApiInterface::class.java)
        val call = apiClient.getCommentsForPost(postIdToFetch)

        call.enqueue(object : Callback<List<Comment>> {
            override fun onResponse(call: Call<List<Comment>>, response: Response<List<Comment>>) {
                if (response.isSuccessful) {
                    commentsList = response.body() ?: emptyList()
                    commentsAdapter.updateComments(commentsList)
                    tvPostTitleDetail.text = "Details for Post ID: $postIdToFetch"
                    tvPostBodyDetail.text = "" // Or set post body if fetched separately
                } else {
                    Toast.makeText(this@ViewPostActivity, "Failed to load comments", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Comment>>, t: Throwable) {
                Log.e("ViewPostActivity", "Error fetching comments", t)
                Toast.makeText(this@ViewPostActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onResume() {
        super.onResume()
        Toast.makeText(this, "Displaying Post ID: $postId", Toast.LENGTH_SHORT).show()
    }
}
