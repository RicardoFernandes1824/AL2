package org.example.Model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Library {
    private String name;
    private ArrayList<Category> categories;
    private HashSet<String> isbns;

    public Library(String name) {
        this.name = name;
        categories = new ArrayList<>();
        isbns = new HashSet<>();
    }

    public String getName() {
        return this.name;
    }

    public void addCategory(Category category) {
        for (Category c : categories) {
            if (c.getName().equalsIgnoreCase(category.getName())) {
                throw new IllegalArgumentException("Category already exists.");
            }
        }
        categories.add(category);
    }

    public void addBook(Book book, Category category) {
        if (book == null) {
            throw new IllegalArgumentException("The book cannot be null.");
        }

        if (category == null) {
            throw new IllegalArgumentException("The category cannot be null.");
        }

        if (isbns.contains(book.getIsbn())) {
            throw new IllegalArgumentException("A book with this ISBN already exists.");
        }

        isbns.add(book.getIsbn());
        category.addBook(book);
    }
}
