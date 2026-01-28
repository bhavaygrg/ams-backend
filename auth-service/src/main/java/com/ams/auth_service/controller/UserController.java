package com.ams.auth_service.controller;

import com.ams.auth_service.dto.UserDto;
import com.ams.auth_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * GET /v1/user/{userId}
     * Retrieve user details by userId
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto.UserResponse> getUser(@PathVariable UUID userId) {
        UserDto.UserResponse user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    /**
     * PUT /v1/user/{userId}
     * Update user details
     */
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto.UserResponse> updateUser(
            @PathVariable UUID userId,
            @RequestBody UserDto.UpdateUserRequest request) {
        UserDto.UserResponse updatedUser = userService.updateUser(userId, request);
        return ResponseEntity.ok(updatedUser);
    }

    /**
     * DELETE /v1/user/{userId}
     * Delete user by userId
     */
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID userId) {
        userService.deleteUser(userId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}