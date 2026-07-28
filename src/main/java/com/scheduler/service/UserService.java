package com.scheduler.service;
import com.scheduler.db.UserDAO;
import com.scheduler.dto.UserDTO;
import com.scheduler.mapper.UserMapper;
import com.scheduler.models.User;
import java.sql.SQLException;

public class UserService {
    private UserDAO userDAO = new UserDAO();
    private UserMapper mapper = new UserMapper();

    public boolean register(String username, String password) {
        try {
            userDAO.registerUser(username, password);
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    public UserDTO login(String username, String password) {
        try {
            User user = userDAO.loginUser(username, password);
            if (user != null) return mapper.toDTO(user);
        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }
}
