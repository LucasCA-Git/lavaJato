package com.projeto.lavajato.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placa;
    private String modelo;

    @ManyToOne
    private Cliente dono;

    public Veiculo() {}

    public Veiculo(String placa, String modelo, Cliente dono) {
        this.placa = placa;
        this.modelo = modelo;
        this.dono = dono;
    }
}
