package catalogo;

public abstract class Produto implements Item {
    private final String nome;
    private final String descricao;
    private final double preco;

    public Produto(String nome, String descricao,
                   double preco) {
                    
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo");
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
}