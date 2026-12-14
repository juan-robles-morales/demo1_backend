package com.example.demo.reserva;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    boolean existsBySalaIdAndFechaReservaAndHoraInicioLessThanAndHoraFinGreaterThan(
            long id,
            LocalDate fecha,
            //Antes de hora fin
            LocalTime horaFin,
            // y despues de hora incio
            LocalTime horaInicio);
}
