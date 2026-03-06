<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Ocean View Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body { background: #f0f9ff; }
        .stat-card { border: none; border-radius: 15px; box-shadow: 0 4px 15px rgba(0,0,0,0.08); transition: transform 0.3s; }
        .stat-card:hover { transform: translateY(-5px); }
        .stat-icon { width: 60px; height: 60px; border-radius: 12px; display: flex; align-items: center; justify-content: center; font-size: 24px; }
        .menu-card { border: none; border-radius: 15px; box-shadow: 0 4px 15px rgba(0,0,0,0.08); transition: all 0.3s; text-decoration: none; color: inherit; }
        .menu-card:hover { transform: translateY(-5px); box-shadow: 0 8px 25px rgba(0,0,0,0.15); color: inherit; }
        .menu-icon { font-size: 40px; margin-bottom: 10px; }
    </style>
</head>
<body>
    <jsp:include page="navbar.jsp"/>

    <div class="container-fluid py-4 px-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h2 class="fw-bold" style="color: #0c4a6e;">Dashboard</h2>
                <p class="text-muted mb-0">Welcome back, ${sessionScope.fullName}!</p>
            </div>
            <span class="badge bg-info fs-6"><i class="bi bi-calendar me-1"></i><fmt:formatDate value="<%= new java.util.Date() %>" pattern="EEEE, dd MMM yyyy"/></span>
        </div>

        <c:if test="${not empty param.success}"><div class="alert alert-success alert-dismissible fade show">${param.success}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>
        <c:if test="${not empty error}"><div class="alert alert-danger alert-dismissible fade show">${error}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>

        <!-- Statistics Cards -->
        <div class="row g-4 mb-4">
            <div class="col-xl-2 col-md-4 col-sm-6">
                <div class="card stat-card h-100">
                    <div class="card-body d-flex align-items-center">
                        <div class="stat-icon bg-primary bg-opacity-10 text-primary me-3"><i class="bi bi-door-open"></i></div>
                        <div><div class="fs-4 fw-bold">${totalRooms}</div><div class="text-muted small">Total Rooms</div></div>
                    </div>
                </div>
            </div>
            <div class="col-xl-2 col-md-4 col-sm-6">
                <div class="card stat-card h-100">
                    <div class="card-body d-flex align-items-center">
                        <div class="stat-icon bg-success bg-opacity-10 text-success me-3"><i class="bi bi-check-circle"></i></div>
                        <div><div class="fs-4 fw-bold">${availableRooms}</div><div class="text-muted small">Available</div></div>
                    </div>
                </div>
            </div>
            <div class="col-xl-2 col-md-4 col-sm-6">
                <div class="card stat-card h-100">
                    <div class="card-body d-flex align-items-center">
                        <div class="stat-icon bg-warning bg-opacity-10 text-warning me-3"><i class="bi bi-person-check"></i></div>
                        <div><div class="fs-4 fw-bold">${occupiedRooms}</div><div class="text-muted small">Occupied</div></div>
                    </div>
                </div>
            </div>
            <div class="col-xl-2 col-md-4 col-sm-6">
                <div class="card stat-card h-100">
                    <div class="card-body d-flex align-items-center">
                        <div class="stat-icon bg-info bg-opacity-10 text-info me-3"><i class="bi bi-calendar-check"></i></div>
                        <div><div class="fs-4 fw-bold">${activeReservations}</div><div class="text-muted small">Active Res.</div></div>
                    </div>
                </div>
            </div>
            <div class="col-xl-2 col-md-4 col-sm-6">
                <div class="card stat-card h-100">
                    <div class="card-body d-flex align-items-center">
                        <div class="stat-icon bg-secondary bg-opacity-10 text-secondary me-3"><i class="bi bi-receipt"></i></div>
                        <div><div class="fs-4 fw-bold">${totalBills}</div><div class="text-muted small">Total Bills</div></div>
                    </div>
                </div>
            </div>
            <div class="col-xl-2 col-md-4 col-sm-6">
                <div class="card stat-card h-100">
                    <div class="card-body d-flex align-items-center">
                        <div class="stat-icon bg-danger bg-opacity-10 text-danger me-3"><i class="bi bi-currency-dollar"></i></div>
                        <div><div class="fs-4 fw-bold"><fmt:formatNumber value="${totalRevenue}" type="number" minFractionDigits="0" maxFractionDigits="0"/></div><div class="text-muted small">Revenue (Rs)</div></div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Quick Actions -->
        <h5 class="fw-bold mb-3" style="color: #0c4a6e;">Quick Actions</h5>
        <div class="row g-4 mb-4">
            <div class="col-lg-3 col-md-6">
                <a href="reservation?action=add" class="card menu-card h-100 text-center p-4">
                    <div class="menu-icon text-primary">📋</div>
                    <h5 class="fw-bold">New Reservation</h5>
                    <p class="text-muted small mb-0">Create a new room reservation</p>
                </a>
            </div>
            <div class="col-lg-3 col-md-6">
                <a href="room?action=list" class="card menu-card h-100 text-center p-4">
                    <div class="menu-icon text-success">🛏️</div>
                    <h5 class="fw-bold">Room Management</h5>
                    <p class="text-muted small mb-0">Add, edit, and manage rooms</p>
                </a>
            </div>
            <div class="col-lg-3 col-md-6">
                <a href="guest?action=list" class="card menu-card h-100 text-center p-4">
                    <div class="menu-icon text-info">👥</div>
                    <h5 class="fw-bold">Guest Management</h5>
                    <p class="text-muted small mb-0">Register and manage guests</p>
                </a>
            </div>
            <div class="col-lg-3 col-md-6">
                <a href="bill?action=list" class="card menu-card h-100 text-center p-4">
                    <div class="menu-icon text-warning">💰</div>
                    <h5 class="fw-bold">Billing & History</h5>
                    <p class="text-muted small mb-0">View bills and payment history</p>
                </a>
            </div>
        </div>

        <div class="row g-4">
            <c:if test="${sessionScope.role == 'admin'}">
                <div class="col-lg-3 col-md-6">
                    <a href="staff?action=list" class="card menu-card h-100 text-center p-4">
                        <div class="menu-icon text-danger">👤</div>
                        <h5 class="fw-bold">Staff Management</h5>
                        <p class="text-muted small mb-0">Manage system users (Admin)</p>
                    </a>
                </div>
            </c:if>
            <div class="col-lg-3 col-md-6">
                <a href="dashboard?action=help" class="card menu-card h-100 text-center p-4">
                    <div class="menu-icon text-secondary">❓</div>
                    <h5 class="fw-bold">Help & Support</h5>
                    <p class="text-muted small mb-0">System usage guidelines</p>
                </a>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
