# 📚 Library Management System

## 📌 Project Overview

This project implements a library management system in Java, designed to demonstrate the use of collections, recursion, and structured problem-solving.

The system models a hierarchical structure where categories may contain books and subcategories, allowing recursive operations over nested data.

---

## 🎯 Objectives

The main goals of this project are:

- To apply Java collections in a real-world scenario
- To implement recursive algorithms over hierarchical data structures
- To compare recursive and iterative approaches
- To enforce data validation and additional constraints

---

## 🧱 System Architecture

The system is composed of three main classes:

### 📖 Book

Represents a book entity with the following attributes:

- ISBN (unique identifier)
- Title
- Author
- Year

#### Responsibilities:
- Store book-related data
- Validate input values (e.g., year must be positive)

---

### 📂 Category

Represents a hierarchical category that may contain:

- A collection of books
- A collection of subcategories (recursive structure)

#### Responsibilities:
- Manage books and subcategories
- Support recursive operations
- Provide collection manipulation features

---

### 🏛️ Library

Represents the overall system and acts as a controller.

#### Responsibilities:
- Manage top-level categories
- Enforce uniqueness of books using ISBN validation
- Coordinate operations between categories

---

## 📦 Collections Used

The system uses the following Java collections:

| Collection | Purpose |
|----------|--------|
| `ArrayList` | Store books and categories |
| `HashSet` | Ensure uniqueness of ISBN values |

---

## ⚙️ Collection Techniques

### 🔹 Sorting
Books are sorted alphabetically by title using:
`Collections.sort(...)`

### 🔹 Iteration
Books are traversed using an `Iterator`.

---

## 🔁 Recursive Functionality

### 🔍 1. Recursive Search
`findBookByTitle(String title)`

Recursively traverses categories and subcategories to locate a book.

---

### 🔢 2. Recursive Counting
`countBooks()`

Calculates total books including subcategories.

---

## 🔄 Recursive vs Iterative Approach

`countBooksIterative()` uses a stack.

### Conclusion
Recursive is more natural for hierarchical data.

---

## ✅ Additional Rules

- Prevent duplicate ISBNs
- Compare recursive vs iterative approaches

---

## 🧪 Test Scenarios

### 🔹 Simple Case
Basic structure and operations.

### 🔹 Medium Case
More categories, sorting, recursion.

### 🔹 Complex Case
Edge cases (duplicates, invalid data, empty categories)

---

## ▶️ Execution

Run `Main` class and choose scenario.

---

## 📌 Conclusion

Demonstrates collections, recursion, validation and structured design.
