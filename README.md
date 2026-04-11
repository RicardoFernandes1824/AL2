# 📚 Sistema de Gestão de Biblioteca

## 📌 Descrição Geral do Projecto

Este projecto, criado por Ricardo Fernandes nº32104, Rui Araújo nº30118 e Gonçalo Martins nº32126, implementa um sistema de gestão de biblioteca em Java, focando na utilização de colecções, recursão e resolução estruturada de problemas.

O sistema modela uma estrutura hierárquica onde as categorias podem conter livros e subcategorias, permitindo traversal recursivo e operações sobre dados aninhados.

---

## 🎯 Objectivos

Os objectivos principais deste projecto são:

- Aplicar colecções Java num cenário prático
- Implementar algoritmos recursivos sobre dados hierárquicos
- Comparar abordagens recursiva e iterativa
- Garantir validação de dados e regras de integridade

---

## 🧱 Arquitetura do Sistema

O sistema é composto por três classes principais:

### 📖 Livro

Representa um livro com os seguintes atributos:

- ISBN (identificador único)
- Título
- Autor
- Ano

#### Responsabilidades:
- Armazenar informações do livro
- Validar dados de entrada (ex: ano deve ser positivo)

---

### 📂 Categoria

Representa uma categoria que pode conter:

- Uma lista de livros
- Uma lista de subcategorias (estrutura recursiva)

#### Responsabilidades:
- Gerir livros e subcategorias
- Realizar operações recursivas
- Fornecer capacidades de ordenação e iteração

---

### 🏛️ Biblioteca

Representa o sistema geral.

#### Responsabilidades:
- Gerir categorias
- Prevenir livros duplicados usando validação ISBN
- Coordenar inserção de livros em categorias

---

## 📦 Colecções Utilizadas

| Colecção | Propósito |
|----------|---------|
| `ArrayList` | Armazenar livros e categorias |
| `HashSet` | Garantir ISBNs únicos |

---

## ⚙️ Técnicas de Colecções

### 🔹 Ordenação
Os livros são ordenados por título utilizando:

`Collections.sort(...)`

---

### 🔹 Iteração
Os livros são percorridos usando um `Iterator`.

---

## 🔁 Funcionalidade Recursiva

### 🔍 1. Pesquisa Recursiva

`findBookByTitle(String title)`

Pesquisa um livro percorrendo recursivamente categorias e subcategorias.

---

### 🔍 2. Pesquisa Recursiva Estendida (Rastreamento de Caminho)

`findBookWithPath(String title, String path)`

#### Descrição:
Este método estende a pesquisa recursiva retornando não apenas o livro, mas também o caminho completo na hierarquia de categorias.

#### Exemplo:
Programação → Bases de Dados → SQL Básico

#### Propósito:
- Demonstra recursão avançada
- Melhora interpretação de resultados
- Mostra o caminho de traversal através da estrutura

---

### 🔢 3. Contagem Recursiva

`countBooks()`

Conta todos os livros numa categoria, incluindo subcategorias.

---

## 🔄 Abordagem Recursiva vs Iterativa

`countBooksIterative()`

### Comparação

| Aspecto | Recursiva | Iterativa |
|--------|-----------|-----------|
| Abordagem | Natural para estruturas hierárquicas | Usa controlo explícito |
| Legibilidade | Elevada | Moderada |
| Mecanismo | Chamadas de função | Traversal baseado em stack |

### Comparação de Desempenho com Medição de Tempo

No **Caso Médio**, ambos os métodos são executados e o seu desempenho é medido:

- **Tempo de Execução**: Usa `System.nanoTime()` para medir nanosegundos
- **Validação de Resultados**: Confirma que ambos os métodos retornam resultados idênticos
- **Métricas de Desempenho**: Calcula e exibe:
  - Tempo de execução da abordagem recursiva (em nanosegundos)
  - Tempo de execução da abordagem iterativa (em nanosegundos)
  - Diferença de tempo entre as abordagens
  - Qual método é mais rápido

#### Exemplo de Output:
```
--- COMPARAÇÃO RECURSIVA vs ITERATIVA (Desempenho) ---
Resultado recursivo: 6 (Tempo: 6600  ns)
Resultado iterativo: 6 (Tempo: 25000 ns)
Resultados coincidem: verdadeiro
Diferença: 18400 ns
Método mais rápido: RECURSIVO
```

### Conclusão

A abordagem recursiva é mais adequada devido à estrutura hierárquica de categorias.  
A abordagem iterativa alcança o mesmo resultado mas requer estruturas de dados adicionais.
Para colecções a abordagem recursiva apresenta ter um desempenho melhor.

---

## ✅ Regras Adicionais Implementadas

### 🔹 Prevenir Livros Duplicados
- ISBNs são armazenados num `HashSet`
- ISBNs duplicados não são permitidos

---

### 🔹 Comparação de Abordagens Recursiva e Iterativa
- Ambos os métodos resolvem o mesmo problema
- Resultados são comparados conceptualmente
- Demonstra compreensão de design de algoritmos

---

## ▶️ Instruções de Execução

1. Abra o projecto no IntelliJ IDEA
2. Certifique-se que `src/main/java` está marcado como **Sources Root**
3. Execute a classe `Main`:

`public static void main(String[] args)`

4. Escolha um cenário do menu

---

## 📊 Fluxo do Programa

O programa utiliza um **loop de menu interactivo** que permite ao utilizador seleccionar diferentes cenários:

```
Escolha um cenário de teste:
1 - Caso simples
2 - Caso médio
3 - Caso complexo
4 - Sair
Opção: [insira aqui]
```

**Fluxo:**
1. O programa exibe o menu
2. O utilizador selecciona uma opção (1, 2, 3 ou 4)
3. Se 1-3: O cenário seleccionado é executado (ver secção Cenários de Teste abaixo para detalhes)
4. Se 4: O programa encerra
5. O loop continua até o utilizador seleccionar opção 4

O programa é executado na consola e requer input de teclado para navegar entre cenários.

---

## 🧪 Cenários de Teste

O sistema inclui uma interface orientada por menu com três cenários:

---

### 🔹 Caso Simples

#### Descrição:
Estrutura mínima demonstrando funcionalidade central.

#### Inclui:
- 1 categoria principal
- 1 subcategoria
- 2 livros

#### Demonstra:
- Adicionar livros
- Pesquisa recursiva
- Contagem recursiva

---

### 🔹 Caso Médio

#### Descrição:
Uma estrutura mais realista e complexa.

#### Inclui:
- Múltiplas categorias e subcategorias
- 8 livros distribuídos por categorias

#### Demonstra:
- Traversal recursivo
- Pesquisa recursiva estendida com rastreamento de caminho
- Ordenação utilizando `Collections.sort()`
- Iteração utilizando `Iterator`
- Contagem de livros em diferentes níveis
- **Comparação de desempenho entre abordagens recursiva e iterativa com métricas de tempo**

---

### 🔹 Caso Complexo

#### Descrição:
Focar em casos extremos e robustez do sistema.

#### Inclui:
- Tentativa de adicionar ISBNs duplicados
- Tratamento de categorias vazias
- Dados inválidos (ex: ano negativo)

#### Demonstra:
- Tratamento de excepções
- Validação de dados
- Estabilidade do sistema

---

## 💡 Considerações de Design

- A estrutura hierárquica apoia naturalmente recursão
- Validação é tratada em diferentes níveis (Livro e Biblioteca)
- Colecções foram seleccionadas com base em eficiência e propósito
- A pesquisa recursiva foi estendida com rastreamento de caminho para melhorar usabilidade

---

## 📌 Conclusão

Este projecto demonstra:

- Uso efectivo de colecções Java
- Resolução de problemas recursivos em estruturas hierárquicas
- Comparação entre diferentes abordagens algorítmicas
- Validação apropriada e tratamento de casos extremos

A solução é modular, escalável e alinhada com os requisitos de atribuição.
