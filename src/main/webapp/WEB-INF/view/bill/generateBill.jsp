<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Generate Bill - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:700px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-receipt-cutoff me-2"></i>Generate Bill</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <div class="card border-0 shadow-sm mb-3"><div class="card-body p-4">
        <h5 class="mb-3">Reservation: ${reservation.reservationNumber}</h5>
        <div class="row">
            <div class="col-md-6">
                <table class="table table-borderless table-sm">
                    <tr><th>Guest</th><td>${reservation.guestName}</td></tr>
                    <tr><th>Room</th><td>${reservation.roomNumber} (${reservation.roomTypeName})</td></tr>
                    <tr><th>Check-In</th><td><fmt:formatDate value="${reservation.checkInDate}" pattern="dd MMM yyyy"/></td></tr>
                </table>
            </div>
            <div class="col-md-6">
                <table class="table table-borderless table-sm">
                    <tr><th>Check-Out</th><td><fmt:formatDate value="${reservation.checkOutDate}" pattern="dd MMM yyyy"/></td></tr>
                    <tr><th>Nights</th><td><strong>${reservation.nights}</strong></td></tr>
                    <tr><th>Rate/Night</th><td>Rs. <fmt:formatNumber value="${reservation.ratePerNight}" type="number" minFractionDigits="2"/></td></tr>
                </table>
            </div>
        </div>
    </div></div>

    <div class="card border-0 shadow-sm"><div class="card-body p-4">
        <form action="bill" method="post"><input type="hidden" name="action" value="generate"><input type="hidden" name="reservationId" value="${reservation.reservationId}">
            <div class="mb-3"><label class="form-label fw-semibold">Additional Charges (Rs.)</label>
                <input type="number" class="form-control" name="additionalCharges" step="0.01" min="0" value="0" placeholder="Minibar, room service, etc.">
            </div>
            <div class="mb-3"><label class="form-label fw-semibold">Notes</label><textarea class="form-control" name="notes" rows="2" placeholder="Bill notes..."></textarea></div>
            <div class="d-flex gap-2"><button type="submit" class="btn btn-success"><i class="bi bi-receipt me-1"></i>Generate Bill</button><a href="reservation?action=list" class="btn btn-secondary">Cancel</a></div>
        </form>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

