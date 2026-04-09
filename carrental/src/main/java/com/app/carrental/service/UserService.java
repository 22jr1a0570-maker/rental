package com.app.carrental.service;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import com.app.carrental.entity.UserEntity;
import com.app.carrental.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // 1️⃣ Register User
    public UserEntity registerUser(UserEntity user) {

        if (userRepository.findByEmail(user.getEmail()) != null) {
        throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already registered!"
        );
    }

    // 🔵 Default role
    if (user.getRole() == null || user.getRole().isEmpty()) {
        user.setRole("CUSTOMER");
    }

    return userRepository.save(user);
    }
    // ✅ Login (THIS IS THE IMPORTANT METHOD)
    public UserEntity loginUser(String email, String password) {

        UserEntity user = userRepository.findByEmail(email);

        if (user == null || !user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid email or password");
        }

        return user;
    }

    // 2️⃣ Get All Users
    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    // 3️⃣ Get User By Id
    public UserEntity getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // 4️⃣ Update User
    public UserEntity updateUser(Long id, UserEntity updatedUser) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setPassword(updatedUser.getPassword());
        user.setRole(updatedUser.getRole());

        return userRepository.save(user);
    }

    // 5️⃣ Delete User
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
