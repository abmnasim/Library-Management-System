# Library Management System

A console-based Java Library Management System designed to practice core Java concepts.

## Features

- Add books
- Remove books
- Search books
- Search by title
- Search by author
- Search by category
- List available books
- List borrowd books
- Add student members
- Add teacher members
- Borrow books
- Return books
- Borrow limits
- Late fee calculation
- Transaction history
- File persistence
- Exception handling
- Java Collections
- Java Streams
- Java Date/Time API

## Requirements

Java 17 or newer.

## Run

Compile:

```bash
javac -d out $(find src -name "*.java")
```

## Data

The application stores data inside:

```
data/books.txt
data/members.txt
data/tranasactions.txt
```

Data is loaded when the application starts and saved when the application exits.

#### Member Limits

Student:
3 books
Teacher:
10 books

#### Borrow Period

Student:
14 days

Teacher:
30 days

#### Late Fee

10 per late day.

## Compile and run

From the project root:

```
javac -d out $(find -name "*.java")
```
