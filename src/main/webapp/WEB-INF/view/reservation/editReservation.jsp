<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Edit Reservation - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:750px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-pencil me-2"></i>Edit Reservation - ${reservation.reservationNumber}</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <div class="card border-0 shadow-sm"><div class="card-body p-4">
        <form action="reservation" method="post"><input type="hidden" name="action" value="update"><input type="hidden" name="reservationId" value="${reservation.reservationId}">
            <div class="mb-3"><label class="form-label fw-semibold">Guest *</label>
                <select class="form-select" name="guestId" required>
                    <c:forEach var="guest" items="${guests}"><option value="${guest.guestId}" ${guest.guestId == reservation.guestId ? 'selected' : ''}>${guest.name} (${guest.contact})</option></c:forEach>
                </select>
            </div>
            <div class="mb-3"><label class="form-label fw-semibold">Room *</label>
                <select class="form-select" name="roomId" required>
                    <c:forEach var="room" items="${rooms}"><option value="${room.roomId}" ${room.roomId == reservation.roomId ? 'selected' : ''}>Room ${room.roomNumber} - ${room.typeName} (${room.status})</option></c:forEach>
                </select>
            </div>
            <div class="row mb-3">
                <div class="col-md-6"><label class="form-label fw-semibold">Check-In Date *</label><input type="date" class="form-control" name="checkInDate" required value="${reservation.checkInDate}"></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Check-Out Date *</label><input type="date" class="form-control" name="checkOutDate" required value="${reservation.checkOutDate}"></div>
            </div>
            <div class="mb-3"><label class="form-label fw-semibold">Notes</label><textarea class="form-control" name="notes" rows="2">${reservation.notes}</textarea></div>
            <div class="d-flex gap-2"><button type="submit" class="btn btn-primary"><i class="bi bi-check-lg me-1"></i>Update</button><a href="reservation?action=list" class="btn btn-secondary">Cancel</a></div>
        </form>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

