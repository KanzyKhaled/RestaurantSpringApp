package com.spring.boot.resturant.service.impl.userdetailsservice;

import com.spring.boot.resturant.dto.RoleDto;
import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.model.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class CustomUserDetails implements UserDetails {

    private UserDto userDto;
    public CustomUserDetails (UserDto userDto){
        this.userDto = userDto;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return userDto.getRoles().stream().map(roleDto ->
                new SimpleGrantedAuthority("ROLE_" + roleDto.getCode().toString())).collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return "{noop}" + userDto.getPassword();
    }

    @Override
    public String getUsername() {
        return userDto.getUsername();
    }
}
