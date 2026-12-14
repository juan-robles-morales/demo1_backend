package com.example.demo.usuario.dto;

import com.example.demo.reserva.dto.ReservaResponseDTO;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;

import java.util.List;

public record UsuarioRequestDTO(

        @NotBlank (message = "El nombre no pued etar vacio")
        String nombre,

        @NotBlank(message = "El correo es obligatorio")
        @Email
        String correo,

        @NotBlank(message = "La contrasenmia es obliagotioia")
        String password_hash,

        @Null
        List<ReservaResponseDTO> reservas
) {
}
