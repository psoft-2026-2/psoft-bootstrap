# Catálogo de Produtos

Implementação da Atividade 6 da disciplina Projeto de Software
2026.2 - Ciência da Computação (UFCG).

## Descrição

Sistema para gerenciar um catálogo com produtos individuais e kits
promocionais. Um kit pode conter produtos individuais e outras
composições, em qualquer nível de aninhamento.

O sistema permite consultar nome, descrição e preço de qualquer item
do catálogo de forma uniforme, calcular o preço total de um kit
recursivamente, adicionar e remover componentes e consultar a
composição de um kit.

## Padrão de Projeto

### Composite

- `Produto`: abstração comum a todos os itens do catálogo. Define
  `getNome()`, `getDescricao()` e `calcularPreco()`.
- `ProdutoIndividual`: folha do Composite. Representa um produto
  individual e retorna o próprio preço.
- `ProdutoComposto`: abstração para componentes que possuem filhos.
  Estende `Produto`, expõe `getComponentes()` e define as operações
  `adicionar`, `remover`, `contem` e `validarAdicao`.
- `KitPromocional`: composto do Composite. Implementa
  `ProdutoComposto` e calcula seu preço pela soma recursiva dos
  componentes.

O cliente usa `Produto` para consultar nome, descrição e preço. Para
percorrer a estrutura de uma composição, usa `ProdutoComposto`, sem
depender de `KitPromocional` ou de qualquer outra implementação
concreta.

## Prevenção de ciclos

Uma composição pode conter produtos individuais e outras composições.
Para impedir ciclos, `ProdutoComposto.validarAdicao(Produto)`:

1. Rejeita componente nulo.
2. Rejeita a adição do próprio objeto à sua coleção.
3. Verifica se o componente que está sendo adicionado já contém a
   composição atual.
4. Percorre recursivamente qualquer implementação de
   `ProdutoComposto`, não apenas `KitPromocional`.
5. Compara referências por identidade, sem depender de `equals()`.
6. Mantém um conjunto de objetos já visitados, evitando recursão
   infinita caso exista uma estrutura inválida previamente construída.

Toda nova implementação de `ProdutoComposto` deve chamar
`validarAdicao(componente)` antes de adicionar o componente à sua
coleção interna.

## Cálculo recursivo

`KitPromocional.calcularPreco()` percorre seus componentes e soma o
resultado de `calcularPreco()` de cada um. Como um componente pode ser
outra implementação de `ProdutoComposto`, o cálculo se repete em todos
os níveis automaticamente, sem verificar tipos concretos.

O preço de um kit vazio é `R$ 0,00`. O valor de um kit é a soma dos
preços dos componentes, sem descontos ou regras promocionais
adicionais.

## Como adicionar um novo tipo de produto

Basta implementar `Produto`:

```java
public class ProdutoComTaxa implements Produto {

    private final String nome;
    private final String descricao;
    private final BigDecimal precoBase;
    private final BigDecimal taxa;

    // construtor e getters omitidos

    @Override
    public BigDecimal calcularPreco() {
        return precoBase.add(taxa);
    }
}
```

O novo produto pode ser adicionado a qualquer `ProdutoComposto` sem
alteração das classes de composição existentes.

## Como adicionar um novo tipo de composição

Implemente `ProdutoComposto`, exponha os componentes por uma lista
imutável e use `validarAdicao` antes de inserir novos filhos:

```java
public class ComposicaoPersonalizada implements ProdutoComposto {

    private final List<Produto> componentes = new ArrayList<>();

    @Override
    public void adicionar(Produto componente) {
        validarAdicao(componente);
        componentes.add(componente);
    }

    @Override
    public List<Produto> getComponentes() {
        return List.copyOf(componentes);
    }

    // remover, getNome, getDescricao e calcularPreco
}
```

A nova composição pode ser usada dentro de um `KitPromocional`, conter
kits e participar da mesma validação de ciclos.

## Estrutura do projeto

```text
src/main/java/
├── Bootstrap.java
└── com/psoft/catalogo/
    ├── Main.java
    └── model/
        ├── Produto.java
        ├── ProdutoIndividual.java
        ├── ProdutoComposto.java
        └── KitPromocional.java

src/test/java/
└── com/psoft/catalogo/
    ├── MainTest.java
    └── model/
        ├── ComposicaoPersonalizada.java
        ├── ProdutoIndividualTest.java
        ├── KitPromocionalTest.java
        ├── KitAninhadoTest.java
        └── ExtensibilidadeTest.java
```

## Regras adotadas

- Valores monetários utilizados com `BigDecimal`.
- Componentes nulos, preços negativos, remoção de componentes
  inexistentes e composições circulares são rejeitados com
  `IllegalArgumentException`.
- A composição é exposta como uma lista imutável.
- Nome e descrição devem ser informados.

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
