# 🎬 Movie Review System (Backend)

A simple backend demo project for practicing **Java, Spring Boot, REST APIs, and Database Integration**.
This system allows users to manage movies and post reviews.

## 🚀 Features

* Add a new movie
* Add a review for a movie
* Search movies by **name**
* Search movies by **genre**

## 🛠️ Tech Stack

* **Java 21+**
* **Spring Boot**
* **Spring Data JPA / Hibernate**
* **MySQL**

## 📂 Setup Instructions

1. Clone the repository

   ```bash
   git clone https://github.com/your-username/movie-review-backend.git
   ```
2. Navigate to the project folder

   ```bash
   cd movie-review-backend
   ```
3. Update **application.properties** with your DB config

   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/moviedb
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   spring.jpa.hibernate.ddl-auto=update
   ```
4. Run the application

   ```bash
   ./mvnw spring-boot:run
   ```


## 📌 Notes

* This is a **demo project for learning & practice** purposes.
* No authentication added.
* Not production-ready.
