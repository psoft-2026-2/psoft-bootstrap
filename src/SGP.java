import java.util.ArrayList;
import java.util.List;

public class SGP {

    private List<Elemento> produtos;
    private List<Kit> kits;

    public SGP() {
        produtos = new ArrayList<>();
        kits = new ArrayList<>();
    }

    public void adicionarProduto(Elemento produto) {
        produtos.add(produto);
    }

    public void adicionarKit(Kit kit) {
        kits.add(kit);
    }

    public void removerProduto(Elemento produto) {
        produtos.remove(produto);
    }

    public void removerKit(Kit kit) {
        kits.remove(kit);
    }

    public void listarProdutos() {
        for (Elemento produto : produtos) {
            produto.exibir();
        }
    }

    public void listarKits() {
        for (Kit kit : kits) {
            kit.exibir();
        }
    }
}