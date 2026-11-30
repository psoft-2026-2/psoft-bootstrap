# Catálogo de Produtos

Implementação da Atividade 6 da disciplina Projeto de Software
2026.2 - Ciência da Computação (UFCG).

## Descrição

Sistema para gerenciar um catálogo com produtos individuais e kits
promocionais. Um kit pode conter produtos individuais e outros kits,
em qualquer nível de composição.

O sistema permite consultar nome, descrição e preço de qualquer item
do catálogo de forma uniforme, calcular o preço total de um kit
recursivamente, adicionar e remover componentes e consultar a
composição de um kit.

## Padrão de Projeto

### Composite

- `Produto`: abstração comum aos produtos individuais e aos kits.
- `ProdutoIndividual`: folha, representa um produto individual e
  retorna o próprio preço.
- `KitPromocional`: composto, mantém uma coleção de produtos e calcula
  seu preço pela soma recursiva dos componentes.

O cliente depende apenas da abstração `Produto` para consultar nome,
descrição e preço. Por isso, novos tipos de produto ou de composição
podem ser adicionados sem alterar essas operações.

## Regras adotadas

- Valores monetários utilizados com `BigDecimal`.
- O preço de um kit vazio é `R$ 0,00`.
- O preço de um kit é a soma dos preços dos seus componentes, sem
  descontos ou regras promocionais adicionais.
- Componentes nulos, composições circulares e remoção de componentes
  inexistentes são rejeitados com `IllegalArgumentException`.
- A composição de um kit é exposta como uma lista imutável.

## Estrutura do projeto

```text
src/main/java/
├── Bootstrap.java
└── com/psoft/catalogo/
    ├── Main.java
    └── model/
        ├── Produto.java
        ├── ProdutoIndividual.java
        └── KitPromocional.java

src/test/java/
└── com/psoft/catalogo/model/
    ├── ProdutoIndividualTest.java
    ├── KitPromocionalTest.java
    ├── KitAninhadoTest.java
    └── ExtensibilidadeTest.java
```

## Requisitos

- JDK 21 ou superior.
- Maven 3.8 ou superior para executar os testes.

## Como executar

Para compilar e executar os testes automatizados:

```bash
mvn test
```

Para executar a demonstração:

```bash
mvn compile
java -cp target/classes Bootstrap
```

Também é possível compilar sem Maven:

```bash
mkdir -p out
javac -d out $(find src/main/java -name "*.java")
java -cp out Bootstrap
```
