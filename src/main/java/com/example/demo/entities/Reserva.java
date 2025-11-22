package com.example.demo.entities;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Instant dataReserva;

    @Column(length = 50)
    private String status;

    private String livro;
    private String usuario;

    // Construtores
    public Reserva(Instant dataReserva, String status, String livro, String usuario) {
        this.dataReserva = dataReserva;
        this.status = status;
        this.livro = livro;
        this.usuario = usuario;
    }

    public Reserva() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getDataReserva() {
        return dataReserva;
    }

    public void setDataReserva(Instant dataReserva) {
        this.dataReserva = dataReserva;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLivro() {
        return livro;
    }

    public void setLivro(String livro) {
        this.livro = livro;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}