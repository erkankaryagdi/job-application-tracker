# İş Başvuru Takip Sistemi

A Spring Boot application for tracking job applications. It includes a browser interface and a REST API.

## Features

- Register and log in
- Create, list, update and delete applications
- Search and filter applications by status

## Requirements

- JDK 21
- MySQL
- A database named `is_basvuru_takip`

## Run locally

Create the database in MySQL, then set the connection settings in your terminal.

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:mysql://localhost:3306/is_basvuru_takip"
$env:SPRING_DATASOURCE_USERNAME = "your-user"
$env:SPRING_DATASOURCE_PASSWORD = "your-password"
.\gradlew.bat bootRun
```

On macOS or Linux, use `./gradlew bootRun` and export the same environment variables. Open http://localhost:8080 in your browser.

## Build and test

```powershell
.\gradlew.bat build
```

The context test requires a reachable MySQL database and the connection variables above. The Gradle wrapper is included.

## Project layout

- `src/main/java` contains controllers, services, repositories and entities.
- `src/main/resources/static` contains the web pages.
- `src/test` contains application tests.

Connection credentials are supplied through environment variables.
