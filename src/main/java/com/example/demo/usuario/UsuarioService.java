package com.example.demo.usuario;

import com.example.demo.reserva.dto.ReservaResponseDTO;
import com.example.demo.usuario.dto.UsuarioRequestDTO;
import com.example.demo.usuario.dto.UsuarioResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@RequiredArgsConstructor
@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioResponseDTO create(UsuarioRequestDTO dto) {
        if(!usuarioRepository.existsByCorreo(dto.correo())){
            Usuario u = new Usuario();
            u.setCorreo(dto.correo());
            u.setNombre(dto.nombre());
            u.setPassword_hash(passwordEncoder.encode(dto.password_hash()));
            return toResponse(usuarioRepository.save(u));
        }
        throw new IllegalStateException("Ya existe un cliente con ese correo: " + dto.correo());
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> getAll(){
        return usuarioRepository.findAll().stream()
                .map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO getById(long id){
        return toResponse(usuarioRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("No existe el usuario con el id: " + id)));
    }

    @Transactional
    public UsuarioResponseDTO update(long id, UsuarioRequestDTO dto) {
        Usuario u = usuarioRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("No existe el usuario con el id: " + id));
        u.setCorreo(dto.correo());
        if(dto.password_hash() != null){
            u.setPassword_hash(passwordEncoder.encode(dto.password_hash()));
        }
        return toResponse(usuarioRepository.save(u));
    }

    @Transactional
    public void delete(long id){
        usuarioRepository.deleteById(id);
    }







    private UsuarioResponseDTO toResponse(Usuario usuario) {
        List<ReservaResponseDTO> reservas = usuario.getReservas().stream()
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

        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                reservas
        );
    }
}
