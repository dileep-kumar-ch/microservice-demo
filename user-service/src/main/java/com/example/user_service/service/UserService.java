package com.example.user_service.service;

import com.example.user_service.dto.UserDto;
import com.example.user_service.model.User;

import java.util.List;

public interface UserService {

    User createUser(UserDto userDto);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, UserDto userDto);

    void deleteUser(Long id);
}