package com.example.demo.reserva.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservaRequestDTO (
        @NotNull(message = "Debe selecciona una sala")
        @Positive
        long idSala,

        @NotNull(message = "Usuario invalido")
        @Positive
        long idUsuario,

        @NotNull(message = "La fecha debe ser valida")
        @FutureOrPresent(message = "La fecha no puede ser anterior")
        LocalDate fechaReserva,

        @FutureOrPresent
        LocalTime horaInicio,

        @NotNull(message = "Selecciona una sala")
        @FutureOrPresent(message = "Debe ser futura")
        LocalTime horaFin
){

}
