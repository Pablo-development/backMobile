package com.example.biblio.controller;

import com.example.biblio.dto.LivroDTO;
import com.example.biblio.entity.Livro;
import com.example.biblio.mapper.Mapper;
import com.example.biblio.service.LivroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @GetMapping
    public List<LivroDTO> all(){
        return service.findAll().stream().map(Mapper::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{codigo}")
    public LivroDTO get(@PathVariable Integer codigo){
        return Mapper.toDto(service.findById(codigo));
    }

    @PostMapping
    public LivroDTO create(@RequestBody LivroDTO dto){
        Livro l = Mapper.toEntity(dto);
        l.setCodigo(null);
        return Mapper.toDto(service.create(l));
    }

    @PutMapping("/{codigo}")
    public LivroDTO update(@PathVariable Integer codigo, @RequestBody LivroDTO dto){
        Livro l = Mapper.toEntity(dto);
        return Mapper.toDto(service.update(codigo, l));
    }

    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> delete(@PathVariable Integer codigo){
        service.delete(codigo);
        return ResponseEntity.noContent().build();
    }
}
