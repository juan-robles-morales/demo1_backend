package com.example.demo.Auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRegisterRequestDTO (
        @NotBlank(message = "El nombre no pued etar vacio")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Email
        String correo,

        @NotBlank(message = "La contrasenmia es obliagotioia")
        String password_hash

){
}
