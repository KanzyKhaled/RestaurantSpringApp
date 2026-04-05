package com.spring.boot.resturant.service;

import com.spring.boot.resturant.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    UserDto getUserByUserName(String username);
    UserDto createUser(UserDto dto);
    UserDto updateUser(UserDto dto);
    void deleteUser(Long id);
}
