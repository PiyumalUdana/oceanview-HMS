<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>Edit Staff - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:700px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-pencil me-2"></i>Edit Staff Member</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <div class="card border-0 shadow-sm"><div class="card-body p-4">
        <form action="staff" method="post"><input type="hidden" name="action" value="update"><input type="hidden" name="userId" value="${staffUser.userId}">
            <div class="mb-3"><label class="form-label fw-semibold">Full Name *</label><input type="text" class="form-control" name="fullName" required value="${staffUser.fullName}"></div>
            <div class="row mb-3">
                <div class="col-md-6"><label class="form-label fw-semibold">Username *</label><input type="text" class="form-control" name="username" required value="${staffUser.username}"></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Role *</label>
                    <select class="form-select" name="role" required><option value="staff" ${staffUser.role == 'staff' ? 'selected' : ''}>Staff</option><option value="admin" ${staffUser.role == 'admin' ? 'selected' : ''}>Admin</option></select>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6"><label class="form-label fw-semibold">Email</label><input type="email" class="form-control" name="email" value="${staffUser.email}"></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Phone</label><input type="text" class="form-control" name="phone" value="${staffUser.phone}"></div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6"><label class="form-label fw-semibold">New Password</label><input type="password" class="form-control" name="password" placeholder="Leave blank to keep current"></div>
                <div class="col-md-6"><label class="form-label fw-semibold">Confirm New Password</label><input type="password" class="form-control" name="confirmPassword" placeholder="Confirm new password"></div>
            </div>
            <div class="d-flex gap-2"><button type="submit" class="btn btn-primary"><i class="bi bi-check-lg me-1"></i>Update</button><a href="staff?action=list" class="btn btn-secondary">Cancel</a></div>
        </form>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

