import java.util.List;

public class Produto implements ItemCatalogo {

    private String nome;
    private String descricao;
    private double preco;
    private TipoProduto tipo;

    public Produto(String nome, String descricao, double preco, TipoProduto tipo) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.tipo = tipo;
    }

    @Override
    public double getPreco() {
        return preco;
    }

    // Folha: a composição de um produto é ele mesmo
    @Override
    public List<Produto> consultaComposicao() {
        return List.of(this);
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public TipoProduto getTipo() {
        return tipo;
    }
}
