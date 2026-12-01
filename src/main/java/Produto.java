public abstract class Produto {

    private final int id;
    private final String nome;
    private final String descricao;

    protected Produto(int id, String nome, String descricao) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public abstract double calcularPreco();
}
