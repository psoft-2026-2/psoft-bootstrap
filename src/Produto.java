public class Produto extends Elemento {

    private double preco;

    public Produto(String nome, String descricao, double preco) {
        super(nome, descricao);
        this.preco = preco;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public void exibir() {
        System.out.println(
            "Produto: " + nome +
            " | Descrição: " + descricao +
            " | Preço: R$ " + preco
        );
    }
}
