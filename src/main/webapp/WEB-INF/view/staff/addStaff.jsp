<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Add Staff - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:700px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-person-plus me-2"></i>Add New Staff Member</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <div class="card border-0 shadow-sm"><div class="card-body p-4">
        <form action="staff" method="post"><input type="hidden" name="action" value="add">
            <div class="mb-3"><label class="form-label fw-semibold">Full Name *</label><input type="text" class="form-control" name="fullName" required placeholder="Staff full name"></div>
            <div class="row mb-3">
                <div class="col-md-6"><label class="form-label fw-semibold">Username *</label><input type="text" class="form-control" name="username" required placeholder="Login username"></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Role *</label>
                    <select class="form-select" name="role" required><option value="staff">Staff</option><option value="admin">Admin</option></select>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6"><label class="form-label fw-semibold">Email</label><input type="email" class="form-control" name="email" placeholder="email@oceanview.lk"></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Phone</label><input type="text" class="form-control" name="phone" placeholder="0771234567"></div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6"><label class="form-label fw-semibold">Password *</label><input type="password" class="form-control" name="password" required placeholder="Password"></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Confirm Password *</label><input type="password" class="form-control" name="confirmPassword" required placeholder="Confirm password"></div>
            </div>
            <div class="d-flex gap-2"><button type="submit" class="btn btn-primary"><i class="bi bi-check-lg me-1"></i>Add Staff</button><a href="staff?action=list" class="btn btn-secondary">Cancel</a></div>
        </form>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

