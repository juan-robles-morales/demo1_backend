package com.example.demo.Auth;

import com.example.demo.Auth.dto.AuthResponseDTO;
import com.example.demo.Auth.dto.UsuarioAuthResponseDTO;
import com.example.demo.Auth.dto.UsuarioLoginRequestDTO;
import com.example.demo.Auth.dto.UsuarioRegisterRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login (@RequestBody UsuarioLoginRequestDTO dto){
        return ResponseEntity.ok(authService.login(dto));
    }

    @PostMapping("/register")
    public ResponseEntity<UsuarioAuthResponseDTO> register (@RequestBody UsuarioRegisterRequestDTO dto){
        return ResponseEntity.ok(authService.register(dto));
    }
}
