package com.example.TP3.model;

import jakarta.persistence.*;

@Entity
public class Fornecedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String contato;
    private String produtoFornecido;

    public Fornecedor() {}

    public Fornecedor(String nome, String contato, String produtoFornecido) {
        this.nome = nome;
        this.contato = contato;
        this.produtoFornecido = produtoFornecido;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getContato() { return contato; }
    public void setContato(String contato) { this.contato = contato; }

    public String getProdutoFornecido() { return produtoFornecido; }
    public void setProdutoFornecido(String produtoFornecido) { this.produtoFornecido = produtoFornecido; }
}
