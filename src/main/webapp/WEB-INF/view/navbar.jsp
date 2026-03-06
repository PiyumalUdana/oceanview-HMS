<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- Shared Navbar for Ocean View Resort -->
<nav class="navbar navbar-expand-lg navbar-dark" style="background: linear-gradient(135deg, #0c4a6e, #0369a1);">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold" href="dashboard">🏨 Ocean View Resort</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item"><a class="nav-link" href="dashboard"><i class="bi bi-speedometer2 me-1"></i>Dashboard</a></li>
                <li class="nav-item"><a class="nav-link" href="room?action=list"><i class="bi bi-door-open me-1"></i>Rooms</a></li>
                <li class="nav-item"><a class="nav-link" href="guest?action=list"><i class="bi bi-people me-1"></i>Guests</a></li>
                <li class="nav-item"><a class="nav-link" href="reservation?action=list"><i class="bi bi-calendar-check me-1"></i>Reservations</a></li>
                <li class="nav-item"><a class="nav-link" href="bill?action=list"><i class="bi bi-receipt me-1"></i>Bills</a></li>
                <c:if test="${sessionScope.role == 'admin'}">
                    <li class="nav-item"><a class="nav-link" href="staff?action=list"><i class="bi bi-person-gear me-1"></i>Staff</a></li>
                </c:if>
                <li class="nav-item"><a class="nav-link" href="dashboard?action=help"><i class="bi bi-question-circle me-1"></i>Help</a></li>
            </ul>
            <ul class="navbar-nav">
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown">
                        <i class="bi bi-person-circle me-1"></i>${sessionScope.fullName != null ? sessionScope.fullName : sessionScope.username}
                    </a>
                    <ul class="dropdown-menu dropdown-menu-end">
                        <li><span class="dropdown-item-text text-muted small">Role: ${sessionScope.role}</span></li>
                        <li><hr class="dropdown-divider"></li>
                        <li><a class="dropdown-item" href="auth?action=profile"><i class="bi bi-person me-2"></i>Profile</a></li>
                        <li><a class="dropdown-item text-danger" href="auth?action=logout"><i class="bi bi-box-arrow-right me-2"></i>Logout</a></li>
                    </ul>
                </li>
            </ul>
        </div>
    </div>
</nav>

