package com.example.demo.sala.dto;

import com.example.demo.reserva.dto.ReservaResponseDTO;

import java.util.List;

public record SalaResponseDTO(
        long id,
        String nombre,
        int capacidad,
        String ubicacion,
        List<ReservaResponseDTO> reservas
) {
}
