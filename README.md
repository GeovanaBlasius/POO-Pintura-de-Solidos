# Pintura de Sólidos Geométricos

Programas em Java que calculam a área de superfície de sólidos geométricos e quantas latas de tinta de 18 litros são necessárias para pintá-los, com o custo conforme o tipo de tinta.

![Java](https://img.shields.io/badge/Java-17%2B-orange)

## Contexto

Exercício da disciplina **Programação Orientada a Objetos I** (Ciência da Computação, IFC Campus Rio do Sul) para praticar classes com atributos, construtores, constantes e métodos de cálculo. Cada sólido é um projeto separado.

## Exercícios

| Pasta | Classe | Cálculos | Tintas (preço da lata) |
|---|---|---|---|
| `Pintura do cubo/` | `Cubo(lado, rendimento, tipo)` | área da base e total (6 faces), volume, diagonal, litros = área ÷ rendimento, latas (arredondadas para cima), preço | 1: R$ 101,90 · 2: R$ 212,45 · 3: R$ 345,56 |
| `Pintura da Piramide/` | `Piramide(h, ab)` | apótema, área do triângulo lateral, área da base, área total (4 triângulos + base), volume, litros (rendimento 4,76 m²/L), latas, preço | 1: R$ 127,90 · 2: R$ 258,98 · 3: R$ 344,34 |
| `Pintura do Cone/` | `Cone(raio, altura, tipo)` | geratriz, área do fundo, área lateral, área total, litros, latas, preço (π = 3,14) | 1: R$ 238,90 · 2: R$ 467,98 · 3: R$ 758,34 |

Os programas não leem nada do teclado: o `Main` de cada pasta roda exemplos fixos (3 para o cubo, 4 para o cone e 8 para a pirâmide) e imprime os resultados.

## Pré-requisitos

- JDK 17 ou superior (testado com JDK 21)

## Como rodar

```bash
cd "Pintura do cubo"
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

No IntelliJ IDEA: **File > Open** na pasta do sólido, marque `src` como *Sources Root* se preciso e rode `Main`.

## Estrutura

```
Pintura do cubo/src/      Cubo.java, Main.java
Pintura da Piramide/src/  Piramide.java, Main.java
Pintura do Cone/src/      Cone.java, Main.java
```

## Observação

No `Cone`, `litros()` multiplica a área pelo rendimento (3,45), enquanto o comentário da constante diz "m² por litro" e o cubo/pirâmide dividem. Vale conferir com o enunciado qual é o certo.

## Status e próximos passos

Concluído. Ideias:

- Criar uma classe abstrata ou interface `Solido` com `areaTotal()`, `litros()`, `latas()` e `precoTotal()` e um único projeto com os três sólidos (bom exercício de herança/polimorfismo)
- Trocar o `int tipo` por um `enum TipoTinta` com o preço
- Testes JUnit comparando com os valores esperados dos exemplos do enunciado

## Autoria

Desenvolvido por [Geovana Blasius](https://github.com/GeovanaBlasius) · Ciência da Computação, IFC Campus Rio do Sul
