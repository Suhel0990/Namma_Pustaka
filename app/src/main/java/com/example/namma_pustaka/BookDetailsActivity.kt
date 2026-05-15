package com.example.namma_pustaka

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class BookDetailsActivity : AppCompatActivity() {

    private var position: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_details)

        val detailsCoverImage = findViewById<ImageView>(R.id.detailsCoverImage)
        val detailsTitle = findViewById<TextView>(R.id.detailsTitle)
        val detailsAuthor = findViewById<TextView>(R.id.detailsAuthor)
        val detailsCategory = findViewById<TextView>(R.id.detailsCategory)
        val detailsFavorite = findViewById<TextView>(R.id.detailsFavorite)
        val detailsDescription = findViewById<TextView>(R.id.detailsDescription)
        val detailsNotes = findViewById<TextView>(R.id.detailsNotes)
        val editBtn = findViewById<Button>(R.id.editBtn)
        val closeBtn = findViewById<Button>(R.id.closeBtn)

        val title = intent.getStringExtra("title").orEmpty()
        val author = intent.getStringExtra("author").orEmpty()
        val category = intent.getStringExtra("category").orEmpty()
        val imageUrl = intent.getStringExtra("imageUrl").orEmpty()
        val description = intent.getStringExtra("description").orEmpty()
        val notes = intent.getStringExtra("notes").orEmpty()
        val isFavorite = intent.getBooleanExtra("isFavorite", false)
        position = intent.getIntExtra("position", -1)

        Glide.with(this)
            .load(imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(detailsCoverImage)

        detailsTitle.text = title
        detailsAuthor.text = author
        detailsCategory.text = if (category.isBlank()) "General" else category
        detailsFavorite.text = if (isFavorite) "Favorite: Yes ★" else "Favorite: No ☆"
        detailsDescription.text = if (description.isBlank()) "No description added" else description
        detailsNotes.text = if (notes.isBlank()) "No notes added" else notes

        editBtn.setOnClickListener {
            val editIntent = Intent(this, AddBookActivity::class.java)
            editIntent.putExtra("title", title)
            editIntent.putExtra("author", author)
            editIntent.putExtra("category", category)
            editIntent.putExtra("imageUrl", imageUrl)
            editIntent.putExtra("description", description)
            editIntent.putExtra("notes", notes)
            editIntent.putExtra("position", position)
            startActivityForResult(editIntent, 101)
        }

        closeBtn.setOnClickListener {
            finish()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 101 && resultCode == RESULT_OK && data != null) {
            val newTitle = data.getStringExtra("title").orEmpty()
            val newAuthor = data.getStringExtra("author").orEmpty()
            val newCategory = data.getStringExtra("category").orEmpty()
            val newImageUrl = data.getStringExtra("imageUrl").orEmpty()
            val newDescription = data.getStringExtra("description").orEmpty()
            val newNotes = data.getStringExtra("notes").orEmpty()

            if (newTitle.isBlank() || newAuthor.isBlank()) return

            val books = BookStorage.loadBooks(this)

            if (position in books.indices) {
                books[position] = Book(
                    title = newTitle,
                    author = newAuthor,
                    category = newCategory,
                    imageUrl = newImageUrl.ifBlank { books[position].imageUrl },
                    description = newDescription,
                    notes = newNotes,
                    isFavorite = books[position].isFavorite
                )

                BookStorage.saveBooks(this, books)
                setResult(RESULT_OK)
                finish()
            }
        }
    }
}