import java.util.List;

public class CriarProduto {
    private List<Catalogo> catalogo;

    public CriarProduto(List<Catalogo> catalogo) {
        this.catalogo = catalogo;
    }

    // Valida os dados, cria o produto e já o registra no catálogo da loja.
    public Produto criar(String nome, String descricao, double preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }
        Produto produto = new Produto(nome, descricao, preco);
        catalogo.add(produto);
        return produto;
    }
}