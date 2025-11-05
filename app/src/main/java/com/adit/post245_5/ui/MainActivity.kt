package com.abel.posttest_322.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.adit.post245_5.PostDao
import com.adit.post245_5.R
import com.adit.post245_5.data.AppDatabase
import com.adit.post245_5.data.Post
import com.adit.post245_5.data.PostDao
import com.adit.post245_5.R
import com.adit.post245_5.data.Post
import com.adit.post245_5.ui.PostAdapter
import com.adit.posttest_245.ui.AddEditPostDialog
import com.adit.posttest_245.ui.AddEditPostDialogHolder
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var dao: PostDao
    private lateinit var adapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDatabase(this)
        dao = db.postDao()

        adapter = PostAdapter(
            onEdit = ::showEditDialog,
            onDelete = ::deletePost
        )

        val rv = findViewById<RecyclerView>(R.id.rvPosts)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = adapter

        // Observing posts safely
        dao.getAllPosts().observe(this) { posts ->
            if (posts != null) {
                adapter.setData(posts)
            }
        }

        findViewById<FloatingActionButton>(R.id.btnAdd)?.setOnClickListener {
            showAddDialog()
        }

        setupStories()
    }

    private fun setupStories() {
        val storyContainer = findViewById<LinearLayout>(R.id.storyContainer) ?: return

        val stories = listOf(
            Pair("Aditya", R.drawable.outline_account_circle_24),
            Pair("Pratama", R.drawable.outline_account_circle_242),
            Pair("Asep", R.drawable.outline_account_circle_243),
            Pair("Cecep", R.drawable.outline_account_circle_244),
            Pair("Awan", R.drawable.outline_account_circle_245),
            Pair("Putrawan", R.drawable.outline_account_circle_246)
        )

        stories.forEach { (name, imageRes) ->
            val view = layoutInflater.inflate(R.layout.item_story, storyContainer, false)
            val tvName = view.findViewById<TextView>(R.id.tvStoryName)
            val ivStory = view.findViewById<ImageView>(R.id.ivStory)

            tvName.text = name
            ivStory.setImageResource(imageRes)

            storyContainer.addView(view)
        }
    }

    private fun showAddDialog() {
        AddEditPostDialog(
            this,
            { post -> lifecycleScope.launch { dao.insert(post) } },
            null
        ).show()
    }

    private fun showEditDialog(post: Post) {
        AddEditPostDialog(
            this,
            { updated -> lifecycleScope.launch { dao.update(updated) } },
            post
        ).show()
    }

    private fun PostDao.update(updated: Post) {}

    private fun deletePost(post: Post) {
        lifecycleScope.launch { dao.delete(post) }
    }

    private fun PostDao.delete(post: Post) {
        TODO("Not yet implemented")
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val uri: Uri? = data?.data
            if (uri != null) {
                AddEditPostDialogHolder.activeDialog?.setImageUri(uri)
            }
        }
    }
}

private fun PostDao.getAllPosts() {
    TODO("Not yet implemented")
}
