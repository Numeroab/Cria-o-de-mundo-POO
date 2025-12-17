package com.rpg.controller;

import com.rpg.dto.HabilidadeDTO;
import com.rpg.model.Habilidade;
import com.rpg.service.HabilidadeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/habilidades")
public class HabilidadeController {

    private final HabilidadeService habilidadeService;

    public HabilidadeController(HabilidadeService habilidadeService) {
        this.habilidadeService = habilidadeService;
    }

    @PostMapping
    public Habilidade criarHabilidade(@RequestBody HabilidadeDTO habilidadeDTO) {
        return habilidadeService.criarHabilidade(habilidadeDTO);
    }

    @GetMapping
    public List<Habilidade> listarTodas() {
        return habilidadeService.listarTodas();
    }

    @GetMapping("/profissao/{profissao}")
    public List<Habilidade> listarPorProfissao(@PathVariable String profissao) {
        return habilidadeService.listarPorProfissao(profissao);
    }

    @GetMapping("/{id}")
    public Habilidade buscarPorId(@PathVariable Long id) {
        return habilidadeService.buscarPorId(id);
    }
}
