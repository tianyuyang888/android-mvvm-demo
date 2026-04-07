package com.example.demo.ui.detail

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.demo.data.model.Article
import com.example.demo.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val article = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("article", Article::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("article") as? Article
        }

        article?.let {
            binding.tvTitle.text = it.title
            binding.tvAuthor.text = it.author
            binding.tvTime.text = it.publishTime
            binding.tvContent.text = it.content
        }
    }
}