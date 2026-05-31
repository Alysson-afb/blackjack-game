# Jogo de Blackjack (21)

> **Projeto Prático: Desenvolvimento para a Disciplina de Linguagem de Programação III (LP3)**

> **Curso: Análise e Desenvolvimento de Sistemas (ADS) — IFSul Campus Venâncio Aires**

---

## Sobre o Projeto

Este sistema foi desenvolvido com o objetivo de simular o tradicional jogo de cartas Blackjack (21), aplicando conceitos fundamentais de Programação Orientada a Objetos em Java.

A aplicação é executada via terminal e permite a participação de múltiplos jogadores em uma partida contra o Dealer (banca). O sistema realiza automaticamente a distribuição das cartas, controle das jogadas, cálculo da pontuação e definição dos vencedores ao final da partida.

O software é dividido em duas funcionalidades principais:

1. Gerenciamento da Partida: Controle dos jogadores, distribuição de cartas e processamento das jogadas.
2. Sistema de Pontuação: Cálculo automático dos pontos de cada mão e determinação dos resultados finais.

---

## Tecnologias Utilizadas

* Linguagem de Programação: Java
* Paradigma: Programação Orientada a Objetos (POO)
* Estruturas de Dados: ArrayList e LinkedList
* Interface: Console (Terminal)
* Ambiente de Desenvolvimento: Apache NetBeans

---

## Funcionalidades Principais

### 1. Configuração da Partida

* Definição da quantidade de jogadores participantes.
* Cadastro do nome de cada jogador.
* Distribuição automática de duas cartas iniciais para cada participante.

### 2. Sistema de Jogadas

* Opção de solicitar uma nova carta (Hit).
* Opção de encerrar a jogada atual (Stand).
* Controle individual das ações de cada jogador.

### 3. Sistema de Pontuação

O sistema realiza o cálculo automático da pontuação das mãos seguindo as regras tradicionais do Blackjack:

* Cartas Numéricas:

  * Mantêm seu valor original.

* Cartas de Figura:

  * Valem 10 pontos.

* Ás:

  * Pode valer 11 ou 1 ponto, conforme a situação mais vantajosa para o jogador.

* Limite:

  * Mãos acima de 21 pontos são consideradas estouradas (Bust).

### 4. Dealer (Banca)

* Participa automaticamente após a conclusão das jogadas dos jogadores.
* Compra cartas enquanto possuir menos de 16 pontos.
* Encerra sua jogada ao atingir a pontuação mínima necessária.

### 5 Conceitos de Programação Aplicados

* Encapsulamento
* Classes e Objetos
* Enumerações (Enum)
* Coleções Java
* Sobrescrita de Métodos
* Organização em Pacotes
* Manipulação de Listas
* Lógica de Jogos

### 6. Resultado Final

* Comparação automática entre a pontuação dos jogadores e do Dealer.
* Identificação de vitórias, derrotas e empates.
* Exibição do resultado individual de cada participante.

---

## Pré-Requisitos para Execução do Projeto

* Java JDK 8 ou superior
* Apache NetBeans (opcional)
* (Desenvolvimento e testes realizados em plataforma Mac Silicon)
Colocar Banco src/database

---

### Clonar o Repositório

git clone https://github.com/Alysson-afb/blackjack-game.git