<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Print Bill - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
    body { background: white; }
    @media print { .no-print { display: none !important; } body { margin: 0; } }
    .bill-container { max-width: 700px; margin: 30px auto; padding: 40px; border: 2px solid #0c4a6e; }
</style></head><body>
<div class="no-print text-center py-3 bg-light">
    <button onclick="window.print()" class="btn btn-primary"><i class="bi bi-printer me-1"></i>Print Bill</button>
    <a href="bill?action=list" class="btn btn-secondary ms-2">Back to Bills</a>
</div>
<div class="bill-container">
    <div class="text-center mb-4">
        <h2 class="fw-bold" style="color:#0c4a6e;">🏨 OCEAN VIEW RESORT</h2>
        <p>Beach Road, Galle, Sri Lanka<br>Tel: 091-2234567 | Email: info@oceanview.lk</p>
        <hr style="border: 2px solid #0c4a6e;">
        <h4>INVOICE</h4>
        <p>Bill No: <strong>#${bill.billId}</strong> | Date: <fmt:formatDate value="${bill.billDate}" pattern="dd MMM yyyy"/></p>
    </div>
    <div class="row mb-3">
        <div class="col-6"><strong>Guest:</strong> ${bill.guestName}<br><strong>Contact:</strong> ${bill.guestContact}</div>
        <div class="col-6 text-end"><strong>Reservation:</strong> ${bill.reservationNumber}<br><strong>Room:</strong> ${bill.roomNumber} (${bill.roomTypeName})</div>
    </div>
    <div class="row mb-3">
        <div class="col-6"><strong>Check-In:</strong> <fmt:formatDate value="${reservation.checkInDate}" pattern="dd MMM yyyy"/></div>
        <div class="col-6 text-end"><strong>Check-Out:</strong> <fmt:formatDate value="${reservation.checkOutDate}" pattern="dd MMM yyyy"/></div>
    </div>
    <table class="table table-bordered">
        <thead><tr><th>Description</th><th class="text-end">Amount (Rs)</th></tr></thead>
        <tbody>
            <tr><td>Room Charges: ${bill.totalNights} night(s) × Rs. <fmt:formatNumber value="${bill.ratePerNight}" type="number" minFractionDigits="2"/></td>
                <td class="text-end"><fmt:formatNumber value="${bill.roomCharges}" type="number" minFractionDigits="2"/></td></tr>
            <tr><td>Additional Charges</td><td class="text-end"><fmt:formatNumber value="${bill.additionalCharges}" type="number" minFractionDigits="2"/></td></tr>
            <tr><td>Service Tax (10%)</td><td class="text-end"><fmt:formatNumber value="${bill.taxAmount}" type="number" minFractionDigits="2"/></td></tr>
        </tbody>
        <tfoot><tr class="fw-bold"><td>TOTAL AMOUNT</td><td class="text-end fs-5">Rs. <fmt:formatNumber value="${bill.totalAmount}" type="number" minFractionDigits="2"/></td></tr></tfoot>
    </table>
    <c:if test="${not empty bill.notes}"><p><small>Notes: ${bill.notes}</small></p></c:if>
    <div class="text-center mt-4">
        <p class="text-muted">Thank you for staying with us!<br>We hope to see you again soon.</p>
        <hr style="border: 1px solid #0c4a6e;">
        <small class="text-muted">This is a computer-generated bill.</small>
    </div>
</div>
</body></html>

