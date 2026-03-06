<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ocean View Resort - Room Reservation System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body { background: linear-gradient(135deg, #0c4a6e 0%, #0369a1 50%, #0ea5e9 100%); min-height: 100vh; display: flex; align-items: center; justify-content: center; }
        .welcome-container { background: rgba(255,255,255,0.95); backdrop-filter: blur(10px); padding: 50px; border-radius: 20px; box-shadow: 0 20px 60px rgba(0,0,0,0.3); text-align: center; max-width: 550px; width: 90%; }
        .welcome-container h1 { color: #0c4a6e; font-weight: 700; }
        .welcome-container .subtitle { color: #64748b; font-size: 1.1rem; line-height: 1.6; }
        .btn-ocean { background: linear-gradient(135deg, #0c4a6e, #0ea5e9); color: white; padding: 12px 32px; border-radius: 10px; border: none; font-size: 1.1rem; transition: all 0.3s; }
        .btn-ocean:hover { transform: translateY(-3px); box-shadow: 0 8px 25px rgba(14,165,233,0.4); color: white; }
    </style>
</head>
<body>
    <div class="welcome-container">
        <div style="font-size: 60px;">🏨</div>
        <h1 class="mb-2">Ocean View Resort</h1>
        <p class="subtitle mb-4">Welcome to the Room Reservation Management System for Ocean View Resort, Galle. Manage rooms, reservations, and billing efficiently.</p>
        <div class="d-flex gap-3 justify-content-center">
            <a href="auth?action=login" class="btn btn-ocean"><i class="bi bi-box-arrow-in-right me-2"></i>Login</a>
            <a href="dashboard?action=help" class="btn btn-outline-dark"><i class="bi bi-question-circle me-2"></i>Help</a>
        </div>
        <div class="mt-4 text-muted small">
            <p>&copy; 2025 Ocean View Resort, Galle, Sri Lanka</p>
        </div>
    </div>
</body>
</html>
