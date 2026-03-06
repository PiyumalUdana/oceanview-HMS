<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html lang="en"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0"><title>View Staff - Ocean View Resort</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"><link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet"><style>body{background:#f0f9ff;}</style></head><body>
<jsp:include page="../navbar.jsp"/>
<div class="container py-4" style="max-width:700px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;"><i class="bi bi-person me-2"></i>Staff Details</h2>
    <div class="card border-0 shadow-sm"><div class="card-body p-4">
        <table class="table table-borderless">
            <tr><th style="width:35%">Full Name</th><td><strong>${staffUser.fullName}</strong></td></tr>
            <tr><th>Username</th><td>${staffUser.username}</td></tr>
            <tr><th>Role</th><td><span class="badge ${staffUser.role == 'admin' ? 'bg-danger' : 'bg-primary'}">${staffUser.role}</span></td></tr>
            <tr><th>Email</th><td>${staffUser.email}</td></tr>
            <tr><th>Phone</th><td>${staffUser.phone}</td></tr>
            <tr><th>Created</th><td>${staffUser.createdAt}</td></tr>
        </table>
        <div class="d-flex gap-2"><a href="staff?action=edit&id=${staffUser.userId}" class="btn btn-primary"><i class="bi bi-pencil me-1"></i>Edit</a><a href="staff?action=list" class="btn btn-secondary">Back</a></div>
    </div></div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script></body></html>

