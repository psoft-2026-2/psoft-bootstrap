import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Kit implements Catalogo {
    private final String nomeKit;
    private final List<Catalogo> produtos = new ArrayList<>();

    public Kit(String nomeKit) {
        this.nomeKit = nomeKit;
    }

    public void add(Catalogo item) {
        if (item == this) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo.");
        }
        produtos.add(item);
    }

    public void remove(Catalogo item) {
        produtos.remove(item);
    }

    @Override
    public String getNome() {
        return nomeKit;
    }

    @Override
    public double getValorTotal() {
        double total = 0;
        for (Catalogo item : produtos) {
            total += item.getValorTotal();
        }
        return total;
    }

    public List<Catalogo> getProdutos() {
        return Collections.unmodifiableList(produtos);
    }
}