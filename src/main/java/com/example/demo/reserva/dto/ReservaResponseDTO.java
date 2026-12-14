package com.example.demo.reserva.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaResponseDTO(
        long id,
        long idSala,
        String nombreSala,
        long idUsuario,
        String nombreUsuario,
        LocalDate fechaReserva,
        LocalTime horaInicio,
        LocalTime horaFin
) {
}
