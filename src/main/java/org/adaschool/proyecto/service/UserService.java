package org.adaschool.proyecto.service;

import org.adaschool.proyecto.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User create(User user);
    Optional<User> findById(String id);
    List<User> findAll();
    User update(String id, User user);
    void delete(String id);
}

