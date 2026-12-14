package com.example.demo.usuario;

import com.example.demo.usuario.dto.UsuarioRequestDTO;
import com.example.demo.usuario.dto.UsuarioResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> getAll(){
        return ResponseEntity.ok(usuarioService.getAll());
    }

    @GetMapping("{/id}")
    public ResponseEntity<UsuarioResponseDTO> getById(@PathVariable long id){
        return ResponseEntity.ok(usuarioService.getById(id));
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> create(@RequestBody UsuarioRequestDTO usuarioRequestDTO){
        return ResponseEntity.ok(usuarioService.create(usuarioRequestDTO));
    }

    @PutMapping("{/id}")
    public ResponseEntity<UsuarioResponseDTO> update(@PathVariable long id,@RequestBody UsuarioRequestDTO usuarioRequestDTO){
        return ResponseEntity.ok(usuarioService.update(id,usuarioRequestDTO));
    }

    @DeleteMapping("{/id}")
    public void deleteById(@PathVariable long id){
        usuarioService.delete(id);
    }

}
