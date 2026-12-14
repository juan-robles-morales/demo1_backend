package com.example.demo.Auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioLoginRequestDTO(
        @NotBlank(message = "El correo es obligatorio")
        @Email
        String correo,

        @NotBlank(message = "La contrasenmia es obliagotioia")
        String password_hash
) {

}
