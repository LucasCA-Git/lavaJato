package com.projeto.lavajato.service;

import com.projeto.lavajato.model.Atendimento;
import com.projeto.lavajato.repository.AtendimentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LavaJatoService {

    private final AtendimentoRepository atendimentoRepository;

    public LavaJatoService(AtendimentoRepository atendimentoRepository) {
        this.atendimentoRepository = atendimentoRepository;
    }

    public Atendimento registrarAtendimento(Atendimento atendimento) {
        atendimento.registrarPagamento(); // já marca como pago
        return atendimentoRepository.save(atendimento);
    }

    public List<Atendimento> listarAtendimentos() {
        return atendimentoRepository.findAll();
    }
}
