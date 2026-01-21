package com.order_processing.service.configuration;

import com.order_processing.service.dto.NewUserRequest;
import com.order_processing.service.entity.Role;
import com.order_processing.service.repository.RoleRepository;
import com.order_processing.service.service.UserCreationService;
import com.order_processing.service.service.UserInfoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestConfig {

    @Bean
    CommandLineRunner testDb(UserCreationService userCreationService, RoleRepository roleRepository){
        return args -> {
            Role adminRole = new Role("ROLE_ADMIN");
            Role sellerRole = new Role("ROLE_SELLER");
            Role buyerRole = new Role("ROLE_BUYER");

            roleRepository.save(adminRole);
            roleRepository.save(sellerRole);
            roleRepository.save(buyerRole);

            NewUserRequest newUserRequest1 = new NewUserRequest("Sagar Parida", "sagar@gmail.com", "sagar123", "password123");
            NewUserRequest newUserRequest2 = new NewUserRequest("Pinky Gupta", "pinky@gmail.com", "pinky123", "password456");
            NewUserRequest newUserRequest3 = new NewUserRequest("Somya Parida", "somya@gmail.com", "somya123", "password789");
            NewUserRequest newUserRequest4 = new NewUserRequest("Manmeet Juneja", "manmeet@gmail.com", "manmeet123", "password123");
            NewUserRequest newUserRequest5 = new NewUserRequest("Shivi Trivedi", "shivi@gmail.com", "shivi123", "password456");
            NewUserRequest newUserRequest6 = new NewUserRequest("Yash Agarwal", "yash@gmail.com", "yash123", "password789");
            userCreationService.addAdmin(newUserRequest1);
            userCreationService.addBuyer(newUserRequest2);
            userCreationService.addSeller(newUserRequest3);
            userCreationService.addAdmin(newUserRequest4);
            userCreationService.addBuyer(newUserRequest5);
            userCreationService.addSeller(newUserRequest6);
        };
    }
}
