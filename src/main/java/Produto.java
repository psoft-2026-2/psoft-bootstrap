import java.util.HashSet;
import java.util.Set;

public class Produto {
    private String nome;
    private String link;
    private boolean disponivel;
    private String codigoPromocional;
    private Set<ProdutoListener> listeners = new HashSet<>();

    public void alterarDisponibilidade(boolean disponivel) {
        boolean estavaDisponivel = this.disponivel;
        this.disponivel = disponivel;
        if (!estavaDisponivel && disponivel) {
            disparaProdutoDisponivel(new ProdutoEvent(this, link, codigoPromocional));
        }
    }

    public void entrarEmPromocao(String codigo) {
        codigoPromocional = codigo;
        disparaProdutoEmPromocao(new ProdutoEvent(this, link, codigoPromocional));
    }

    public void addListener(ProdutoListener l) {
        listeners.add(l);
    }

    public void removeListener(ProdutoListener l) {
        listeners.remove(l);
    }

    private void disparaProdutoDisponivel(ProdutoEvent e) {
        for (ProdutoListener listener : listeners) {
            listener.produtoDisponivel(e);
        }
    }

    private void disparaProdutoEmPromocao(ProdutoEvent e) {
        for (ProdutoListener listener : listeners) {
            listener.produtoEmPromocao(e);
        }
    }
}
