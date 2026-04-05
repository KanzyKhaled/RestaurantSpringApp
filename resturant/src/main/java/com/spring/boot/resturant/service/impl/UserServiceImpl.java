package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.mapper.UserMapper;
import com.spring.boot.resturant.model.Role;
import com.spring.boot.resturant.model.RoleCode;
import com.spring.boot.resturant.model.User;
import com.spring.boot.resturant.repo.RoleRepo;
import com.spring.boot.resturant.service.UserService;
import com.spring.boot.resturant.repo.UserRepo;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
@Service
public class UserServiceImpl implements UserService {

    private final UserRepo repository;
    private final UserMapper mapper;
    private final RoleRepo roleRepo;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepo repository, @Lazy PasswordEncoder passwordEncoder,RoleRepo roleRepo, UserMapper mapper) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepo = roleRepo;
        this.mapper = mapper;
    }




    @Override
    public List<UserDto> getAllUsers() {
        try {
            List<User> users = repository.findAllByOrderByIdAsc();
            if (users.isEmpty()) throw new SystemException("users.not.found");
            return users.stream().map(mapper::toUserDto).collect(Collectors.toList());
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public UserDto getUserById(Long id) {
        try {
            Optional<User> user = repository.findById(id);
            if (user.isEmpty()) throw new SystemException("user.not.found");
            return mapper.toUserDto(user.get());
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public UserDto getUserByUserName(String username) {
        try {
            Optional<User> user = repository.findByUsername(username);
            if (user.isEmpty()) throw new SystemException("users.not.found");
            return mapper.toUserDto(user.get());
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }




    @Override
    public UserDto createUser(UserDto dto) {
        try {
            if (Objects.nonNull(dto.getId())) throw new SystemException("id.must_be.null");
            if (repository.findByUsername(dto.getUsername()).isPresent()) throw new SystemException("user.already.exists");

            User user = mapper.toUser(dto);
            user.setPassword(passwordEncoder.encode(dto.getPassword()));

            //  Fetch real Role from DB
            if (user.getRoles() == null || user.getRoles().isEmpty()) {
                Role defaultRole = roleRepo.findByCode(RoleCode.USER)
                        .orElseThrow(() -> new RuntimeException("Default role not found in DB"));
                user.setRoles(Set.of(defaultRole));
            }
            // Ensure UserDetails is linked to User
            if (user.getUserDetails() != null) {
                user.getUserDetails().setUser(user);
            }
            // Also link ContactInfos and Orders if needed
            if (user.getContactInfos() != null) {
                user.getContactInfos().forEach(ci -> ci.setUser(user));
            }


            return mapper.toUserDto(repository.save(user));
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public UserDto updateUser(UserDto dto) {
        try {
            if (Objects.isNull(dto.getId())) throw new SystemException("id.must_not_be.null");
            User user = mapper.toUser(dto);
            return mapper.toUserDto(repository.save(user));
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void deleteUser(Long id) {
        try {
            if (Objects.isNull(id)) throw new SystemException("id.must_be.not_null");
            getUserById(id);
            repository.deleteById(id);
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
