
package catalogo;

public class ProdutoIndividual extends ProdutoCatalogo {

    private double preco;

    public ProdutoIndividual(String nome, String descricao, double preco) {
        super(nome, descricao);
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public double calcularPreco() {
        return preco;
    }
}
