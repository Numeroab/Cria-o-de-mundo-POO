package com.rpg.controller;

import com.rpg.dto.InimigoDTO;
import com.rpg.model.Inimigo;
import com.rpg.service.InimigoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inimigos")
public class InimigoController {

    private final InimigoService inimigoService;

    public InimigoController(InimigoService inimigoService) {
        this.inimigoService = inimigoService;
    }

    @PostMapping
    public Inimigo criarInimigo(@RequestBody InimigoDTO inimigoDTO) {
        return inimigoService.criarInimigo(inimigoDTO);
    }

    @GetMapping
    public List<Inimigo> listarTodos() {
        return inimigoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Inimigo buscarPorId(@PathVariable Long id) {
        return inimigoService.buscarPorId(id);
    }
}
