package com.example.biblio.controller;

import com.example.biblio.dto.EmprestimoDTO;
import com.example.biblio.entity.Emprestimo;
import com.example.biblio.mapper.Mapper;
import com.example.biblio.service.EmprestimoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/emprestimos")
public class EmprestimoController {

    private final EmprestimoService service;

    public EmprestimoController(EmprestimoService service) {
        this.service = service;
    }

    @GetMapping
    public List<EmprestimoDTO> all(){
        return service.findAll().stream().map(Mapper::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public EmprestimoDTO get(@PathVariable Integer id){
        return Mapper.toDto(service.findById(id));
    }

    @PostMapping
    public EmprestimoDTO create(@RequestBody EmprestimoDTO dto){
        Emprestimo e = Mapper.toEntity(dto);
        e.setId(null);
        return Mapper.toDto(service.create(e));
    }

    @PutMapping("/{id}")
    public EmprestimoDTO update(@PathVariable Integer id, @RequestBody EmprestimoDTO dto){
        Emprestimo e = Mapper.toEntity(dto);
        return Mapper.toDto(service.update(id, e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
