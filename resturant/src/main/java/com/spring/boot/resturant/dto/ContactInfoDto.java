package com.spring.boot.resturant.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ContactInfoDto {
    private Long id;
    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 100, message = "size.name")
    private String name;
    @NotBlank(message = "not_empty.email")
    private String email;
    @NotBlank(message = "not_empty.subject")
    private String subject;
    @NotBlank(message = "not_empty.message")
    private String message;
    @NotNull(message = "userId_not_empty.message")
    private Long userId;
}
