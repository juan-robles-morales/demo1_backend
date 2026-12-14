package com.example.demo.sala;

import com.example.demo.reserva.dto.ReservaResponseDTO;
import com.example.demo.sala.dto.SalaRequestDTO;
import com.example.demo.sala.dto.SalaResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaService {
    private final SalaRepository salaRepository;

    @Transactional
    public SalaResponseDTO create(SalaRequestDTO dto) {
        Sala s = new Sala ();
        s.setNombre(dto.nombre());
        s.setCapacidad(dto.capacidad());
        s.setUbicacion(dto.ubicacion());
        return toResponse(salaRepository.save(s));
    }

    @Transactional(readOnly = true)
    public List<SalaResponseDTO> getAll(){
        return salaRepository.findAll().stream()
                .map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public SalaResponseDTO getById(long id){
        return toResponse(salaRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("No existe el sala con el id: " + id)));
    }

    @Transactional
    public SalaResponseDTO update(long id, SalaRequestDTO dto) {
        Sala s = salaRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("No existe el sala con el id: " + id));
        s.setNombre(dto.nombre());
        s.setCapacidad(dto.capacidad());
        s.setNombre(dto.ubicacion());

        return toResponse(salaRepository.save(s));
    }

    @Transactional
    public void delete(long id){
        salaRepository.deleteById(id);
    }

    private SalaResponseDTO toResponse(Sala sala) {
        List<ReservaResponseDTO> reservas = sala.getReservas().stream()
                .map(r -> new ReservaResponseDTO(
                        r.getId(),
                        r.getSala().getId(),
                        r.getSala().getNombre(),
                        r.getUsuario().getId(),
                        r.getUsuario().getNombre(),
                        r.getFechaReserva(),
                        r.getHoraInicio(),
                        r.getHoraFin()
                )).toList();

        return new SalaResponseDTO(
                sala.getId(),
                sala.getNombre(),
                sala.getCapacidad(),
                sala.getUbicacion(),
                reservas
        );
    }
}
