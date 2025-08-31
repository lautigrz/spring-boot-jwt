package com.example.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {

    @Email
    @NotBlank
    private String email;
    @NotBlank
    @Size(max = 10)
    private String username;
    @NotBlank
    private String password;
    private Set<String> roles;

}
