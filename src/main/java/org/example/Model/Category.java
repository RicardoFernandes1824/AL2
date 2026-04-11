package org.example.Model;

import java.util.*;

/**
 * Classe que representa uma categoria de livros.
 * 
 * Uma categoria pode conter livros e subcategorias, formando uma estrutura hierárquica.
 * Implementa operações recursivas como pesquisa e contagem de livros.
 */
public class Category {
    private String name;                              // Nome da categoria
    private ArrayList<Book> books;                    // Lista de livros nesta categoria
    private ArrayList<Category> subcategories;        // Lista de subcategorias

    /**
     * Construtor que cria uma nova categoria.
     * @param name Nome da categoria
     */
    public Category(String name) {
        this.name = name;
        books = new ArrayList<>();
        subcategories = new ArrayList<>();
    }

    /**
     * Retorna o nome da categoria.
     * @return Nome da categoria
     */
    public String getName() {
        return this.name;
    }

    /**
     * Retorna a lista de livros nesta categoria.
     * @return ArrayList com os livros
     */
    public ArrayList<Book> getBooks() {
        return books;
    }

    /**
     * Retorna a lista de subcategorias.
     * @return ArrayList com as subcategorias
     */
    public ArrayList<Category> getSubcategories() {
        return subcategories;
    }

    /**
     * Adiciona um livro à categoria.
     * @param book Livro a adicionar
     * @throws IllegalArgumentException Se livro for nulo
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Não é possível adicionar livro: nenhum livro foi fornecido.");
        }
        books.add(book);
    }

    /**
     * Adiciona uma subcategoria a esta categoria.
     * @param subcategory Subcategoria a adicionar
     */
    public void addSubcategory(Category subcategory) {
        subcategories.add(subcategory);
    }

    /**
     * Pesquisa recursiva por um livro pelo título.
     * 
     * Primeiro procura na categoria actual, depois recursivamente nas subcategorias.
     * 
     * @param title Título do livro a procurar
     * @return O livro encontrado, ou null se não existir
     */
    public Book findBookByTitle(String title) {
        // 1. Pesquisar nos livros da categoria actual
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book; // Livro encontrado
            }
        }

        // 2. Pesquisar recursivamente nas subcategorias
        for (Category subcategory : subcategories) {
            Book result = subcategory.findBookByTitle(title);
            if (result != null) {
                return result; // Livro encontrado numa subcategoria
            }
        }

        // 3. Livro não encontrado
        return null;
    }

    /**
     * Conta recursivamente o total de livros nesta categoria e subcategorias.
     * 
     * @return Total de livros
     */
    public int countBooks() {
        int total = books.size();

        // Adicionar livros das subcategorias recursivamente
        for (Category subcategory : subcategories) {
            total += subcategory.countBooks();
        }

        return total;
    }

    /**
     * Conta iterativamente o total de livros usando uma Stack.
     * 
     * Esta é uma abordagem alternativa à recursão para fins de comparação.
     * 
     * @return Total de livros
     */
    public int countBooksIterative() {
        int total = 0;
        Stack<Category> stack = new Stack<>();
        stack.push(this);

        while (!stack.isEmpty()) {
            Category current = stack.pop();
            total += current.getBooks().size();

            // Adicionar subcategorias à stack
            for (Category sub : current.getSubcategories()) {
                stack.push(sub);
            }
        }

        return total;
    }

    /**
     * Ordena os livros desta categoria por título usando Comparator.
     */
    public void sortBooksByTitle() {
        Collections.sort(books, Comparator.comparing(Book::getTitle));
    }

    /**
     * Lista todos os livros desta categoria (apenas títulos).
     */
    public void listBooks() {
        for (Book b : books) {
            System.out.println(b.getTitle());
        }
    }

    /**
     * Pesquisa recursiva por um livro e retorna o caminho completo até ele.
     * 
     * @param title Título do livro a procurar
     * @param path Caminho acumulado até agora
     * @return String com o caminho completo (ex: "Programação → Bases de Dados → SQL Básico"), ou null
     */
    public String findBookWithPath(String title, String path) {
        // Construir o caminho actual
        String currentPath = path.isEmpty() ? this.name : path + " → " + this.name;

        // 1. Pesquisar nos livros da categoria actual
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                // Livro encontrado, retornar o caminho completo
                return currentPath + " → " + book.getTitle();
            }
        }

        // 2. Pesquisar recursivamente nas subcategorias
        for (Category subcategory : subcategories) {
            String result = subcategory.findBookWithPath(title, currentPath);
            // Se o livro foi encontrado numa subcategoria, retornar o resultado
            if (result != null) {
                return result;
            }
        }

        // 3. Livro não encontrado neste ramo
        return null;
    }
}
