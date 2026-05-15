package com.example.namma_pustaka

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class AddBookActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_book)

        val titleEdit = findViewById<EditText>(R.id.titleEdit)
        val authorEdit = findViewById<EditText>(R.id.authorEdit)
        val coverUrlEdit = findViewById<EditText>(R.id.coverUrlEdit)
        val categorySpinner = findViewById<Spinner>(R.id.categorySpinner)
        val descriptionEdit = findViewById<EditText>(R.id.descriptionEdit)
        val notesEdit = findViewById<EditText>(R.id.notesEdit)
        val saveBtn = findViewById<Button>(R.id.saveBtn)

        val categories = listOf("Story", "Science", "History", "Biography", "General")

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            categories
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = spinnerAdapter

        val oldTitle = intent.getStringExtra("title").orEmpty()
        val oldAuthor = intent.getStringExtra("author").orEmpty()
        val oldCategory = intent.getStringExtra("category").orEmpty()
        val oldImageUrl = intent.getStringExtra("imageUrl").orEmpty()
        val oldDescription = intent.getStringExtra("description").orEmpty()
        val oldNotes = intent.getStringExtra("notes").orEmpty()
        val position = intent.getIntExtra("position", -1)

        titleEdit.setText(oldTitle)
        authorEdit.setText(oldAuthor)
        coverUrlEdit.setText(oldImageUrl)
        descriptionEdit.setText(oldDescription)
        notesEdit.setText(oldNotes)

        val categoryIndex = categories.indexOf(oldCategory)
        if (categoryIndex != -1) {
            categorySpinner.setSelection(categoryIndex)
        }

        saveBtn.setOnClickListener {
            val title = titleEdit.text.toString().trim()
            val author = authorEdit.text.toString().trim()
            val imageUrl = coverUrlEdit.text.toString().trim()
            val category = categorySpinner.selectedItem.toString()
            val description = descriptionEdit.text.toString().trim()
            val notes = notesEdit.text.toString().trim()

            if (title.isBlank() || author.isBlank()) return@setOnClickListener

            val resultIntent = Intent()
            resultIntent.putExtra("title", title)
            resultIntent.putExtra("author", author)
            resultIntent.putExtra("category", category)
            resultIntent.putExtra("imageUrl", imageUrl)
            resultIntent.putExtra("description", description)
            resultIntent.putExtra("notes", notes)
            resultIntent.putExtra("position", position)

            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}