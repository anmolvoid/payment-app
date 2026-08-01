package com.paypal.notification_service.service;

import com.paypal.notification_service.client.UserClient;
import com.paypal.notification_service.dto.CreateNotificationRequest;
import com.paypal.notification_service.dto.NotificationResponse;
import com.paypal.notification_service.entity.NotificationEntity;
import com.paypal.notification_service.repository.NotificationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    private final UserClient userClient;

    public NotificationService(NotificationRepository notificationRepository, UserClient userClient) {
        this.notificationRepository = notificationRepository;
        this.userClient = userClient;
    }

    public NotificationResponse create(CreateNotificationRequest request) {
        try {
            userClient.getUser(request.getUserId());
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "User service is unavailable for userId: " + request.getUserId());
        }

        NotificationEntity entity = new NotificationEntity(request.getUserId(), request.getTitle(), request.getMessage(), request.getType());
        NotificationEntity saved = notificationRepository.save(entity);
        return new NotificationResponse(saved);
    }

    public List<NotificationResponse> findByUserId(Long userId) {
        return notificationRepository.findByUserId(userId).stream()
                .map(NotificationResponse::new)
                .toList();
    }
}
