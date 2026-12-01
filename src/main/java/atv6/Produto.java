package atv6;

public class Produto implements Comercializavel {

    private final int id;
    private final String nome;
    private final String descricao;
    private double preco;

    public Produto(int id, String nome, String descricao, double preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public double verPreco() {
        return preco;
    }

    @Override
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.preco = preco;
    }

    @Override
    public String verInformacoes() {
        return String.format("Produto #%d - %s | %s | R$ %.2f", id, nome, descricao, preco);
    }
}