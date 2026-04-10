package org.example;

import org.example.Model.Book;
import org.example.Model.Category;
import org.example.Model.Library;

import java.util.Scanner;


public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\nChoose a test scenario:");
            System.out.println("1 - Simple case");
            System.out.println("2 - Medium case");
            System.out.println("3 - Complex case");
            System.out.println("4 - Exit");
            System.out.print("Option: ");

            option = scanner.nextInt();

            switch (option) {
                case 1:
                    runSimpleCase();
                    break;
                case 2:
                    runMediumCase();
                    break;
                case 3:
                    runComplexCase();
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }

        } while (option != 0);

        scanner.close();
    }

    public static void runSimpleCase() {
        System.out.println("\n--- SIMPLE CASE ---");

        Library library = new Library("Library");

        Category programming = new Category("Programming");
        Category java = new Category("Java");

        programming.addSubcategory(java);
        library.addCategory(programming);

        Book b1 = new Book("001", "Java Basics", "Author A", 2000);
        Book b2 = new Book("002", "OOP Concepts", "Author B", 2005);

        library.addBook(b1, programming);
        library.addBook(b2, java);

        Book found = programming.findBookByTitle("Java Basics");
        System.out.println("Founded Book: " + (found != null ? found.getTitle() : "Book not found"));

        System.out.println("Total Books within the Category Programming: " + programming.countBooks());
    }

    public static void runMediumCase() {
        System.out.println("\n--- MEDIUM CASE ---");

        Library library = new Library("Library");

        Category programming = new Category("Programming");
        Category java = new Category("Java");
        Category python = new Category("Python");
        Category databases = new Category("Databases");

        Category fiction = new Category("Fiction");
        Category action = new Category("Action");

        programming.addSubcategory(java);
        programming.addSubcategory(python);
        programming.addSubcategory(databases);

        fiction.addSubcategory(action);

        library.addCategory(programming);
        library.addCategory(fiction);

        library.addBook(new Book("001", "Java Basics", "Author A", 2000), java);
        library.addBook(new Book("002", "Advanced Java", "Author B", 2005), java);
        library.addBook(new Book("003", "Python Intro", "Author C", 2010), python);
        library.addBook(new Book("004", "Python Advanced", "Author D", 2015), python);
        library.addBook(new Book("005", "SQL Basics", "Author E", 2012), databases);
        library.addBook(new Book("006", "Advanced SQL", "Author F", 2018), databases);
        library.addBook(new Book("007", "Action Story", "Author G", 2001), action);
        library.addBook(new Book("008", "Another Action Book", "Author H", 2003), action);

        // Sort books in Java category
        java.sortBooksByTitle();
        System.out.println("\nSorted Java books:");
        java.listBooks();

        //  Standard recursive search (returns only the book)
        Book found = programming.findBookByTitle("SQL Basics");
        System.out.println("\nSearch result (simple): " +
                (found != null ? found.getTitle() : "Not found"));

        //  Recursive search with full path
        String path = programming.findBookWithPath("SQL Basics", "");
        System.out.println("Search result (with path): " +
                (path != null ? path : "Not found"));

        //  Book count per category
        System.out.println("\n--- Book count by category ---");
        System.out.println("Programming: " + programming.countBooks());
        System.out.println("Java: " + java.countBooks());
        System.out.println("Python: " + python.countBooks());
        System.out.println("Databases: " + databases.countBooks());
    }

    public static void runComplexCase() {
        System.out.println("\n--- COMPLEX CASE ---");

        Library library = new Library("Library");

        Category programming = new Category("Programming");
        library.addCategory(programming);

        try {
            Book b1 = new Book("001", "Java Basics", "A", 2000);
            Book b2 = new Book("001", "Duplicate Book", "B", 2005);

            library.addBook(b1, programming);
            library.addBook(b2, programming); // DUPLICATE ISBN

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // EMPTY CATEGORY
        Category empty = new Category("Empty");
        System.out.println("Category Empty Book count: " + empty.countBooks());

        // INVALID YEAR
        try {
            Book invalid = new Book("003", "Bad Book", "X", -10);
        } catch (Exception e) {
            System.out.println("Invalid book error: " + e.getMessage());
        }
    }

}
