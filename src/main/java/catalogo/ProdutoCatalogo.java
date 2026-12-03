
package catalogo;

public abstract class ProdutoCatalogo {

    private String nome;
    private String descricao;

    public ProdutoCatalogo(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public abstract double calcularPreco();
}
