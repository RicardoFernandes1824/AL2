package org.example;

import org.example.Model.Book;
import org.example.Model.Category;
import org.example.Model.Library;

import java.util.Scanner;

/**
 * Classe Main - Ponto de entrada da aplicação.
 * 
 * Implementa um menu interactivo que permite executar três cenários de teste:
 * 1. Caso Simples - Estrutura mínima com 2-3 livros
 * 2. Caso Médio - Estrutura mais complexa com 8 livros e comparação de desempenho
 * 3. Caso Complexo - Testes de validação e tratamento de erros
 */
public class Main {
    
    /**
     * Método principal que inicia a aplicação.
     * 
     * Apresenta um menu interactivo que permite ao utilizador escolher entre
     * diferentes cenários de teste ou sair da aplicação.
     * 
     * @param args Argumentos de linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        // Loop do menu - continua até o utilizador escolher sair (opção 0)
        do {
            System.out.println("\nEscolha um cenário de teste:");
            System.out.println("1 - Caso simples");
            System.out.println("2 - Caso médio");
            System.out.println("3 - Caso complexo");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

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
                    System.out.println("Encerrando programa...");
                    option = 0;  // Sair do loop
                    break;
                default:
                    System.out.println("Opção inválida. Por favor tente novamente.");
            }

        } while (option != 0);

        scanner.close();
    }

    /**
     * Executa o cenário de teste SIMPLES.
     * 
     * Demonstra:
     * - Criação de uma biblioteca com uma categoria e subcategoria
     * - Adição de 2 livros
     * - Pesquisa recursiva de um livro
     * - Contagem recursiva de livros
     */
    public static void runSimpleCase() {
        System.out.println("\n--- CASO SIMPLES ---");

        // Criar biblioteca
        Library library = new Library("Biblioteca");

        // Criar categorias e estabelecer hierarquia
        Category programming = new Category("Programação");
        Category java = new Category("Java");

        programming.addSubcategory(java);
        library.addCategory(programming);

        // Criar e adicionar livros
        Book b1 = new Book("001", "Java Básico", "Autor A", 2000);
        Book b2 = new Book("002", "Conceitos OOP", "Autor B", 2005);

        library.addBook(b1, programming);
        library.addBook(b2, java);

        // Pesquisar um livro pelo título
        Book found = programming.findBookByTitle("Java Básico");
        System.out.println("Livro encontrado: " + (found != null ? found.getTitle() : "Livro não encontrado"));

        // Contar total de livros na categoria
        System.out.println("Total de livros na categoria Programação: " + programming.countBooks());
    }

    /**
     * Executa o cenário de teste MÉDIO.
     * 
     * Demonstra:
     * - Criação de uma biblioteca com múltiplas categorias e subcategorias
     * - Adição de 8 livros distribuídos
     * - Ordenação de livros por título
     * - Pesquisa com rastreamento de caminho
     * - Comparação de desempenho: abordagem recursiva vs iterativa
     */
    public static void runMediumCase() {
        System.out.println("\n--- CASO MÉDIO ---");

        // Criar biblioteca
        Library library = new Library("Biblioteca");

        // Criar categorias principais
        Category programming = new Category("Programação");
        Category java = new Category("Java");
        Category python = new Category("Python");
        Category databases = new Category("Bases de Dados");

        Category fiction = new Category("Ficção");
        Category action = new Category("Acção");

        // Estabelecer hierarquia
        programming.addSubcategory(java);
        programming.addSubcategory(python);
        programming.addSubcategory(databases);

        fiction.addSubcategory(action);

        library.addCategory(programming);
        library.addCategory(fiction);

        // Adicionar 8 livros distribuídos pelas categorias
        library.addBook(new Book("001", "Java Básico", "Autor A", 2000), java);
        library.addBook(new Book("002", "Java Avançado", "Autor B", 2005), java);
        library.addBook(new Book("003", "Introdução a Python", "Autor C", 2010), python);
        library.addBook(new Book("004", "Python Avançado", "Autor D", 2015), python);
        library.addBook(new Book("005", "SQL Básico", "Autor E", 2012), databases);
        library.addBook(new Book("006", "SQL Avançado", "Autor F", 2018), databases);
        library.addBook(new Book("007", "História de Acção", "Autor G", 2001), action);
        library.addBook(new Book("008", "Outro Livro de Acção", "Autor H", 2003), action);

        // Ordenar livros da categoria Java por título
        java.sortBooksByTitle();
        System.out.println("\nLivros Java ordenados por título:");
        java.listBooks();

        // Pesquisa padrão recursiva (retorna apenas o livro)
        Book found = programming.findBookByTitle("SQL Básico");
        System.out.println("\nResultado da pesquisa (simples): " +
                (found != null ? found.getTitle() : "Não encontrado"));

        // Pesquisa recursiva com rastreamento completo do caminho
        String path = programming.findBookWithPath("SQL Básico", "");
        System.out.println("Resultado da pesquisa (com caminho): " +
                (path != null ? path : "Não encontrado"));

        // Contar livros por categoria
        System.out.println("\n--- Contagem de livros por categoria ---");
        System.out.println("Programação: " + programming.countBooks());
        System.out.println("Java: " + java.countBooks());
        System.out.println("Python: " + python.countBooks());
        System.out.println("Bases de Dados: " + databases.countBooks());

        // COMPARAÇÃO RECURSIVA vs ITERATIVA COM MEDIÇÃO DE DESEMPENHO
        System.out.println("\n--- COMPARAÇÃO RECURSIVA vs ITERATIVA (Desempenho) ---");
        
        // Medir abordagem recursiva
        long startRecursive = System.nanoTime();
        int recursiveResult = programming.countBooks();
        long endRecursive = System.nanoTime();
        long recursiveTime = endRecursive - startRecursive;
        
        // Medir abordagem iterativa
        long startIterative = System.nanoTime();
        int iterativeResult = programming.countBooksIterative();
        long endIterative = System.nanoTime();
        long iterativeTime = endIterative - startIterative;
        
        // Exibir resultados da comparação
        System.out.println("Resultado recursivo: " + recursiveResult + " (Tempo: " + recursiveTime + " ns)");
        System.out.println("Resultado iterativo: " + iterativeResult + " (Tempo: " + iterativeTime + " ns)");
        System.out.println("Resultados coincidem: " + (recursiveResult == iterativeResult));
        System.out.println("Diferença: " + Math.abs(recursiveTime - iterativeTime) + " ns");
        System.out.println("Método mais rápido: " + (recursiveTime < iterativeTime ? "RECURSIVO" : "ITERATIVO"));
    }

    /**
     * Executa o cenário de teste COMPLEXO.
     * 
     * Demonstra tratamento de casos extremos e validação:
     * - Tentativa de adicionar livro com ISBN duplicado
     * - Contagem de livros numa categoria vazia
     * - Tentativa de criar livro com ano inválido (negativo)
     * 
     * Verifica se todas as validações funcionam correctamente.
     */
    public static void runComplexCase() {
        System.out.println("\n--- CASO COMPLEXO ---");

        // Criar biblioteca e categoria
        Library library = new Library("Biblioteca");

        Category programming = new Category("Programação");
        library.addCategory(programming);

        // Teste 1: Tentar adicionar livro com ISBN duplicado
        try {
            Book b1 = new Book("001", "Java Básico", "A", 2000);
            Book b2 = new Book("001", "Livro Duplicado", "B", 2005);

            library.addBook(b1, programming);
            library.addBook(b2, programming); // ISBN DUPLICADO - deve lançar excepção

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste 2: Contar livros numa categoria vazia
        Category empty = new Category("Vazia");
        System.out.println("Contagem de livros na categoria Vazia: " + empty.countBooks());

        // Teste 3: Tentar criar livro com ano inválido
        try {
            Book invalid = new Book("003", "Livro Mau", "X", -10);
        } catch (Exception e) {
            System.out.println("Erro ao criar livro: " + e.getMessage());
        }
    }
}
