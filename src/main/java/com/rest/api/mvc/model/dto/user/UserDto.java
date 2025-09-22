package com.rest.api.mvc.model.dto.user;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private int UID;

    @NotBlank(message = "Username should not be null")
    private String username;

    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Password should not be null")
    private String password;

    private String img;

    @Valid
    private MetaDto meta;
}
