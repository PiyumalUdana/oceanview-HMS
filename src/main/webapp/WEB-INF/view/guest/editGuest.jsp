<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Edit Guest - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:700px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-pencil me-2"></i>Edit Guest</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <div class="card border-0 shadow-sm"><div class="card-body p-4">
        <form action="guest" method="post"><input type="hidden" name="action" value="update"><input type="hidden" name="guestId" value="${guest.guestId}">
            <div class="mb-3"><label class="form-label fw-semibold">Full Name *</label><input type="text" class="form-control" name="name" required value="${guest.name}"></div>
            <div class="mb-3"><label class="form-label fw-semibold">Address *</label><textarea class="form-control" name="address" required rows="2">${guest.address}</textarea></div>
            <div class="row mb-3"><div class="col-md-6"><label class="form-label fw-semibold">Contact Number *</label><input type="text" class="form-control" name="contact" required value="${guest.contact}"></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Email</label><input type="email" class="form-control" name="email" value="${guest.email}"></div></div>
            <div class="mb-3"><label class="form-label fw-semibold">ID / Passport Number</label><input type="text" class="form-control" name="idNumber" value="${guest.idNumber}"></div>
            <div class="d-flex gap-2"><button type="submit" class="btn btn-primary"><i class="bi bi-check-lg me-1"></i>Update Guest</button><a href="guest?action=list" class="btn btn-secondary">Cancel</a></div>
        </form>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

