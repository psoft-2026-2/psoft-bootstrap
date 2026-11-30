public class ProdutoIndividual implements Produto{

    private String nome;
    private String desc;
    private double preco;

    public ProdutoIndividual(String nome, String desc, double preco) {
        this.nome = nome;
        this.desc = desc;
        this.preco = preco;
    }

    public double getPreco() {
        return this.preco;
    }

    public String getNome() {
        return nome;
    }

    public String getDesc() {
        return desc;
    }
}
