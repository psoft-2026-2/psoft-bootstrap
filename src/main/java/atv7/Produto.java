package atv7;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject: mantém os listeners interessados neste produto, cria o ProdutoEvent
 * e o dispara (fire) para todos.
 */
public class Produto {
    private String nome;
    private String link;
    private List<Listener> listeners;

    public Produto(String nome, String link) {
        this.nome = nome;
        this.link = link;
        this.listeners = new ArrayList<>();
    }

    public void addListener(Listener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(Listener listener) {
        listeners.remove(listener);
    }

    public void produtoDisponivel() {
        fireDisponivel(new ProdutoEvent(nome, link, null));
    }

    public void produtoPromocao(String codigoPromocional) {
        firePromocao(new ProdutoEvent(nome, link, codigoPromocional));
    }

    private void fireDisponivel(ProdutoEvent s) {
        for (Listener l : listeners) {
            l.produtoDisponivel(s);
        }
    }

    private void firePromocao(ProdutoEvent s) {
        for (Listener l : listeners) {
            l.produtoPromocao(s);
        }
    }

    public String getNome() {
        return nome;
    }

    public String getLink() {
        return link;
    }
}
