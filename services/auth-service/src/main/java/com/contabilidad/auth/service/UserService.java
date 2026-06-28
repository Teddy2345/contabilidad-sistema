package com.contabilidad.auth.service;

import com.contabilidad.auth.entity.User;
import java.util.Optional;

// UserService.java
public interface UserService {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    void registerUser(String email, String password, User.Rol rol);
}