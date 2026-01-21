package com.order_processing.service.dto;

public record NewUserRequest(String name, String email, String username, String password) {
}
