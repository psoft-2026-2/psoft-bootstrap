import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sistema {

    private final List<Produto> catalogo = new ArrayList<>();

    public void adicionaProduto(Produto p) {
        if (p == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo");
        }
        catalogo.add(p);
    }

    public List<Produto> getCatalogo() {
        return Collections.unmodifiableList(catalogo);
    }

    public double consultaPreco(Produto p) {
        return p.getPreco();
    }
}