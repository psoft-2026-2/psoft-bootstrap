public class ProdutoIndividual implements ComponenteCatalogo {
    private final String nome;
    private final String descricao;
    private final double preco;

    public ProdutoIndividual(String nome, String descricao, double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String getNome() { return nome; }

    @Override
    public String getDescricao() { return descricao; }

    @Override
    public double getPreco() { return preco; }

    @Override
    public void exibirComposicao(String recuo) {
        System.out.println(recuo + "- " + nome + " (R$ " + String.format("%.2f", preco) + ")");
    }
}