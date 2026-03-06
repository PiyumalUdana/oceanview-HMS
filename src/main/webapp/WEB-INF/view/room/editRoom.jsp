<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Room - Ocean View Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>body{background:#f0f9ff;}</style>
</head>
<body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:700px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-pencil me-2"></i>Edit Room</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <div class="card border-0 shadow-sm">
        <div class="card-body p-4">
            <form action="room" method="post">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="roomId" value="${room.roomId}">
                <div class="mb-3"><label class="form-label fw-semibold">Room Number *</label><input type="text" class="form-control" name="roomNumber" required value="${room.roomNumber}"></div>
                <div class="mb-3"><label class="form-label fw-semibold">Room Type *</label>
                    <select class="form-select" name="typeId" required>
                        <c:forEach var="type" items="${roomTypes}"><option value="${type.typeId}" ${type.typeId == room.typeId ? 'selected' : ''}>${type.typeName} - Rs. ${type.ratePerNight}/night</option></c:forEach>
                    </select>
                </div>
                <div class="mb-3"><label class="form-label fw-semibold">Floor *</label><input type="number" class="form-control" name="floor" required min="1" value="${room.floor}"></div>
                <div class="mb-3"><label class="form-label fw-semibold">Status *</label>
                    <select class="form-select" name="status" required>
                        <option value="available" ${room.status == 'available' ? 'selected' : ''}>Available</option>
                        <option value="occupied" ${room.status == 'occupied' ? 'selected' : ''}>Occupied</option>
                        <option value="maintenance" ${room.status == 'maintenance' ? 'selected' : ''}>Maintenance</option>
                    </select>
                </div>
                <div class="mb-3"><label class="form-label fw-semibold">Description</label><textarea class="form-control" name="description" rows="3">${room.description}</textarea></div>
                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary"><i class="bi bi-check-lg me-1"></i>Update Room</button>
                    <a href="room?action=list" class="btn btn-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body></html>

