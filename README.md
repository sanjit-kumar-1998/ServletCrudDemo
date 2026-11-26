# Servlet CRUD Demo

A backend CRUD application developed using Java Servlets to perform Create, Read, Update, and Delete operations on user data.

## Technologies Used

- Java
- Java Servlets
- Apache Tomcat 10
- Maven
- HTTP
- JSON
- Postman

## Features

- Create a new user
- Retrieve all users
- Retrieve a user by ID
- Update existing user details
- Delete a user
- Handle HTTP GET, POST, PUT, and DELETE requests
- JSON-based request and response handling

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/users` | Create a user |
| GET | `/users` | Retrieve all users |
| GET | `/users?id=1` | Retrieve a user by ID |
| PUT | `/users?id=1` | Update user details |
| DELETE | `/users?id=1` | Delete a user |

## Project Structure

```text
ServletCrudDemo
├── src
│   └── main
│       ├── java
│       │   └── UserServlet.java
│       └── webapp
│           └── WEB-INF
│               └── web.xml
├── pom.xml
├── .gitignore
└── README.md
```

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure Apache Tomcat 10.
4. Deploy the application to Tomcat.
5. Start the server.
6. Test the API endpoints using Postman.

## Purpose

This project was created to practice Java Servlet development, CRUD operations, HTTP methods, request-response handling, and JSON communication.