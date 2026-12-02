public class Acessorio {
    private String nome;
    private String descricao;
    private double preco;
    private int id;

    public Acessorio(String nome, String descricao, double preco, int id) {
        setId(id);
        setNome(nome);
        setDescricao(descricao);
        setPreco(preco);
        Catalogo.registrarPreco(this.id, this.preco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do acessorio nao pode ser nulo ou vazio");
        }
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descricao do acessorio nao pode ser nula ou vazia");
        }
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("Preco do acessorio deve ser finito e nao negativo");
        }
        this.preco = preco;
        Catalogo.registrarPreco(this.id, preco);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id do acessorio nao pode ser negativo");
        }
        this.id = id;
        Catalogo.registrarPreco(id, this.preco);
    }

    public String toString() {
        return "Acessorio{nome='" + nome + "', descricao='" + descricao
                + "', preco=" + preco + ", id=" + id + "}";
    }
}
