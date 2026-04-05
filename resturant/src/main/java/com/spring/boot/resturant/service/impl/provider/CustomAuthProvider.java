package com.spring.boot.resturant.service.impl.provider;


import com.spring.boot.resturant.dto.RoleDto;
import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.mapper.UserMapper;
import com.spring.boot.resturant.model.User;
import com.spring.boot.resturant.repo.UserRepo;
import com.spring.boot.resturant.service.UserService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

//@Component
public class CustomAuthProvider implements AuthenticationProvider {

    private UserService userService;
    @Autowired
    public CustomAuthProvider(UserService userService) {
        this.userService = userService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        System.out.println("CustomAuthProvider invoked for user: " + authentication.getName());

        String username = authentication.getPrincipal().toString();
        String password =  authentication.getCredentials().toString();

        UserDto userDto = userService.getUserByUserName(username);


        if (userDto == null || userDto.getRoles() == null) {
            throw new RuntimeException("User not found or roles not assigned");
        }


        Set<RoleDto> roleDtos = userDto.getRoles();
        if(!userDto.getPassword().equals(password)){
            throw new RuntimeException("Invalid Password");
        }

        List<SimpleGrantedAuthority> roles = getAuthorities(userDto);
        return new UsernamePasswordAuthenticationToken(username,password,roles);
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }


    private List<SimpleGrantedAuthority> getAuthorities(UserDto userDto) {
        return userDto.getRoles().stream().map(roleDto ->
                new SimpleGrantedAuthority("ROLE_" + roleDto.getCode().toString())).collect(Collectors.toList());
    }
}
