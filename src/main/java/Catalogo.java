import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class Catalogo {

    private final Map<String, Item> itens;

    public Catalogo() {
        this.itens = new LinkedHashMap<>();
    }

    public boolean cadastrarItem(Item item) {
        Objects.requireNonNull(item, "O item não pode ser nulo.");

        return itens.putIfAbsent(item.getId(), item) == null;
    }

    public Item getItem(String id) {
        Item item = itens.get(id);

        if (item == null) {
            throw new IllegalArgumentException(
                    "Item não encontrado no catálogo: " + id
            );
        }

        return item;
    }

    public boolean removerItem(String id) {
        return itens.remove(id) != null;
    }

    public double calcularTotal() {
        double total = 0;

        for (Item item : itens.values()) {
            total += item.calcularPreco();
        }

        return total;
    }
}
