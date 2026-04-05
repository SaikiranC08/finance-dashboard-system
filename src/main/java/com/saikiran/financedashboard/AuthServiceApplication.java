package com.saikiran.financedashboard;

import com.saikiran.financedashboard.auth.model.Role;
import com.saikiran.financedashboard.auth.model.User;
import com.saikiran.financedashboard.auth.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class AuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner init(UserRepository repo, PasswordEncoder encoder) {
		return args -> {

			if (repo.findByUsername("admin").isEmpty()) {

				User admin = new User();
				admin.setUsername("admin");
				admin.setEmail("admin@gmail.com");
				admin.setPassword(encoder.encode("admin123"));
				admin.setRole(Role.ADMIN);
				System.out.println("ROLE BEFORE SAVE: " + admin.getRole());


				repo.save(admin);

				System.out.println("✅ Admin user created");
			}
		};
	}
}