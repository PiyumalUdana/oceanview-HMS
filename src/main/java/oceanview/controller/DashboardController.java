package oceanview.controller;

import oceanview.service.BillService;
import oceanview.service.ReservationService;
import oceanview.service.RoomService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Controller for the Ocean View Resort dashboard.
 * Displays hotel statistics and navigation.
 */
@WebServlet("/dashboard")
public class DashboardController extends HttpServlet {

    private RoomService roomService;
    private ReservationService reservationService;
    private BillService billService;

    @Override
    public void init() throws ServletException {
        roomService = RoomService.getInstance();
        reservationService = ReservationService.getInstance();
        billService = BillService.getInstance();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "home";

        switch (action) {
            case "help":
                showHelp(request, response);
                break;
            case "logout":
                logout(request, response);
                break;
            default:
                showDashboard(request, response);
                break;
        }
    }

    private void showDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("auth?action=login");
            return;
        }

        try {
            int totalRooms = roomService.countAllRooms();
            int availableRooms = roomService.countByStatus("available");
            int occupiedRooms = roomService.countByStatus("occupied");
            int activeReservations = reservationService.countByStatus("confirmed") + reservationService.countByStatus("checked_in");
            int totalBills = billService.countAll();
            double totalRevenue = billService.getTotalRevenue();

            request.setAttribute("totalRooms", totalRooms);
            request.setAttribute("availableRooms", availableRooms);
            request.setAttribute("occupiedRooms", occupiedRooms);
            request.setAttribute("activeReservations", activeReservations);
            request.setAttribute("totalBills", totalBills);
            request.setAttribute("totalRevenue", totalRevenue);
            request.setAttribute("todayCheckIns", reservationService.getTodayCheckIns());
            request.setAttribute("todayCheckOuts", reservationService.getTodayCheckOuts());

        } catch (Exception e) {
            request.setAttribute("error", "Error loading dashboard data: " + e.getMessage());
        }

        request.getRequestDispatcher("/WEB-INF/view/dashboard.jsp").forward(request, response);
    }

    private void showHelp(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("auth?action=login");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/view/help.jsp").forward(request, response);
    }

    private void logout(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect("auth?action=login");
    }
}

