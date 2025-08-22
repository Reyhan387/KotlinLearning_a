data class Book(val title: String, val author: String, val price: Double)

class Library {
    private val books = mutableListOf<Book>()

    fun addBook(book: Book) {
        books.add(book)
    }

    fun showBooks() {
        println("Library Books:")
        for (book in books) {
            println("${book.title} by ${book.author}, Price: ₹${book.price}")
        }
    }
}

fun main() {
    val library = Library()
    library.addBook(Book("Clean Code", "Robert C. Martin", 550.0))
    library.addBook(Book("Kotlin in Action", "Dmitry Jemerov", 650.0))
    library.addBook(Book("Effective Java", "Joshua Bloch", 700.0))

    library.showBooks()
}
