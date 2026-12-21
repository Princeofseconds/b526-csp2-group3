package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.model.User;
import java.util.List;

// Repository layer: database access for user accounts.
public interface UserRepository {

    List<User> findAllActive();
    List<User> findAllArchived();
    boolean save(User user);
    boolean update(User user);
    boolean archiveById(int id);
    boolean restoreById(int id);
    boolean deleteById(int id);
    User findById(int id);
    User findByUsername(String username);
}
