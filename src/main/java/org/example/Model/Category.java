package org.example.Model;

import java.util.*;

public class Category {
    private String name;
    private ArrayList<Book> books;
    private ArrayList<Category> subcategories;

    public Category(String name) {
        this.name = name;
        books = new ArrayList<>();
        subcategories = new ArrayList<>();
    }

    public String getName() {
        return this.name;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Category> getSubcategories() {
        return subcategories;
    }

    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Cannot add book: no book was provided.");
        }
        books.add(book);
    }

    public void addSubcategory(Category subcategory) {
        subcategories.add(subcategory);
    }

    public Book findBookByTitle(String title) {

        // 1. Search in the current category's books
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book; // Book found in current category
            }
        }

        // 2. Recursively search in subcategories
        for (Category subcategory : subcategories) {
            Book result = subcategory.findBookByTitle(title);

            if (result != null) {
                return result; // Book found in a subcategory
            }
        }

        // 3. Book not found in this category or any subcategory
        return null;
    }

    public int countBooks() {
        int total = books.size();

        for (Category subcategory : subcategories) {
            total += subcategory.countBooks();
        }

        return total;
    }

    public int countBooksIterative() {
        int total = 0;
        Stack<Category> stack = new Stack<>();
        stack.push(this);

        while (!stack.isEmpty()) {
            Category current = stack.pop();

            total += current.getBooks().size();

            for (Category sub : current.getSubcategories()) {
                stack.push(sub);
            }
        }

        return total;
    }

    public void sortBooksByTitle() {
        Collections.sort(books, Comparator.comparing(Book::getTitle));
    }

    public void listBooks() {

        for (Book b : books) {
            System.out.println(b.getTitle());
        }
    }
}
