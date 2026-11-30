import java.util.ArrayList;
import java.util.List;

/**
 * Kit promocional (Composite do padrao Composite).
 * Pode conter produtos individuais ou outros kits (composicao em varios niveis).
 */
public class KitProduto implements Item {

    private List<Item> listaItem;

    public KitProduto() {
        this.listaItem = new ArrayList<>();
    }

    @Override
    public double getPreco() {
        return calcularPreco();
    }

    private double calcularPreco() {
        double total = 0;
        for (Item item : this.listaItem) {
            total += item.getPreco();
        }
        return total;
    }

    public void adicionarItem(Item i) {
        if (i == this) {
            throw new IllegalArgumentException("Um kit nao pode conter ele mesmo.");
        }
        this.listaItem.add(i);
    }

    public void removerItem(Item i) {
        this.listaItem.remove(i);
    }

    public List<Item> listarKitProdutos() {
        return new ArrayList<>(this.listaItem);
    }
}
