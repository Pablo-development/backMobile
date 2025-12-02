package com.example.biblio.service;

import com.example.biblio.entity.Livro;
import com.example.biblio.exception.NotFoundException;
import com.example.biblio.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repo;

    public LivroService(LivroRepository repo) {
        this.repo = repo;
    }

    public Livro create(Livro livro){ return repo.save(livro); }
    public Livro update(Integer codigo, Livro livro){
        Livro existing = findById(codigo);
        existing.setNome(livro.getNome());
        existing.setQuantidade(livro.getQuantidade());
        return repo.save(existing);
    }
    public Livro findById(Integer codigo){ return repo.findById(codigo).orElseThrow(() -> new NotFoundException("Livro não encontrado")); }
    public List<Livro> findAll(){ return repo.findAll(); }
    public void delete(Integer codigo){ repo.deleteById(codigo); }
}
