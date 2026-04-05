package com.spring.boot.resturant.dto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturant.model.RoleCode;
import com.spring.boot.resturant.model.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleDto {
    private Long id;
    @NotNull(message = "not_empty.roleCode")
    private RoleCode code;
//    @JsonIgnore
//    private Set<UserDto> users;
}
