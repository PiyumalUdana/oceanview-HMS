package oceanview.controller;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import oceanview.model.Guest;
import oceanview.model.Reservation;
import oceanview.model.Room;
import oceanview.model.User;
import oceanview.service.GuestService;
import oceanview.service.ReservationService;
import oceanview.service.RoomService;

/**
 * Controller for reservation management operations.
 * Handles create, edit, delete, check-in, and check-out.
 */
@WebServlet("/reservation")
public class ReservationController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ReservationService reservationService;
    private GuestService guestService;
    private RoomService roomService;

    public void init() throws ServletException {
        reservationService = ReservationService.getInstance();
        guestService = GuestService.getInstance();
        roomService = RoomService.getInstance();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("auth?action=login");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add": showAddForm(request, response); break;
            case "edit": showEditForm(request, response); break;
            case "view": viewReservation(request, response); break;
            case "delete": deleteReservation(request, response); break;
            case "checkin": checkIn(request, response); break;
            case "checkout": checkOut(request, response); break;
            case "cancel": cancelReservation(request, response); break;
            case "search": searchReservations(request, response); break;
            default: listReservations(request, response); break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("auth?action=login");
            return;
        }

        String action = request.getParameter("action");
        if ("add".equals(action)) {
            addReservation(request, response);
        } else if ("update".equals(action)) {
            updateReservation(request, response);
        }
    }

    private void listReservations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String status = request.getParameter("status");
            List<Reservation> reservations;
            if (status != null && !status.isEmpty()) {
                reservations = reservationService.getReservationsByStatus(status);
            } else {
                reservations = reservationService.getAllReservations();
            }
            request.setAttribute("reservations", reservations);
            request.setAttribute("currentStatus", status);
            request.getRequestDispatcher("/WEB-INF/view/reservation/listReservations.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
        }
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Guest> guests = guestService.getAllGuests();
            List<Room> availableRooms = roomService.getAvailableRooms();
            String resNumber = reservationService.generateReservationNumber();
            request.setAttribute("guests", guests);
            request.setAttribute("availableRooms", availableRooms);
            request.setAttribute("reservationNumber", resNumber);
            request.getRequestDispatcher("/WEB-INF/view/reservation/addReservation.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listReservations(request, response);
        }
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Reservation reservation = reservationService.getReservationById(id);
            if (reservation == null) {
                request.setAttribute("error", "Reservation not found");
                listReservations(request, response);
                return;
            }
            List<Guest> guests = guestService.getAllGuests();
            List<Room> rooms = roomService.getAllRooms();
            request.setAttribute("reservation", reservation);
            request.setAttribute("guests", guests);
            request.setAttribute("rooms", rooms);
            request.getRequestDispatcher("/WEB-INF/view/reservation/editReservation.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listReservations(request, response);
        }
    }

    private void viewReservation(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Reservation reservation = reservationService.getReservationById(id);
            if (reservation == null) {
                request.setAttribute("error", "Reservation not found");
                listReservations(request, response);
                return;
            }
            request.setAttribute("reservation", reservation);
            request.getRequestDispatcher("/WEB-INF/view/reservation/viewReservation.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listReservations(request, response);
        }
    }

    private void addReservation(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Reservation reservation = new Reservation();
            reservation.setGuestId(Integer.parseInt(request.getParameter("guestId")));
            reservation.setRoomId(Integer.parseInt(request.getParameter("roomId")));
            reservation.setCheckInDate(Date.valueOf(request.getParameter("checkInDate")));
            reservation.setCheckOutDate(Date.valueOf(request.getParameter("checkOutDate")));
            reservation.setNotes(request.getParameter("notes"));

            HttpSession session = request.getSession(false);
            User currentUser = (User) session.getAttribute("user");
            reservation.setCreatedBy(currentUser.getUserId());

            boolean success = reservationService.createReservation(reservation);
            if (success) {
                response.sendRedirect("reservation?action=list&success=Reservation+created+successfully");
            } else {
                request.setAttribute("error", "Failed to create reservation");
                showAddForm(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            showAddForm(request, response);
        }
    }

    private void updateReservation(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("reservationId"));
            Reservation reservation = reservationService.getReservationById(id);
            if (reservation == null) {
                request.setAttribute("error", "Reservation not found");
                listReservations(request, response);
                return;
            }

            reservation.setGuestId(Integer.parseInt(request.getParameter("guestId")));
            reservation.setRoomId(Integer.parseInt(request.getParameter("roomId")));
            reservation.setCheckInDate(Date.valueOf(request.getParameter("checkInDate")));
            reservation.setCheckOutDate(Date.valueOf(request.getParameter("checkOutDate")));
            reservation.setNotes(request.getParameter("notes"));

            boolean success = reservationService.updateReservation(reservation);
            if (success) {
                response.sendRedirect("reservation?action=list&success=Reservation+updated+successfully");
            } else {
                request.setAttribute("error", "Failed to update reservation");
                showEditForm(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listReservations(request, response);
        }
    }

    private void checkIn(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean success = reservationService.checkIn(id);
            if (success) {
                response.sendRedirect("reservation?action=list&success=Guest+checked+in+successfully");
            } else {
                response.sendRedirect("reservation?action=list&error=Failed+to+check+in.+Reservation+must+be+in+confirmed+status.");
            }
        } catch (Exception e) {
            response.sendRedirect("reservation?action=list&error=" + e.getMessage());
        }
    }

    private void checkOut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean success = reservationService.checkOut(id);
            if (success) {
                // Redirect to bill generation page
                response.sendRedirect("bill?action=generate&reservationId=" + id);
            } else {
                response.sendRedirect("reservation?action=list&error=Failed+to+check+out.+Guest+must+be+checked+in.");
            }
        } catch (Exception e) {
            response.sendRedirect("reservation?action=list&error=" + e.getMessage());
        }
    }

    private void cancelReservation(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean success = reservationService.cancelReservation(id);
            if (success) {
                response.sendRedirect("reservation?action=list&success=Reservation+cancelled+successfully");
            } else {
                response.sendRedirect("reservation?action=list&error=Failed+to+cancel+reservation");
            }
        } catch (Exception e) {
            response.sendRedirect("reservation?action=list&error=" + e.getMessage());
        }
    }

    private void deleteReservation(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean success = reservationService.deleteReservation(id);
            if (success) {
                response.sendRedirect("reservation?action=list&success=Reservation+deleted+successfully");
            } else {
                response.sendRedirect("reservation?action=list&error=Failed+to+delete+reservation");
            }
        } catch (Exception e) {
            response.sendRedirect("reservation?action=list&error=" + e.getMessage());
        }
    }

    private void searchReservations(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String keyword = request.getParameter("keyword");
            List<Reservation> reservations;
            if (keyword != null && !keyword.trim().isEmpty()) {
                reservations = reservationService.searchReservations(keyword);
            } else {
                reservations = reservationService.getAllReservations();
            }
            request.setAttribute("reservations", reservations);
            request.setAttribute("searchKeyword", keyword);
            request.getRequestDispatcher("/WEB-INF/view/reservation/listReservations.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
        }
    }
}

