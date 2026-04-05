package com.spring.boot.resturant.dto;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturant.model.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDetailsDto {
    private Long id;
    @NotNull(message = "not_empty.age")
    private Long age;
    @NotBlank(message = "not_empty.phoneNumber")
    private String phoneNumber;
    @NotBlank(message = "not_empty.address")
    private String address;
    @NotNull(message = "not_empty.userId")
    private Long userId;
}

