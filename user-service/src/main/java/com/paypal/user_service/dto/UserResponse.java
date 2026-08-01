package com.paypal.user_service.dto;

import com.paypal.user_service.entity.UserEntity;

public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;

    public UserResponse() {}

    public UserResponse(UserEntity entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.email = entity.getEmail();
        this.phone = entity.getPhone();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
