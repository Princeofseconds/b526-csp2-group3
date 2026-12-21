package com.joysistvi.printingapp.repository;

import com.joysistvi.printingapp.config.DbConnection;
import com.joysistvi.printingapp.model.User;
import java.util.ArrayList;
import java.util.List;

// JDBC implementation of UserRepository.
// Programmer note: replace the placeholder return values with PreparedStatement code.
public class UserRepositoryImpl implements UserRepository {

    private final DbConnection dbConnection;

    public UserRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<User> findAllActive() {
        printTodo("findAllActive");
        return new ArrayList<>();
    }

    @Override
    public List<User> findAllArchived() {
        printTodo("findAllArchived");
        return new ArrayList<>();
    }

    @Override
    public boolean save(User user) {
        printTodo("save");
        return false;
    }

    @Override
    public boolean update(User user) {
        printTodo("update");
        return false;
    }

    @Override
    public boolean archiveById(int id) {
        printTodo("archiveById");
        return false;
    }

    @Override
    public boolean restoreById(int id) {
        printTodo("restoreById");
        return false;
    }

    @Override
    public boolean deleteById(int id) {
        printTodo("deleteById");
        return false;
    }

    @Override
    public User findById(int id) {
        printTodo("findById");
        return null;
    }

    @Override
    public User findByUsername(String username) {
        printTodo("findByUsername");
        return null;
    }

    private void printTodo(String methodName) {
        System.out.println("Programmer Note: UserRepositoryImpl." + methodName + "() is not implemented yet.");
    }
}
