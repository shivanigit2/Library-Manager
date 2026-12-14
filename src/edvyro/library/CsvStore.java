package edvyro.library;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/** Reads and writes library-records CSV files. Titles in these files contain no commas. */
public final class CsvStore {
    public static final String HEADER = "book_id,title,author,category,year,status,borrower_id,due_date";

    private CsvStore() {
    }

    /**
     * Load books. Never throws for bad data:
     *  - missing file: no books, one warning "File not found: <path>"
     *  - empty file or header only: no books, no warnings
     *  - blank lines: skipped quietly
     *  - a bad row (wrong number of columns, bad year, unknown status, bad date, borrowed without borrower or date):
     *    skipped, with a warning "Line N: <reason>" (N counts from 1, the header is line 1)
     *  - a duplicate book ID: keep the first, warn about the later one
     */
    public static LoadResult load(Path file) {
        List<Book> books = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        // TODO: if (!Files.exists(file)) ...
        // TODO: List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);  (catch IOException -> warning)
        // TODO: for each line after the header: line.split(",", -1)  (the -1 keeps empty trailing columns)
        //       then parse with parseRow(...) inside try/catch (IllegalArgumentException, DateTimeParseException)
        return new LoadResult(books, warnings);
    }

    /** Turn 8 columns into a Book or throw IllegalArgumentException / DateTimeParseException with a short reason. */
    static Book parseRow(String[] c) {
        // TODO: check c.length == 8; year with Integer.parseInt; Status.fromFile(c[5]);
        //       for BORROWED: borrower and due date (LocalDate.parse) are required; for AVAILABLE they must be empty
        throw new UnsupportedOperationException("TODO: parseRow");
    }

    /** Write the header and one line per book. Write to a temporary file first, then move it into place,
     *  so a crash halfway never leaves a half-written file. */
    public static void save(Path file, Collection<Book> books) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        // TODO: one line per book: id,title,author,category,year,status,borrower (or empty),due date (or empty)
        Path tmp = file.resolveSibling(file.getFileName() + ".tmp");
        Files.write(tmp, lines, StandardCharsets.UTF_8);
        Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING);
    }
}
