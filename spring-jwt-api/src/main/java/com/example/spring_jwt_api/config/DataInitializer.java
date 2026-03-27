package com.example.spring_jwt_api.config;

import com.example.spring_jwt_api.entities.Role;
import com.example.spring_jwt_api.entities.User;
import com.example.spring_jwt_api.repositories.RoleRepository;
import com.example.spring_jwt_api.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setRoleName("ROLE_ADMIN");

            Role userRole = new Role();
            userRole.setRoleName("ROLE_USER");

            roleRepository.saveAll(Arrays.asList(adminRole, userRole));

            System.out.println("Default roles created");
        }

        if (userRepository.count() == 0) {
            Role adminRole = roleRepository.findByRoleName("ROLE_ADMIN").get();
            Role userRole = roleRepository.findByRoleName("ROLE_USER").get();

            User adminUser = new User();
            adminUser.setUserName("admin");
            adminUser.setUserPassword(passwordEncoder.encode("Admin@123"));
            adminUser.setIsAccountActive(true);
            List<Role> adminRoles = new ArrayList<>();
            adminRoles.add(adminRole);
            adminRoles.add(userRole);
            adminUser.setUserRoles(adminRoles);

            User normalUser = new User();
            normalUser.setUserName("user");
            normalUser.setUserPassword(passwordEncoder.encode("User@123"));
            normalUser.setIsAccountActive(true);
            List<Role> userRoles = new ArrayList<>();
            userRoles.add(userRole);
            normalUser.setUserRoles(userRoles);

            userRepository.saveAll(Arrays.asList(adminUser, normalUser));

            System.out.println("Default users created");
        }
    }
}