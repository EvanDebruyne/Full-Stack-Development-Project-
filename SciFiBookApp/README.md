# SciFi Book App

A Java web application for managing science fiction books. Built with Java Servlets, JSP, and MySQL.

## Features

- Add, read, update, and delete books
- View books by author
- Simple web interface
- MySQL database backend

## Technology Stack

- Java 8+
- Java Servlets
- JSP (JavaServer Pages)
- MySQL Database
- Eclipse IDE

## Project Structure

```
src/main/java/
├── controllers/     # Servlet controllers
├── DBhelpers/      # Database helper classes
└── model/          # Data models
```

## Setup

1. Import project into Eclipse
2. Configure MySQL database connection
3. Deploy to Tomcat server
4. Access via web browser

## Database

The application requires a MySQL database with a `books` table containing:
- bookID (int, primary key)
- title (varchar)
- author (varchar)
- pages (int)
