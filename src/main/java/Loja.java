import java.util.ArrayList;
import java.util.List;

public class Loja {

    private List<Produto> produtos;

    public Loja() {
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto) {
        this.produtos.add(produto);
    }

    public List<Produto> consultarProdutos() {
        return new ArrayList<>(this.produtos);
    }

    public Double consultarPreco(Produto produto) {
        if (!this.produtos.contains(produto)) {
            throw new IllegalArgumentException("Produto não encontrado");
        }

        return produto.consultarPreco();
    }
}