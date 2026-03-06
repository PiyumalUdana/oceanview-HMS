<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Reservations - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container-fluid py-4 px-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="fw-bold" style="color:#0c4a6e;"><i class="bi bi-calendar-check me-2"></i>Reservations</h2>
        <a href="reservation?action=add" class="btn btn-primary"><i class="bi bi-plus-circle me-1"></i>New Reservation</a>
    </div>
    <c:if test="${not empty param.success}"><div class="alert alert-success alert-dismissible fade show">${param.success}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>
    <c:if test="${not empty param.error}"><div class="alert alert-danger alert-dismissible fade show">${param.error}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>

    <!-- Search & Filter -->
    <div class="card border-0 shadow-sm mb-3"><div class="card-body py-2">
        <div class="row g-2 align-items-center">
            <div class="col-md-6">
                <form action="reservation" method="get" class="d-flex gap-2">
                    <input type="hidden" name="action" value="search">
                    <input type="text" class="form-control" name="keyword" placeholder="Search reservation #, guest, room..." value="${searchKeyword}">
                    <button type="submit" class="btn btn-outline-primary"><i class="bi bi-search"></i></button>
                </form>
            </div>
            <div class="col-md-6 d-flex gap-1 justify-content-end">
                <a href="reservation?action=list" class="btn btn-sm ${empty currentStatus ? 'btn-primary' : 'btn-outline-primary'}">All</a>
                <a href="reservation?action=list&status=confirmed" class="btn btn-sm ${currentStatus == 'confirmed' ? 'btn-info' : 'btn-outline-info'}">Confirmed</a>
                <a href="reservation?action=list&status=checked_in" class="btn btn-sm ${currentStatus == 'checked_in' ? 'btn-warning' : 'btn-outline-warning'}">Checked In</a>
                <a href="reservation?action=list&status=checked_out" class="btn btn-sm ${currentStatus == 'checked_out' ? 'btn-success' : 'btn-outline-success'}">Checked Out</a>
                <a href="reservation?action=list&status=cancelled" class="btn btn-sm ${currentStatus == 'cancelled' ? 'btn-danger' : 'btn-outline-danger'}">Cancelled</a>
            </div>
        </div>
    </div></div>

    <div class="card border-0 shadow-sm"><div class="card-body">
        <div class="table-responsive">
            <table class="table table-hover align-middle">
                <thead class="table-light"><tr><th>Res. #</th><th>Guest</th><th>Room</th><th>Type</th><th>Check-In</th><th>Check-Out</th><th>Status</th><th>Actions</th></tr></thead>
                <tbody>
                    <c:forEach var="res" items="${reservations}">
                        <tr>
                            <td><strong>${res.reservationNumber}</strong></td>
                            <td>${res.guestName}</td>
                            <td>${res.roomNumber}</td>
                            <td><small>${res.roomTypeName}</small></td>
                            <td><fmt:formatDate value="${res.checkInDate}" pattern="dd MMM yyyy"/></td>
                            <td><fmt:formatDate value="${res.checkOutDate}" pattern="dd MMM yyyy"/></td>
                            <td>
                                <c:choose>
                                    <c:when test="${res.status == 'confirmed'}"><span class="badge bg-info">Confirmed</span></c:when>
                                    <c:when test="${res.status == 'checked_in'}"><span class="badge bg-warning text-dark">Checked In</span></c:when>
                                    <c:when test="${res.status == 'checked_out'}"><span class="badge bg-success">Checked Out</span></c:when>
                                    <c:otherwise><span class="badge bg-danger">Cancelled</span></c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <a href="reservation?action=view&id=${res.reservationId}" class="btn btn-sm btn-outline-info" title="View"><i class="bi bi-eye"></i></a>
                                <c:if test="${res.status == 'confirmed'}">
                                    <a href="reservation?action=checkin&id=${res.reservationId}" class="btn btn-sm btn-outline-success" title="Check In" onclick="return confirm('Check in this guest?')"><i class="bi bi-box-arrow-in-right"></i></a>
                                    <a href="reservation?action=edit&id=${res.reservationId}" class="btn btn-sm btn-outline-primary" title="Edit"><i class="bi bi-pencil"></i></a>
                                    <a href="reservation?action=cancel&id=${res.reservationId}" class="btn btn-sm btn-outline-danger" title="Cancel" onclick="return confirm('Cancel this reservation?')"><i class="bi bi-x-circle"></i></a>
                                </c:if>
                                <c:if test="${res.status == 'checked_in'}">
                                    <a href="reservation?action=checkout&id=${res.reservationId}" class="btn btn-sm btn-outline-warning" title="Check Out" onclick="return confirm('Check out this guest? A bill will be generated.')"><i class="bi bi-box-arrow-right"></i></a>
                                </c:if>
                                <c:if test="${res.status == 'checked_out'}">
                                    <a href="bill?action=generate&reservationId=${res.reservationId}" class="btn btn-sm btn-outline-success" title="View Bill"><i class="bi bi-receipt"></i></a>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty reservations}"><tr><td colspan="8" class="text-center text-muted py-4">No reservations found</td></tr></c:if>
                </tbody>
            </table>
        </div>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

