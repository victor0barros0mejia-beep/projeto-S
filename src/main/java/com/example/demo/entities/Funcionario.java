package com.example.demo.entities;

import jakarta.persistence.*;
import java.time.Instant;
import java.math.BigDecimal;

@Entity
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200)
    private String nome;

    @Column(unique = true)
    private String matricula;

    @Column(length = 100)
    private String cargo;

    private Instant dataAdmissao;

    @Column(precision = 10, scale = 2)
    private BigDecimal salario;

    // Construtores
    public Funcionario(String nome, String matricula, String cargo, Instant dataAdmissao, BigDecimal salario) {
        this.nome = nome;
        this.matricula = matricula;
        this.cargo = cargo;
        this.dataAdmissao = dataAdmissao;
        this.salario = salario;
    }

    public Funcionario() {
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

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Instant getDataAdmissao() {
        return dataAdmissao;
    }

    public void setDataAdmissao(Instant dataAdmissao) {
        this.dataAdmissao = dataAdmissao;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }
}