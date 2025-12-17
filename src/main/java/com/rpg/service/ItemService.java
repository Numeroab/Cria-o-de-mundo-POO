package com.rpg.service;

import com.rpg.dto.ItemDTO;
import com.rpg.model.Item;
import com.rpg.model.Personagem;
import com.rpg.repository.ItemRepository;
import com.rpg.repository.PersonagemRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final PersonagemRepository personagemRepository;

    public ItemService(ItemRepository itemRepository, PersonagemRepository personagemRepository) {
        this.itemRepository = itemRepository;
        this.personagemRepository = personagemRepository;
    }

    public Item criarItem(ItemDTO dto) {
        Item item = new Item(dto.getNome());
        return itemRepository.save(item);
    }

    public List<Item> listarTodos() {
        return itemRepository.findAll();
    }

    public void adicionarItemAPersonagem(Long personagemId, Long itemId) {
        Personagem personagem = personagemRepository.findById(personagemId)
                .orElseThrow(() -> new IllegalArgumentException("Personagem não encontrado"));
        
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Item não encontrado"));
        
        personagem.adicionarItem(item);
        personagemRepository.save(personagem);
    }

    public void criarItemEAdicionar(Long personagemId, String nomeItem) {
        Personagem personagem = personagemRepository.findById(personagemId)
                .orElseThrow(() -> new IllegalArgumentException("Personagem não encontrado"));
        
        Item item = new Item(nomeItem);
        itemRepository.save(item);
        
        personagem.adicionarItem(item);
        personagemRepository.save(personagem);
    }
}
