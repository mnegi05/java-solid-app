package com.mnegi05.controller;

import com.mnegi05.service.AuthService;

public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    public void register(String username, String password) throws Exception {
        System.out.println(authService.register(username, password));
    }

    public void login(String username, String password) throws Exception {
        System.out.println(authService.login(username, password));
    }
}
