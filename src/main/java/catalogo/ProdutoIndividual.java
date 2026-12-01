package catalogo;

public class ProdutoIndividual implements Produto {

    private String nome;
    private String descricao;
    private double preco;

    public ProdutoIndividual(String nome, String descricao, double preco) {
        if (preco < 0) throw new IllegalArgumentException("O preço não pode ter valor negativo.");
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
