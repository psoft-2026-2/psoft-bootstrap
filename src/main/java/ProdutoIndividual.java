public abstract class ProdutoIndividual implements Produto {

    private String nome;
    private String descricao;
    private double preco;

    protected ProdutoIndividual(String nome, String descricao, double preco) {

        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome não pode ser nulo ou em branco");
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("Descricao não pode ser nula ou em branco");
        if (preco < 0) throw new IllegalArgumentException("Preço deve ser não negativo e finito");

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
    public double getPreco() {
        return preco;
    }

    @Override
    public String descrever(int nivel) {
        return "  ".repeat(nivel) + "- " + nome + " (" + descricao + "): R$ " + String.format("%.2f", preco) + "\n";
    }

    @Override
    public String toString() {
        return nome;
    }
}
