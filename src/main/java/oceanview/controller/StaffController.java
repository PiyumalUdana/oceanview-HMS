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

import oceanview.model.User;
import oceanview.service.UserService;

/**
 * Controller for staff management operations (Admin only).
 * Handles listing, adding, editing, and deleting staff members.
 */
@WebServlet("/staff")
public class StaffController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService;

    public void init() throws ServletException {
        userService = UserService.getInstance();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("auth?action=login");
            return;
        }
        String role = (String) session.getAttribute("role");
        if (!"admin".equals(role)) {
            request.setAttribute("error", "Access denied. Admin privileges required.");
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
            return;
        }

        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add": showAddForm(request, response); break;
            case "edit": showEditForm(request, response); break;
            case "view": viewStaff(request, response); break;
            case "delete": deleteStaff(request, response); break;
            default: listStaff(request, response); break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("auth?action=login");
            return;
        }
        String role = (String) session.getAttribute("role");
        if (!"admin".equals(role)) {
            request.setAttribute("error", "Access denied. Admin privileges required.");
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
            return;
        }

        String action = request.getParameter("action");
        if ("add".equals(action)) {
            addStaff(request, response);
        } else if ("update".equals(action)) {
            updateStaff(request, response);
        }
    }

    private void listStaff(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<User> users = userService.getAllUsers();
            request.setAttribute("users", users);
            request.getRequestDispatcher("/WEB-INF/view/staff/listStaff.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error loading staff: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
        }
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/view/staff/addStaff.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(request.getParameter("id"));
            User user = userService.getUserById(userId);
            if (user == null) {
                request.setAttribute("error", "Staff member not found");
                listStaff(request, response);
                return;
            }
            request.setAttribute("staffUser", user);
            request.getRequestDispatcher("/WEB-INF/view/staff/editStaff.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listStaff(request, response);
        }
    }

    private void viewStaff(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(request.getParameter("id"));
            User user = userService.getUserById(userId);
            if (user == null) {
                request.setAttribute("error", "Staff member not found");
                listStaff(request, response);
                return;
            }
            request.setAttribute("staffUser", user);
            request.getRequestDispatcher("/WEB-INF/view/staff/viewStaff.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listStaff(request, response);
        }
    }

    private void addStaff(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String role = request.getParameter("role");

        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            fullName == null || fullName.trim().isEmpty()) {
            request.setAttribute("error", "Username, password, and full name are required");
            request.getRequestDispatcher("/WEB-INF/view/staff/addStaff.jsp").forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match");
            request.getRequestDispatcher("/WEB-INF/view/staff/addStaff.jsp").forward(request, response);
            return;
        }

        if (role == null || role.trim().isEmpty()) role = "staff";

        try {
            boolean success = userService.registerUser(username, password, fullName, email, phone, role);
            if (success) {
                response.sendRedirect("staff?action=list&success=Staff+added+successfully");
            } else {
                request.setAttribute("error", "Username already exists");
                request.getRequestDispatcher("/WEB-INF/view/staff/addStaff.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            request.setAttribute("error", "Error adding staff: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/staff/addStaff.jsp").forward(request, response);
        }
    }

    private void updateStaff(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(request.getParameter("userId"));
            User user = userService.getUserById(userId);
            if (user == null) {
                request.setAttribute("error", "Staff member not found");
                listStaff(request, response);
                return;
            }

            user.setUsername(request.getParameter("username"));
            user.setFullName(request.getParameter("fullName"));
            user.setEmail(request.getParameter("email"));
            user.setPhone(request.getParameter("phone"));
            user.setRole(request.getParameter("role"));

            String password = request.getParameter("password");
            if (password != null && !password.trim().isEmpty()) {
                String confirmPassword = request.getParameter("confirmPassword");
                if (!password.equals(confirmPassword)) {
                    request.setAttribute("error", "Passwords do not match");
                    request.setAttribute("staffUser", user);
                    request.getRequestDispatcher("/WEB-INF/view/staff/editStaff.jsp").forward(request, response);
                    return;
                }
                user.setPassword(password);
            }

            boolean success = userService.updateUser(user);
            if (success) {
                response.sendRedirect("staff?action=list&success=Staff+updated+successfully");
            } else {
                request.setAttribute("error", "Failed to update staff");
                request.setAttribute("staffUser", user);
                request.getRequestDispatcher("/WEB-INF/view/staff/editStaff.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listStaff(request, response);
        }
    }

    private void deleteStaff(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int userId = Integer.parseInt(request.getParameter("id"));
            HttpSession session = request.getSession(false);
            User currentUser = (User) session.getAttribute("user");
            if (currentUser != null && currentUser.getUserId() == userId) {
                request.setAttribute("error", "Cannot delete your own account");
                listStaff(request, response);
                return;
            }

            boolean success = userService.deleteUser(userId);
            if (success) {
                response.sendRedirect("staff?action=list&success=Staff+deleted+successfully");
            } else {
                request.setAttribute("error", "Failed to delete staff");
                listStaff(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listStaff(request, response);
        }
    }
}

