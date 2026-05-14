# E-Commerce REST API Backend
A beginner-friendly Monolithic Backend application built using the MVC architecture pattern.
## 🚀 Tech Stack
- **Language:** Java 21
- **Framework:** Spring Boot 4.x
- **Database:** H2 (In-Memory Database)
- **ORM:** Spring Data JPA / Hibernate
- **Tools:** Lombok, Maven, VS Code

## 🛠️ Features Implemented
- Full CRUD operations (Create, Read, Update, Delete) for managing products.
- Layered Architecture separation:
  - **Controller:** Exposes REST API endpoints.
  - **Service:** Handles the core business logic.
  - **Repository:** Manages database interactions via JpaRepository.
  - **Model:** Defines the database entities and properties.
- Configured automated H2 web console access interface.
