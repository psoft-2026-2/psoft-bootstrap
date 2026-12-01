import java.util.List;

public class Loja {
    private String id;
    private List<Elemento> catalogo;

    public Loja(String id, List<Elemento> catalogo) {
        this.id = id;
        this.catalogo = catalogo;
    }

    public void adicionarProduto(String nome, double preco, String descricao) {
        catalogo.add(new Produto(nome, preco, descricao));
    }

    public void removerProduto(Produto produto) {
        catalogo.remove(produto);
    }

    public void montarKit(String nome, String descricao) {
        catalogo.add(new Kit(nome, descricao));
    }

    public void removerElementoKit(Kit kit, Elemento elemento) {
        kit.removerElemento(elemento);
    }

    public void adicionarElementoKit(Kit kit, Elemento elemento) {
        kit.adicionarElemento(elemento);
    }

    public double calcularPrecoKit(Kit kit) {
        return kit.calcularPreco();
    }

    public String consultarInformacoes(Produto produto) {
        return produto.toString();
    }
}
