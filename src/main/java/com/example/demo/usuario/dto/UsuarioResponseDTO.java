package com.example.demo.usuario.dto;

import com.example.demo.reserva.Reserva;
import com.example.demo.reserva.dto.ReservaResponseDTO;
import jakarta.persistence.*;

import java.util.List;

public record UsuarioResponseDTO(
        long id,

        String nombre,

        String correo,

        List<ReservaResponseDTO> reservas
) {
}
