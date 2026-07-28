package com.scheduler.auth;
import com.scheduler.service.UserService;
import com.scheduler.dto.UserDTO;
import java.util.Scanner;

public class AuthController {
    private UserService userService = new UserService();
    private UserDTO currentUser = null;

    public boolean authenticate(Scanner scanner) {
        while (currentUser == null) {
            System.out.println("\n=================================================");
            System.out.println("                 🔐 SECURE LOGIN                 ");
            System.out.println("=================================================");
            System.out.println("1. 🔑 Login to Existing Account");
            System.out.println("2. 📝 Register New Account");
            System.out.println("0. 🚪 Exit Application");
            System.out.println("-------------------------------------------------");
            System.out.print("👉 Select an option: ");
            String opt = scanner.nextLine();
            if ("1".equals(opt)) {
                System.out.print("Username: "); String u = scanner.nextLine();
                System.out.print("Password: "); String p = scanner.nextLine();
                currentUser = userService.login(u, p);
                if (currentUser != null) {
                    AuthSession.getInstance().login(currentUser);
                    System.out.println("Login successful. Welcome, " + currentUser.getUsername() + "!");
                    return true;
                } else {
                    System.out.println("Invalid credentials.");
                }
            } else if ("2".equals(opt)) {
                System.out.print("New Username: "); String u = scanner.nextLine();
                System.out.print("New Password: "); String p = scanner.nextLine();
                if (userService.register(u, p)) {
                    System.out.println("Registration successful. You can now login.");
                } else {
                    System.out.println("Registration failed (username might exist).");
                }
            } else if ("0".equals(opt)) {
                return false;
            } else {
                System.out.println("Invalid option.");
            }
        }
        return true;
    }
}
