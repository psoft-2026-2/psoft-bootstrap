import java.util.ArrayList;
import java.util.List;

/**
 * Mantem a lista de listeners e os notifica
 * quando fica disponivel ou entra em promocao
 */
public class Produto {

    private StatusProduto status;
    private double preco;
    private List<ProdutoListener> listeners;
    private String nome;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.status = StatusProduto.NAO_DISPONIVEL;
        this.listeners = new ArrayList<>();
    }

    public void ficarDisponivel(String link) {
        this.status = StatusProduto.DISPONIVEL;
        ProdutoEvent e = new ProdutoEvent(this, link, null);
        dispararDisponivel(e);
    }

    public void entrarEmPromocao(String link, String cupom) {
        ProdutoEvent e = new ProdutoEvent(this, link, cupom);
        dispararEmPromocao(e);
    }

    private void dispararDisponivel(ProdutoEvent e) {
        for (ProdutoListener listener : new ArrayList<>(this.listeners)) {
            listener.notificarDisponivel(e);
        }
    }

    private void dispararEmPromocao(ProdutoEvent e) {
        for (ProdutoListener listener : new ArrayList<>(this.listeners)) {
            listener.notificarEmPromocao(e);
        }
    }

    public void addListener(ProdutoListener listener) {
        this.listeners.add(listener);
    }

    public void removeListener(ProdutoListener listener) {
        this.listeners.remove(listener);
    }

    public String getNome() {
        return this.nome;
    }
}