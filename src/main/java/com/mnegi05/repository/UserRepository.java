package com.mnegi05.repository;

import com.mnegi05.model.User;

public interface UserRepository {
    User findByUsername(String username) throws Exception;

    void save(User user) throws Exception;
}