package com.bigminds.recyclerview

import android.content.Intent
import android.os.Bundle
import android.util.Log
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

class PostActivity : AppCompatActivity() {
    private lateinit var postsRvAdapter: PostRecycleAdapter
    private lateinit var rvPost: RecyclerView
    private var postsList = listOf<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_posts)

        // Handle edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        rvPost = findViewById(R.id.rvPost)
        rvPost.layoutManager = LinearLayoutManager(this)

        postsRvAdapter = PostRecycleAdapter(postsList) { clickedPost ->
            // Click listener: open ViewPostActivity with selected post's ID
            val intent = Intent(this, ViewPostActivity::class.java)
            intent.putExtra("POST_ID", clickedPost.id)
            startActivity(intent)
        }
        rvPost.adapter = postsRvAdapter

        fetchPosts()
    }

    private fun fetchPosts() {
        val apiClient = ApiClient.buildApiClient(ApiInterface::class.java)
        val call = apiClient.getPosts()
        call.enqueue(object : Callback<List<Post>> {
            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>) {
                if (response.isSuccessful) {
                    postsList = response.body() ?: emptyList()
                    postsRvAdapter.updatePosts(postsList)
                } else {
                    Toast.makeText(this@PostActivity, "Failed to load posts", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                Log.e("PostActivity", "Error fetching posts", t)
                Toast.makeText(this@PostActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
