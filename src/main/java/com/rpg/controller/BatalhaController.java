package com.rpg.controller;

import com.rpg.dto.BatalhaResponseDTO;
import com.rpg.model.Batalha;
import com.rpg.model.Inimigo;
import com.rpg.service.BatalhaService;
import com.rpg.service.InimigoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/batalhas")
public class BatalhaController {

    private final BatalhaService batalhaService;
    private final InimigoService inimigoService;

    public BatalhaController(BatalhaService batalhaService, InimigoService inimigoService) {
        this.batalhaService = batalhaService;
        this.inimigoService = inimigoService;
    }

    // Iniciar uma batalha
    @PostMapping("/iniciar/{personagemId}/{inimigoId}")
    public Batalha iniciarBatalha(@PathVariable Long personagemId, @PathVariable Long inimigoId) {
        return batalhaService.iniciarBatalha(personagemId, inimigoId);
    }

    // Executar um turno
    @PostMapping("/{batalhaId}/turno")
    public BatalhaResponseDTO executarTurno(@PathVariable Long batalhaId, @RequestParam int acao) {
        if (acao != 1 && acao != 2) {
            throw new IllegalArgumentException("Ação inválida. Use 1 para auto ataque ou 2 para habilidade");
        }
        return batalhaService.executarTurno(batalhaId, acao);
    }

    // Obter status atual da batalha
    @GetMapping("/{batalhaId}")
    public BatalhaResponseDTO obterStatusBatalha(@PathVariable Long batalhaId) {
        return batalhaService.obterStatusBatalha(batalhaId);
    }

    // Listar inimigos disponíveis
    @GetMapping("/inimigos")
    public List<Inimigo> listarInimigos() {
        return inimigoService.listarTodos();
    }
}
