package com.rpg.service;

import com.rpg.dto.PersonagemDTO;
import com.rpg.model.*;
import com.rpg.repository.PersonagemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class PersonagemService {

    private final PersonagemRepository repository;

    public PersonagemService(PersonagemRepository repository) {
        this.repository = repository;
    }

    @org.springframework.transaction.annotation.Transactional
    public Personagem salvar(PersonagemDTO dto) {
        Atributos atributos = new Atributos(
                dto.getAtributos().getForca(),
                dto.getAtributos().getInteligencia(),
                dto.getAtributos().getDestreza()
        );

        ProfissaoEnum profissao = converterProfissao(dto.getProfissao());

        Personagem personagem = new Personagem(dto.getNome(), profissao, atributos);
        return repository.save(personagem);
    }

    public List<Personagem> listarTodos() {
        return repository.findAll();
    }

    public Personagem buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    private ProfissaoEnum converterProfissao(String tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("Profissão não pode ser nula");
        }

        return ProfissaoEnum.valueOf(tipo.toUpperCase());
    }
}
