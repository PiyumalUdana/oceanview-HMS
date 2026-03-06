<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>New Reservation - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:750px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-calendar-plus me-2"></i>New Reservation</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <div class="card border-0 shadow-sm"><div class="card-body p-4">
        <form action="reservation" method="post"><input type="hidden" name="action" value="add">
            <div class="mb-3"><label class="form-label fw-semibold">Reservation Number</label>
                <input type="text" class="form-control" value="${reservationNumber}" readonly style="background:#e2e8f0;">
            </div>
            <div class="mb-3"><label class="form-label fw-semibold">Guest *</label>
                <select class="form-select" name="guestId" required>
                    <option value="">Select Guest</option>
                    <c:forEach var="guest" items="${guests}"><option value="${guest.guestId}">${guest.name} (${guest.contact})</option></c:forEach>
                </select>
                <div class="form-text"><a href="guest?action=add">Register a new guest</a></div>
            </div>
            <div class="mb-3"><label class="form-label fw-semibold">Room *</label>
                <select class="form-select" name="roomId" required>
                    <option value="">Select Available Room</option>
                    <c:forEach var="room" items="${availableRooms}"><option value="${room.roomId}">Room ${room.roomNumber} - ${room.typeName} (Rs. <fmt:formatNumber value="${room.ratePerNight}" type="number" minFractionDigits="2"/>/night)</option></c:forEach>
                </select>
            </div>
            <div class="row mb-3">
                <div class="col-md-6"><label class="form-label fw-semibold">Check-In Date *</label><input type="date" class="form-control" name="checkInDate" required></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Check-Out Date *</label><input type="date" class="form-control" name="checkOutDate" required></div>
            </div>
            <div class="mb-3"><label class="form-label fw-semibold">Notes</label><textarea class="form-control" name="notes" rows="2" placeholder="Special requests or notes..."></textarea></div>
            <div class="d-flex gap-2"><button type="submit" class="btn btn-primary"><i class="bi bi-check-lg me-1"></i>Create Reservation</button><a href="reservation?action=list" class="btn btn-secondary">Cancel</a></div>
        </form>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

