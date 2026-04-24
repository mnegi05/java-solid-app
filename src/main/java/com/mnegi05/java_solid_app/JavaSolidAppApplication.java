package com.mnegi05.java_solid_app;

// import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.mnegi05.controller.AuthController;
import com.mnegi05.repository.UserRepositoryImpl;
import com.mnegi05.service.AuthServiceImpl;

@SpringBootApplication
public class JavaSolidAppApplication {

	public static void main(String[] args) throws Exception {
		// SpringApplication.run(JavaSolidAppApplication.class, args);
		var userRepo = new UserRepositoryImpl();
		var authService = new AuthServiceImpl(userRepo);
		var controller = new AuthController(authService);

		controller.register("admin", "1234");
		controller.login("admin", "1234");
	}

}
