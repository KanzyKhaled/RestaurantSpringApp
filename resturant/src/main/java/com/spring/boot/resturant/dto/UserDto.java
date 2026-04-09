package com.spring.boot.resturant.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturant.model.ContactInfo;
import com.spring.boot.resturant.model.Order;
import com.spring.boot.resturant.model.Role;
import com.spring.boot.resturant.model.UserDetails;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {
    private Long id;
    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 100, message = "size.name")
    private String username;
    @NotBlank(message = "not_empty.password")
    @Size(min = 8, max = 20, message = "size.password")
    private String password;
    @NotNull(message = "not_empty.userDetails")
    private UserDetails userDetails;

    private List<ContactInfo> contactInfos;
    @NotEmpty(message = "not_empty.role")
    private Set<RoleDto> roles;

    @JsonIgnore
    private List<OrderDto> orders;
}
