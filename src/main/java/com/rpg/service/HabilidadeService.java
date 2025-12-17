package com.rpg.service;

import com.rpg.dto.HabilidadeDTO;
import com.rpg.model.Habilidade;
import com.rpg.repository.HabilidadeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class HabilidadeService {

    private final HabilidadeRepository habilidadeRepository;

    public HabilidadeService(HabilidadeRepository habilidadeRepository) {
        this.habilidadeRepository = habilidadeRepository;
    }

    @org.springframework.transaction.annotation.Transactional
    public Habilidade criarHabilidade(HabilidadeDTO dto) {
        Habilidade habilidade = new Habilidade(dto.getNome(), dto.getDano(), dto.getProfissao());
        return habilidadeRepository.save(habilidade);
    }

    public List<Habilidade> listarTodas() {
        return habilidadeRepository.findAll();
    }

    public List<Habilidade> listarPorProfissao(String profissao) {
        return habilidadeRepository.findByProfissao(profissao);
    }

    public Habilidade buscarPorId(Long id) {
        return habilidadeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Habilidade não encontrada"));
    }
}
