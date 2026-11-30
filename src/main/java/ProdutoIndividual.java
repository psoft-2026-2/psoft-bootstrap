/**
 * Produto individual (Leaf): livro, computador, acessorio
 */
public class ProdutoIndividual implements Item {

    private double preco;
    private String nome;
    private String descricao;

    public ProdutoIndividual(String nome, String descricao, double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public double getPreco() {
        return this.preco;
    }

    public String getNome() {
        return this.nome;
    }

    public String getDescricao() {
        return this.descricao;
    }
}
