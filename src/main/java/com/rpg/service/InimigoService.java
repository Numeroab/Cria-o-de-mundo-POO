package com.rpg.service;

import com.rpg.dto.InimigoDTO;
import com.rpg.model.Inimigo;
import com.rpg.repository.InimigoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class InimigoService {

    private final InimigoRepository inimigoRepository;

    public InimigoService(InimigoRepository inimigoRepository) {
        this.inimigoRepository = inimigoRepository;
    }

    @org.springframework.transaction.annotation.Transactional
    public Inimigo criarInimigo(InimigoDTO dto) {
        Inimigo inimigo = new Inimigo(dto.getNome(), dto.getTipo());
        return inimigoRepository.save(inimigo);
    }

    public List<Inimigo> listarTodos() {
        return inimigoRepository.findAll();
    }

    public Inimigo buscarPorId(Long id) {
        return inimigoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Inimigo não encontrado"));
    }
}
