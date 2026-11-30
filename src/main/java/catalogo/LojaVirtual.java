package catalogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class LojaVirtual {

    private final List<ItemVenda> catalogo = new ArrayList<>();

    public void cadastrar(ItemVenda item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo.");
        }
        catalogo.add(item);
    }

    public boolean removerDoCatalogo(ItemVenda item) {
        return catalogo.remove(item);
    }

    public Optional<ItemVenda> buscar(String nome) {
        return catalogo.stream()
                .filter(item -> item.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }

    public double consultarPreco(ItemVenda item) {
        return item.getPreco();
    }

    public List<ItemVenda> getCatalogo() {
        return Collections.unmodifiableList(catalogo);
    }

    public String exibirCatalogo() {
        StringBuilder sb = new StringBuilder();
        for (ItemVenda item : catalogo) {
            sb.append(item.exibir(0)).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
