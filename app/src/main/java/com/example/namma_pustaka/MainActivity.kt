package com.example.namma_pustaka

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView
    private lateinit var emptyText: TextView
    private lateinit var favoriteFilterBtn: MaterialButton
    private lateinit var sortSpinner: Spinner
    private lateinit var totalBooksText: TextView
    private lateinit var favoriteBooksText: TextView
    private lateinit var categoriesText: TextView
    private lateinit var adapter: BookAdapter

    private var bookList = mutableListOf<Book>()
    private var currentQuery = ""
    private var showFavoritesOnly = false
    private var currentSort = "None"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        searchView = findViewById(R.id.searchView)
        emptyText = findViewById(R.id.emptyText)
        favoriteFilterBtn = findViewById(R.id.favoriteFilterBtn)
        sortSpinner = findViewById(R.id.sortSpinner)
        totalBooksText = findViewById(R.id.totalBooksText)
        favoriteBooksText = findViewById(R.id.favoriteBooksText)
        categoriesText = findViewById(R.id.categoriesText)

        bookList = BookStorage.loadBooks(this)

        if (bookList.isEmpty()) {
            bookList.add(Book("Harry Potter", "J.K Rowling", "Story", "https://images-na.ssl-images-amazon.com/images/I/81YOuOGFCJL.jpg"))
            bookList.add(Book("Wings of Fire", "APJ Abdul Kalam", "Biography", "https://images-na.ssl-images-amazon.com/images/I/71KKZlVjbwL.jpg"))
            bookList.add(Book("Atomic Habits", "James Clear", "General", "https://images-na.ssl-images-amazon.com/images/I/91bYsX41DVL.jpg"))
            bookList.add(Book("The Alchemist", "Paulo Coelho", "Story", "https://images-na.ssl-images-amazon.com/images/I/71aFt4+OTOL.jpg"))
            bookList.add(Book("Ikigai", "Héctor García", "General", "https://images-na.ssl-images-amazon.com/images/I/81l3rZK4lnL.jpg"))
            bookList.add(Book("A Brief History of Time", "Stephen Hawking", "Science", "https://images-na.ssl-images-amazon.com/images/I/81pQPZAFWbL.jpg"))
            bookList.add(Book("The Hobbit", "J.R.R. Tolkien", "Story", "https://images-na.ssl-images-amazon.com/images/I/91b0C2YNSrL.jpg"))
            bookList.add(Book("Rich Dad Poor Dad", "Robert Kiyosaki", "General", "https://images-na.ssl-images-amazon.com/images/I/81bsw6fnUiL.jpg"))
            bookList.add(Book("Think and Grow Rich", "Napoleon Hill", "General", "https://images-na.ssl-images-amazon.com/images/I/71UypkUjStL.jpg"))
            bookList.add(Book("The Psychology of Money", "Morgan Housel", "General", "https://images-na.ssl-images-amazon.com/images/I/71g2ednj0JL.jpg"))
            bookList.add(Book("1984", "George Orwell", "Story", "https://images-na.ssl-images-amazon.com/images/I/71kxa1-0mfL.jpg"))
            bookList.add(Book("The Diary of a Young Girl", "Anne Frank", "Biography", "https://images-na.ssl-images-amazon.com/images/I/71N2HZwRo3L.jpg"))
            bookList.add(Book("Sapiens", "Yuval Noah Harari", "History", "https://images-na.ssl-images-amazon.com/images/I/713jIoMO3UL.jpg"))
            bookList.add(Book("The Power of Habit", "Charles Duhigg", "General", "https://images-na.ssl-images-amazon.com/images/I/71ONWRzXuGL.jpg"))
            bookList.add(Book("Deep Work", "Cal Newport", "General", "https://images-na.ssl-images-amazon.com/images/I/71QKQ9mwV7L.jpg"))
            bookList.add(Book("The Monk Who Sold His Ferrari", "Robin Sharma", "Story", "https://images-na.ssl-images-amazon.com/images/I/71zytzrg6lL.jpg"))
            bookList.add(Book("To Kill a Mockingbird", "Harper Lee", "Story", "https://images-na.ssl-images-amazon.com/images/I/81Otwki3ixL.jpg"))
            bookList.add(Book("Pride and Prejudice", "Jane Austen", "Story", "https://images-na.ssl-images-amazon.com/images/I/81WcnNQ-TBL.jpg"))
            bookList.add(Book("The Great Gatsby", "F. Scott Fitzgerald", "Story", "https://images-na.ssl-images-amazon.com/images/I/81af+MCATTL.jpg"))
            bookList.add(Book("The Catcher in the Rye", "J.D. Salinger", "Story", "https://images-na.ssl-images-amazon.com/images/I/71KilybDOoL.jpg"))
            bookList.add(Book("The Intelligent Investor", "Benjamin Graham", "General", "https://images-na.ssl-images-amazon.com/images/I/919mmNCTaaL.jpg"))
            bookList.add(Book("Steve Jobs", "Walter Isaacson", "Biography", "https://images-na.ssl-images-amazon.com/images/I/81VStYnDGrL.jpg"))
            bookList.add(Book("Long Walk to Freedom", "Nelson Mandela", "Biography", "https://images-na.ssl-images-amazon.com/images/I/91VokXkn8hL.jpg"))
            bookList.add(Book("The Theory of Everything", "Stephen Hawking", "Science", "https://images-na.ssl-images-amazon.com/images/I/81k6PjK4K8L.jpg"))
            bookList.add(Book("Cosmos", "Carl Sagan", "Science", "https://images-na.ssl-images-amazon.com/images/I/91Q5dCjc2KL.jpg"))
            bookList.add(Book("Brief Answers to the Big Questions", "Stephen Hawking", "Science", "https://images-na.ssl-images-amazon.com/images/I/81mCe+uclxL.jpg"))
            bookList.add(Book("India After Gandhi", "Ramachandra Guha", "History", "https://images-na.ssl-images-amazon.com/images/I/81N7FmJhbhL.jpg"))
            bookList.add(Book("Guns, Germs, and Steel", "Jared Diamond", "History", "https://images-na.ssl-images-amazon.com/images/I/81HqVRRwp3L.jpg"))
            bookList.add(Book("The Art of War", "Sun Tzu", "History", "https://images-na.ssl-images-amazon.com/images/I/71MIZzB8hQL.jpg"))
            bookList.add(Book("The Subtle Art of Not Giving a F*ck", "Mark Manson", "General", "https://images-na.ssl-images-amazon.com/images/I/71QKQ9mwV7L.jpg"))
            bookList.add(Book("Can't Hurt Me", "David Goggins", "Biography", "https://images-na.ssl-images-amazon.com/images/I/81gTRv2HXrL.jpg"))
            bookList.add(Book("The 5 AM Club", "Robin Sharma", "General", "https://images-na.ssl-images-amazon.com/images/I/71zytzrg6lL.jpg"))
            bookList.add(Book("Do Epic Shit", "Ankur Warikoo", "General", "https://images-na.ssl-images-amazon.com/images/I/71m-MxdJ2WL.jpg"))
            bookList.add(Book("You Can Win", "Shiv Khera", "General", "https://images-na.ssl-images-amazon.com/images/I/81NIlii0SPL.jpg"))
            bookList.add(Book("Train to Pakistan", "Khushwant Singh", "Story", "https://images-na.ssl-images-amazon.com/images/I/81eB+7+CkUL.jpg"))

            BookStorage.saveBooks(this, bookList)
        }

        adapter = BookAdapter(
            mutableListOf(),
            onDelete = { book ->
                bookList.remove(book)
                BookStorage.saveBooks(this, bookList)
                updateDashboard()
                applyFilter()
                Snackbar.make(recyclerView, "${book.title} deleted", Snackbar.LENGTH_SHORT).show()
            },
            onItemClick = { book, _ ->
                val actualIndex = bookList.indexOf(book)
                if (actualIndex != -1) {
                    val intent = Intent(this, BookDetailsActivity::class.java)
                    intent.putExtra("title", book.title)
                    intent.putExtra("author", book.author)
                    intent.putExtra("category", book.category)
                    intent.putExtra("imageUrl", book.imageUrl)
                    intent.putExtra("description", book.description)
                    intent.putExtra("notes", book.notes)
                    intent.putExtra("isFavorite", book.isFavorite)
                    intent.putExtra("position", actualIndex)
                    startActivityForResult(intent, 3)
                }
            },
            onFavoriteToggle = { book ->
                val index = bookList.indexOf(book)
                if (index != -1) {
                    bookList[index].isFavorite = !bookList[index].isFavorite
                    BookStorage.saveBooks(this, bookList)
                    updateDashboard()
                    applyFilter()
                }
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        setupSortSpinner()
        updateDashboard()
        applyFilter()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = true

            override fun onQueryTextChange(newText: String?): Boolean {
                currentQuery = newText.orEmpty()
                applyFilter()
                return true
            }
        })

        favoriteFilterBtn.setOnClickListener {
            showFavoritesOnly = !showFavoritesOnly
            favoriteFilterBtn.text = if (showFavoritesOnly) "Show All" else "Show Favorites"
            applyFilter()
        }

        findViewById<FloatingActionButton>(R.id.addBookBtn).setOnClickListener {
            startActivityForResult(Intent(this, AddBookActivity::class.java), 1)
        }
    }

    private fun setupSortSpinner() {
        val options = listOf("None", "Title A-Z", "Title Z-A", "Category", "Favorites First")

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            options
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        sortSpinner.adapter = spinnerAdapter
        sortSpinner.setSelection(0)

        sortSpinner.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: android.widget.AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                currentSort = options[position]
                applyFilter()
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>) {}
        }
    }

    private fun updateDashboard() {
        totalBooksText.text = bookList.size.toString()
        favoriteBooksText.text = bookList.count { it.isFavorite }.toString()
        categoriesText.text = bookList.map { it.category }.distinct().size.toString()
    }

    private fun applyFilter() {
        var filtered = if (currentQuery.isBlank()) {
            bookList
        } else {
            bookList.filter { book ->
                book.title.contains(currentQuery, ignoreCase = true) ||
                        book.author.contains(currentQuery, ignoreCase = true) ||
                        book.category.contains(currentQuery, ignoreCase = true)
            }
        }

        if (showFavoritesOnly) {
            filtered = filtered.filter { it.isFavorite }
        }

        filtered = when (currentSort) {
            "Title A-Z" -> filtered.sortedBy { it.title.lowercase() }
            "Title Z-A" -> filtered.sortedByDescending { it.title.lowercase() }
            "Category" -> filtered.sortedBy { it.category.lowercase() }
            "Favorites First" -> filtered.sortedWith(
                compareByDescending<Book> { it.isFavorite }.thenBy { it.title.lowercase() }
            )
            else -> filtered
        }

        adapter.updateList(filtered)
        emptyText.visibility = if (filtered.isEmpty()) View.VISIBLE else View.GONE
        updateDashboard()
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 3) {
            bookList = BookStorage.loadBooks(this)
            updateDashboard()
            applyFilter()
            return
        }

        if (resultCode != RESULT_OK || data == null) return

        val title = data.getStringExtra("title").orEmpty()
        val author = data.getStringExtra("author").orEmpty()
        val category = data.getStringExtra("category").orEmpty()
        val imageUrl = data.getStringExtra("imageUrl").orEmpty()
        val description = data.getStringExtra("description").orEmpty()
        val notes = data.getStringExtra("notes").orEmpty()

        if (title.isBlank() || author.isBlank()) return

        when (requestCode) {
            1 -> {
                bookList.add(Book(title, author, category, imageUrl, description, notes))
                BookStorage.saveBooks(this, bookList)
                updateDashboard()
                applyFilter()
                Snackbar.make(recyclerView, "$title added", Snackbar.LENGTH_SHORT).show()
            }

            2 -> {
                val position = data.getIntExtra("position", -1)
                if (position in bookList.indices) {
                    bookList[position] = Book(
                        title = title,
                        author = author,
                        category = category,
                        imageUrl = imageUrl.ifBlank { bookList[position].imageUrl },
                        description = description,
                        notes = notes,
                        isFavorite = bookList[position].isFavorite
                    )
                    BookStorage.saveBooks(this, bookList)
                    updateDashboard()
                    applyFilter()
                    Snackbar.make(recyclerView, "$title updated", Snackbar.LENGTH_SHORT).show()
                }
            }
        }
    }
}