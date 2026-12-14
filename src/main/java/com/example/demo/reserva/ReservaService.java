package com.example.demo.reserva;

import com.example.demo.reserva.dto.ReservaRequestDTO;
import com.example.demo.reserva.dto.ReservaResponseDTO;
import com.example.demo.sala.Sala;
import com.example.demo.sala.SalaRepository;
import com.example.demo.sala.dto.SalaRequestDTO;
import com.example.demo.sala.dto.SalaResponseDTO;
import com.example.demo.usuario.Usuario;
import com.example.demo.usuario.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservaService {

    private final SalaRepository salaRepository;
    private final ReservaRepository reservaRepository;
    private final UsuarioRepository usuarioRepository;

    @Transactional
    public ReservaResponseDTO create(ReservaRequestDTO dto) {
        Usuario u = usuarioRepository.findById(dto.idUsuario())
                .orElseThrow(() -> new EntityNotFoundException("No existe el usuario: " + dto.idUsuario()));
        Sala s = salaRepository.findById(dto.idSala())
                .orElseThrow(() -> new EntityNotFoundException("No existe la sala con id" + dto.idSala()));

        if(!dto.horaFin().isAfter(dto.horaInicio())) {
            new IllegalArgumentException("Hora Inicio no valido");
        }

        if(reservaRepository.existsByIdSalaAndFechaAndHoraInicioLessThanAndHoraFinGreaterThan(
                dto.idSala(), dto.fechaReserva(), dto.horaFin(), dto.horaInicio()
        )) {
            new IllegalArgumentException("Hora ocupado");
        }

        Reserva r = new Reserva ();
        r.setFechaReserva(dto.fechaReserva());
        r.setHoraInicio(dto.horaInicio());
        r.setHoraFin(dto.horaFin());

        return toResponse(reservaRepository.save(r));
    }

    @Transactional(readOnly = true)
    public List<ReservaResponseDTO> getAll(){
        return reservaRepository.findAll().stream()
                .map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ReservaResponseDTO getById(long id){
        return toResponse(reservaRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("No existe la reserva con el id: " + id)));
    }

    @Transactional
    public ReservaResponseDTO update(long id, ReservaRequestDTO dto) {
        Reserva r = reservaRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("No existe el sala con el id: " + id));
        r.setFechaReserva(dto.fechaReserva());
        r.setHoraFin(dto.horaFin());
        r.setHoraInicio(dto.horaInicio());

        return toResponse(reservaRepository.save(r));
    }

    @Transactional
    public void delete(long id){
        reservaRepository.deleteById(id);
    }

    private ReservaResponseDTO toResponse (Reserva r){
        return new ReservaResponseDTO(
                r.getId(),
                r.getSala().getId(),
                r.getSala().getNombre(),
                r.getUsuario().getId(),
                r.getUsuario().getNombre(),
                r.getFechaReserva(),
                r.getHoraInicio(),
                r.getHoraFin());
    }
}
