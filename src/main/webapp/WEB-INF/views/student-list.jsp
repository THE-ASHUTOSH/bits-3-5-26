<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .table-hover tbody tr:hover { background-color: #f5f5f5; }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="/">SCMS</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav me-auto">
                <li class="nav-item"><a class="nav-link active" href="/students">Students</a></li>
                <li class="nav-item"><a class="nav-link" href="/courses">Courses</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Students List</h2>
        <a href="/students/new" class="btn btn-primary">Add New Student</a>
    </div>

    <form action="/students/search" method="get" class="mb-3">
        <div class="input-group">
            <input type="text" name="courseName" class="form-control" placeholder="Search by Course Name...">
            <button class="btn btn-outline-secondary" type="submit">Search</button>
            <a href="/students" class="btn btn-outline-danger">Clear</a>
        </div>
    </form>

    <table class="table table-bordered table-hover shadow-sm rounded">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone Number</th>
            <th>Address</th>
            <th>Enrolled Courses</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${students}" var="student">
            <tr>
                <td>${student.studentId}</td>
                <td>${student.name}</td>
                <td>${student.email}</td>
                <td>${student.phoneNumber}</td>
                <td>${student.address}</td>
                <td>
                    <ul class="list-unstyled mb-0">
                        <c:forEach items="${student.courses}" var="course">
                            <li><span class="badge bg-info text-dark">${course.courseName}</span></li>
                        </c:forEach>
                    </ul>
                </td>
                <td>
                    <a href="/students/edit/${student.studentId}" class="btn btn-sm btn-warning">Edit</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
