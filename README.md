# Futebol

Projeto em **Java** que modela um time de futebol usando Programação Orientada a Objetos. Atividade da faculdade (Análise e Desenvolvimento de Sistemas).

## O que o programa faz

Cria um time, adiciona jogadores e premiações a ele e exibe todas as informações no console.

## Estrutura

| Arquivo | Descrição |
|---|---|
| `Main.java` | Ponto de entrada: monta o time, os jogadores e as premiações e imprime o resultado |
| `Timedefutebol.java` | Classe do time, com listas de jogadores e de premiações |
| `jogador.java` | Classe do jogador (nome, idade e posição) |
| `premiacao.java` | Classe da premiação (título e ano) |

## Conceitos praticados

- Classes, objetos e construtores
- Encapsulamento (atributos privados e métodos `get`)
- Listas (`ArrayList`)
- Sobrescrita de `toString()`

## Como executar

Requer o JDK instalado.

```bash
javac -d out *.java
java -cp out futebol.java.Main
```

## Saída esperada

```
Time: Futebol Clube Exemplo
Jogadores:
 - Carlos (Atacante, 25 anos)
 - Lucas (Goleiro, 30 anos)
Premiações:
 - Campeonato Estadual (2022)
 - Copa Nacional (2023)
```
