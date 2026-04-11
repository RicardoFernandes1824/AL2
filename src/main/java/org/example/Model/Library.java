package org.example.Model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * Classe que representa a biblioteca.
 * 
 * Gere um conjunto de categorias e controla a unicidade dos livros através de ISBN.
 * Utiliza HashSet para garantir que não existem livros com ISBN duplicados.
 */
public class Library {
    private String name;                        // Nome da biblioteca
    private ArrayList<Category> categories;     // Lista de categorias principais
    private HashSet<String> isbns;              // Conjunto de ISBNs para validar duplicados

    /**
     * Construtor que cria uma nova biblioteca.
     * @param name Nome da biblioteca
     */
    public Library(String name) {
        this.name = name;
        categories = new ArrayList<>();
        isbns = new HashSet<>();
    }

    /**
     * Retorna o nome da biblioteca.
     * @return Nome da biblioteca
     */
    public String getName() {
        return this.name;
    }

    /**
     * Adiciona uma categoria à biblioteca.
     * Verifica se a categoria já existe antes de adicionar.
     * 
     * @param category Categoria a adicionar
     * @throws IllegalArgumentException Se categoria já existe
     */
    public void addCategory(Category category) {
        for (Category c : categories) {
            if (c.getName().equalsIgnoreCase(category.getName())) {
                throw new IllegalArgumentException("Categoria já existe.");
            }
        }
        categories.add(category);
    }

    /**
     * Adiciona um livro a uma categoria existente.
     * 
     * Verifica:
     * - Se o livro não é nulo
     * - Se a categoria não é nula
     * - Se o ISBN já não existe (garante unicidade)
     * 
     * @param book Livro a adicionar
     * @param category Categoria onde adicionar o livro
     * @throws IllegalArgumentException Se livro, categoria forem nulos ou ISBN duplicado
     */
    public void addBook(Book book, Category category) {
        if (book == null) {
            throw new IllegalArgumentException("O livro não pode ser nulo.");
        }

        if (category == null) {
            throw new IllegalArgumentException("A categoria não pode ser nula.");
        }

        // Verificar se ISBN já existe (prevenir duplicados)
        if (isbns.contains(book.getIsbn())) {
            throw new IllegalArgumentException("Um livro com este ISBN já existe.");
        }

        // Adicionar ISBN ao conjunto e livro à categoria
        isbns.add(book.getIsbn());
        category.addBook(book);
    }
}
