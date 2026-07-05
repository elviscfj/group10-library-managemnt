package com.group10;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

/**
 * Simple in-memory store for books. Seeded with a couple of sample records.
 */
@Repository
public class BookRepository {

    private final ConcurrentHashMap<Long, Book> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public BookRepository() {
        save(new Book(null, "Clean Code", "Robert C. Martin", true));
        save(new Book(null, "The Pragmatic Programmer", "Hunt & Thomas", false));
    }

    public List<Book> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public Book save(Book book) {
        if (book.getId() == null) {
            book.setId(sequence.incrementAndGet());
        }
        store.put(book.getId(), book);
        return book;
    }

    public List<Book> search(String query) {
        String needle = query.toLowerCase();
        List<Book> results = new ArrayList<>();
        for (Book book : store.values()) {
            if (book.getTitle().toLowerCase().contains(needle)
                    || book.getAuthor().toLowerCase().contains(needle)) {
                results.add(book);
            }
        }
        return results;
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }
}
