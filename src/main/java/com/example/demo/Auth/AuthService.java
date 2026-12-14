package com.example.demo.Auth;

import com.example.demo.Auth.dto.AuthResponseDTO;
import com.example.demo.Auth.dto.UsuarioAuthResponseDTO;
import com.example.demo.Auth.dto.UsuarioLoginRequestDTO;
import com.example.demo.Auth.dto.UsuarioRegisterRequestDTO;
import com.example.demo.Auth.security.JwtService;
import com.example.demo.usuario.Usuario;
import com.example.demo.usuario.UsuarioRepository;
import com.example.demo.usuario.UsuarioService;
import com.example.demo.usuario.dto.UsuarioResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponseDTO login(UsuarioLoginRequestDTO dto){
        Usuario u = usuarioRepository.findByCorreo(dto.correo()).orElseThrow(
                ()->new RuntimeException("Usuario no encontrado"));
        if(!passwordEncoder.matches(dto.password_hash(),u.getPassword_hash())){
            throw new BadCredentialsException("Credenciales inválidas");
        }

        String token = jwtService.generateToken(u);                  // aquí se genera
        return new AuthResponseDTO(token, toResponse(u));
    }

    @Transactional
    public UsuarioAuthResponseDTO register(UsuarioRegisterRequestDTO dto){
        Usuario u = new Usuario();
        u.setCorreo(dto.correo());
        u.setNombre(dto.nombre());
        u.setPassword_hash(passwordEncoder.encode(dto.password_hash()));
        return toResponse(usuarioRepository.save(u));

    }

    private UsuarioAuthResponseDTO toResponse(Usuario usuario){
        return new UsuarioAuthResponseDTO(usuario.getId(), usuario.getNombre(), usuario.getCorreo());
    }

}
