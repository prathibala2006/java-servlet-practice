# Java Servlet Practice

## About the Project

This repository contains my hands-on learning and practice of Java Servlets. It focuses on understanding HTTP requests, HTML form handling, request parameters, server-side validation, and communication between HTML forms and Java Servlets.

## Technologies Used

- Java 8
- Java Servlets (`javax.servlet`)
- HTML
- Apache Tomcat 9
- Eclipse IDE
- Git and GitHub

## Concepts Covered

### 1. Servlet Fundamentals
- Servlet basics
- Servlet lifecycle
- `HttpServlet`
- `HttpServletRequest`
- `HttpServletResponse`

### 2. HTTP GET Method
- `doGet()`
- `request.getParameter()`
- `request.getParameterValues()`
- Handling multiple form parameters
- Optional parameters
- Input validation
- Handling HTML forms using GET

### 3. HTTP POST Method
- `doPost()`
- Handling POST requests
- Retrieving form data using `getParameter()`
- HTML form submission using POST
- Displaying submitted employee details

### 4. Input Validation
- Mandatory field validation
- Integer validation
- Numeric validation
- Empty and null value handling
- Exception handling

## Project Structure

```text
Employee/
│
├── .gitignore
├── README.md
│
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── employee/
        │           ├── Employee.java
        │           ├── EmployeeSearchServlet.java
        │           ├── EmployeeSkillsServlet.java
        │           └── EmployeeRegisterServlet.java
        │
        └── webapp/
            ├── employee.html
            ├── employee-search.html
            ├── employee-skills.html
            ├── employee-register.html
            ├── index.html
            ├── META-INF/
            └── WEB-INF/
```

## Practical Implementations

### Employee Details
- Accept employee ID, name, department, and salary.
- Validate employee details.
- Display employee information.

### Employee Search
- Accept employee ID.
- Accept optional department information.
- Practise GET request parameter handling.

### Employee Skills
- Select multiple employee skills using HTML checkboxes.
- Retrieve multiple values using `getParameterValues()`.

### Employee Registration
- Submit employee details using the POST method.
- Retrieve form parameters using `getParameter()`.
- Display submitted employee information.

## How to Run

1. Install JDK 8.
2. Configure Apache Tomcat 9 in Eclipse.
3. Import the project into Eclipse.
4. Start the Tomcat server.
5. Open the HTML pages in your browser.

Example URLs:

```text
http://localhost:8080/Employee/employee.html

http://localhost:8080/Employee/employee-search.html

http://localhost:8080/Employee/employee-skills.html

http://localhost:8080/Employee/employee-register.html
```

## Learning Objective

The objective of this repository is to develop practical knowledge of Java Servlets, understand GET and POST methods, process HTML form submissions, and build a strong foundation for Java Backend Development.

## Author

Java Backend Development Learner
