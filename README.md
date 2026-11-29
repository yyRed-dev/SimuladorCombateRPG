# ⚔️ Simulador de Combate RPG

Jogo de batalha por turnos no terminal, escrito em **Java**, inspirado nas regras de *Dungeons & Dragons*. O jogador escolhe uma classe e enfrenta um inimigo sorteado, e cada ataque é decidido por rolagens de dados.

O projeto foi feito para praticar **Programação Orientada a Objetos**: classe abstrata, herança, polimorfismo, encapsulamento e composição.

---

## 🎮 Como funciona

1. No menu inicial, escolha **Iniciar Batalha**.
2. Escolha uma das 5 classes.
3. O inimigo recebe uma classe aleatória.
4. A cada rodada você escolhe uma ação, e depois o inimigo age sozinho.
5. A batalha termina quando o HP de um dos lados chega a zero.

### Regra de ataque

- **Teste de acerto:** `d20 + modificador`. Se o resultado for **maior ou igual à Defesa** do alvo, o ataque acerta.
- **Dano:** um dado da arma (por exemplo, d12 para a Acha) **+ modificador**.
- **Magias e habilidades especiais** acertam automaticamente e causam o dano dos seus dados.

---

## 🧙 Classes

| Classe | HP | Defesa | Mod. | Arma | Habilidade especial |
|---|---|---|---|---|---|
| **Bárbaro** | 32 | 12 | +2 | Acha (d12) | **Fúria:** gasta o turno, mas o próximo ataque acerta com certeza e causa +2 de dano |
| **Druida** | 20 | 13 | +2 | Espada Curta (d6) | **Cuspe Ácido:** truque de 2d6 |
| **Ladino** | 25 | 15 | +3 | Rapieira (d8) | **Ataque Furtivo:** d8 + 2d6 |
| **Mago** | 18 | 13 | +3 | Cajado (d4) | **Raio Congelante** (1d8) e **Bola de Fogo** (3d6) |
| **Ranger** | 22 | 16 | +3 | Arco (d6) | **Disparo Duplo:** faz dois ataques no mesmo turno |

A cada turno, o inimigo tem cerca de 1/3 de chance de usar a habilidade especial da classe dele.

---

## 🧱 Estrutura do código

```
SimuladorCombateRPG/
├── Main.java         # Menu, escolha de classe e sorteio do inimigo
├── Combate.java      # Loop de rodadas, turnos do jogador e do inimigo, resultado
├── Personagem.java   # Classe abstrata: HP, defesa, modificador, arma e ataque básico
├── Barbaro.java      # ┐
├── Druida.java       # │
├── Ladino.java       # ├─ Subclasses de Personagem, cada uma com suas habilidades
├── Mago.java         # │
├── Ranger.java       # ┘
├── Arma.java         # Nome e dado de dano da arma
├── Magia.java        # Nome, quantidade e tipo de dados da magia
└── Dados.java        # Rolagens (d3 a d20) com java.util.Random
```

### Conceitos de POO aplicados

- **Classe abstrata:** `Personagem` define o que todo personagem tem e obriga as subclasses a implementar `usarAcao()`.
- **Herança e polimorfismo:** cada classe estende `Personagem` e sobrescreve `usarAcao()`. O Bárbaro, por exemplo, muda o ataque quando está em fúria.
- **Composição:** personagens *têm* uma `Arma`, e Mago e Druida *têm* objetos `Magia`.
- **Encapsulamento:** atributos `private` e `protected`, com acesso por getters.
- **Classe utilitária:** `Dados` concentra as rolagens em métodos estáticos.

---

## ▶️ Como executar

É preciso ter o **JDK 8 ou superior** instalado.

```bash
git clone https://github.com/yyRed-dev/SimuladorCombateRPG.git
cd SimuladorCombateRPG
javac *.java
java Main
```

### Exemplo de partida

```
=========================
SIMULADOR DE BATALHAS RPG
=========================
1 - Iniciar Batalha
2 - Sair
1

Escolha sua classe:
1 - Barbaro
2 - Druida
3 - Ladino
4 - Mago
5 - Ranger
4

=========================
COMBATE INICIADO
=========================
Jogador: Mago
Inimigo: Ladino

=========================
RODADA 1
=========================

HP Jogador: 18
HP Inimigo: 25

Seu turno!
1 - Cajadada
2 - Truque
3 - Magia
3
Bola de Fogo
Dano: 11
```

---

## 🚀 Próximos passos

- [ ] Trocar a cadeia de `instanceof` em `Combate` por polimorfismo, com cada classe expondo a própria lista de ações.
- [ ] Limitar o uso das habilidades fortes (por exemplo, a Bola de Fogo com cargas por batalha).
- [ ] Não deixar o HP ficar negativo depois de magias e habilidades especiais.
- [ ] Tratar entradas inválidas no menu, como letras no lugar de números.
- [ ] Adicionar testes unitários com JUnit para as regras de dano e acerto.

---

## 👤 Autor

**João Pedro Palhano Militão**
Estudante de Análise e Desenvolvimento de Sistemas na UNIFOR

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/yyRed-dev)
[![Gmail](https://img.shields.io/badge/Gmail-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:jppalhano19@gmail.com)
