package com.yuva.studentportal.config;

import com.yuva.studentportal.entity.Admin;
import com.yuva.studentportal.repository.AdminRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminDataInitializer {

    @Bean
    public CommandLineRunner createAdmin(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder,
            @Value("${ADMIN_INITIAL_PASSWORD:}") String initialPassword) {

        return args -> {

            if (!adminRepository.existsByUsername("Admin")) {

                if (initialPassword == null || initialPassword.isBlank()) {
                    throw new IllegalStateException(
                            "ADMIN_INITIAL_PASSWORD environment variable is required to create the initial admin account."
                    );
                }

                Admin admin = new Admin();

                admin.setUsername("Admin");
                admin.setPassword(passwordEncoder.encode(initialPassword));
                admin.setFullName("System Administrator");

                adminRepository.save(admin);

                System.out.println("Initial admin account created successfully!");

            } else {
                System.out.println("Admin account already exists!");
            }
        };
    }
}
