package com.example.biblio.mapper;

import com.example.biblio.dto.*;
import com.example.biblio.entity.*;

public class Mapper {
    public static LivroDTO toDto(Livro l){
        if(l==null) return null;
        LivroDTO d = new LivroDTO();
        d.setCodigo(l.getCodigo());
        d.setNome(l.getNome());
        d.setQuantidade(l.getQuantidade());
        return d;
    }
    public static Livro toEntity(LivroDTO d){
        if(d==null) return null;
        Livro l = new Livro();
        l.setCodigo(d.getCodigo());
        l.setNome(d.getNome());
        l.setQuantidade(d.getQuantidade());
        return l;
    }
    public static EmprestimoDTO toDto(Emprestimo e){
        if(e==null) return null;
        EmprestimoDTO d = new EmprestimoDTO();
        d.setId(e.getId());
        d.setCliente(e.getCliente());
        d.setLivro(e.getLivro());
        return d;
    }
    public static Emprestimo toEntity(EmprestimoDTO d){
        if(d==null) return null;
        Emprestimo e = new Emprestimo();
        e.setId(d.getId());
        e.setCliente(d.getCliente());
        e.setLivro(d.getLivro());
        return e;
    }
}
