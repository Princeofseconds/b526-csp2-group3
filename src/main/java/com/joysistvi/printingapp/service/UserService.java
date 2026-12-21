package com.joysistvi.printingapp.service;

import com.joysistvi.printingapp.model.User;
import java.util.List;

// Service layer: validation and business rules for user accounts.
public interface UserService {

    User login(String username, String rawPassword);
    List<User> getAllActiveUsers();
    List<User> getAllArchivedUsers();
    boolean createUser(String username, String rawPassword, String role);
    boolean updateUserRole(int userId, String newRole);
    boolean archiveUser(int userId);
    boolean restoreUser(int userId);
    boolean deleteUser(int userId);
}
