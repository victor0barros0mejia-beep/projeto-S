package com.example.demo.entities;

import jakarta.persistence.*;
import java.time.Instant;
import java.math.BigDecimal;

@Entity
public class Multa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(precision = 10, scale = 2)
    private BigDecimal valor;

    private Instant dataGeracao;

    @Column(length = 500)
    private String motivo;

    private Boolean pago;

    // Construtores
    public Multa(BigDecimal valor, Instant dataGeracao, String motivo, Boolean pago) {
        this.valor = valor;
        this.dataGeracao = dataGeracao;
        this.motivo = motivo;
        this.pago = pago;
    }

    public Multa() {
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Instant getDataGeracao() {
        return dataGeracao;
    }

    public void setDataGeracao(Instant dataGeracao) {
        this.dataGeracao = dataGeracao;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Boolean getPago() {
        return pago;
    }

    public void setPago(Boolean pago) {
        this.pago = pago;
    }
}