public class ProdutoIndividual extends Produto {

    private double preco;

    public ProdutoIndividual(int id, String nome, String descricao, double preco) {
        super(id, nome, descricao);
        this.preco = preco;
    }

    @Override
    public double calcularPreco() {
        return preco;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
