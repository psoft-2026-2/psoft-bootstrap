public class Produto implements ItemCatalogo {
    private String nome;
    private String descricao;
    private double preco;

    public Produto(String nome, String descricao, double preco) {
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
    public double getPreco() {
        return this.preco;
    }

    @Override
    public String consultarComposicao(String indentacao) {
        return String.format("%s- %s (%s): R$ %.2f", indentacao, this.nome, this.descricao, this.preco);
    }
}