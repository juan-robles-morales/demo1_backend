package com.example.demo.Auth.dto;

import com.example.demo.usuario.dto.UsuarioResponseDTO;

public record AuthResponseDTO (
        String token, UsuarioAuthResponseDTO usuario
){
}
