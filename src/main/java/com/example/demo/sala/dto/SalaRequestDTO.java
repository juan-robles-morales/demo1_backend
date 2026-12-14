package com.example.demo.sala.dto;

import com.example.demo.reserva.dto.ReservaResponseDTO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record SalaRequestDTO (
        @NotNull(message = "El nombre es obligatorio")
        String nombre,

        @NotNull(message = "La capacidad es obligatoria")
        @Positive
        int capacidad,

        @NotNull(message = "La ubicacion debe ser valida")
        String ubicacion,

        @Null
        List<ReservaResponseDTO> reservas
){

}
