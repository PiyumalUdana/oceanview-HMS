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

import oceanview.model.Bill;
import oceanview.model.Reservation;
import oceanview.model.User;
import oceanview.service.BillService;
import oceanview.service.ReservationService;

/**
 * Controller for bill management operations.
 * Handles bill generation after checkout, bill history, search, and printing.
 */
@WebServlet("/bill")
public class BillController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private BillService billService;
    private ReservationService reservationService;

    public void init() throws ServletException {
        billService = BillService.getInstance();
        reservationService = ReservationService.getInstance();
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
            case "generate": showGenerateForm(request, response); break;
            case "view": viewBill(request, response); break;
            case "print": printBill(request, response); break;
            case "markPaid": markAsPaid(request, response); break;
            case "search": searchBills(request, response); break;
            default: listBills(request, response); break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("auth?action=login");
            return;
        }

        String action = request.getParameter("action");
        if ("generate".equals(action)) {
            generateBill(request, response);
        }
    }

    private void listBills(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Bill> bills = billService.getAllBills();
            request.setAttribute("bills", bills);
            request.getRequestDispatcher("/WEB-INF/view/bill/listBills.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
        }
    }

    private void showGenerateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int reservationId = Integer.parseInt(request.getParameter("reservationId"));
            Bill existingBill = billService.getBillByReservationId(reservationId);
            if (existingBill != null) {
                response.sendRedirect("bill?action=view&id=" + existingBill.getBillId());
                return;
            }
            Reservation reservation = reservationService.getReservationById(reservationId);
            if (reservation == null) {
                request.setAttribute("error", "Reservation not found");
                listBills(request, response);
                return;
            }
            request.setAttribute("reservation", reservation);
            request.getRequestDispatcher("/WEB-INF/view/bill/generateBill.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listBills(request, response);
        }
    }

    private void generateBill(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int reservationId = Integer.parseInt(request.getParameter("reservationId"));
            double additionalCharges = 0;
            String addChargesStr = request.getParameter("additionalCharges");
            if (addChargesStr != null && !addChargesStr.trim().isEmpty()) {
                additionalCharges = Double.parseDouble(addChargesStr);
            }
            String notes = request.getParameter("notes");

            HttpSession session = request.getSession(false);
            User currentUser = (User) session.getAttribute("user");

            Bill bill = billService.generateBill(reservationId, additionalCharges, notes, currentUser.getUserId());
            if (bill != null) {
                response.sendRedirect("bill?action=view&id=" + bill.getBillId() + "&success=Bill+generated+successfully");
            } else {
                request.setAttribute("error", "Failed to generate bill");
                listBills(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listBills(request, response);
        }
    }

    private void viewBill(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int billId = Integer.parseInt(request.getParameter("id"));
            Bill bill = billService.getBillById(billId);
            if (bill == null) {
                request.setAttribute("error", "Bill not found");
                listBills(request, response);
                return;
            }
            Reservation reservation = reservationService.getReservationById(bill.getReservationId());
            request.setAttribute("bill", bill);
            request.setAttribute("reservation", reservation);
            request.getRequestDispatcher("/WEB-INF/view/bill/viewBill.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listBills(request, response);
        }
    }

    private void printBill(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int billId = Integer.parseInt(request.getParameter("id"));
            Bill bill = billService.getBillById(billId);
            if (bill == null) {
                request.setAttribute("error", "Bill not found");
                listBills(request, response);
                return;
            }
            Reservation reservation = reservationService.getReservationById(bill.getReservationId());
            request.setAttribute("bill", bill);
            request.setAttribute("reservation", reservation);
            request.getRequestDispatcher("/WEB-INF/view/bill/printBill.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listBills(request, response);
        }
    }

    private void markAsPaid(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int billId = Integer.parseInt(request.getParameter("id"));
            boolean success = billService.markAsPaid(billId);
            if (success) {
                response.sendRedirect("bill?action=view&id=" + billId + "&success=Bill+marked+as+paid");
            } else {
                response.sendRedirect("bill?action=list&error=Failed+to+update+bill+status");
            }
        } catch (Exception e) {
            response.sendRedirect("bill?action=list&error=" + e.getMessage());
        }
    }

    private void searchBills(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String keyword = request.getParameter("keyword");
            List<Bill> bills;
            if (keyword != null && !keyword.trim().isEmpty()) {
                bills = billService.searchBills(keyword);
            } else {
                bills = billService.getAllBills();
            }
            request.setAttribute("bills", bills);
            request.setAttribute("searchKeyword", keyword);
            request.getRequestDispatcher("/WEB-INF/view/bill/listBills.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
        }
    }
}

