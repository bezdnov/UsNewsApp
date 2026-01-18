package ru.nsu.ydushkin.usnewsapp.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ru.nsu.ydushkin.usnewsapp.R
import ru.nsu.ydushkin.usnewsapp.domain.model.NewsItem

class NewsFeedAdapter(
    private var news: List<NewsItem>,
    private val onItemClick: (NewsItem) -> Unit
) : RecyclerView.Adapter<NewsFeedAdapter.NewsViewHolder>() {

    fun submitList(newList: List<NewsItem>) {
        news = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_news, parent, false)
        return NewsViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(news[position])
    }

    override fun getItemCount(): Int = news.size

    class NewsViewHolder(
        itemView: View,
        private val onItemClick: (NewsItem) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val title: TextView = itemView.findViewById(R.id.tv_title)
        private val description: TextView = itemView.findViewById(R.id.tv_description)
        private val source: TextView = itemView.findViewById(R.id.tv_source)

        fun bind(item: NewsItem) {
            title.text = item.title
            description.text = item.description ?: "No description"
            source.text = item.source

            itemView.setOnClickListener {
                onItemClick(item)
            }
        }
    }
}