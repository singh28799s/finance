package service;

import dao.UserDAO;
import model.User;

import java.util.regex.Pattern;

public class UserService {

    private UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    // ✅ Register a new user
    public boolean registerUser(String name, String email, String phone, String password, String role) {

        // Validate input
        if (!isValidEmail(email)) {
            System.out.println("Invalid email format!");
            return false;
        }

        if (!isValidPhone(phone)) {
            System.out.println("Invalid phone number!");
            return false;
        }

        if (!role.equalsIgnoreCase("lender") && !role.equalsIgnoreCase("borrower")) {
            System.out.println("Role must be 'lender' or 'borrower'");
            return false;
        }

        // Hash password (simple for now, use proper hashing in real app)
        String hashedPassword = password; // TODO: replace with BCrypt or SHA hashing

        User user = new User(name, email, phone, hashedPassword, role.toLowerCase());
        userDAO.addUser(user);
        return true;
    }

    // ✅ Login user
    public User login(String email, String password) {
        // For simplicity, we fetch user by ID (in real app, fetch by email)
        // Here, iterate all users or create DAO method getUserByEmail
        System.out.println("Login feature to be implemented via getUserByEmail() in DAO");
        return null;
    }

    // ✅ Input validation
    private boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return Pattern.matches(regex, email);
    }

    private boolean isValidPhone(String phone) {
        String regex = "^[0-9]{10}$";
        return Pattern.matches(regex, phone);
    }
}
