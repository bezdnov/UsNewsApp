package ru.nsu.ydushkin.usnewsapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.nsu.ydushkin.usnewsapp.domain.model.NewsItem

class ViewNewsActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NEWS = "extra_news"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_news)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val news = intent.getParcelableExtra<NewsItem>(EXTRA_NEWS) ?: return

        findViewById<TextView>(R.id.tv_title).text = news.title
        findViewById<TextView>(R.id.tv_description).text = news.description ?: ""
        findViewById<TextView>(R.id.tv_source).text = news.source
        findViewById<TextView>(R.id.tv_content).text = news.content ?: "Content field was empty"

        findViewById<Button>(R.id.btn_return_to_feed).setOnClickListener {
            finish()
        }
    }
}
