package com.dipak.job.Service;

import com.dipak.job.modal.User;
import com.dipak.job.payload.UpdateUserRequest;
import dto.response.UserResponse;

import java.util.List;

public interface UserService {

    User getUserByEmail(String email) throws Exception;

    User getUserById(Long id) throws Exception;

    List<User> getAllUsers();

    UserResponse updatedProfile(String email, UpdateUserRequest req) throws Exception;

    // admin action

    UserResponse suspendUser(Long id) throws Exception;

    UserResponse activateUser(Long id) throws Exception;

    UserResponse deleteUser(Long id) throws Exception;
}
