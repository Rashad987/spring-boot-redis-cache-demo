# Spring Boot Redis Cache Demo

Hey! This is a simple project I built to practice integrating Redis with Spring Boot and PostgreSQL. It demonstrates how to use Redis for caching to speed up read operations and reduce database load.

## What's Inside?
* **Spring Boot** (Web, Data JPA)
* **PostgreSQL** & **Hibernate**
* **Spring Data Redis** (Lettuce client)
* **Jackson** for JSON serialization/deserialization

## How it works (Cache-Aside Pattern)
* When you request a book or the full list of books, it checks Redis first.
* If the data is cached, it returns it instantly. If not, it fetches it from PostgreSQL and saves it to Redis.
* When you add a new book, it automatically clears the old book list cache so everything stays up to date.

## Endpoints
* `POST /api/v1/book/add` - Add a new book
* `GET /api/v1/book/{id}` - Get a book by ID
* `GET /api/v1/book/getBooks` - Get all books
