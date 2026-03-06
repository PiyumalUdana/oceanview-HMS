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

import oceanview.model.Room;
import oceanview.model.RoomType;
import oceanview.service.RoomService;

/**
 * Controller for room management operations.
 * Handles room CRUD and room type management.
 */
@WebServlet("/room")
public class RoomController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private RoomService roomService;

    public void init() throws ServletException {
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
            case "view": viewRoom(request, response); break;
            case "delete": deleteRoom(request, response); break;
            default: listRooms(request, response); break;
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
            addRoom(request, response);
        } else if ("update".equals(action)) {
            updateRoom(request, response);
        }
    }

    private void listRooms(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<Room> rooms = roomService.getAllRooms();
            request.setAttribute("rooms", rooms);
            request.getRequestDispatcher("/WEB-INF/view/room/listRooms.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error loading rooms: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/view/error.jsp").forward(request, response);
        }
    }

    private void showAddForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            List<RoomType> roomTypes = roomService.getAllRoomTypes();
            request.setAttribute("roomTypes", roomTypes);
            request.getRequestDispatcher("/WEB-INF/view/room/addRoom.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listRooms(request, response);
        }
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int roomId = Integer.parseInt(request.getParameter("id"));
            Room room = roomService.getRoomById(roomId);
            if (room == null) {
                request.setAttribute("error", "Room not found");
                listRooms(request, response);
                return;
            }
            List<RoomType> roomTypes = roomService.getAllRoomTypes();
            request.setAttribute("room", room);
            request.setAttribute("roomTypes", roomTypes);
            request.getRequestDispatcher("/WEB-INF/view/room/editRoom.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listRooms(request, response);
        }
    }

    private void viewRoom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int roomId = Integer.parseInt(request.getParameter("id"));
            Room room = roomService.getRoomById(roomId);
            if (room == null) {
                request.setAttribute("error", "Room not found");
                listRooms(request, response);
                return;
            }
            request.setAttribute("room", room);
            request.getRequestDispatcher("/WEB-INF/view/room/viewRoom.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listRooms(request, response);
        }
    }

    private void addRoom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Room room = new Room();
            room.setRoomNumber(request.getParameter("roomNumber"));
            room.setTypeId(Integer.parseInt(request.getParameter("typeId")));
            room.setFloor(Integer.parseInt(request.getParameter("floor")));
            room.setStatus("available");
            room.setDescription(request.getParameter("description"));

            boolean success = roomService.addRoom(room);
            if (success) {
                response.sendRedirect("room?action=list&success=Room+added+successfully");
            } else {
                request.setAttribute("error", "Failed to add room");
                showAddForm(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            showAddForm(request, response);
        }
    }

    private void updateRoom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int roomId = Integer.parseInt(request.getParameter("roomId"));
            Room room = roomService.getRoomById(roomId);
            if (room == null) {
                request.setAttribute("error", "Room not found");
                listRooms(request, response);
                return;
            }

            room.setRoomNumber(request.getParameter("roomNumber"));
            room.setTypeId(Integer.parseInt(request.getParameter("typeId")));
            room.setFloor(Integer.parseInt(request.getParameter("floor")));
            room.setStatus(request.getParameter("status"));
            room.setDescription(request.getParameter("description"));

            boolean success = roomService.updateRoom(room);
            if (success) {
                response.sendRedirect("room?action=list&success=Room+updated+successfully");
            } else {
                request.setAttribute("error", "Failed to update room");
                request.setAttribute("room", room);
                showEditForm(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error: " + e.getMessage());
            listRooms(request, response);
        }
    }

    private void deleteRoom(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int roomId = Integer.parseInt(request.getParameter("id"));
            boolean success = roomService.deleteRoom(roomId);
            if (success) {
                response.sendRedirect("room?action=list&success=Room+deleted+successfully");
            } else {
                request.setAttribute("error", "Failed to delete room. It may have active reservations.");
                listRooms(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Error deleting room: " + e.getMessage());
            listRooms(request, response);
        }
    }
}

