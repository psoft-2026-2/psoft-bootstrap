public class Produto implements Elemento {
    private String nome;
    private double preco;
    private String descricao;

    public Produto(String nome, double preco, String descricao) {
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
    }

    @Override
    public double calcularPreco() {
        return preco;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return nome + " - " + descricao + " - R$ " + preco;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Produto)) {
            return false;
        }
        Produto produto = (Produto) objeto;
        return nome.equals(produto.nome)
                && Double.compare(preco, produto.preco) == 0
                && descricao.equals(produto.descricao);
    }
}
