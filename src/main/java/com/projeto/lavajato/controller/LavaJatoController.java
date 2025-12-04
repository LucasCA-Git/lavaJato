package com.projeto.lavajato.controller;

import com.projeto.lavajato.model.Atendimento;
import com.projeto.lavajato.service.LavaJatoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/atendimentos")
public class LavaJatoController {

    private final LavaJatoService service;

    public LavaJatoController(LavaJatoService service) {
        this.service = service;
    }

    @PostMapping
    public Atendimento criar(@RequestBody Atendimento atendimento) {
        atendimento.registrarPagamento(); // marcar como pago
        return service.registrarAtendimento(atendimento);
    }

    @GetMapping
    public List<Atendimento> listar() {
        return service.listarAtendimentos();
    }
}
