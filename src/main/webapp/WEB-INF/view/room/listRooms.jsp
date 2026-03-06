<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Rooms - Ocean View Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>body{background:#f0f9ff;}</style>
</head>
<body>
<jsp:include page="../navbar.jsp"/>
<div class="container-fluid py-4 px-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="fw-bold" style="color:#0c4a6e;"><i class="bi bi-door-open me-2"></i>Room Management</h2>
        <a href="room?action=add" class="btn btn-primary"><i class="bi bi-plus-circle me-1"></i>Add Room</a>
    </div>
    <c:if test="${not empty param.success}"><div class="alert alert-success alert-dismissible fade show">${param.success}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>
    <c:if test="${not empty param.error}"><div class="alert alert-danger alert-dismissible fade show">${param.error}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <div class="card border-0 shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover align-middle">
                    <thead class="table-light">
                        <tr><th>Room #</th><th>Type</th><th>Floor</th><th>Rate/Night</th><th>Status</th><th>Actions</th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="room" items="${rooms}">
                            <tr>
                                <td><strong>${room.roomNumber}</strong></td>
                                <td>${room.typeName}</td>
                                <td>${room.floor}</td>
                                <td>Rs. <fmt:formatNumber value="${room.ratePerNight}" type="number" minFractionDigits="2"/></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${room.status == 'available'}"><span class="badge bg-success">Available</span></c:when>
                                        <c:when test="${room.status == 'occupied'}"><span class="badge bg-warning text-dark">Occupied</span></c:when>
                                        <c:otherwise><span class="badge bg-secondary">Maintenance</span></c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <a href="room?action=view&id=${room.roomId}" class="btn btn-sm btn-outline-info" title="View"><i class="bi bi-eye"></i></a>
                                    <a href="room?action=edit&id=${room.roomId}" class="btn btn-sm btn-outline-primary" title="Edit"><i class="bi bi-pencil"></i></a>
                                    <a href="room?action=delete&id=${room.roomId}" class="btn btn-sm btn-outline-danger" title="Delete" onclick="return confirm('Are you sure?')"><i class="bi bi-trash"></i></a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty rooms}"><tr><td colspan="6" class="text-center text-muted py-4">No rooms found</td></tr></c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body></html>

