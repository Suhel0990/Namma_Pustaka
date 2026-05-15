package com.example.namma_pustaka

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class BookAdapter(
    private val list: MutableList<Book>,
    private val onDelete: (Book) -> Unit,
    private val onItemClick: (Book, Int) -> Unit,
    private val onFavoriteToggle: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val coverImage: ImageView = view.findViewById(R.id.bookCoverImage)
        val title: TextView = view.findViewById(R.id.bookTitle)
        val author: TextView = view.findViewById(R.id.bookAuthor)
        val category: TextView = view.findViewById(R.id.bookCategory)
        val favoriteStar: TextView = view.findViewById(R.id.favoriteStar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val book = list[position]

        Glide.with(holder.itemView.context)
            .load(book.imageUrl)
            .into(holder.coverImage)

        holder.title.text = book.title
        holder.author.text = book.author
        holder.category.text = book.category

        holder.favoriteStar.text =
            if (book.isFavorite) "★" else "☆"

        holder.itemView.setOnClickListener {
            onItemClick(book, position)
        }

        holder.itemView.setOnLongClickListener {
            onDelete(book)
            true
        }

        holder.favoriteStar.setOnClickListener {
            onFavoriteToggle(book)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    fun updateList(newList: List<Book>) {
        list.clear()
        list.addAll(newList)
        notifyDataSetChanged()
    }
}