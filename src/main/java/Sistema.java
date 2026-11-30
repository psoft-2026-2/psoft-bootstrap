import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Sistema {
    private List<Elemento> produtos;

    public Sistema() {
        this.produtos = new ArrayList<>();
    }

    public void addItem(Elemento e) {
        produtos.add(Objects.requireNonNull(e, "Elemento obrigatório"));
    }

    public void removerItem(Elemento e) {
        produtos.remove(e);
    }

    public void addEmKit(Elemento e, Kit kit) {
        kit.addItem(e);
    }

    public void removerDoKit(Elemento e, Kit kit) {
        kit.removerItem(e);
    }

    public String consultarOKit(Kit kit) {
        return kit.consultarItens();
    }

    public double consultarPreco(Elemento e) {
        return e.getPreco();
    }
}
