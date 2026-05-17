package com.example.retrofitdemo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitdemo.databinding.ItemNewsBinding
import com.bumptech.glide.Glide

class NewsAdapter(
    private var articles: List<Article> = emptyList()
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    inner class NewsViewHolder(val binding: ItemNewsBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {

        val binding = ItemNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {

        val article = articles[position]

        holder.binding.textTitle.text = article.title
        holder.binding.textDescription.text = article.description
        holder.binding.textDate.text = article.pubDate
        holder.binding.textSource.text = "NewsData.io"

        Glide.with(holder.itemView.context)
            .load(article.image_url)
            .centerCrop()
            .into(holder.binding.imageNews)
    }

    override fun getItemCount(): Int = articles.size

    fun submitList(newArticles: List<Article>) {
        articles = newArticles
        notifyDataSetChanged()
    }
}