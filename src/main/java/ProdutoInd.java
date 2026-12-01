public class ProdutoInd implements Oferta {

    private String nome;
    private String descricao;
    private double preco;

    public ProdutoInd(String nome, String descricao, double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String getNome() {
        return this.nome;
    }

    @Override
    public String getDescricao() {
        return this.descricao;
    }

    @Override
    public double calcularPreco() {
        return preco;
    }
}
