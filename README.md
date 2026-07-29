# Employee Management System using Hibernate/JPA - TASK/WEEK 4

## Project Overview
The Employee Management System is a Spring Boot RESTful application developed using Hibernate (JPA) and MySQL. It provides CRUD operations for managing Employees, Departments, Addresses, and Projects while demonstrating entity relationships such as One-to-One, Many-to-One, and Many-to-Many using Spring Data JPA.

### Prerequisites

| Component     | Version      |
|---------------|--------------|
| Java          | 24.0.1       |
| Spring Boot   | 4.1.0        |
| Hibernate ORM | 7.4.1.Final  |
| MySQL         | 8.0.35       |
| Apache Tomcat | 11.0.22      |
| Build Tool    | Apache Maven |
| IntelliJ IDE  | 2024.2.x     |
| Postman       | v11          |


## Project Dependencies

The project is built using Maven and includes the following dependencies:

| Dependency               | Purpose                                                                                               |
|--------------------------|-------------------------------------------------------------------------------------------------------|
| Spring Web               | Builds RESTful web services and APIs. uses Spring MVC and Apache Tomcat as default embedded container |
| Spring Data JPA          | Provides JPA and Hibernate support for database operations.                                           |
| Validation               | Validates request data using annotations such as `@NotBlank` and `@Email`.                            |
| MySQL Driver             | Connects the application to the MySQL database.                                                       |
| Lombok                   | Reduces boilerplate code by generating getters, setters, constructors, etc.                           |



## Entity Relationship (ER) Diagram

```text
                         +----------------------+
                         |      Department      |
                         +----------------------+
                         | id (PK)              |
                         | department_name      |
                         +----------------------+
                                   ^
                                   | Many
                                   |
                                   | One
+----------------------+     +----------------------+      +----------------------+
|       Address        |1----1|      Employee       |*----*|       Project        |
+----------------------+      +----------------------+      +----------------------+
| id (PK)              |      | id (PK)              |      | id (PK)              |
| city                 |      | name                 |      | project_name         |
| state                |      | email                |      +----------------------+
| country              |      | salary               |
+----------------------+      | address_id (FK)      |
                              | department_id (FK)   |
                              +----------------------+
                                        |
                                        |
                                        |
                          +------------------------------+
                          |      employee_project        |
                          +------------------------------+
                          | employee_id (FK)             |
                          | project_id (FK)              |
                          +------------------------------+
```

### Relationship Summary
| Entity | Relationship | Entity |
|--------|--------------|--------|
| Employee | One-to-One | Address |
| Employee | Many-to-One | Department |
| Employee | Many-to-Many | Project (via `employee_project`) |


## SQL Database Script
This project uses Spring Data JPA with Hibernate for database schema generation. 
The following property is configured in application.properties:
```sql
spring.jpa.hibernate.ddl-auto=update
```
With this configuration, Hibernate automatically creates and updates the database tables based on the JPA entity classes when the application starts.

Note: Since spring.jpa.hibernate.ddl-auto=update is enabled,Hibernate automatically generates the database schema from the JPA entity mappings when the application starts.

A separate SQL schema script is not required for table creation. The SQL script is provided only for documentation and reference purposes. 

### Create Database

```sql
CREATE DATABASE employee_db;
USE employee_db;
```

### Address Table

```sql
CREATE TABLE address (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    city VARCHAR(255),
    state VARCHAR(255),
    country VARCHAR(255)
);
```

### Department Table

```sql
CREATE TABLE department (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(255)
);
```

### Employee Table

```sql
CREATE TABLE employee (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    salary DOUBLE NOT NULL,
    address_id BIGINT,
    department_id BIGINT,

    CONSTRAINT fk_employee_address
        FOREIGN KEY (address_id)
        REFERENCES address(id),

    CONSTRAINT fk_employee_department
        FOREIGN KEY (department_id)
        REFERENCES department(id)
);
```

### Project Table

```sql
CREATE TABLE project (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    project_name VARCHAR(255)
);
```

### Employee_Project Junction Table

```sql
CREATE TABLE employee_project (
    employee_id BIGINT NOT NULL,
    project_id BIGINT NOT NULL,

    PRIMARY KEY (employee_id, project_id),

    CONSTRAINT fk_employee_project_employee
        FOREIGN KEY (employee_id)
        REFERENCES employee(id),

    CONSTRAINT fk_employee_project_project
        FOREIGN KEY (project_id)
        REFERENCES project(id)
);
```

### Relationship Summary

| Table | Relationship |
|-------|--------------|
| Employee → Address | One-to-One (`address_id`) |
| Employee → Department | Many-to-One (`department_id`) |
| Employee ↔ Project | Many-to-Many (`employee_project`) |

> **Note:** This project uses **Spring Data JPA** with Hibernate. The tables above correspond to the JPA entity mappings:
>
> - `@OneToOne` → `address_id`
> - `@ManyToOne` → `department_id`
> - `@ManyToMany` → `employee_project`
>
> If `spring.jpa.hibernate.ddl-auto=update` (or `create`) is configured in `application.properties`, Hibernate will generate these tables automatically.


## API Documentation

### Employee APIs

| Method | Endpoint          | Description                  | Response Code |
| ------ | ----------------- | ---------------------------- | ------------- |
| POST   | `/employees`      | Create a new employee.       | 201 Created   |
| GET    | `/employees`      | Retrieve all employees.      | 200 OK        |
| GET    | `/employees/{id}` | Retrieve an employee by ID.  | 200 OK        |
| PUT    | `/employees/{id}` | Update an existing employee. | 200 OK        |
| DELETE | `/employees/{id}` | Delete an employee by ID.    | 200 OK        |

### Department APIs

| Method | Endpoint            | Description                  | Response Code |
| ------ | ------------------- | ---------------------------- | ------------- |
| POST   | `/departments`      | Create a new department.     | 201 Created   |
| GET    | `/departments`      | Retrieve all departments.    | 200 OK        |
| GET    | `/departments/{id}` | Retrieve a department by ID. | 200 OK        |
| PUT    | `/departments/{id}` | Update department details.   | 200 OK        |
| DELETE | `/departments/{id}` | Delete a department by ID.   | 200 OK        |

### Address APIs

| Method | Endpoint          | Description                 | Response Code |
| ------ | ----------------- | --------------------------- | ------------- |
| POST   | `/addresses`      | Create a new address.       | 201 Created   |
| GET    | `/addresses`      | Retrieve all addresses.     | 200 OK        |
| GET    | `/addresses/{id}` | Retrieve an address by ID.  | 200 OK        |
| PUT    | `/addresses/{id}` | Update an existing address. | 200 OK        |
| DELETE | `/addresses/{id}` | Delete an address by ID.    | 200 OK        |

### Project APIs

| Method | Endpoint         | Description               | Response Code |
| ------ | ---------------- | ------------------------- | ------------- |
| POST   | `/projects`      | Create a new project.     | 201 Created   |
| GET    | `/projects`      | Retrieve all projects.    | 200 OK        |
| GET    | `/projects/{id}` | Retrieve a project by ID. | 200 OK        |
| PUT    | `/projects/{id}` | Update project details.   | 200 OK        |
| DELETE | `/projects/{id}` | Delete a project by ID.   | 200 OK        |

### Validation
The Employee API validates the following fields:
* `name` – Must not be blank.
* `email` – Must be a valid email address.
* `salary` – Must not be null.

### HTTP Status Codes

| Status & Code                 | Description                              |
|-------------------------------| ---------------------------------------- |
| **200 OK**                    | Request completed successfully.          |
| **201 Created**               | Resource created successfully.           |
| **400 Bad Request**           | Validation failed or request is invalid. |
| **404 Not Found**             | Requested resource was not found.        |
| **500 Internal Server Error** | An unexpected server error occurred.     |


## Project Setup Instructions

Follow the steps below to set up and run the Employee Management application.


---

### Step 1: Clone or Download the Project

Clone the repository using Git or download the project ZIP file and extract it.

Open the project in **IntelliJ IDEA**.

---

### Step 2: Create the Database

Open MySQL and execute the following command:
```sql
CREATE DATABASE employee_db;
```

---

### Step 3: Configure Database Properties

Open the following file:
```text
src/main/resources/application.properties
```

Configure your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

### Step 4: Build the Project

Allow IntelliJ IDEA to download all Maven dependencies automatically.

Alternatively, build the project using Maven:

```bash
mvn clean install
```

---

### Step 5: Run the Application

In IntelliJ IDEA:

1. Open the project.
2. Navigate to the main class:
   `EmployeeManagementApplication.java`
3. Click the **Run** button or press **Shift + F10**.

The application starts.

Hibernate will automatically create or update the required database tables because `spring.jpa.hibernate.ddl-auto=update` is enabled.

---

### Step 6: Test the APIs

1. Open **Postman**.
2. Test the available REST endpoints for:

    * Employee
    * Department
    * Address
    * Project

---

### Step 7: Verify Successful Execution

If the application starts successfully, you should see Spring Boot startup logs in the IntelliJ IDEA console, indicating that:

* The application has started successfully.
* The MySQL database connection is established.
* Hibernate has initialized the database.
* The REST APIs are ready to receive requests.


## Project Structure

```text
employee-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/unitedtekinfo/employeemanagement/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       │    ├── impl/
│   │   │       ├── exception/
│   │   │       └── EmployeeManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

### Directory Description

| Directory/File                       | Description                                                                  |
| ------------------------------------ | ---------------------------------------------------------------------------- |
| `controller`                         | Contains REST controllers that expose the REST API endpoints.                |
| `entity`                             | Contains JPA entity classes (Employee, Department, Address, and Project).    |
| `repository`                         | Contains Spring Data JPA repository interfaces for database access.          |
| `service`                            | Contains service interfaces that define the business operations.             |
| `service.impl`                       | Contains the implementation classes for the service interfaces.              |
| `exception`                          | Contains custom exception classes and global exception handling.             |
| `resources/application.properties`   | Contains database and application configuration settings.                    |
| `EmployeeManagementApplication.java` | Main Spring Boot application class used to start the application.            |
| `pom.xml`                            | Maven configuration file containing project dependencies and build settings. |


### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/4.1.0/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.1.0/maven-plugin/build-image.html)
* [Spring Web](https://docs.spring.io/spring-boot/4.1.0/reference/web/servlet.html)
* [Spring Data JPA](https://docs.spring.io/spring-boot/4.1.0/reference/data/sql.html#data.sql.jpa-and-spring-data)
* [Validation](https://docs.spring.io/spring-boot/4.1.0/reference/io/validation.html)

### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
* [Accessing data with MySQL](https://spring.io/guides/gs/accessing-data-mysql/)
* [Validation](https://spring.io/guides/gs/validating-form-input/)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.



