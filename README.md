# Library Management System (Java)

## Overview

This is a simple Library Management System built in Java to demonstrate core Object-Oriented Programming concepts, SOLID principles, and basic design patterns.

The system allows managing books, patrons, and the lending process without using any database or external dependencies.

---

## Features

* Add, remove, update books
* Search books by title (extendable via strategy pattern)
* Register and manage patrons
* Checkout and return books
* Track borrowed books per patron
* Basic notification system (Observer pattern)

---

## Design Approach

The project is structured into multiple layers:

* **Model** → Core entities like `Book`, `Patron`
* **Service** → Business logic (`LibraryService`)
* **Strategy** → Search implementations
* **Observer** → Notification system
* **Factory** → Object creation (`BookFactory`)

### Design Patterns Used

* **Strategy Pattern** → For flexible search functionality
* **Observer Pattern** → For notifications (e.g., book availability)
* **Factory Pattern** → For creating book objects

---

## How to Run

1. Compile the project:

   ```
   javac com/library/**/*.java
   ```

2. Run the main class:

   ```
   java com.library.Main
   ```

---

## Class Diagram (Simplified)

```
          +-------------------+
          |       Book        |
          +-------------------+
          | isbn              |
          | title             |
          | author            |
          | publicationYear   |
          | available         |
          +-------------------+

                   ▲
                   |
          +-------------------+
          |     Patron        |
          +-------------------+
          | id                |
          | name              |
          | borrowedBooks     |
          +-------------------+

                   |
                   ▼

          +-----------------------+
          |   LibraryService      |
          +-----------------------+
          | books (Map)           |
          | patrons (Map)         |
          +-----------------------+
          | addBook()             |
          | updateBook()          |
          | searchBooks()         |
          | checkoutBook()        |
          | returnBook()          |
          +-----------------------+


Strategy Pattern:
-----------------
   SearchStrategy (interface)
          ▲
          |
   TitleSearchStrategy


Observer Pattern:
-----------------
   Subject (interface)
          ▲
          |
   NotificationService
          |
          ▼
       Observer (interface)
          ▲
          |
   PatronObserver


Factory Pattern:
-----------------
   BookFactory → creates Book
```

---

## Notes

* This project is intentionally kept simple and in-memory.
* It can be extended with features like:

  * multi-branch libraries
  * reservation system
  * recommendation engine
  * REST APIs (Spring Boot)

---

