package com.mnegi05.service;

import com.mnegi05.model.User;
import com.mnegi05.repository.UserRepository;
import com.mnegi05.security.JwtUtil;

public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String register(String username, String password) throws Exception {
        userRepository.save(new User(0, username, password));
        return "User Registered";
    }

    @Override
    public String login(String username, String password) throws Exception {
        User user = userRepository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            return JwtUtil.generateToken(username);
        }
        throw new RuntimeException("Invalid credentials");
    }
}
