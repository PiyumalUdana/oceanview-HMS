<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Reservation Details - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:750px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-calendar-check me-2"></i>Reservation ${reservation.reservationNumber}</h2>
    <div class="card border-0 shadow-sm"><div class="card-body p-4">
        <div class="row">
            <div class="col-md-6">
                <h6 class="text-muted">Reservation Info</h6>
                <table class="table table-borderless table-sm">
                    <tr><th>Reservation #</th><td><strong>${reservation.reservationNumber}</strong></td></tr>
                    <tr><th>Status</th><td>
                        <c:choose>
                            <c:when test="${reservation.status == 'confirmed'}"><span class="badge bg-info">Confirmed</span></c:when>
                            <c:when test="${reservation.status == 'checked_in'}"><span class="badge bg-warning text-dark">Checked In</span></c:when>
                            <c:when test="${reservation.status == 'checked_out'}"><span class="badge bg-success">Checked Out</span></c:when>
                            <c:otherwise><span class="badge bg-danger">Cancelled</span></c:otherwise>
                        </c:choose>
                    </td></tr>
                    <tr><th>Check-In</th><td><fmt:formatDate value="${reservation.checkInDate}" pattern="dd MMM yyyy"/></td></tr>
                    <tr><th>Check-Out</th><td><fmt:formatDate value="${reservation.checkOutDate}" pattern="dd MMM yyyy"/></td></tr>
                    <tr><th>Nights</th><td>${reservation.nights}</td></tr>
                    <tr><th>Created By</th><td>${reservation.createdByUsername}</td></tr>
                </table>
            </div>
            <div class="col-md-6">
                <h6 class="text-muted">Guest & Room Info</h6>
                <table class="table table-borderless table-sm">
                    <tr><th>Guest Name</th><td><strong>${reservation.guestName}</strong></td></tr>
                    <tr><th>Contact</th><td>${reservation.guestContact}</td></tr>
                    <tr><th>Room</th><td>${reservation.roomNumber}</td></tr>
                    <tr><th>Room Type</th><td>${reservation.roomTypeName}</td></tr>
                    <tr><th>Rate/Night</th><td>Rs. <fmt:formatNumber value="${reservation.ratePerNight}" type="number" minFractionDigits="2"/></td></tr>
                    <tr><th>Notes</th><td>${reservation.notes}</td></tr>
                </table>
            </div>
        </div>
        <hr>
        <div class="d-flex gap-2 flex-wrap">
            <c:if test="${reservation.status == 'confirmed'}">
                <a href="reservation?action=checkin&id=${reservation.reservationId}" class="btn btn-success" onclick="return confirm('Check in this guest?')"><i class="bi bi-box-arrow-in-right me-1"></i>Check In</a>
                <a href="reservation?action=edit&id=${reservation.reservationId}" class="btn btn-primary"><i class="bi bi-pencil me-1"></i>Edit</a>
                <a href="reservation?action=cancel&id=${reservation.reservationId}" class="btn btn-danger" onclick="return confirm('Cancel?')"><i class="bi bi-x-circle me-1"></i>Cancel</a>
            </c:if>
            <c:if test="${reservation.status == 'checked_in'}">
                <a href="reservation?action=checkout&id=${reservation.reservationId}" class="btn btn-warning" onclick="return confirm('Check out? A bill will be generated.')"><i class="bi bi-box-arrow-right me-1"></i>Check Out</a>
            </c:if>
            <c:if test="${reservation.status == 'checked_out'}">
                <a href="bill?action=generate&reservationId=${reservation.reservationId}" class="btn btn-success"><i class="bi bi-receipt me-1"></i>View Bill</a>
            </c:if>
            <a href="reservation?action=list" class="btn btn-secondary">Back</a>
        </div>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

