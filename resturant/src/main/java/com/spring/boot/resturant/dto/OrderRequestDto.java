package com.spring.boot.resturant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderRequestDto {
    @NotNull(message = "not_empty.userId")
    private Long userId;

    @NotNull(message = "not_empty.code")
    private String code;

    @NotEmpty(message = "not_empty.productIds")
    private List<Long> productIds;
}


