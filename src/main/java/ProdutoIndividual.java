public class ProdutoIndividual extends Produto {

    private double preco;

    public ProdutoIndividual(String nome, String descricao,
                             double preco) {
        super(nome, descricao);
        this.preco = preco;
    }

    @Override
    public double getPreco() {
        return this.preco;
    }
}
