public class Computador implements Produto{
    private String nome;
    private String descricao;
    private Long id;
    private double preco;

    public Computador(String nome, String descricao, double preco, Long id) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.id = id;
    }

    public double getValor(){
        return this.preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }
}
