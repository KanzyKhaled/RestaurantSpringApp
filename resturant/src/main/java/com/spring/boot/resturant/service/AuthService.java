package com.spring.boot.resturant.service;

import com.spring.boot.resturant.controller.vm.AuthRequestVm;
import com.spring.boot.resturant.controller.vm.AuthResponseVm;
import com.spring.boot.resturant.dto.UserDto;
import jakarta.transaction.SystemException;

public interface AuthService {
    AuthResponseVm login(AuthRequestVm authRequestVm);
    AuthResponseVm signup(UserDto userDto) throws SystemException;
}
