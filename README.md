# Ticket Sales System

A Java desktop application for selling tickets. Cashiers log in through a Swing client, issue receipts and manage customers, ticket types and shifts. The client communicates with a multithreaded server over TCP sockets, and the server stores the data in MySQL.

University project. The code and user interface are in Serbian.

## Features

- Cashier login and logout, with a check that prevents the same account from being logged in twice
- Issue, edit and search receipts with multiple ticket types
- Automatic totals, with a 20% discount on an item when more than 10 tickets are bought
- Create, search, edit and delete customers, cashiers, ticket types, places and shifts
- Assign shifts to cashiers by date
- Database settings can be changed from the server window

## Tech stack

Java 17, Swing, TCP sockets with Java object serialization, JDBC, MySQL, Maven, JUnit 5

## Architecture

```
ticket-sales-system/
├── common/     Domain classes and request/response objects shared by both sides
├── server/     Socket server, business logic and database access
├── client/     Swing user interface
└── database/   SQL script that creates the database
```

How a request is processed:

1. The client sends a `Request` with an operation and data to the server on port 9000.
2. The server handles each client in its own thread and passes the request to `ServerController`.
3. A system operation from the `so` package validates the data and runs inside a database transaction. `AbstractSO` defines these steps using the Template Method pattern.
4. `DBBroker` runs the SQL, and the server returns a `Response` with the result or an error.

## Getting started

**Requirements:** JDK 17 or newer, Maven and MySQL running on `localhost:3306`.

> Table names in the code use mixed case. This works with the default MySQL setup on Windows. On Linux, MySQL must be initialized with `lower_case_table_names=1`.

1. Create the database by running `database/schema.sql`, for example in MySQL Workbench. It also adds a demo cashier.
2. Copy `server/config.properties.example` to `server/config.properties` and enter your MySQL username and password.
3. Build all modules from the project root:

   ```bash
   mvn install
   ```

4. Start the server, then click **Pokreni server** in its window:

   ```bash
   cd server
   mvn exec:java
   ```

5. In a second terminal, start the client:

   ```bash
   cd client
   mvn exec:java
   ```

6. Log in with username `demo` and password `demo1234`.

## Tests

JUnit tests cover the item total and the discount limit: 10 tickets have no discount, 11 tickets have 20%. Run them from the project root:

```bash
mvn test
```

## Possible improvements

- Prepared statements instead of building SQL from strings
- Password hashing
- Tests for the server and database code
