public class ProdutoIndividual implements Produto {
    
    private String nome;
    private String descricao;
    private double preco;

    public ProdutoIndividual(String nome, String descricao, double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    public void setPreco(double novoPreco) {
        this.preco = novoPreco;
    }
}
