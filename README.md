# Product Service API

RESTful API for product management developed with **Java 21** and **Spring Boot 4.0.3**. This project provides CRUD operations for products and implements a one-to-many relationship between categories and products using JPA.

The application follows software engineering best practices, emphasizing separation of concerns, data transfer objects, object mapping, validation, and centralized exception handling.

## 🚀 Technologies

- **Java 21** – Programming language.
- **Spring Boot 4.0.3** – Backend framework.
- **Spring Data JPA** – Data persistence and repository management.
- **Hibernate** – ORM implementation.
- **MySQL** – Relational database.
- **MapStruct 1.6.3** – DTO and entity mapping.
- **Lombok 1.18.42** – Boilerplate code reduction.
- **Bean Validation** – Request data validation.
- **Maven** – Dependency and project management.

## 🏗️ Architecture and Design

The project follows a layered architecture to maintain clean, modular, and maintainable code.

### Main Features

- **Product CRUD:** Create, retrieve, update, and delete product records.
- **Category Management:** Organize products into categories.
- **One-to-Many Relationship:** JPA entity mapping between categories and products using `@OneToMany` and `@ManyToOne`.
- **DTO Pattern:** Separate API request/response objects from persistence entities.
- **MapStruct:** Automatic and type-safe mapping between DTOs and entities.
- **Bean Validation:** Validate incoming data and enforce business constraints.
- **Custom Exception Handling:** Centralized exception management with structured and consistent error responses.
- **Separation of Concerns:** Responsibilities distributed across application layers.

## 🔗 Entity Relationship

The application implements a one-to-many relationship between `Category` and `Product`.

```text
       CATEGORY
    +-------------+
    | id          |
    | name        |
    +-------------+
           |
           | 1
           |
           | *
    +-------------+
       PRODUCT
    +-------------+
    | id          |
    | name        |
    | description |
    | price       |
    | category_id |
    +-------------+
```

**Relationship rules:**
- A category can contain multiple products.
- Each product belongs to one category.
- The relationship is implemented using JPA annotations.

## 📂 Project Structure

The application is organized into logical layers:

```text
src/
 ├── main/
 │   ├── java/
 │   │   └── com/services/ms/product/
 │   │       ├── controller/
 │   │       ├── service/
 │   │       ├── repository/
 │   │       ├── model/
 │   │       ├── dto/
 │   │       ├── mapper/
 │   │       ├── exception/
 │   │       └── ProductServiceApplication.java
 │   └── resources/
 │       └── application.properties/
 └── test/
```

*Note: Directory names represent the intended logical organization and should be adjusted to match the actual source tree.*

## 🎯 Project Goals

This project was developed to strengthen backend development skills with the Spring ecosystem, applying:

- REST API design principles.
- Layered architecture and separation of responsibilities.
- Relational database modeling with JPA.
- DTO-based data transfer and MapStruct mapping.
- Input validation and custom exception handling.
- Maintainable and reusable code practices.

## 👨‍💻 Author

**Mauricio Restrepo**

Backend Developer | Java | Spring Boot

---

*This project is part of my continuous learning journey in Java best practices backend development.*

Uml View

![img.png](img.png)