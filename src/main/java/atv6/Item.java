package atv6;

public class Item implements Elemento {
    private int id;
    private String nome;
    private String descricao;
    private double preco;

    public Item(int id, String nome, String descricao, double preco) {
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
    public double getPreco() {
        return preco;
    }

    @Override
    public String getInfos() {
        return nome + " - " + descricao + " - R$ " + preco;
    }
}