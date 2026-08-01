package com.paypal.notification_service.controller;

import com.paypal.notification_service.dto.CreateNotificationRequest;
import com.paypal.notification_service.dto.NotificationResponse;
import com.paypal.notification_service.service.NotificationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationResponse create(@RequestBody CreateNotificationRequest request) {
        return notificationService.create(request);
    }

    @GetMapping("/user/{userId}")
    public List<NotificationResponse> getByUserId(@PathVariable Long userId) {
        return notificationService.findByUserId(userId);
    }
}
