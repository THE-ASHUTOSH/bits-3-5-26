<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Student</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow">
                <div class="card-header bg-warning">
                    <h3 class="mb-0">Edit Student</h3>
                </div>
                <div class="card-body">
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">${error}</div>
                    </c:if>

                    <form:form action="/students/update" method="post" modelAttribute="student">
                        <form:hidden path="studentId"/>
                        <div class="mb-3">
                            <label class="form-label">Name</label>
                            <form:input path="name" class="form-control" required="true"/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Email</label>
                            <form:input type="email" path="email" class="form-control" required="true"/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Phone Number</label>
                            <form:input path="phoneNumber" class="form-control" required="true"/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Address</label>
                            <form:textarea path="address" class="form-control" required="true"/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Select Courses</label>
                            <form:select path="courses" class="form-select" multiple="true" required="true">
                                <form:options items="${allCourses}" itemValue="courseId" itemLabel="courseName"/>
                            </form:select>
                            <small class="form-text text-muted">Hold Ctrl/Cmd to select multiple courses</small>
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-warning">Update Student</button>
                            <a href="/students" class="btn btn-secondary">Cancel</a>
                        </div>
                    </form:form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
