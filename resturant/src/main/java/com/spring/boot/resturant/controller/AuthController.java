package com.spring.boot.resturant.controller;

import com.spring.boot.resturant.controller.vm.AuthRequestVm;
import com.spring.boot.resturant.controller.vm.AuthResponseVm;
import com.spring.boot.resturant.controller.vm.SignupRequestVm;
import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.service.AuthService;
import jakarta.transaction.SystemException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    ResponseEntity<AuthResponseVm> login(@RequestBody @Valid AuthRequestVm authRequestVm){
        return  ResponseEntity.ok(authService.login(authRequestVm));
    }

    @PostMapping("/signup")
    ResponseEntity<AuthResponseVm> signup(@RequestBody @Valid SignupRequestVm request) throws SystemException {

        // Map SignupRequestVm → UserDto
        UserDto userDto = new UserDto();
        userDto.setUsername(request.getUsername());
        userDto.setPassword(request.getPassword());

        return ResponseEntity.ok(authService.signup(userDto));
    }
}
