package org.adaschool.proyecto.service.impl;

import org.adaschool.proyecto.model.User;
import org.adaschool.proyecto.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final HashMap<String, User> usersMap = new HashMap<>();

    @Override
    public User create(User user) {
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(generateId());
        }
        usersMap.put(user.getId(), user);
        return user;
    }

    @Override
    public Optional<User> findById(String id) {
        return Optional.ofNullable(usersMap.get(id));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(usersMap.values());
    }

    @Override
    public User update(String id, User user) {
        if (usersMap.containsKey(id)) {
            user.setId(id);
            usersMap.put(id, user);
            return user;
        }
        return null;
    }

    @Override
    public void delete(String id) {
        usersMap.remove(id);
    }

    private String generateId() {
        return "USER_" + System.currentTimeMillis();
    }
}

