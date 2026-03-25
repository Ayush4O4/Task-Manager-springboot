package com.ayush.task_manager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
@AllArgsConstructor
@Data
@NoArgsConstructor
public class UserRegisterRequestDto {
    @NotBlank(message = "username cannot be blank")
    private String username;
    @NotBlank(message = "password is required")

    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "password must contain 1 lowercase,1 uppercase,1 numeric,1 special character and minimum length must be 8"
    )
    private String password;

}
