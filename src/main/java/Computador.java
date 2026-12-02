public class Computador {
    private String nome;
    private String descricao;
    private double preco;
    private String marca;
    private String modelo;
    private int id;

    public Computador(String nome, String descricao, double preco, String marca, String modelo, int id) {
        setId(id);
        setNome(nome);
        setDescricao(descricao);
        setPreco(preco);
        setMarca(marca);
        setModelo(modelo);
        Catalogo.registrarPreco(this.id, this.preco);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do computador nao pode ser nulo ou vazio");
        }
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descricao do computador nao pode ser nula ou vazia");
        }
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (!Double.isFinite(preco) || preco < 0) {
            throw new IllegalArgumentException("Preco do computador deve ser finito e nao negativo");
        }
        this.preco = preco;
        Catalogo.registrarPreco(this.id, preco);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("Marca do computador nao pode ser nula ou vazia");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("Modelo do computador nao pode ser nulo ou vazio");
        }
        this.modelo = modelo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Id do computador nao pode ser negativo");
        }
        this.id = id;
        Catalogo.registrarPreco(id, this.preco);
    }

    public String toString() {
        return "Computador{nome='" + nome + "', descricao='" + descricao
                + "', preco=" + preco + ", marca='" + marca
                + "', modelo='" + modelo + "', id=" + id + "}";
    }
}
