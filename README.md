# Student Course Management System

A Spring Boot MVC application that manages students and courses with a many-to-many relationship. Built with Spring Boot, Spring MVC, JPA/Hibernate, MySQL, JSP, and JUnit/Mockito.

For the full project report (ER diagram, implementation details, challenges, evaluation mapping), see [REPORT.md](REPORT.md).

## Features
- Two related entities (`Student` ⇄ `Course`) with `@ManyToMany`
- Full CRUD on both entities (Create, Read, Update, Delete)
- Custom JPQL `INNER JOIN` query — list students enrolled in a given course
- JSP server-rendered views with JSTL
- Auto-seeded with 10 students and 10 courses on first run
- Layered architecture: Controller → Service → Repository → Database
- Unit tests with JUnit 5 + Mockito, integration tests with `@DataJpaTest` + H2

## Tech Stack
- Java 17
- Spring Boot 3.2.3 (Web, Data JPA, Validation)
- Hibernate
- MySQL 8.x (production), H2 (tests)
- JSP + JSTL, Tomcat Jasper
- Maven
- JUnit 5, Mockito

## Project Structure
```
src/main/java/com/example/studentcourse
├── StudentCourseApplication.java
├── config/DataInitializer.java
├── controller/
│   ├── StudentController.java
│   └── CourseController.java
├── entity/
│   ├── Student.java
│   └── Course.java
├── repository/
│   ├── StudentRepository.java
│   └── CourseRepository.java
└── service/
    ├── StudentService.java
    ├── StudentServiceImpl.java
    ├── CourseService.java
    └── CourseServiceImpl.java

src/main/webapp/WEB-INF/views/
├── index.jsp
├── add-student.jsp
├── add-course.jsp
├── student-list.jsp
├── course-list.jsp
├── edit-student.jsp
├── edit-course.jsp
└── error.jsp

src/test/java/com/example/studentcourse
├── repository/StudentRepositoryTest.java
└── service/StudentServiceTest.java
```

## Prerequisites
- **Java 17+**
- **Maven 3.8+**
- **MySQL 8.x** running on `localhost:3306`

## Setup

### 1. Create the database
```sql
CREATE DATABASE student_course_db;
```

### 2. Update credentials (if not `root` / `password`)
Edit [src/main/resources/application.properties](src/main/resources/application.properties):
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_course_db
spring.datasource.username=root
spring.datasource.password=password
```

### 3. Run
```bash
mvn spring-boot:run
```

The app starts on **http://localhost:8080**.

On first launch, Hibernate creates the `students`, `courses`, and `student_course` tables, and `DataInitializer` seeds 10 students + 10 courses.

## URLs

| Page | URL |
|---|---|
| Home | http://localhost:8080/ |
| List students | http://localhost:8080/students |
| Add student | http://localhost:8080/students/new |
| Edit student | http://localhost:8080/students/edit/{id} |
| Search students by course | http://localhost:8080/students/search?courseName=Mathematics%20101 |
| List courses | http://localhost:8080/courses |
| Add course | http://localhost:8080/courses/new |
| Edit course | http://localhost:8080/courses/edit/{id} |

## Running Tests
```bash
mvn test
```

Tests use H2 in-memory automatically — no MySQL required for tests.

## Building a Runnable JAR
```bash
mvn clean package
java -jar target/studentcourse-0.0.1-SNAPSHOT.jar
```

## Custom Join Query
The required `INNER JOIN` query lives in [`StudentRepository`](src/main/java/com/example/studentcourse/repository/StudentRepository.java):

```java
@Query("SELECT s FROM Student s JOIN s.courses c WHERE c.courseName = :courseName")
List<Student> findStudentsByCourseName(@Param("courseName") String courseName);
```

It is exposed at `GET /students/search?courseName=...` and renders the joined results in `student-list.jsp`.

## Documentation
- [REPORT.md](REPORT.md) — full project report (entity design, implementation, challenges, evaluation criteria)

## Troubleshooting

| Symptom | Fix |
|---|---|
| `Communications link failure` | MySQL isn't running on `localhost:3306` |
| `Access denied for user 'root'` | Update `spring.datasource.password` in `application.properties` |
| `Unknown database 'student_course_db'` | Run `CREATE DATABASE student_course_db;` |
| JSP returns 404 / blank page | Run via `mvn spring-boot:run` (Tomcat Jasper must be on the classpath) |
| Multiple join tables created | Ensure `Course.students` uses `mappedBy = "courses"` |
