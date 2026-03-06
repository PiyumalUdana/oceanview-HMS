<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Help - Ocean View Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background: #f0f9ff;
        }
    </style>
</head>
<body>
<jsp:include page="navbar.jsp"/>
<div class="container py-4" style="max-width:900px;">
    <h2 class="fw-bold mb-4" style="color:#0c4a6e;">
        <i class="bi bi-question-circle me-2"></i>Help & System Guide
    </h2>

    <div class="accordion" id="helpAccordion">
        <div class="accordion-item border-0 shadow-sm mb-2">
            <h2 class="accordion-header">
                <button class="accordion-button" type="button" data-bs-toggle="collapse" data-bs-target="#h1">
                    <i class="bi bi-box-arrow-in-right me-2"></i>1. Login & Authentication
                </button>
            </h2>
            <div id="h1" class="accordion-collapse collapse show" data-bs-parent="#helpAccordion">
                <div class="accordion-body">
                    <p>Use your assigned <strong>username</strong> and <strong>password</strong> to access the system. Contact your administrator if you need credentials.</p>
                    <ul>
                        <li><strong>Admin</strong> users can manage staff, rooms, guests, reservations, and bills.</li>
                        <li><strong>Staff</strong> users can manage rooms, guests, reservations, and bills.</li>
                    </ul>
                </div>
            </div>
        </div>
        <div class="accordion-item border-0 shadow-sm mb-2">
            <h2 class="accordion-header">
                <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target="#h2">
                    <i class="bi bi-door-open me-2"></i>2. Room Management
                </button>
            </h2>
            <div id="h2" class="accordion-collapse collapse" data-bs-parent="#helpAccordion">
                <div class="accordion-body">
                    <p>Navigate to <strong>Rooms</strong> to manage hotel rooms.</p>
                    <ul>
                        <li><strong>Add Room:</strong> Enter room number, select room type, floor, and description.</li>
                        <li><strong>Edit Room:</strong> Modify room details or change status (Available/Occupied/Maintenance).</li>
                        <li><strong>Delete Room:</strong> Remove a room (cannot delete rooms with active reservations).</li>
                    </ul>
                    <p>Room types include: Standard, Deluxe, Suite, Penthouse, and Family rooms with different rates.</p>
                </div>
            </div>
        </div>
        <div class="accordion-item border-0 shadow-sm mb-2">
            <h2 class="accordion-header">
                <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target="#h3">
                    <i class="bi bi-people me-2"></i>3. Guest Management
                </button>
            </h2>
            <div id="h3" class="accordion-collapse collapse" data-bs-parent="#helpAccordion">
                <div class="accordion-body">
                    <p>Navigate to <strong>Guests</strong> to register and manage guest information.</p>
                    <ul>
                        <li><strong>Register Guest:</strong> Enter name, address, contact, email, and ID number.</li>
                        <li><strong>Search:</strong> Search guests by name, contact, email, or ID number.</li>
                        <li>Guests must be registered before creating a reservation.</li>
                    </ul>
                </div>
            </div>
        </div>
        <div class="accordion-item border-0 shadow-sm mb-2">
            <h2 class="accordion-header">
                <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target="#h4">
                    <i class="bi bi-calendar-check me-2"></i>4. Reservation Management
                </button>
            </h2>
            <div id="h4" class="accordion-collapse collapse" data-bs-parent="#helpAccordion">
                <div class="accordion-body">
                    <p>Navigate to <strong>Reservations</strong> to manage room bookings.</p>
                    <ul>
                        <li><strong>New Reservation:</strong> Select guest, available room, check-in/out dates.</li>
                        <li><strong>Check-In:</strong> When guest arrives, click the check-in button. Room status changes to occupied.</li>
                        <li><strong>Check-Out:</strong> When guest departs, click check-out. You'll be directed to generate a bill.</li>
                        <li><strong>Cancel:</strong> Cancel a confirmed reservation. Room becomes available again.</li>
                        <li><strong>Filter:</strong> Filter reservations by status (Confirmed, Checked In, Checked Out, Cancelled).</li>
                        <li><strong>Search:</strong> Search by reservation number, guest name, contact, or room number.</li>
                    </ul>
                    <div class="alert alert-info">
                        <strong>Workflow:</strong> Confirmed → Check In → Check Out → Generate Bill
                    </div>
                </div>
            </div>
        </div>
        <div class="accordion-item border-0 shadow-sm mb-2">
            <h2 class="accordion-header">
                <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target="#h5">
                    <i class="bi bi-receipt me-2"></i>5. Billing
                </button>
            </h2>
            <div id="h5" class="accordion-collapse collapse" data-bs-parent="#helpAccordion">
                <div class="accordion-body">
                    <p>Bills are generated automatically after checkout.</p>
                    <ul>
                        <li><strong>Bill Calculation:</strong> (Number of Nights × Room Rate) + Additional Charges + 10% Tax</li>
                        <li><strong>Additional Charges:</strong> Add charges for minibar, room service, etc.</li>
                        <li><strong>Print:</strong> Print a formatted bill for the guest.</li>
                        <li><strong>Mark as Paid:</strong> Update bill status when payment is received.</li>
                        <li><strong>Search:</strong> Search bills by reservation number, guest name, or room number.</li>
                    </ul>
                </div>
            </div>
        </div>
        <div class="accordion-item border-0 shadow-sm mb-2">
            <h2 class="accordion-header">
                <button class="accordion-button collapsed" type="button" data-bs-toggle="collapse" data-bs-target="#h6">
                    <i class="bi bi-person-gear me-2"></i>6. Staff Management (Admin Only)
                </button>
            </h2>
            <div id="h6" class="accordion-collapse collapse" data-bs-parent="#helpAccordion">
                <div class="accordion-body">
                    <p>Only <strong>Admin</strong> users can manage staff members.</p>
                    <ul>
                        <li>Add new staff with username, password, name, email, phone, and role.</li>
                        <li>Edit or delete existing staff members.</li>
                        <li>You cannot delete your own account.</li>
                    </ul>
                </div>
            </div>
        </div>
    </div>

    <div class="card border-0 shadow-sm mt-4">
        <div class="card-body text-center">
            <h5>Need more help?</h5>
            <p class="text-muted">Contact the system administrator at <strong>admin@oceanview.lk</strong> or call <strong>091-2234567</strong></p>
            <a href="dashboard" class="btn btn-primary">
                <i class="bi bi-house me-1"></i>Back to Dashboard
            </a>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
