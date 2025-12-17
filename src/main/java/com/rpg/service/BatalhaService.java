package com.rpg.service;

import com.rpg.dto.BatalhaResponseDTO;
import com.rpg.model.Batalha;
import com.rpg.model.Habilidade;
import com.rpg.model.Inimigo;
import com.rpg.model.Personagem;
import com.rpg.repository.BatalhaRepository;
import com.rpg.repository.HabilidadeRepository;
import com.rpg.repository.InimigoRepository;
import com.rpg.repository.PersonagemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BatalhaService {

    private final BatalhaRepository batalhaRepository;
    private final PersonagemRepository personagemRepository;
    private final InimigoRepository inimigoRepository;
    private final HabilidadeRepository habilidadeRepository;
    private final ItemService itemService;

    public BatalhaService(BatalhaRepository batalhaRepository,
                          PersonagemRepository personagemRepository,
                          InimigoRepository inimigoRepository,
                          HabilidadeRepository habilidadeRepository,
                          ItemService itemService) {
        this.batalhaRepository = batalhaRepository;
        this.personagemRepository = personagemRepository;
        this.inimigoRepository = inimigoRepository;
        this.habilidadeRepository = habilidadeRepository;
        this.itemService = itemService;
    }

    public Batalha iniciarBatalha(Long personagemId, Long inimigoId) {
        Personagem personagem = personagemRepository.findById(personagemId)
                .orElseThrow(() -> new IllegalArgumentException("Personagem não encontrado com ID: " + personagemId));
        
        Inimigo inimigo = inimigoRepository.findById(inimigoId)
                .orElseThrow(() -> new IllegalArgumentException("Inimigo não encontrado com ID: " + inimigoId));

        // Resetar vida do inimigo
        inimigo.setVidaAtual(inimigo.getVidaMaxima());
        inimigoRepository.save(inimigo);

        Batalha batalha = new Batalha(personagem, inimigo);
        return batalhaRepository.save(batalha);
    }

    public BatalhaResponseDTO executarTurno(Long batalhaId, int acao) {
        // 1 = auto ataque, 2 = habilidade
        Batalha batalha = batalhaRepository.findById(batalhaId)
                .orElseThrow(() -> new IllegalArgumentException("Batalha não encontrada"));

        if (batalha.isTerminada()) {
            return new BatalhaResponseDTO(batalha.getId(), batalha.getTurnoAtual(),
                    batalha.getVidaPersonagemAtual(), batalha.getInimigo().getVidaAtual(),
                    "Batalha já terminou", true, batalha.getResultado());
        }

        String mensagem = "";
        int danoPersonagem = 0;
        int danoInimigo = 0;

        if (acao == 1) {
            // Auto ataque do personagem 
            danoPersonagem = 1;
            batalha.getInimigo().tomarDano(danoPersonagem);
            mensagem += "Você atacou! Causou " + danoPersonagem + " de dano. ";
        } else if (acao == 2) {
            // Usar habilidade especial
            Habilidade habilidade = obterHabilidadePersonagem(batalha.getPersonagem());
            if (habilidade != null) {
                danoPersonagem = habilidade.getDano();
                batalha.getInimigo().tomarDano(danoPersonagem);
                mensagem += "Você usou " + habilidade.getNome() + "! Causou " + danoPersonagem + " de dano. ";
            } else {
                danoPersonagem = 1;
                batalha.getInimigo().tomarDano(danoPersonagem);
                mensagem += "Habilidade não encontrada. Auto ataque (1 dano). ";
            }
        }

        // Verificar se inimigo morreu
        if (batalha.getInimigo().estaMorto()) {
            batalha.setTerminada(true);
            batalha.setResultado("VITORIA");
            mensagem += "Inimigo derrotado! Você venceu!";
            
            // Drop de item (item é adicionado ao inventário do personagem)
            adicionarItemAoPersonagem(batalha.getPersonagem());
            
            batalhaRepository.save(batalha);
            inimigoRepository.save(batalha.getInimigo());
            personagemRepository.save(batalha.getPersonagem());
            
            return new BatalhaResponseDTO(batalha.getId(), batalha.getTurnoAtual(),
                    batalha.getVidaPersonagemAtual(), batalha.getInimigo().getVidaAtual(),
                    mensagem, true, "VITORIA");
        }

        // Contra-ataque do inimigo (1 de dano)
        danoInimigo = batalha.getInimigo().getDanoAutoAtaque();
        batalha.tomarDanoPersonagem(danoInimigo);
        mensagem += "Inimigo contra-atacou! Causou " + danoInimigo + " de dano. ";

        // Verificar se personagem morreu
        if (batalha.personagemMorto()) {
            batalha.setTerminada(true);
            batalha.setResultado("DERROTA");
            mensagem += "Você foi derrotado!";
            batalhaRepository.save(batalha);
            inimigoRepository.save(batalha.getInimigo());
            
            return new BatalhaResponseDTO(batalha.getId(), batalha.getTurnoAtual(),
                    batalha.getVidaPersonagemAtual(), batalha.getInimigo().getVidaAtual(),
                    mensagem, true, "DERROTA");
        }

        batalha.setTurnoAtual(batalha.getTurnoAtual() + 1);
        batalhaRepository.save(batalha);
        inimigoRepository.save(batalha.getInimigo());

        return new BatalhaResponseDTO(batalha.getId(), batalha.getTurnoAtual(),
                batalha.getVidaPersonagemAtual(), batalha.getInimigo().getVidaAtual(),
                mensagem, false, null);
    }

    private Habilidade obterHabilidadePersonagem(Personagem personagem) {
        String profissao = personagem.getProfissao().toString();
        List<Habilidade> habilidades = habilidadeRepository.findByProfissao(profissao);
        return habilidades.isEmpty() ? null : habilidades.get(0);
    }

    private void adicionarItemAoPersonagem(Personagem personagem) {
        // Criar um item baseado no tipo de inimigo e adicionar ao inventário
        String nomeItem = "Item de " + personagem.getProfissao().toString();
        itemService.criarItemEAdicionar(personagem.getId(), nomeItem);
    }

    public BatalhaResponseDTO obterStatusBatalha(Long batalhaId) {
        Batalha batalha = batalhaRepository.findById(batalhaId)
                .orElseThrow(() -> new IllegalArgumentException("Batalha não encontrada"));

        return new BatalhaResponseDTO(batalha.getId(), batalha.getTurnoAtual(),
                batalha.getVidaPersonagemAtual(), batalha.getInimigo().getVidaAtual(),
                "", batalha.isTerminada(), batalha.getResultado());
    }
}
