package com.example.demo.entities;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100) // ajustei o tamanho, 11 é muito pequeno para um nome
    private String nome;

    private String nacionalidade;
    private Instant dataNascimento;
    private String biografia;

    // Construtores
    public Autor(String nome, String nacionalidade, String biografia) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.biografia = biografia;
    }

    public Autor() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public Instant getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Instant dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }
}