public abstract class Elemento {

    protected String nome;
    protected String descricao;

    public Elemento(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public abstract double getPreco();

    public abstract void exibir();
}
