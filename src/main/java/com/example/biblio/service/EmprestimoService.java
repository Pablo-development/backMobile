package com.example.biblio.service;

import com.example.biblio.entity.Emprestimo;
import com.example.biblio.exception.NotFoundException;
import com.example.biblio.repository.EmprestimoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmprestimoService {

    private final EmprestimoRepository repo;

    public EmprestimoService(EmprestimoRepository repo) {
        this.repo = repo;
    }

    public Emprestimo create(Emprestimo e){ return repo.save(e); }
    public Emprestimo findById(Integer id){ return repo.findById(id).orElseThrow(() -> new NotFoundException("Empréstimo não encontrado")); }
    public List<Emprestimo> findAll(){ return repo.findAll(); }
    public Emprestimo update(Integer id, Emprestimo e){
        Emprestimo ex = findById(id);
        ex.setCliente(e.getCliente());
        ex.setLivro(e.getLivro());
        return repo.save(ex);
    }
    public void delete(Integer id){ repo.deleteById(id); }
}
