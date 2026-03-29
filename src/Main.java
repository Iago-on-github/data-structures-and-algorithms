import java.util.Map;

class Book {
    int id;
    String title;
    String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                '}';
    }
}

class Main {
    public static void main(String[] args) {

        Map<Integer, Book> library = Map.of(
                4, new Book(4, "book_4", "author_4"),
                5, new Book(5, "book_5", "author_5"),
                3, new Book(3, "book_3", "author_3"),
                1, new Book(1, "book_1", "author_1"),
                2, new Book(2, "book_2", "author_2")
        );

        int id = 10;

        Book b = library.get(id);

        if (b != null) System.out.println(b);
        else System.out.println("sorry, no books found with id: " + id);
    }
}
