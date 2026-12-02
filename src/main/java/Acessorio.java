public class Acessorio implements Produto {

    private int id;
    private String nome;
    private String descricao;
    private double preco;

    public Acessorio(int id, String nome, String descricao, double preco) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public double calculaPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return "Acessorio {id: " + id + ", nome: '" + nome + "', descricao: '" + descricao + "', preco: "
                + calculaPreco() + "}";

    }
}
