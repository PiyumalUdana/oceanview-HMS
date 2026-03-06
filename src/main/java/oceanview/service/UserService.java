package oceanview.service;

import java.sql.SQLException;
import java.util.List;

import oceanview.dao.UserDAO;
import oceanview.model.User;

/**
 * Service class for User/Staff-related operations.
 * Implements Singleton design pattern.
 * Provides business logic between controllers and DAO.
 */
public class UserService {
    
    private static UserService instance;
    private UserDAO userDAO;
    
    private UserService() {
        this.userDAO = new UserDAO();
    }
    
    public static UserService getInstance() {
        if (instance == null) {
            synchronized (UserService.class) {
                if (instance == null) {
                    instance = new UserService();
                }
            }
        }
        return instance;
    }

    // For testing - allow injecting a mock DAO
    public void setUserDAO(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public User authenticate(String username, String password) throws SQLException {
        return userDAO.authenticate(username, password);
    }
    
    public boolean registerUser(String username, String password, String fullName, String email, String phone, String role) throws SQLException {
        if (userDAO.getUserByUsername(username) != null) {
            return false;
        }
        User user = new User(username, password, fullName, email, phone, role);
        return userDAO.addUser(user);
    }

    public boolean registerUser(String username, String password) throws SQLException {
        return registerUser(username, password, username, "", "", "staff");
    }
    
    public User getUserById(int userId) throws SQLException {
        return userDAO.getUserById(userId);
    }
    
    public User getUserByUsername(String username) throws SQLException {
        return userDAO.getUserByUsername(username);
    }
    
    public List<User> getAllUsers() throws SQLException {
        return userDAO.getAllUsers();
    }
    
    public boolean updateUser(User user) throws SQLException {
        return userDAO.updateUser(user);
    }
    
    public boolean deleteUser(int userId) throws SQLException {
        return userDAO.deleteUser(userId);
    }
}