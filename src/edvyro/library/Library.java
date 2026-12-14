package edvyro.library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** The library rules. A HashMap gives fast lookup by book ID; LinkedHashMap keeps the file order. */
public class Library {
    public static final int LOAN_DAYS = 14;

    private final Map<String, Book> books = new LinkedHashMap<>();

    public Library(Collection<Book> initial) {
        for (Book b : initial) {
            books.put(b.getId(), b);
        }
    }

    public List<Book> all() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> find(String id) {
        return Optional.ofNullable(books.get(id));
    }

    /**
     * Rules: the book must exist; it must be available; memberId must look like M014 (M and three digits).
     * The loan lasts LOAN_DAYS from today. Return the updated book.
     */
    public Book borrow(String bookId, String memberId, LocalDate today) {
        // TODO
        throw new UnsupportedOperationException("TODO: borrow");
    }

    /** Rules: the book must exist and must be borrowed. */
    public Book giveBack(String bookId) {
        // TODO
        throw new UnsupportedOperationException("TODO: giveBack");
    }

    /** Books whose title or author contains the text, ignoring upper and lower case. */
    public List<Book> search(String text) {
        // TODO
        throw new UnsupportedOperationException("TODO: search");
    }

    /** Optional extension: borrowed books with a due date before today, earliest first. */
    public List<Book> overdue(LocalDate today) {
        // TODO
        throw new UnsupportedOperationException("TODO: overdue");
    }
}
