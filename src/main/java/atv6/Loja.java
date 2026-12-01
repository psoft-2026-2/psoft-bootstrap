package atv6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Loja {

    private final List<Comercializavel> catalogo = new ArrayList<>();

    public void adicionar(Comercializavel item) {
        if (item == null) {
            throw new IllegalArgumentException("O item não pode ser nulo.");
        }
        if (buscar(item.getId()).isPresent()) {
            throw new IllegalArgumentException("Já existe item com id " + item.getId() + " no catálogo.");
        }
        catalogo.add(item);
    }

    public void remover(int id) {
        if (!catalogo.removeIf(c -> c.getId() == id)) {
            throw new IllegalArgumentException("Item com id " + id + " não encontrado.");
        }
    }

    public Optional<Comercializavel> buscar(int id) {
        return catalogo.stream().filter(c -> c.getId() == id).findFirst();
    }

    public double consultarPreco(int id) {
        return buscar(id)
                .orElseThrow(() -> new IllegalArgumentException("Item com id " + id + " não encontrado."))
                .verPreco();
    }

    public List<Comercializavel> listarCatalogo() {
        return Collections.unmodifiableList(catalogo);
    }
}
