<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Ocean View Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background: #f0f9ff;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
    </style>
</head>
<body>
<div class="text-center">
    <div style="font-size:80px;">⚠️</div>
    <h2 class="fw-bold mb-3" style="color:#0c4a6e;">Something went wrong</h2>
    <c:if test="${not empty error}">
        <div class="alert alert-danger d-inline-block">${error}</div>
        <br>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger d-inline-block">${errorMessage}</div>
        <br>
    </c:if>
    <a href="dashboard" class="btn btn-primary mt-3">
        <i class="bi bi-house me-1"></i>Go to Dashboard
    </a>
    <a href="auth?action=login" class="btn btn-outline-secondary mt-3">
        <i class="bi bi-box-arrow-in-right me-1"></i>Login
    </a>
</div>
</body>
</html>
