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
    @NotBlank(message = "not_empty.code")
    private String code;

    @NotNull(message = "not_empty.totalPrice")
    private Double totalPrice;

    @NotNull(message = "not_empty.totalNumber")
    private Integer totalNumber;

    @NotEmpty(message = "not_empty.productIds")
    private List<Long> productIds;

    @NotNull(message = "not_empty.userId")
    private Long userId;
}


