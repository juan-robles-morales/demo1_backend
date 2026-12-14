package com.example.demo.usuario;

import com.example.demo.usuario.dto.UsuarioRequestDTO;
import com.example.demo.usuario.dto.UsuarioResponseDTO;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioResponseDTO create(UsuarioRequestDTO usuario) {

    }

    private UsuarioResponseDTO toResponse(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario
        );
    }
}
