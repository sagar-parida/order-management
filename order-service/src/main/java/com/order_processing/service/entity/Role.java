package com.order_processing.service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
public class Role {

    @Id
    @GeneratedValue
    private long id;

    private String role_name;

    public Role(String role_name) {
        this.role_name = role_name;
    }

    public long getId() {
        return id;
    }

    public String getRole_name() {
        return role_name;
    }
}
