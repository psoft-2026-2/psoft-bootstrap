import java.util.ArrayList;
import java.util.List;

public class Sistema {

    private List<Produto> catalogo = new ArrayList<>();

    public void adicionarAoCatalogo(Produto p) {
        catalogo.add(p);
    }

    public double consultarPreco(Produto p) {
        return p.getPreco();
    }

    public void adicionarAoKit(ProdutoComp k, Produto p) {
        k.adicionar(p);
    }

    public void removerDoKit(ProdutoComp k, Produto p) {
        k.remover(p);
    }
}
