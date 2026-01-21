package com.order_processing.service.controller;

import com.order_processing.service.entity.User;
import com.order_processing.service.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/test")
    public ResponseEntity<String> test(){
        return ResponseEntity.ok("Admin Endpoint Test");
    }

    @GetMapping("/all-users")
    public ResponseEntity<List<User>> getAllusers(){
        return ResponseEntity.ok(adminService.getAllUsers());
    }
}
