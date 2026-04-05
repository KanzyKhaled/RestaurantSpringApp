package com.spring.boot.resturant.config;

import com.spring.boot.resturant.dto.ExceptionDto;
import com.spring.boot.resturant.service.bundleMessage.BundleMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

@ControllerAdvice
public class ExceptionConfig {
    @Autowired
    private MessageSource messageSource;

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionDto> handleException(Exception exception) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ExceptionDto(BundleMessageService.getBundleMessageWithArandEn(exception.getMessage()))
        );

    }




}
