
# Library Management System

### Developed by Riya

A beginner-friendly Library Management System developed using Core Java, HTML5, CSS, JavaScript and Java's built-in HTTP Server.

This project helps manage books, students, book issuing and book returning through a simple web-based interface.

---

## Project Overview

The Library Management System is designed to make library operations simple and efficient.

Users can add new books, view all books, search for books, update book details, delete books, issue books to students and return issued books.

The application also provides a dashboard showing total books, available books and issued books.

---

## Technologies Used

- Core Java
- Java 17
- HTML5
- Internal CSS
- JavaScript
- Java Built-in HTTP Server
- ArrayList
- Docker
- Git and GitHub
- Render Cloud Hosting

---

## Features

1. Add new books.
2. View all books.
3. Search books by ID, title and author.
4. Update book information.
5. Delete books.
6. Issue books to students.
7. Return issued books.
8. Check book availability.
9. Dashboard with book statistics.
10. Prevent duplicate Book IDs.
11. Input validation.
12. Exception handling.
13. Success and error messages.
14. Responsive user interface.

---

## Project Structure

```text
LibraryManagementSystem/
│
├── Main.java
│
├── index.html
│
├── README.md
│
├── Dockerfile
│
└── .gitignore
```

---

## Application Architecture

The project contains three main parts:

### 1. Frontend

The frontend is developed using HTML5, internal CSS and JavaScript.

It provides forms, buttons, dashboard cards, search functionality and a books table.

### 2. Backend

The backend is developed using Core Java.

Java's built-in HTTP Server handles requests from the frontend.

The backend performs all book management operations.

### 3. Data Storage

The application uses Java ArrayList to store book records.

No external database is used.

**Important:** All records are stored temporarily in application memory. Data will be lost whenever the application restarts or the hosting service restarts.

---

## Object-Oriented Programming Concepts

The project demonstrates the following OOP concepts:

### Encapsulation

Book details are stored in private variables and accessed through methods.

### Classes and Objects

Book and Library are used as classes to organize the application.

### Constructors

Constructors initialize book details when a new Book object is created.

### Java Collections

ArrayList is used to store multiple book objects dynamically.

### Exception Handling

IllegalArgumentException is used to handle invalid inputs and application errors.

---

## Requirements

Before running the project, install:

- JDK 17
- Visual Studio Code
- Git
- Docker (optional for local container testing)

---

## How to Run Locally

### Step 1: Clone the repository

```bash
git clone https://github.com/YOUR-USERNAME/LibraryManagementSystem.git
```

### Step 2: Open project folder

```bash
cd LibraryManagementSystem
```

### Step 3: Compile Java code

```bash
javac --add-modules jdk.httpserver Main.java
```

### Step 4: Run the application

```bash
java --add-modules jdk.httpserver Main
```

### Step 5: Open in browser

```text
http://localhost:8080
```

---

## Testing the Application

Follow these steps to test the application:

1. Add a new book with Book ID BK101.
2. Enter the book title, author and category.
3. Check whether the book appears in the table.
4. Try adding another book with the same ID.
5. Search for a book using its ID or title.
6. Update book information.
7. Issue a book to a student.
8. Check the availability status.
9. Return the issued book.
10. Delete an available book.

---

## Docker Deployment

The project includes a Dockerfile for containerization.

Build the Docker image:

```bash
docker build -t library-management-system .
```

Run the Docker container:

```bash
docker run -p 8080:8080 library-management-system
```

Open:

```text
http://localhost:8080
```

---

## GitHub Upload

Initialize Git:

```bash
git init
```

Add files:

```bash
git add .
```

Commit changes:

```bash
git commit -m "Library Management System Project"
```

Push to GitHub:

```bash
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/LibraryManagementSystem.git
git push -u origin main
```

Replace YOUR-USERNAME with your GitHub username.

---

## Render Deployment

The application is prepared for deployment on Render using Docker.

1. Create a Render account.
2. Connect your GitHub repository.
3. Select New Web Service.
4. Choose your Library Management System repository.
5. Select Docker as the runtime.
6. Choose the Free instance if available.
7. Deploy the application.
8. Copy your live application URL.

The Java server uses the PORT environment variable and binds to 0.0.0.0.

Note: Free hosting availability and service behavior are subject to Render's current plan limits. In-memory records are temporary and may be lost when the service restarts or spins down.

---

## Live Demo

Add your Render deployment URL here after successful deployment.

Example:

https://your-service-name.onrender.com

---

## Learning Outcomes

Through this project, I learned:

- Practical implementation of Core Java.
- Object-Oriented Programming concepts.
- Java Collections and ArrayList.
- Exception handling and input validation.
- Communication between frontend and backend.
- HTTP request and response handling.
- Git and GitHub version control.
- Docker containerization.
- Cloud deployment using Render.

---

## Future Enhancements

- Integration with MySQL database.
- Student login and authentication.
- Admin dashboard.
- Book issue history.
- Due date and fine management.
- Permanent data storage.

---

## Author

**Riya**

B.Tech Computer Science Student

Project: Library Management System

Developed using Core Java.

---

## License

This project is created for educational and academic purposes.
