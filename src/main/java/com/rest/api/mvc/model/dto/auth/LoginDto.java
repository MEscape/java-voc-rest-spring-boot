package com.rest.api.mvc.model.dto.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginDto {
    @NotBlank(message = "Username should not be null")
    private String username;

    @NotBlank(message = "Password should not be null")
    private String password;
}