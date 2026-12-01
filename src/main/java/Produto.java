public class Produto implements ProdutoComposite {
    private String nome;
    private String descricao;
    private double preco;

    public Produto(String nome, String descricao, double preco) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome nao pode ser nulo ou em branco");
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descricao nao pode ser nula ou em branco");
        if (!Double.isFinite(preco) || preco < 0) throw new IllegalArgumentException("Preco deve ser nao negativo e finito");

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public double consultarPreco() {
        return preco;
    }

    @Override
    public String exibirProduto() {
        return nome + " - " + descricao
                + " | preco: R$ " + String.format("%.2f", consultarPreco());
    }
}
