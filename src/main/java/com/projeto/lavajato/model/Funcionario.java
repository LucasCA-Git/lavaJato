package com.projeto.lavajato.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String telefone;
    private String cargo;

    public Funcionario() {}

    public Funcionario(String nome, String telefone, String cargo) {
        this.nome = nome;
        this.telefone = telefone;
        this.cargo = cargo;
    }
}
