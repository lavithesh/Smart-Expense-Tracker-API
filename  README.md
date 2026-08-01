# Smart Expense Tracker API

A RESTful API built using Spring Boot to manage personal expenses.

## Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses
- Calculate total expenses by category
- Delete an expense
- Swagger/OpenAPI documentation

## Tech Stack

- Java 21
- Spring Boot
- Maven
- JUnit 5
- Swagger (springdoc-openapi)

## Project Structure

```
src/
tests/
README.md
AI_NOTES.md
```

## Installation

Clone the repository

```bash
git clone <repository-url>
```

Navigate to the project

```bash
cd ExpenseTracker
```

Install dependencies

```bash
mvn clean install
```

## Run the application

```bash
mvn spring-boot:run
```

or run the `ExpenseTrackerApplication` class from your IDE.

## Run Tests

```bash
mvn test
```

## Swagger Documentation

```
http://localhost:8080/swagger-ui/index.html
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/expenses | Add Expense |
| GET | /api/expenses | Get All Expenses |
| GET | /api/expenses/category/{category} | Filter by Category |
| GET | /api/expenses/total | Total Expenses |
| GET | /api/expenses/total/{category} | Total Expenses by Category 
| DELETE | /api/expenses/{id} | Delete Expense |
