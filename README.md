# Requests para Thunder Store - Import via Thunder Store
prof, fiz no windows e deu certo, pedi pra IA documentar isso aqui pra mim e dei uma conferida
## 1️⃣ CRIAR GOBLIN

POST http://localhost:8080/inimigos

```json
{
    "nome": "Goblin",
    "tipo": "GOBLIN"
}
```

**Resposta esperada:**
```json
{
    "id": 1,
    "nome": "Goblin",
    "tipo": "GOBLIN",
    "vidaMaxima": 3,
    "vidaAtual": 3,
    "danoAutoAtaque": 1
}
```

---

## 2️⃣ CRIAR ORC

POST http://localhost:8080/inimigos

```json
{
    "nome": "Orc",
    "tipo": "ORC"
}
```

**Resposta esperada:**
```json
{
    "id": 2,
    "nome": "Orc",
    "tipo": "ORC",
    "vidaMaxima": 3,
    "vidaAtual": 3,
    "danoAutoAtaque": 1
}
```

---

## 3️⃣ CRIAR PERSONAGEM - GUERREIRO

POST http://localhost:8080/personagens

```json
{
    "nome": "Aragorn",
    "profissao": "GUERREIRO",
    "atributos": {
        "forca": 10,
        "inteligencia": 5,
        "destreza": 7
    }
}
```

**Resposta esperada:**
```json
{
    "id": 1,
    "nome": "Aragorn",
    "profissao": "GUERREIRO",
    "vida": 10,
    "atributos": {
        "id": 1,
        "forca": 10,
        "inteligencia": 5,
        "destreza": 7
    },
    "inventario": []
}
```

---

## 4️⃣ CRIAR PERSONAGEM - MAGO

POST http://localhost:8080/personagens

```json
{
    "nome": "Gandalf",
    "profissao": "MAGO",
    "atributos": {
        "forca": 5,
        "inteligencia": 12,
        "destreza": 6
    }
}
```

**Resposta esperada:**
```json
{
    "id": 2,
    "nome": "Gandalf",
    "profissao": "MAGO",
    "vida": 10,
    "atributos": {
        "id": 2,
        "forca": 5,
        "inteligencia": 12,
        "destreza": 6
    },
    "inventario": []
}
```

---

## 5️⃣ CRIAR PERSONAGEM - ARQUEIRO

POST http://localhost:8080/personagens

```json
{
    "nome": "Legolas",
    "profissao": "ARQUEIRO",
    "atributos": {
        "forca": 8,
        "inteligencia": 7,
        "destreza": 12
    }
}
```

**Resposta esperada:**
```json
{
    "id": 3,
    "nome": "Legolas",
    "profissao": "ARQUEIRO",
    "vida": 10,
    "atributos": {
        "id": 3,
        "forca": 8,
        "inteligencia": 7,
        "destreza": 12
    },
    "inventario": []
}
```

---

## 6️⃣ INICIAR BATALHA - ARAGORN vs GOBLIN

POST http://localhost:8080/batalhas/iniciar/1/1

**Sem body - Apenas iniciar**

**Resposta esperada:**
```json
{
    "id": 1,
    "personagem": {
        "id": 1,
        "nome": "Aragorn",
        "profissao": "GUERREIRO",
        "vida": 10
    },
    "inimigo": {
        "id": 1,
        "nome": "Goblin",
        "tipo": "GOBLIN",
        "vidaMaxima": 3,
        "vidaAtual": 3,
        "danoAutoAtaque": 1
    },
    "turnoAtual": 1,
    "vidaPersonagemAtual": 10,
    "terminada": false,
    "resultado": null
}
```

---

## 7️⃣ TURNO 1 - USAR HABILIDADE (Golpe Mortal)

POST http://localhost:8080/batalhas/1/turno?acao=2

**Sem body**

**Resposta esperada:**
```json
{
    "batalhaId": 1,
    "turnoAtual": 1,
    "vidaPersonagem": 9,
    "vidaInimigo": 1,
    "mensagem": "Você usou Golpe Mortal! Causou 2 de dano. Inimigo contra-atacou! Causou 1 de dano.",
    "terminada": false,
    "resultado": null
}
```

---

## 8️⃣ TURNO 2 - USAR HABILIDADE (Golpe Mortal) - VITÓRIA

POST http://localhost:8080/batalhas/1/turno?acao=2

**Sem body**

**Resposta esperada:**
```json
{
    "batalhaId": 1,
    "turnoAtual": 2,
    "vidaPersonagem": 9,
    "vidaInimigo": 0,
    "mensagem": "Você usou Golpe Mortal! Causou 2 de dano. Inimigo derrotado! Você venceu! Um item foi adicionado ao seu inventário.",
    "terminada": true,
    "resultado": "VITORIA"
}
```

---

## 📋 RESUMO DAS REQUISIÇÕES EM ORDEM

1. POST `/inimigos` - Goblin
2. POST `/inimigos` - Orc
3. POST `/personagens` - Aragorn (Guerreiro)
4. POST `/personagens` - Gandalf (Mago)
5. POST `/personagens` - Legolas (Arqueiro)
6. POST `/batalhas/iniciar/1/1` - Iniciar batalha
7. POST `/batalhas/1/turno?acao=2` - Turno 1 (usar habilidade)
8. POST `/batalhas/1/turno?acao=2` - Turno 2 (ganhar)

---

## 🔗 ENDPOINTS DISPONÍVEIS

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/habilidades` | Listar todas as habilidades (já criadas automaticamente) |
| GET | `/habilidades/profissao/{profissao}` | Listar habilidades por profissão |
| POST | `/inimigos` | Criar inimigo |
| GET | `/inimigos` | Listar inimigos |
| POST | `/personagens` | Criar personagem |
| GET | `/personagens` | Listar personagens |
| POST | `/batalhas/iniciar/{personagemId}/{inimigoId}` | Iniciar batalha |
| POST | `/batalhas/{batalhaId}/turno?acao={1\|2}` | Executar turno |
| GET | `/batalhas/{batalhaId}` | Ver status da batalha |

---

## 💡 DICAS PARA THUNDER STORE

1. **Importar como Collection** para facilitar testes
2. **Variaveis de ambiente** recomendadas:
   - `baseUrl` = `http://localhost:8080`
   - `personagemId` = `1` (após criar)
   - `inimigoId` = `1` (após criar)
   - `batalhaId` = `1` (após iniciar)

3. **Headers comuns:**
   - `Content-Type: application/json`
   - `Accept: application/json`

4. **Ordem de testes:**
   - Criar inimigos primeiro
   - Criar personagens
   - Depois iniciar batalhas
   - Executar turnos

