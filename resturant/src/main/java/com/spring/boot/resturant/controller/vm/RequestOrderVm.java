package com.spring.boot.resturant.controller.vm;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class RequestOrderVm {
    private Long id;

    @NotEmpty(message = "not_empty.userId")
    private Long userId;
    @NotEmpty(message ="not_empty.totalPrice")
    private double totalPrice;
    @NotEmpty(message ="not_empty.totalNumber")
    private double totalNumber;
    @NotEmpty(message ="not_empty.productIds")
    List<Long> productIds;
}
