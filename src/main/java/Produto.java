public class Produto implements Catalogo {
    private final String nome;
    private final String descricao;
    private final double preco;

    public Produto(String nome, String descricao, double preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public double getValorTotal() {
        return preco;
    }
}