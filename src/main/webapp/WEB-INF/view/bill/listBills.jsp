<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Bills - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container-fluid py-4 px-4">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-receipt me-2"></i>Bill History</h2>
    <c:if test="${not empty param.success}"><div class="alert alert-success alert-dismissible fade show">${param.success}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>

    <div class="card border-0 shadow-sm mb-3"><div class="card-body py-2">
        <form action="bill" method="get" class="d-flex gap-2">
            <input type="hidden" name="action" value="search">
            <input type="text" class="form-control" name="keyword" placeholder="Search by reservation #, guest name, or room..." value="${searchKeyword}">
            <button type="submit" class="btn btn-outline-primary"><i class="bi bi-search"></i></button>
            <a href="bill?action=list" class="btn btn-outline-secondary">Clear</a>
        </form>
    </div></div>

    <div class="card border-0 shadow-sm"><div class="card-body">
        <div class="table-responsive">
            <table class="table table-hover align-middle">
                <thead class="table-light"><tr><th>Bill #</th><th>Reservation</th><th>Guest</th><th>Room</th><th>Nights</th><th>Total (Rs)</th><th>Status</th><th>Date</th><th>Actions</th></tr></thead>
                <tbody>
                    <c:forEach var="bill" items="${bills}">
                        <tr>
                            <td><strong>#${bill.billId}</strong></td>
                            <td>${bill.reservationNumber}</td>
                            <td>${bill.guestName}</td>
                            <td>${bill.roomNumber} (${bill.roomTypeName})</td>
                            <td>${bill.totalNights}</td>
                            <td><strong><fmt:formatNumber value="${bill.totalAmount}" type="number" minFractionDigits="2"/></strong></td>
                            <td>
                                <c:choose>
                                    <c:when test="${bill.status == 'paid'}"><span class="badge bg-success">Paid</span></c:when>
                                    <c:when test="${bill.status == 'pending'}"><span class="badge bg-warning text-dark">Pending</span></c:when>
                                    <c:otherwise><span class="badge bg-danger">Cancelled</span></c:otherwise>
                                </c:choose>
                            </td>
                            <td><small><fmt:formatDate value="${bill.billDate}" pattern="dd MMM yyyy"/></small></td>
                            <td>
                                <a href="bill?action=view&id=${bill.billId}" class="btn btn-sm btn-outline-info"><i class="bi bi-eye"></i></a>
                                <a href="bill?action=print&id=${bill.billId}" class="btn btn-sm btn-outline-secondary"><i class="bi bi-printer"></i></a>
                                <c:if test="${bill.status == 'pending'}">
                                    <a href="bill?action=markPaid&id=${bill.billId}" class="btn btn-sm btn-outline-success" onclick="return confirm('Mark as paid?')"><i class="bi bi-check-circle"></i></a>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty bills}"><tr><td colspan="9" class="text-center text-muted py-4">No bills found</td></tr></c:if>
                </tbody>
            </table>
        </div>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

