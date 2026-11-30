import java.util.ArrayList;
import java.util.List;

public class Kit implements ItemCatalogo {

    private List<ItemCatalogo> itens;

    public Kit() {
        this.itens = new ArrayList<>();
    }

    public void add(ItemCatalogo item) {
        if (item == this) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo");
        }
        itens.add(item);
    }

    public void remove(ItemCatalogo item) {
        itens.remove(item);
    }

    public void addProduto(Produto p) {
        add(p);
    }

    public void removeProduto(Produto p) {
        remove(p);
    }

    public void addKit(Kit k) {
        add(k);
    }

    public void removeKit(Kit k) {
        remove(k);
    }

    // Composto: soma o preço de cada item, seja produto ou outro kit
    @Override
    public double getPreco() {
        double total = 0;
        for (ItemCatalogo item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    public double valorTotal() {
        return getPreco();
    }

    // Lista todos os produtos do kit, incluindo os dos kits internos
    @Override
    public List<Produto> consultaComposicao() {
        List<Produto> composicao = new ArrayList<>();
        for (ItemCatalogo item : itens) {
            composicao.addAll(item.consultaComposicao());
        }
        return composicao;
    }
}
