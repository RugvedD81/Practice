package com.practicSpringBoot.Practice.dto;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {

    @NotBlank(message ="Name should not be blank")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email should not be blank")
    private String email;

    @Min(value = 18,message = "Age should be at least 18")
    @Max(value = 60,message = "Age should not be exceed than 60")
    private int age;

    @Pattern(regexp = "\\d{10}",message = "Phone no should be 10 digits")
    private String phoneNO;
}
