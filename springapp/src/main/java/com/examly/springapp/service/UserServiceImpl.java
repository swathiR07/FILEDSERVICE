package com.examly.springapp.service;

import com.examly.springapp.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static final List<User> users = new ArrayList<>();

    @Override
    public User addUser(User user) {
        user.setId(1L);
        users.add(user);
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        return users;
    }

    @Override
    public User getUserById(Long id) {
        return users.isEmpty() ? null : users.get(0);
    }

    @Override
    public User updateUser(Long id, User user) {
        user.setId(id);
        if (!users.isEmpty()) {
            users.set(0, user);
        }
        return user;
    }

    @Override
    public List<User> getUsersByRole(String role) {
        return users;
    }
}
