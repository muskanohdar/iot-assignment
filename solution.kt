
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    var isIssued: Boolean,
    val genre: String?
)
fun searchBook(books: List<Book>, id: Int): Book? {
    return books.find {
        it.id == id
    }
}
fun issueBook(books: MutableList<Book>, id: Int) {
    val book = searchBook(books, id)

    if (book == null) {
        println("Book not found!")
    } else if (book.isIssued) {
        println("Book is already issued!")
    } else {
        book.isIssued = true
        println("${book.title} has been issued.")
    }
}
fun returnBook(books: MutableList<Book>, id: Int) {
    val book = searchBook(books, id)

    if (book == null) {
        println("Book not found!")
    } else if (!book.isIssued) {
        println("Book is already available!")
    } else {
        book.isIssued = false
        println("${book.title} has been returned.")
    }
}

fun showBooks(books: List<Book>) {
    println("\nAll Books:")
    for (book in books) {

        val status = if (book.isIssued) "Issued"
        else "Available"

        val genreName = book.genre ?: "General"
        println("${book.title} - $status ($genreName)")
    }
}

fun showAvailableBooks(books: List<Book>) {
    println("\nAvailable Books:")

    val availableBooks = books.filter {
        !it.isIssued
    }

    for (book in availableBooks) {
        println(book.title)
    }
}

fun countIssuedBooks(books: List<Book>): Int {
    return books.count {
        it.isIssued
    }
}

fun showTitles(books: List<Book>) {

    val titles = books.map {
        it.title
    }

    println("\nAll Titles:")
    println(titles)
}

fun showIssuedBooks(books: List<Book>) {
    println("\nIssued Books:")

    val issuedBooks = books.filter {
        it.isIssued
    }

    for (book in issuedBooks) {
        println(book.title)
    }
}

fun main() {

    println("Enter the number of books:")
    val n = readln().toInt()

    val books = mutableListOf<Book>()

    repeat(n) {

        println("\nEnter Book ID:")
        val id = readln().toInt()

        println("Enter Book Title:")
        val title = readln()

        println("Enter Author Name:")
        val author = readln()

        println("Is Book Issued? (true/false)")
        val isIssued = readln().toBoolean()

        println("Enter Genre (or null):")
        val genreInput = readln()

        val genre = if (genreInput == "null") null
        else genreInput

        books.add(
            Book(id, title, author, isIssued, genre)
        )
    }

    var running = true

    while (running) {

        println("\n     SMART LIBRARY MENU      ")
        println("ISSUE id")
        println("RETURN id")
        println("SHOW")
        println("ISSUED")
        println("AVAILABLE")
        println("COUNT")
        println("TITLES")
        println("EXIT")

        println("\n Enter Command:")

        val command = readln().uppercase()
        when (command) {

            "ISSUE" -> {
                println("Enter Book ID:")
                val id = readln().toInt()

                issueBook(books, id)
            }

            "RETURN" -> {
                println("Enter Book ID:")
                val id = readln().toInt()
                returnBook(books, id)
            }
            "SHOW" -> {
                showBooks(books)
            }
            "ISSUED" -> { showIssuedBooks(books)
            }
            "AVAILABLE" -> {  showAvailableBooks(books)
            }
            "COUNT" -> {
                println("Total Issued Books: ${countIssuedBooks(books)}")

            }

            "TITLES" -> { showTitles(books)
            }

            "EXIT" -> {
                println("Exiting Library System...")
                running = false
            }

            else -> { println("INVALID COMMAND!")
            }
        }
    }
}
