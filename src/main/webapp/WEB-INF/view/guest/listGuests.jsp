<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Guests - Ocean View Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>body{background:#f0f9ff;}</style>
</head>
<body>
<jsp:include page="../navbar.jsp"/>
<div class="container-fluid py-4 px-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="fw-bold" style="color:#0c4a6e;"><i class="bi bi-people me-2"></i>Guest Management</h2>
        <a href="guest?action=add" class="btn btn-primary"><i class="bi bi-plus-circle me-1"></i>Add Guest</a>
    </div>
    <c:if test="${not empty param.success}"><div class="alert alert-success alert-dismissible fade show">${param.success}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>
    <c:if test="${not empty param.error}"><div class="alert alert-danger alert-dismissible fade show">${param.error}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div></c:if>

    <div class="card border-0 shadow-sm mb-3">
        <div class="card-body py-2">
            <form action="guest" method="get" class="d-flex gap-2">
                <input type="hidden" name="action" value="search">
                <input type="text" class="form-control" name="keyword" placeholder="Search by name, contact, email, or ID..." value="${searchKeyword}">
                <button type="submit" class="btn btn-outline-primary"><i class="bi bi-search"></i></button>
                <a href="guest?action=list" class="btn btn-outline-secondary">Clear</a>
            </form>
        </div>
    </div>

    <div class="card border-0 shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover align-middle">
                    <thead class="table-light"><tr><th>Name</th><th>Contact</th><th>Email</th><th>ID Number</th><th>Address</th><th>Actions</th></tr></thead>
                    <tbody>
                        <c:forEach var="guest" items="${guests}">
                            <tr>
                                <td><strong>${guest.name}</strong></td>
                                <td>${guest.contact}</td>
                                <td>${guest.email}</td>
                                <td>${guest.idNumber}</td>
                                <td><small>${guest.address}</small></td>
                                <td>
                                    <a href="guest?action=view&id=${guest.guestId}" class="btn btn-sm btn-outline-info"><i class="bi bi-eye"></i></a>
                                    <a href="guest?action=edit&id=${guest.guestId}" class="btn btn-sm btn-outline-primary"><i class="bi bi-pencil"></i></a>
                                    <a href="guest?action=delete&id=${guest.guestId}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Are you sure?')"><i class="bi bi-trash"></i></a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty guests}"><tr><td colspan="6" class="text-center text-muted py-4">No guests found</td></tr></c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body></html>

