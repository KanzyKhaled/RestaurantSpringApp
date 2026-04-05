package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.dto.UserDetailsDto;
import com.spring.boot.resturant.mapper.UserDetailsMapper;
import com.spring.boot.resturant.model.UserDetails;
import com.spring.boot.resturant.repo.UserDetailsRepo;
import com.spring.boot.resturant.service.UserDetailsService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserDetailsRepo repository;
    private final UserDetailsMapper mapper;

    @Autowired
    public UserDetailsServiceImpl(UserDetailsRepo repository, UserDetailsMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public UserDetailsDto getByUserId(Long userId) {
        try {
            Optional<UserDetails> details = repository.findByUserId(userId);
            if (details.isEmpty()) throw new SystemException("user.details.not.found");
            return mapper.toUserDetailsDto(details.get());
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public UserDetailsDto save(UserDetailsDto dto) {
        try {
            UserDetails entity = mapper.toUserDetails(dto);
            return mapper.toUserDetailsDto(repository.save(entity));
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}

