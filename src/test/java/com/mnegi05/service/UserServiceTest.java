package com.mnegi05.service;

import com.mnegi05.repository.UserRepository;
import com.mnegi05.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void testLoginSuccess() throws Exception {

        UserRepository repo = new UserRepository() {
            public User findByUsername(String u) {
                return new User(1, "test", "123");
            }

            public void save(User user) {
            }
        };

        AuthService service = new AuthServiceImpl(repo);

        String token = service.login("test", "123");

        assertNotNull(token);
    }
}