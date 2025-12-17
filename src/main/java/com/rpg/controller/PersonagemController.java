package com.rpg.controller;

import com.rpg.dto.ItemDTO;
import com.rpg.dto.PersonagemDTO;
import com.rpg.model.Item;
import com.rpg.model.Personagem;
import com.rpg.service.ItemService;
import com.rpg.service.PersonagemService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/personagens")
public class PersonagemController {

    private final PersonagemService personagemService;
    private final ItemService itemService;

    public PersonagemController(PersonagemService personagemService, ItemService itemService) {
        this.personagemService = personagemService;
        this.itemService = itemService;
    }

    // Cadastrar novo personagem
    @PostMapping
    public Personagem criar(@RequestBody PersonagemDTO personagemDTO) {
        return personagemService.salvar(personagemDTO);
    }

    // Listar todos os personagens com seus estados
    @GetMapping
    public List<Personagem> listar() {
        return personagemService.listarTodos();
    }

    // Listar todos os itens
    @GetMapping("/itens")
    public List<Item> listarItens() {
        return itemService.listarTodos();
    }

    // Buscar personagem específico
    @GetMapping("/{id}")
    public Personagem buscar(@PathVariable Long id) {
        Personagem personagem = personagemService.buscarPorId(id);
        if (personagem == null) {
            throw new IllegalArgumentException("Personagem não encontrado");
        }
        return personagem;
    }

    // Cadastrar novo item
    @PostMapping("/itens")
    public Item criarItem(@RequestBody ItemDTO itemDTO) {
        return itemService.criarItem(itemDTO);
    }

    // Adicionar item ao personagem
    @PostMapping("/{personagemId}/itens/{itemId}")
    public void adicionarItem(@PathVariable Long personagemId, @PathVariable Long itemId) {
        itemService.adicionarItemAPersonagem(personagemId, itemId);
    }
}

