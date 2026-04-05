package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.controller.vm.AuthRequestVm;
import com.spring.boot.resturant.controller.vm.AuthResponseVm;
import com.spring.boot.resturant.dto.RoleDto;
import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.model.RoleCode;
import com.spring.boot.resturant.model.UserDetails;
import com.spring.boot.resturant.service.AuthService;
import com.spring.boot.resturant.service.UserService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.spring.boot.resturant.service.token.TokenHandler;

import java.util.Objects;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {

    private UserService userService;
    private TokenHandler tokenHandler;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public AuthServiceImpl(UserService userService, TokenHandler tokenHandler, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.tokenHandler = tokenHandler;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AuthResponseVm login(AuthRequestVm authRequestVm) {
        UserDto userDto = userService.getUserByUserName(authRequestVm.getUsername());
        if (Objects.isNull(userDto)) {
            throw new RuntimeException("User not found");
        }
        if (!passwordEncoder.matches(authRequestVm.getPassword(), userDto.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return new AuthResponseVm(tokenHandler.createToken(userDto));
    }

    @Override
    public AuthResponseVm signup(UserDto userDto) throws SystemException {

        UserDetails userDetails = new UserDetails();
        userDto.setUserDetails(userDetails);
        userDetails.setAge(0L);        // default age
        userDetails.setAddress("N/A");   // default address
        userDetails.setPhoneNumber("N/A");  // default phone

        userDto.setUserDetails(userDetails);
        UserDto user = userService.createUser(userDto);
        if (Objects.isNull(user)) {
            throw new SystemException("Account not Created");
        }


        return new AuthResponseVm(tokenHandler.createToken(user));
    }
}