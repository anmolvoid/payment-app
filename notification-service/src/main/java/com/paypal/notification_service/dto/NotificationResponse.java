package com.paypal.notification_service.dto;

import com.paypal.notification_service.entity.NotificationEntity;

public class NotificationResponse {
    private Long id;
    private Long userId;
    private String title;
    private String message;
    private String type;

    public NotificationResponse() {}

    public NotificationResponse(NotificationEntity entity) {
        this.id = entity.getId();
        this.userId = entity.getUserId();
        this.title = entity.getTitle();
        this.message = entity.getMessage();
        this.type = entity.getType();
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public String getType() { return type; }
}
