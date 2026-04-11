package org.example.Model;

/**
 * Classe que representa um livro na biblioteca.
 * 
 * Cada livro possui um identificador único (ISBN), título, autor e ano de publicação.
 * A classe valida os dados inseridos para garantir integridade dos dados.
 */
public class Book {
    private String isbn;      // Identificador único do livro
    private String title;      // Título do livro
    private String author;     // Autor do livro
    private int year;          // Ano de publicação do livro

    /**
     * Construtor que cria um novo livro com validação de dados.
     * 
     * @param isbn Identificador único do livro (não pode ser nulo ou vazio)
     * @param title Título do livro
     * @param author Autor do livro
     * @param year Ano de publicação (deve ser positivo)
     */
    public Book(String isbn, String title, String author, int year) {
        setIsbn(isbn);
        setTitle(title);
        setAuthor(author);
        setYear(year);
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getYear() {
        return this.year;
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be null or empty.");
        }
        this.isbn = isbn;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        } else {
            throw new IllegalArgumentException ("The year cannot be a negative value");
        }
    }
}
