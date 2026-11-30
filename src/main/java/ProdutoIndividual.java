package main.java;

/**
 * Implementação base para produtos que não são compostos por outros produtos.
 */
public abstract class ProdutoIndividual implements Produto {
    protected String nome;
    protected String descricao;
    protected double preco;

    public ProdutoIndividual(String nome, String descricao, double preco) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }
        if (descricao == null) {
            throw new IllegalArgumentException("A descrição não pode ser nula.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double calcularPreco() {
        return preco;
    }

    @Override
    public void consultar() {
        System.out.printf("%s | %s | R$ %.2f%n", nome, descricao, calcularPreco());
    }
}
