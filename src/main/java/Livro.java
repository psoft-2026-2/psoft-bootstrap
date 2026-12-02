public class Livro {
    private String nome;
    private String descricao;
    private double preco;
    private String genero;
    private int id;

    public Livro(String nome, String descricao, double preco, String genero, int id) {
        setId(id);
        setNome(nome);
        setDescricao(descricao);
        setPreco(preco);
        setGenero(genero);
        Catalogo.registrarPreco(this.id, this.preco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do livro nao pode ser nulo ou vazio");
        }
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descricao do livro nao pode ser nula ou vazia");
        }
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("Preco do livro deve ser finito e nao negativo");
        }
        this.preco = preco;
        Catalogo.registrarPreco(this.id, preco);
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("Genero do livro nao pode ser nulo ou vazio");
        }
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id do livro nao pode ser negativo");
        }
        this.id = id;
        Catalogo.registrarPreco(id, this.preco);
    }

    public String toString() {
        return "Livro{nome='" + nome + "', descricao='" + descricao
                + "', preco=" + preco + ", genero='" + genero
                + "', id=" + id + "}";
    }
}
