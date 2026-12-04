import java.util.ArrayList;
import java.util.List;

public class Produto {

    private List<ProdutoListener> listeners;
    private double preco;
    private double frete;
    private boolean disponivel;
    private String nome;
    private String link;

    public Produto(double preco, double frete, boolean disponivel, String nome, String link) {
        this.listeners = new ArrayList<>();
        this.preco = preco;
        this.frete = frete;
        this.disponivel = disponivel;
        this.nome = nome;
        this.link = link;
    }

    public void addListener(ProdutoListener p) {
        this.listeners.add(p);
    }

    public void removeListener(ProdutoListener p) {
        this.listeners.remove(p);
    }

    public void notificaDisponibilidadeProduto() {
        this.disponivel = true;
        this.notificaDisponibilidade();
    }

    public void notificaProdutoPromocao(String codigo) {
        this.notificaPromocao(codigo);
    }

    private void notificaDisponibilidade() {
        ProdutoEvent p = new ProdutoEvent(this, null);
        for (ProdutoListener l : this.listeners) {
            l.notificaDisponibilidadeProduto(p);
        }
    }

    private void notificaPromocao(String codigo) {
        ProdutoEvent p = new ProdutoEvent(this, codigo);
        for (ProdutoListener l : this.listeners) {
            l.notificaProdutoPromocao(p);
        }
    }

    public String getLink() {
        return this.link;
    }
}
