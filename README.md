# E-Book Management System

A Java Swing desktop application for managing books, authors, and publishers in a SQL Server database. Developed as a collaborative academic project using NetBeans.

## My contribution
I implemented the Java OOP component and refined the existing SQL Server database schema. The project was developed collaboratively with a teammate; the original database design was not mine alone.

## Features
- Main menu with separate Book, Author, and Publisher screens.
- Add, search, update, and delete records using JDBC prepared statements.
- Java Swing interface and separation of the database connection from screen classes.

## Technology
Java 8 source compatibility · Swing · JDBC · Microsoft SQL Server · NetBeans / Ant

## Getting started
1. Install a JDK, NetBeans with Ant support, and SQL Server.
2. Download the Microsoft JDBC driver compatible with your JDK and place the JAR at `lib/mssql-jdbc.jar`.
3. Create an empty database named `E_Book` in SQL Server Management Studio, then run [database/schema.sql](database/schema.sql). The supplied schema contains the original table definitions and foreign key, without data. The application uses these tables:

| Table | Columns |
| --- | --- |
| Book | ISBN, price, title, type, page_conut, pub_ID |
| Author | Aut_ID, F_Name, L_Name |
| publisher | pub_ID, name, city, phone |

4. Set environment variables **on your own device**, using your local SQL Server configuration:

```powershell
$env:BOOKSTORE_DB_URL = "jdbc:sqlserver://localhost:1433;databaseName=E_Book"
$env:BOOKSTORE_DB_USER = "YOUR_DATABASE_USER"
$env:BOOKSTORE_DB_PASSWORD = "YOUR_DATABASE_PASSWORD"
```

5. Start NetBeans from that environment, open this project and select Run Project (`mainframe.MainFrame`).

Alternatively, with Ant configured, run `ant run` from the project directory.

## Project structure
- `src/mainframe/MainFrame.java` — main application menu
- `src/mainframe/Book.java` — book management
- `src/mainframe/Author.java` — author management
- `src/mainframe/publisher.java` — publisher management
- `src/mainframe/DBConnection.java` — database connection using environment variables

## Verification status
The original application was reported running in NetBeans by its owner. This repository-ready copy removes embedded credentials and local machine paths; the original database schema is included, without sample or personal data. Full database-backed verification of this cleaned copy still requires a configured SQL Server instance and JDBC driver.
