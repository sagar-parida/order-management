package com.order_processing.service.service;

import com.order_processing.service.dto.NewUserRequest;
import com.order_processing.service.entity.Role;
import com.order_processing.service.entity.User;
import com.order_processing.service.repository.RoleRepository;
import com.order_processing.service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class UserCreationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Autowired
    public UserCreationService(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    private void addUser(NewUserRequest newUserRequest, Role role){
        String hashedPassword = passwordEncoder.encode(newUserRequest.password());
        User newUser = new User(newUserRequest.name(), newUserRequest.email(), newUserRequest.username(), hashedPassword, Set.of(role));
        userRepository.save(newUser);
    }

    public void addAdmin(NewUserRequest newUserRequest){
        Role adminRole = roleRepository.findById(1L).get();
        addUser(newUserRequest, adminRole);
    }

    public void addSeller(NewUserRequest newUserRequest){
        Role sellerRole = roleRepository.findById(2L).get();
        addUser(newUserRequest, sellerRole);
    }

    public void addBuyer(NewUserRequest newUserRequest){
        Role buyerRole = roleRepository.findById(3L).get();
        addUser(newUserRequest, buyerRole);
    }
}
