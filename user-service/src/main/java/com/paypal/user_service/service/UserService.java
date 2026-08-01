package com.paypal.user_service.service;

import com.paypal.user_service.dto.RegisterRequest;
import com.paypal.user_service.dto.UserResponse;
import com.paypal.user_service.entity.UserEntity;
import com.paypal.user_service.exception.DuplicateEmailException;
import com.paypal.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("Email already registered");
        }

        UserEntity entity = new UserEntity();
        entity.setName(request.getName());
        entity.setEmail(request.getEmail());
        entity.setPhone(request.getPhone());

        UserEntity saved = userRepository.save(entity);
        return new UserResponse(saved);
    }

    public UserResponse getById(Long id) {
        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return new UserResponse(entity);
    }
}
