package com.dipak.job.controller;

import com.dipak.job.Service.UserService;
import com.dipak.job.mapper.UserMapper;
import com.dipak.job.modal.User;
import com.dipak.job.payload.UpdateUserRequest;
import dto.response.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/api/users/profile")
    private ResponseEntity<UserResponse> getProfile(
            @RequestHeader("X-User-Email") String email
    ) throws Exception {
        User user = userService.getUserByEmail(email);
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }

    @PutMapping("/api/users/profile")
    private ResponseEntity<UserResponse> updateProfile(
            @RequestHeader("X-User-Email") String email,
            @RequestBody UpdateUserRequest req
            ) throws Exception {
      return  ResponseEntity.ok(userService.updatedProfile(email,req));
    }


    @GetMapping("/api/users/{userId}")
    private ResponseEntity<UserResponse> getUserById(
            @PathVariable Long userId
    ) throws Exception {
        User user = userService.getUserById(userId);
        return  ResponseEntity.ok(UserMapper.toDTO(user));
    }

    @PatchMapping("/api/users/{userId}/suspend")
    public ResponseEntity<UserResponse> suspendUser(
            @PathVariable Long userId
    ) throws Exception{
        return ResponseEntity.ok(userService.suspendUser(userId));
    }

    @PatchMapping("/api/users/{userId}/activate")
    public ResponseEntity<UserResponse> activateUser(
            @PathVariable Long userId
    ) throws Exception{
        return ResponseEntity.ok(userService.activateUser(userId));
    }


    @PatchMapping("/api/users/{userId}")
    public ResponseEntity<UserResponse> deleteUser(
            @PathVariable Long userId
    ) throws Exception{
        
        return ResponseEntity.ok(userService.deleteUser(userId));
    }





}
