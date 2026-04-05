package com.spring.boot.resturant.dto;

import com.spring.boot.resturant.helper.BundleMessage;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExceptionDto {
    private BundleMessage bundleMessage;
}
