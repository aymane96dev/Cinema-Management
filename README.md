# 🎬 Cinema Management Web Application


## 📖 Overview


This project is a **web application** designed to manage a cinema system. It is built with:

- **Spring Boot** (Backend) → Provides RESTful APIs for cinema management.

- **Angular** (Frontend) → Consumes the backend APIs and displays data to users.

- **MySQL Database** → Stores all cinema-related data.

The application enables users to **browse movies, buy tickets, and view available projections,** while administrators can **manage cinemas, films, halls, seats, projections, and tickets**.

---

## ✨ Features

### 🔹 Backend (Spring Boot)

- REST APIs to manage entities:
  - **Cinema**
  - **Film**
  - **Seat**
  - **Projection**
  - **Movie Theater**
  - **Showtime**
  - **Ticket**
  - **City**
- Secure data handling with CRUD operations.
- Integration with **MySQL database** for persistent storage.


### 🔹Frontend (Angular)

- **Cinema Component** that consumes backend APIs.
- Displays available films, projections, and ticket information.
- Ticket purchasing system for a given film.
- User-friendly interface for cinema browsing and management.


---


## 🗄️ Database

- **MySQL Database**
- Stores all entities: `Cinema`, `Film`, `Projection`, `Movie Theater`, `Seat`, `Ticket`, `City`, `Shoztime`
-Relationships between entities ensure proper cinema workflow (e.g., a **Film** is shown in a **Projection** inside a **Salle**).


---


## 🛠️ Technologies Used


### Backend

- **JAVA**
- **Spring Boot**(Spring Data JPA, REST APIs)
- **MySQL**


### Frontend

- **Angular**
- **TypeScript**
- **HTML/CSS**


---


## 🚀 Installation & Setup


### 1️⃣ Backend (Spring Boot)

1. Clone the repository.

   ```bash
   git clone https://github.com/aymane96dev/cinema-management-backend.git

2. Configure the database in application.properties:

   ```bash
   server.port=9090
   spring.datasource.url = jdbc:mysql://localhost:3306/db_cinema
   spring.datasource.username = root
   spring.datasource.password
   spring.datasource.driverClassName = com.mysql.jdbc.Driver
   spring.jpa.hibernate.ddl-auto = create
   spring.jpa.properties.hibernate.dialect = org.hibernate.dialect.MySQL5Dialect

3. Run the application :

   mvn spring-boot:run


### 2️⃣ Frontend (Angular)

1. Clone the repository.

   ```bash
   git clone https://github.com/aymane96dev/cinema-management-frontend.git

2. Install dependencies.

   ```bash
   npm install

3. Run the Angular app.

   ```bash
   ng serve -o


---


## 📂 Project Structure

- **cinema/** → Spring Boot application (APIs, MySQL integration)  
- **Ciname-Front-web/** → Angular application (UI, consumes backend APIs)  
- **images/** → Screenshots and images for project data
- **Diag_Gestion_de_cinema.vpd.pdf/** → Diagram Class to present the architecture project 


---


## 📌 Future Improvements

- Authentication system (Admin vs Customer roles).
- Online payment integration for tickets.
- Responsive mobile-friendly design.
- Multi-language support.





