# ShopVibe – Full Stack E-Commerce Product Management System

A full-stack e-commerce web application built with **Java, Spring Boot, Spring MVC, Hibernate (JPA), Thymeleaf, MySQL, HTML, CSS, Bootstrap, and Maven**.

## Features
- User registration and login (secured with Spring Security + BCrypt password hashing)
- Product management: **Add, View, Buy, and Delete** products
- CRUD operations powered by Spring Boot, Hibernate (JPA), and MySQL
- Responsive UI built with Thymeleaf, HTML, CSS, and Bootstrap
- Clean **MVC architecture** (Controller → Service → Repository → Model)

## Tech Stack
| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3, Spring MVC |
| Persistence | Hibernate (JPA), MySQL |
| View | Thymeleaf, HTML, CSS, Bootstrap 5 |
| Security | Spring Security |
| Build Tool | Maven |

## Project Structure
```
ShopVibe/
├── src/main/java/com/shopvibe/
│   ├── config/          # Spring Security config
│   ├── controller/      # MVC controllers (Auth, Product, Home)
│   ├── model/            # JPA entities (User, Product)
│   ├── repository/      # Spring Data JPA repositories
│   └── service/         # Business logic
├── src/main/resources/
│   ├── templates/       # Thymeleaf views
│   ├── static/css/      # Custom styling
│   └── application.properties
└── pom.xml
```

## Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8+

### 1. Create the database
```sql
CREATE DATABASE shopvibe_db;
```
(Or let the app auto-create it — `createDatabaseIfNotExist=true` is already set.)

### 2. Configure database credentials
Edit `src/main/resources/application.properties` and set your MySQL username/password:
```properties
spring.datasource.username=root
spring.datasource.password=your_mysql_password
```

### 3. Run the application
```bash
mvn spring-boot:run
```
The app will be available at **http://localhost:8080**

### 4. Try it out
1. Go to `/register` and create an account
2. Log in at `/login`
3. Add products at `/products/add`
4. View, buy, and delete products at `/products`

## Pushing to GitHub

```bash
git init
git add .
git commit -m "Initial commit: ShopVibe e-commerce app"
git branch -M main
git remote add origin https://github.com/<your-username>/ShopVibe.git
git push -u origin main
```

## Future Enhancements
- Shopping cart and order history
- Product categories and search/filter
- Admin dashboard for inventory management
- Image upload instead of URL-only
- Unit and integration tests

---
Built as part of a full-stack Java learning project.
