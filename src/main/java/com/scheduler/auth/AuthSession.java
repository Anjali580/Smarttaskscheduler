package com.scheduler.auth;
import com.scheduler.dto.UserDTO;

public class AuthSession {
    private static AuthSession instance;
    private UserDTO currentUser;
    private long loginTimestamp;

    private AuthSession() {}

    public static synchronized AuthSession getInstance() {
        if (instance == null) {
            instance = new AuthSession();
        }
        return instance;
    }

    public void login(UserDTO user) {
        this.currentUser = user;
        this.loginTimestamp = System.currentTimeMillis();
    }

    public void logout() {
        this.currentUser = null;
        this.loginTimestamp = 0;
    }

    public UserDTO getCurrentUser() {
        return currentUser;
    }

    public boolean isAuthenticated() {
        return currentUser != null;
    }

    public long getSessionDurationMinutes() {
        if (!isAuthenticated()) return 0;
        return (System.currentTimeMillis() - loginTimestamp) / (1000 * 60);
    }
}
