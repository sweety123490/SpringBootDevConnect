# DevConnect API – Spring Boot

**Spring Boot Course | Lab 01 – Implementation & Submission**

## 1. Project Overview

DevConnect is a RESTful API application developed using Spring Boot. It provides functionality to manage developers and projects through two main modules:

- **Developer Module:** Create, retrieve, update, partially update, list, and search developer profiles based on skills.
- **Project Module:** Create, retrieve, update, partially update, list, and search projects, including retrieving projects associated with a particular developer.

The application follows a layered architecture using Controllers, Services, Repositories, Entities, and Data Transfer Objects (DTOs).

## 2. Objectives

- Implement complete CRUD operations for Developer and Project modules.
- Use request and response DTOs at API boundaries.
- Implement service-layer business logic.
- Use Spring Data JPA for database operations.
- Implement skill-based search functionality.
- Retrieve projects based on developer ID.
- Maintain proper entity relationships.
- Verify API functionality using Postman.

## 3. Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- REST APIs
- DTO (Data Transfer Objects)
- Relational Database (configure your database below)
- Postman
- Git and GitHub

## 4. Project Structure

The project follows a layered architecture:

```text
src/
 └── main/
     ├── java/
     │   └── [project-package]/
     │       ├── controller/
     │       ├── service/
     │       ├── repository/
     │       ├── entity/
     │       └── dto/
     │
     └── resources/
         └── application.properties

pom.xml
mvnw
mvnw.cmd
```

## 5. Modules and Features

### Developer Module

- Create a developer.
- Retrieve all developers.
- Retrieve a developer by ID.
- Fully update developer details (PUT).
- Partially update developer details (PATCH).
- Search developers based on skills.
- Retrieve projects associated with a developer.

### Project Module

- Create a project.
- Retrieve all projects.
- Retrieve a project by ID.
- Fully update project details (PUT).
- Partially update project details (PATCH).
- Search projects based on skills.

## 6. API Endpoints

Base URL:

```text
http://localhost:8080
```

### Developer APIs

| Method | Operation |
|---|---|
| POST | Create Developer |
| GET | Get All Developers |
| GET | Get Developer by ID |
| PUT | Fully Update Developer |
| PATCH | Partially Update Developer |
| GET | Search Developers by Skills |
| GET | Get Projects by Developer ID |

### Project APIs

| Method | Operation |
|---|---|
| POST | Create Project |
| GET | Get All Projects |
| GET | Get Project by ID |
| PUT | Fully Update Project |
| PATCH | Partially Update Project |
| GET | Search Projects by Skills |

**Note:** Refer to the controller classes for the exact endpoint URLs and query parameter names.

## 7. DTO Implementation

DTOs are used to transfer data between the client and application without exposing persistence entities directly.

### Request DTOs

Used for:
- Creating developers and projects.
- Fully updating existing records.
- Partially updating selected fields.

### Response DTOs

Used for:
- Returning individual developer and project details.
- Returning lists of developers and projects.
- Representing related records using IDs or summary information.

Generated IDs and creation timestamps are controlled by the server.

### PUT and PATCH

- **PUT:** Updates the complete set of permitted fields.
- **PATCH:** Updates only the fields provided in the request. Omitted fields remain unchanged.

## 8. Database Configuration

Configure your local database in:

```text
src/main/resources/application.properties
```

Example configuration (MySQL):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/devconnect
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Replace the database credentials with your local configuration.

**Security:** Do not commit database passwords or other sensitive credentials to GitHub.

## 9. How to Run the Project

### Prerequisites

- Java 17 or later
- Maven (or included Maven Wrapper)
- Configured relational database

### Steps

**1. Clone the repository**

```bash
git clone https://github.com/sweety123490/SpringBootDevConnect.git
```

**2. Navigate to the project directory**

```bash
cd SpringBootDevConnect
```

**3. Configure the database**

Update `application.properties` with your local database details.

**4. Run the application**

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Alternatively, if Maven is installed:

```bash
mvn spring-boot:run
```

**5. Access the application**

```text
http://localhost:8080
```

## 10. API Testing

APIs can be tested using Postman or any equivalent REST API client.

The following scenarios should be verified:

- Create and retrieve a developer.
- Retrieve all developers.
- Perform full and partial developer updates.
- Search developers using matching and nonmatching skills.
- Create and retrieve a project.
- Retrieve all projects.
- Perform full and partial project updates.
- Search projects using skills.
- Retrieve projects associated with a developer ID.
- Verify responses for unknown IDs.
- Check applicable duplicate and conflict cases.
- Verify that changes persist after application restart.
- Confirm that API responses follow the DTO structure.

## 11. Expected Learning Outcomes

- Understanding Spring Boot REST API development.
- Implementing layered application architecture.
- Working with request and response DTOs.
- Implementing CRUD operations using Spring Data JPA.
- Writing derived queries and JPQL queries.
- Managing entity relationships.
- Understanding PUT and PATCH operations.
- Testing REST APIs using Postman.

## 12. Project Information

- **Project Name:** DevConnect API
- **Course:** Spring Boot
- **Lab:** Lab 01 – Implementation & Submission
- **Group:** Group A (DevConnect-2 starter; confirm if applicable)
- **Repository:** https://github.com/sweety123490/SpringBootDevConnect

## 13. Completion Status

Update this section according to the actual implementation before submission.

- [ ] Developer module completed.
- [ ] Project module completed.
- [ ] Request and response DTOs implemented.
- [ ] Service logic and entity mapping completed.
- [ ] Repository queries implemented.
- [ ] All required API endpoints tested.
- [ ] Database persistence verified.
- [ ] Postman collection or request checklist included.

**Note:** Any incomplete functionality should be clearly mentioned before submission.
