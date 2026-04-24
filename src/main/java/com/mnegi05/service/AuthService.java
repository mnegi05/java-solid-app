package com.mnegi05.service;

public interface AuthService {
    String register(String username, String password) throws Exception;

    String login(String username, String password) throws Exception;
}
