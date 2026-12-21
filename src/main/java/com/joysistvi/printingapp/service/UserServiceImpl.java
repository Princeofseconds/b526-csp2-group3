package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.User;
import com.joysistvi.printingapp.repository.UserRepository;
import java.util.List;

// Service layer implementation for user accounts.
// Programmer note: use jbcrypt when real password hashing and login are implemented.
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User login(String username, String rawPassword) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Validation Error: Username is required.");
            return null;
        }
        if (rawPassword == null || rawPassword.isEmpty()) {
            System.out.println("Validation Error: Password is required.");
            return null;
        }

        // TODO: Find the user by username, then use BCrypt.checkpw(rawPassword, user.getPasswordHash()).
        System.out.println("Programmer Note: Login is not implemented yet because JDBC user lookup is still a TODO.");
        return null;
    }

    @Override
    public List<User> getAllActiveUsers() {
        return userRepository.findAllActive();
    }

    @Override
    public List<User> getAllArchivedUsers() {
        return userRepository.findAllArchived();
    }

    @Override
    public boolean createUser(String username, String rawPassword, String role) {
        if (!isValidUserInput(username, rawPassword, role)) {
            return false;
        }

        // TODO: Hash rawPassword using BCrypt.hashpw() before creating the User object.
        System.out.println("Programmer Note: createUser validation works, but password hashing and JDBC saving are still TODO.");
        return false;
    }

    @Override
    public boolean updateUserRole(int userId, String newRole) {
        if (userId <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return false;
        }
        if (!isValidRole(newRole)) {
            System.out.println("Validation Error: Role must be ADMIN or STAFF.");
            return false;
        }
        System.out.println("Programmer Note: updateUserRole is waiting for the JDBC update method.");
        return false;
    }

    @Override
    public boolean archiveUser(int userId) {
        if (userId <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return false;
        }
        return userRepository.archiveById(userId);
    }

    @Override
    public boolean restoreUser(int userId) {
        if (userId <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return false;
        }
        return userRepository.restoreById(userId);
    }

    @Override
    public boolean deleteUser(int userId) {
        if (userId <= 0) {
            System.out.println("Validation Error: User ID must be greater than 0.");
            return false;
        }
        return userRepository.deleteById(userId);
    }

    private boolean isValidUserInput(String username, String rawPassword, String role) {
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Validation Error: Username is required.");
            return false;
        }
        if (rawPassword == null || rawPassword.trim().length() < 6) {
            System.out.println("Validation Error: Password must be at least 6 characters.");
            return false;
        }
        if (!isValidRole(role)) {
            System.out.println("Validation Error: Role must be ADMIN or STAFF.");
            return false;
        }
        return true;
    }

    private boolean isValidRole(String role) {
        if (role == null) {
            return false;
        }
        String normalizedRole = role.trim().toUpperCase();
        return normalizedRole.equals(User.ROLE_ADMIN) || normalizedRole.equals(User.ROLE_STAFF);
    }
}
