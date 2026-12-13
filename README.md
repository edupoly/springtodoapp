# Spring Todo App

This is a plain Spring Framework application. It does not use Spring Boot.

## Prerequisites

- Java 17 or newer
- Maven 3.9 or newer
- MongoDB running on `mongodb://localhost:27017`

## Run

```bash
mvn compile exec:java
```

The API starts at `http://localhost:8080`.

Set `MONGODB_URI` to use another MongoDB connection string.

## Try the API

```bash
curl http://localhost:8080/api/todos
curl -X POST http://localhost:8080/api/todos \
  -H 'Content-Type: application/json' \
  -d '{"title":"Learn plain Spring"}'
```

## How the application is assembled

1. `TodoApplication` creates the embedded Tomcat server and registers Spring's `DispatcherServlet`.
2. `AppConfig` enables MVC, component scanning, and Spring Data MongoDB explicitly.
3. `TodoRepository` gets CRUD methods from `MongoRepository`.
4. `TodoController` exposes the REST endpoints.
5. `Todo` is mapped to the MongoDB `todos` collection.