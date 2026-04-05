package com.spring.boot.resturant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ChefDto {
    private Long id;
    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 100, message = "size.name")
    private String name;
    @NotBlank(message = "not_empty.spec")
    private String spec;
    @NotBlank(message = "not_empty.image_path")
    private String logoPath;
    @NotBlank(message = "not_empty.link")
    private String faceLink;
    @NotBlank(message = "not_empty.link")
    private String tweLink;
    @NotBlank(message = "not_empty.link")
    private String instaLink;
}

