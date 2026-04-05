package com.spring.boot.resturant.service;

import com.spring.boot.resturant.dto.UserDetailsDto;

public interface UserDetailsService {
    UserDetailsDto getByUserId(Long userId);
    UserDetailsDto save(UserDetailsDto dto);
}

