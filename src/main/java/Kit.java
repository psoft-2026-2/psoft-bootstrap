import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Kit implements Elemento {
    private List<Elemento> itens;

    public Kit() {
        this.itens = new ArrayList<>();
    }

    @Override
    public double getPreco() {
        double total = 0;
        for (Elemento item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    public void addItem(Elemento e) {
        Objects.requireNonNull(e, "Elemento obrigatório");
        if (e == this || (e instanceof Kit && ((Kit) e).contem(this))) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo direta ou indiretamente");
        }
        itens.add(e);
    }

    private boolean contem(Elemento elemento) {
        for (Elemento item : itens) {
            if (item == elemento || (item instanceof Kit && ((Kit) item).contem(elemento))) {
                return true;
            }
        }
        return false;
    }

    public void removerItem(Elemento e) {
        itens.remove(e);
    }

    public String consultarItens() {
        StringBuilder resultado = new StringBuilder();
        for (Elemento item : itens) {
            resultado.append(item).append("\n");
        }
        return resultado.toString();
    }

    @Override
    public String toString() {
        return "Kit (R$ " + String.format("%.2f", getPreco()) + "): " + itens;
    }
}
