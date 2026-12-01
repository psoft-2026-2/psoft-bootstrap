import java.util.ArrayList;
import java.util.List;

public class Loja {

    private List<Item> produtos;

    public Loja() {
        this.produtos = new ArrayList<>();
    }

    public void cadastrarProduto(String nome, String descricao, float preco) {
        Produto novoProduto = new Produto(nome, descricao, preco);
        produtos.add(novoProduto);
    }

    public void adicionarProduto(Kit kit, Produto prod) {
        kit.adicionarItem(prod);
    }

    public void removerProduto(Kit kit, Produto prod) {
        kit.removerItem(prod);
    }

    public void removerProduto(Produto prod) {
        produtos.remove(prod);
    }

    public void montarKit(List<Item> listaProd) {
        Kit novoKit = new Kit();
        for (Item item : listaProd) {
            novoKit.adicionarItem(item);
        }
        produtos.add(novoKit);
    }

    public void venderProduto(Produto prod) {
        removerProduto(prod);
    }

    public void venderKit(Kit kit) {
        removerKit(kit);
    }

    public void removerKit(Kit kit) {
        produtos.remove(kit);
    }
}
