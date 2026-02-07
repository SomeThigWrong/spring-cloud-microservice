package com.microservices.auth.config;

import com.microservices.auth.entity.User;
import com.microservices.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Check if users already exist to avoid duplicates
        if (userRepository.count() == 0) {
            System.out.println("Initializing default users...");
            
            // Create admin user
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setEmail("admin@microservices.com");
            admin.setRole(User.Role.ADMIN);
            admin.setCreatedDate(LocalDateTime.now());
            admin.setEnabled(true);
            userRepository.save(admin);
            System.out.println("✓ Created admin user: admin / admin123");
            
            // Create restaurant user
            User restaurant = new User();
            restaurant.setUsername("restaurant");
            restaurant.setPassword("password123");
            restaurant.setEmail("restaurant@microservices.com");
            restaurant.setRole(User.Role.RESTAURANT);
            restaurant.setCreatedDate(LocalDateTime.now());
            restaurant.setEnabled(true);
            userRepository.save(restaurant);
            System.out.println("✓ Created restaurant user: restaurant / password123");
            
            // Create supplier user
            User supplier = new User();
            supplier.setUsername("supplier");
            supplier.setPassword("password123");
            supplier.setEmail("supplier@microservices.com");
            supplier.setRole(User.Role.SUPPLIER);
            supplier.setCreatedDate(LocalDateTime.now());
            supplier.setEnabled(true);
            userRepository.save(supplier);
            System.out.println("✓ Created supplier user: supplier / password123");
            
            // Create quality assurance user
            User qa = new User();
            qa.setUsername("qa");
            qa.setPassword("password123");
            qa.setEmail("qa@microservices.com");
            qa.setRole(User.Role.QUALITY_ASSURANCE);
            qa.setCreatedDate(LocalDateTime.now());
            qa.setEnabled(true);
            userRepository.save(qa);
            System.out.println("✓ Created QA user: qa / password123");
            
            System.out.println("Default users initialized successfully!");
        } else {
            System.out.println("Users already exist in database. Skipping initialization.");
        }
    }
}

