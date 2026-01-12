# Spring Boot Task API

A minimal Spring Boot REST API for task management (CRUD), built as a learning project to understand backend fundamentals and prepare for open-source contributions and Google Summer of Code (GSoC).

---

## Tech Stack

- Java 17
- Spring Boot
- Maven
- JUnit 5

---

## Project Overview

This project implements a simple task management backend with the following features:

- Create a task
- Retrieve all tasks
- Update an existing task
- Delete a task

The application follows a clean layered architecture:

- **Model** – represents data
- **Service** – contains business logic
- **Controller** – handles HTTP requests

Data is stored in memory (no database) to keep the focus on backend structure and API design.

---

## Getting Started

### Prerequisites

- Java 17 installed
- Git installed

> Maven installation is optional because the project uses the Maven Wrapper.

---

### Running the Application

Clone the repository:

```bash
git clone https://github.com/RaghavAgarwal-01/springboot-task-api.git
cd springboot-task-api

Start the application:

./mvnw spring-boot:run


The server will start at:

http://localhost:8080

API Endpoints
HTTP Method	Endpoint	Description
GET	/tasks	Retrieve all tasks
POST	/tasks	Create a new task
PUT	/tasks/{id}	Update an existing task
DELETE	/tasks/{id}	Delete a task

Example Usage

Create a Task->

POST /tasks
{
  "title": "Learn Spring Boot",
  "completed": false
}

Example Response
{
  "id": 1,
  "title": "Learn Spring Boot",
  "completed": false
}

Testing

Run unit tests using:

./mvnw test

Purpose

This project is intended for:

Learning Spring Boot fundamentals

Practicing clean backend architecture

Understanding REST API design

Preparing for real-world open-source contributions

License

This project is open for learning and educational purposes.


---

# Step 4 — Save, Commit, Push

Once saved, run:

```bash
git add README.md
git commit -m "Add project README"
git push

