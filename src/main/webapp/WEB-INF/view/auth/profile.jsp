<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile - Ocean View Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background: #f0f9ff;
        }
    </style>
</head>
<body>
    <jsp:include page="../navbar.jsp"/>
    <div class="container py-4" style="max-width:600px;">
        <h2 class="fw-bold mb-4" style="color:#0c4a6e;">
            <i class="bi bi-person-circle me-2"></i>My Profile
        </h2>
        <div class="card border-0 shadow-sm">
            <div class="card-body p-4 text-center">
                <div style="font-size:80px;">👤</div>
                <h4 class="fw-bold">${sessionScope.user.fullName}</h4>
                <span class="badge ${sessionScope.role == 'admin' ? 'bg-danger' : 'bg-primary'} mb-3">
                    ${sessionScope.role}
                </span>
                <table class="table table-borderless text-start mt-3">
                    <tr>
                        <th>Username</th>
                        <td>${sessionScope.user.username}</td>
                    </tr>
                    <tr>
                        <th>Email</th>
                        <td>${sessionScope.user.email}</td>
                    </tr>
                    <tr>
                        <th>Phone</th>
                        <td>${sessionScope.user.phone}</td>
                    </tr>
                    <tr>
                        <th>Joined</th>
                        <td>${sessionScope.user.createdAt}</td>
                    </tr>
                </table>
                <a href="dashboard" class="btn btn-primary">
                    <i class="bi bi-house me-1"></i>Back to Dashboard
                </a>
            </div>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
