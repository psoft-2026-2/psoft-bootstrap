import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<Produto> produtos;
    
    public Catalogo(List<Produto> produtos) {
        this.produtos = new ArrayList<>(produtos);
    }

    public void adicionarProduto(Produto produto){
        produtos.add(produto);
    }

    public void removerProduto(Produto produto){
        produtos.remove(produto);
    }

    public List<Produto> listarProdutos() {
        return produtos;
    }
}
