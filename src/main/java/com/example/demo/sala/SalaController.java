package com.example.demo.sala;

import com.example.demo.sala.SalaService;
import com.example.demo.sala.dto.SalaRequestDTO;
import com.example.demo.sala.dto.SalaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/salas")
@RequiredArgsConstructor
public class SalaController {
    private final SalaService salaService;

    @GetMapping
    public ResponseEntity<List<SalaResponseDTO>> getAll(){
        return ResponseEntity.ok(salaService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalaResponseDTO> getById(@PathVariable long id){
        return ResponseEntity.ok(salaService.getById(id));
    }

    @PostMapping
    public ResponseEntity<SalaResponseDTO> create(@RequestBody SalaRequestDTO salaRequestDTO){
        return ResponseEntity.ok(salaService.create(salaRequestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalaResponseDTO> update(@PathVariable long id,@RequestBody SalaRequestDTO salaRequestDTO){
        return ResponseEntity.ok(salaService.update(id,salaRequestDTO));
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id){
        salaService.delete(id);
    }
}
