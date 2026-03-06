package oceanview.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import oceanview.model.Guest;
import oceanview.service.GuestService;

/**
 * Controller for guest management operations.
 * Handles guest CRUD and search.
 */
@WebServlet("/guest")
public class GuestController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private GuestService guestService;

    public void init() throws ServletException {
        guestService = GuestService.getInstance();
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
            case "view": viewGuest(request, response); break;
            case "delete": deleteGuest(request, response); break;
            case "search": searchGuests(request, response); break;
            default: listGuests(request, response); break;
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
            addGuest(request, response);
        } else if ("update".equals(action)) {
            updateGuest(request, response);
        }
    }

    private void listGuests(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Guest> guests = guestService.getAllGuests();
            request.setAttribute("guests", guests);
            request.getRequestDispatcher("/WEB-INF/view/guest/listGuests.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
        }
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/view/guest/addGuest.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int guestId = Integer.parseInt(request.getParameter("id"));
            Guest guest = guestService.getGuestById(guestId);
            if (guest == null) {
                request.setAttribute("error", "Guest not found");
                listGuests(request, response);
                return;
            }
            request.setAttribute("guest", guest);
            request.getRequestDispatcher("/WEB-INF/view/guest/editGuest.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listGuests(request, response);
        }
    }

    private void viewGuest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int guestId = Integer.parseInt(request.getParameter("id"));
            Guest guest = guestService.getGuestById(guestId);
            if (guest == null) {
                request.setAttribute("error", "Guest not found");
                listGuests(request, response);
                return;
            }
            request.setAttribute("guest", guest);
            request.getRequestDispatcher("/WEB-INF/view/guest/viewGuest.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listGuests(request, response);
        }
    }

    private void addGuest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Guest guest = new Guest();
            guest.setName(request.getParameter("name"));
            guest.setAddress(request.getParameter("address"));
            guest.setContact(request.getParameter("contact"));
            guest.setEmail(request.getParameter("email"));
            guest.setIdNumber(request.getParameter("idNumber"));

            if (guest.getName() == null || guest.getName().trim().isEmpty() ||
                guest.getContact() == null || guest.getContact().trim().isEmpty()) {
                request.setAttribute("error", "Name and contact are required");
                request.getRequestDispatcher("/WEB-INF/view/guest/addGuest.jsp").forward(request, response);
                return;
            }

            boolean success = guestService.addGuest(guest);
            if (success) {
                response.sendRedirect("guest?action=list&success=Guest+added+successfully");
            } else {
                request.setAttribute("error", "Failed to add guest");
                request.getRequestDispatcher("/WEB-INF/view/guest/addGuest.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/guest/addGuest.jsp").forward(request, response);
        }
    }

    private void updateGuest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int guestId = Integer.parseInt(request.getParameter("guestId"));
            Guest guest = guestService.getGuestById(guestId);
            if (guest == null) {
                request.setAttribute("error", "Guest not found");
                listGuests(request, response);
                return;
            }
            guest.setName(request.getParameter("name"));
            guest.setAddress(request.getParameter("address"));
            guest.setContact(request.getParameter("contact"));
            guest.setEmail(request.getParameter("email"));
            guest.setIdNumber(request.getParameter("idNumber"));

            boolean success = guestService.updateGuest(guest);
            if (success) {
                response.sendRedirect("guest?action=list&success=Guest+updated+successfully");
            } else {
                request.setAttribute("error", "Failed to update guest");
                request.setAttribute("guest", guest);
                request.getRequestDispatcher("/WEB-INF/view/guest/editGuest.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listGuests(request, response);
        }
    }

    private void deleteGuest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int guestId = Integer.parseInt(request.getParameter("id"));
            boolean success = guestService.deleteGuest(guestId);
            if (success) {
                response.sendRedirect("guest?action=list&success=Guest+deleted+successfully");
            } else {
                response.sendRedirect("guest?action=list&error=Failed+to+delete+guest.+Guest+may+have+reservations.");
            }
        } catch (Exception e) {
            response.sendRedirect("guest?action=list&error=" + e.getMessage());
        }
    }

    private void searchGuests(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String keyword = request.getParameter("keyword");
            List<Guest> guests;
            if (keyword != null && !keyword.trim().isEmpty()) {
                guests = guestService.searchGuests(keyword);
            } else {
                guests = guestService.getAllGuests();
            }
            request.setAttribute("guests", guests);
            request.setAttribute("searchKeyword", keyword);
            request.getRequestDispatcher("/WEB-INF/view/guest/listGuests.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
        }
    }
}

