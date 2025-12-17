package com.rpg.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import com.rpg.model.Habilidade;
import com.rpg.repository.HabilidadeRepository;

@Service
public class InitializationService {

    @Autowired
    private HabilidadeRepository habilidadeRepository;

    @EventListener(ApplicationReadyEvent.class)
    public void initializeHabilidades() {
        // Verifica se já existem habilidades
        long count = habilidadeRepository.count();
        if (count > 0) {
            return; // Já foram criadas
        }

        // Cria as habilidades padrão
        Habilidade golpeMortal = new Habilidade();
        golpeMortal.setNome("Golpe Mortal");
        golpeMortal.setDano(2);
        golpeMortal.setProfissao("GUERREIRO");
        habilidadeRepository.save(golpeMortal);

        Habilidade fireball = new Habilidade();
        fireball.setNome("Fireball");
        fireball.setDano(2);
        fireball.setProfissao("MAGO");
        habilidadeRepository.save(fireball);

        Habilidade flechaExplosiva = new Habilidade();
        flechaExplosiva.setNome("Flecha Explosiva");
        flechaExplosiva.setDano(2);
        flechaExplosiva.setProfissao("ARQUEIRO");
        habilidadeRepository.save(flechaExplosiva);

        System.out.println("✓ Habilidades inicializadas com sucesso!");
    }
}
