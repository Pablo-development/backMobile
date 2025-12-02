package com.example.biblio.dto;

public class EmprestimoDTO {
    private Integer id;
    private String cliente;
    private String livro;
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getLivro() { return livro; }
    public void setLivro(String livro) { this.livro = livro; }
}
