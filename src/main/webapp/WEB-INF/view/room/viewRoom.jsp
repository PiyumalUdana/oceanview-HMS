<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Room - Ocean View Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>body{background:#f0f9ff;}</style>
</head>
<body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:700px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-door-open me-2"></i>Room Details</h2>
    <div class="card border-0 shadow-sm">
        <div class="card-body p-4">
            <table class="table table-borderless">
                <tr><th style="width:35%">Room Number</th><td><strong>${room.roomNumber}</strong></td></tr>
                <tr><th>Room Type</th><td>${room.typeName}</td></tr>
                <tr><th>Floor</th><td>${room.floor}</td></tr>
                <tr><th>Rate per Night</th><td>Rs. <fmt:formatNumber value="${room.ratePerNight}" type="number" minFractionDigits="2"/></td></tr>
                <tr><th>Status</th><td>
                    <c:choose>
                        <c:when test="${room.status == 'available'}"><span class="badge bg-success">Available</span></c:when>
                        <c:when test="${room.status == 'occupied'}"><span class="badge bg-warning text-dark">Occupied</span></c:when>
                        <c:otherwise><span class="badge bg-secondary">Maintenance</span></c:otherwise>
                    </c:choose>
                </td></tr>
                <tr><th>Description</th><td>${room.description}</td></tr>
            </table>
            <div class="d-flex gap-2">
                <a href="room?action=edit&id=${room.roomId}" class="btn btn-primary"><i class="bi bi-pencil me-1"></i>Edit</a>
                <a href="room?action=list" class="btn btn-secondary">Back to Rooms</a>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body></html>

