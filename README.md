# 📚 Library Management System

## 📌 Project Overview

This project implements a library management system in Java, focusing on the use of collections, recursion, and structured problem-solving.

The system models a hierarchical structure where categories can contain both books and subcategories, allowing recursive traversal and operations over nested data.

---

## 🎯 Objectives

The main objectives of this project are:

- Apply Java collections in a practical scenario
- Implement recursive algorithms over hierarchical data
- Compare recursive and iterative approaches
- Enforce data validation and integrity rules

---

## 🧱 System Architecture

The system is composed of three main classes:

### 📖 Book

Represents a book with the following attributes:

- ISBN (unique identifier)
- Title
- Author
- Year

#### Responsibilities:
- Store book information
- Validate input data (e.g., year must be positive)

---

### 📂 Category

Represents a category that can contain:

- A list of books
- A list of subcategories (recursive structure)

#### Responsibilities:
- Manage books and subcategories
- Perform recursive operations
- Provide sorting and iteration capabilities

---

### 🏛️ Library

Represents the overall system.

#### Responsibilities:
- Manage categories
- Prevent duplicate books using ISBN validation
- Coordinate book insertion into categories

---

## 📦 Collections Used

| Collection | Purpose |
|----------|--------|
| `ArrayList` | Store books and categories |
| `HashSet` | Ensure unique ISBNs |

---

## ⚙️ Collection Techniques

### 🔹 Sorting
Books are sorted by title using:

`Collections.sort(...)`

---

### 🔹 Iteration
Books are traversed using an `Iterator`.

---

## 🔁 Recursive Functionality

### 🔍 1. Recursive Search

`findBookByTitle(String title)`

Searches for a book by recursively traversing categories and subcategories.

---

### 🔍 2. Extended Recursive Search (Path Tracking)

`findBookWithPath(String title, String path)`

#### Description:
This method extends the recursive search by returning not only the book, but also the full path within the category hierarchy.

#### Example:
Programming → Databases → SQL Basics

#### Purpose:
- Demonstrates advanced recursion
- Improves result interpretation
- Shows traversal path through the structure

---

### 🔢 3. Recursive Counting

`countBooks()`

Counts all books in a category, including its subcategories.

---

## 🔄 Recursive vs Iterative Approach

`countBooksIterative()`

### Comparison

| Aspect | Recursive | Iterative |
|------|----------|----------|
| Approach | Natural for hierarchical structures | Uses explicit control |
| Readability | High | Moderate |
| Mechanism | Function calls | Stack-based traversal |

### Conclusion

The recursive approach is more suitable due to the hierarchical structure of categories.  
The iterative approach achieves the same result but requires additional data structures.

---

## ✅ Additional Rules Implemented

### 🔹 Prevent Duplicate Books
- ISBNs are stored in a `HashSet`
- Duplicate ISBNs are not allowed

---

### 🔹 Comparison of Recursive and Iterative Approaches
- Both methods solve the same problem
- Results are conceptually compared
- Demonstrates understanding of algorithm design

---

## 🧪 Test Scenarios

The system includes a menu-driven interface with three scenarios:

---

### 🔹 Simple Case

#### Description:
Minimal structure demonstrating core functionality.

#### Includes:
- 1 main category
- 1 subcategory
- 2 books

#### Demonstrates:
- Adding books
- Recursive search
- Recursive counting

---

### 🔹 Medium Case

#### Description:
A more realistic and complex structure.

#### Includes:
- Multiple categories and subcategories
- 8 books distributed across categories

#### Demonstrates:
- Recursive traversal
- Extended recursive search with path tracking
- Sorting using `Collections.sort()`
- Iteration using `Iterator`
- Counting books at different levels

---

### 🔹 Complex Case

#### Description:
Focuses on edge cases and system robustness.

#### Includes:
- Attempt to add duplicate ISBNs
- Empty category handling
- Invalid data (e.g., negative year)

#### Demonstrates:
- Exception handling
- Data validation
- System stability

---

## ▶️ Execution Instructions

1. Open the project in IntelliJ IDEA
2. Ensure `src/main/java` is marked as **Sources Root**
3. Run the `Main` class:

`public static void main(String[] args)`

4. Choose a scenario from the menu

---

## 💡 Design Considerations

- The hierarchical structure naturally supports recursion
- Validation is handled at different levels (Book and Library)
- Collections were selected based on efficiency and purpose
- The recursive search was extended with path tracking to improve usability

---

## 📌 Conclusion

This project demonstrates:

- Effective use of Java collections
- Recursive problem-solving in hierarchical structures
- Comparison between different algorithmic approaches
- Proper validation and handling of edge cases

The solution is modular, scalable, and aligned with the assignment requirements.
