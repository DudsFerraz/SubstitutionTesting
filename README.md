# Sistema de Gestão de Substituições no Futebol ⚽

> **⚠️ IMPORTANTE: Foco do Projeto**
> O foco deste repositório é estritamente na **qualidade e aplicação das técnicas de teste de software** (TDD, testes funcionais, estruturais e de mutação), e não na complexidade da lógica dos serviços da aplicação. Por este motivo, algumas funcionalidades e integrações externas podem estar 'mockadas' para isolar e facilitar a validação do domínio principal.

---

## 📖 Regras de Negócio: Substituições

O domínio da aplicação gerencia a lógica de substituições de uma partida de futebol, respeitando as seguintes regras:

* **Regra Geral de Limites:** Uma equipe possui um número base de substituições (5) e um número base de janelas/paradas com a bola rolando (3). Uma substituição regular só é permitida se houver saldo tanto de substituições quanto de janelas (exceto no intervalo).
* **Regra do Intervalo (Exceção de Janela):** Substituições realizadas durante o intervalo descontam do limite total de substituições disponíveis, mas não gastam uma janela de parada do jogo.
* **Regra da Prorrogação:** Se a partida for para a prorrogação, a equipe ganha o direito a 1 substituição e 1 janela extras.
* **Regra de Concussão:** Se um jogador sofrer uma suspeita de concussão, a equipe tem direito a 1 substituição extra permanente. Esta substituição não desconta do limite normal de substituições, nem do limite regular de janelas da equipe.

---

## 🏗️ Arquitetura do Domínio (DDD)

* **Aggregate Root:** `SubstitutionManager` - Gerencia o estado global das janelas e substituições disponíveis, validando se um evento pode ocorrer.
* **Entities:**
    * `SubstitutionEvent` - Representa o evento de troca ocorrido num determinado momento.
    * `Player` - Representa o atleta (nome, time e número).
* **Value Objects:**
    * `MatchTime` - Representa o tempo exato do jogo (minuto, segundo, acréscimo), garantindo que tempos inválidos não sejam instanciados.
    * `PlayerSwap` - Encapsula o par de jogadores envolvidos numa troca (quem entra e quem sai).

---