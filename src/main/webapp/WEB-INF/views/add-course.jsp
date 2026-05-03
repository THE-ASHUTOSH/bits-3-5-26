<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Course</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow">
                <div class="card-header bg-primary text-white">
                    <h3 class="mb-0">Add New Course</h3>
                </div>
                <div class="card-body">
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">${error}</div>
                    </c:if>

                    <form:form action="/courses/save" method="post" modelAttribute="course">
                        <div class="mb-3">
                            <label class="form-label">Course Name</label>
                            <form:input path="courseName" class="form-control" required="true"/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Duration</label>
                            <form:input path="duration" class="form-control" required="true"/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Instructor Name</label>
                            <form:input path="instructorName" class="form-control" required="true"/>
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary">Save Course</button>
                            <a href="/courses" class="btn btn-secondary">Cancel</a>
                        </div>
                    </form:form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
