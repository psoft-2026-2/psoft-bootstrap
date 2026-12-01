public abstract class Produto implements Componente {
    private String codigo;
    private String nome;
    private String descricao;
    private double preco;

    public Produto(String codigo, String nome, String descricao, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public String mostrar() {
        return "[" + this.getClass().getSimpleName() + "] " + this.nome + " - " + this.descricao + " (R$ " + this.preco + ")";
    }

    @Override
    public double consultarPreco() {
        return this.preco;
    }

    @Override
    public String getCodigo() {
        return this.codigo;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Produto) {
            return this.codigo.equals(((Produto) o).codigo);
        }

        return false;
    }

    @Override
    public int hashCode() {
        return this.codigo.hashCode();
    }
}
