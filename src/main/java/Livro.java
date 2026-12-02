public class Livro implements Produto {

    private String nome;
    private String descricao;
    private Double preco;

    public Livro(String nome, String descricao, Double preco) {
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
    public Double consultarPreco() {
        return this.preco;
    }
}