package atv6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements Comercializavel {

    private final int id;
    private final List<Comercializavel> kits = new ArrayList<>();

    public Kit(int id) {
        this.id = id;
    }

    @Override
    public double verPreco() {
        return calcularPrecoTotal();
    }

    public void add(Comercializavel e) {
        if (e == null) {
            throw new IllegalArgumentException("O item não pode ser nulo.");
        }
        if (e == this || contem(e)) {
            throw new IllegalArgumentException("Composição inválida: criaria um ciclo entre kits.");
        }
        kits.add(e);
    }

    public void remover(int id) {
        boolean removido = kits.removeIf(c -> c.getId() == id);
        if (!removido) {
            throw new IllegalArgumentException("Item com id " + id + " não encontrado no kit.");
        }
    }

    public List<Comercializavel> consultarComposicao() {
        return Collections.unmodifiableList(kits);
    }

    private double calcularPrecoTotal() {
        double total = 0;
        for (Comercializavel c : kits) {
            total += c.verPreco();
        }
        return total;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String verInformacoes() {
        return String.format("Kit #%d | %d item(ns) | Total: R$ %.2f", id, kits.size(), verPreco());
    }


    private boolean contem(Comercializavel item) {
        if (item instanceof Kit outro) {
            if (outro == this) {
                return true;
            }
            for (Comercializavel c : outro.kits) {
                if (c == this || contem(c)) {
                    return true;
                }
            }
        }
        return false;
    }
}