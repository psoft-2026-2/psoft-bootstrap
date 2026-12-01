public class Produto implements Item {

    private String nome;
    private String descricao;
    private float preco;

    public Produto(String nome, String desc, float preco) {
        this.nome = nome;
        this.descricao = desc;
        this.preco = preco;
    }

    @Override
    public float calculaPreco() {
        return preco;
    }
}
