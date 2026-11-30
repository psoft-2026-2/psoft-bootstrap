public class Produto implements Elemento {
    private String nome;
    private String descricao;
    private double preco;

    public Produto(String nome, String descricao, double preco) {
        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("Preço inválido");
        }
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return nome + " - " + descricao + " - R$ " + String.format("%.2f", preco);
    }
}
