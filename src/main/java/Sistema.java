import java.util.ArrayList;
import java.util.List;

public class Sistema {

    private List<Produto> produtos = new ArrayList<>();

    public void cadastraProduto(Produto produto) {
        produtos.add(produto);
    }

    public void listaProdutos() {
        System.out.println("Catalogo de produtos:");
        for (Produto produto : produtos) {
            System.out.println(" - " + produto.getNome()
                    + " | " + produto.getDescricao()
                    + " | R$ " + produto.getPreco());
        }
    }

    public void addProduto(Kit kit, Produto produto) {
        kit.addProduto(produto);
    }

    public double calculaPreco(Kit kit) {
        return kit.calculaPreco();
    }

    public void removeProduto(Kit kit, String nomeProduto) {
        if (kit instanceof KitComposicao) {
            ((KitComposicao) kit).removeProduto(nomeProduto);
        }
    }

    public void removeProdutoKit(Kit kit, Kit kitRemovido) {
        if (kit instanceof KitComposicao) {
            ((KitComposicao) kit).removeProdutoKit(kitRemovido);
        }
    }
}
