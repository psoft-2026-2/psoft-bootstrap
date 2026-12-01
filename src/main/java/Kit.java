import java.util.ArrayList;
import java.util.List;

public class Kit implements Item {

    private List<Item> prod;

    public Kit() {
        this.prod = new ArrayList<>();
    }

    public List<Item> getItens() {
        return prod;
    }

    public void adicionarItem(Item item) {
        prod.add(item);
    }

    public void removerItem(Item item) {
        prod.remove(item);
    }

    @Override
    public float calculaPreco() {
        float precoTotal = 0;
        for (Item item : prod) {
            precoTotal += item.calculaPreco();
        }
        return precoTotal;
    }
}
