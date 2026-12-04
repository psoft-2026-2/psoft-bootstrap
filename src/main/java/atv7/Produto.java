package atv7;

import java.util.ArrayList;
import java.util.List;

public class Produto {

    private final String nome;
    private final double frete;
    private final String link;
    private double preco;
    private String cupom;
    private boolean disponibilidade;
    private final List<ProdutoListener> listeners = new ArrayList<>();

    public Produto(String nome, double frete, double preco, String link) {
        this.nome = nome;
        this.frete = frete;
        this.preco = preco;
        this.link = link;
        this.disponibilidade = false;
    }

    public synchronized void addListener(ProdutoListener p) {
        this.listeners.add(p);
    }

    public synchronized void removerListener(int id) {
        this.listeners.removeIf(l -> l.getId() == id);
    }

    public void alertaDisponivel() {
        if (this.disponibilidade) {
            return;
        }
        this.disponibilidade = true;
        this.notificacaoDisponivel(new ProdutoEvent(link, null));
    }

    public void alertaPromocao(double novoPreco, String cupom) {
        if (novoPreco >= this.preco) {
            return;
        }
        this.preco = novoPreco;
        this.cupom = cupom;
        this.notificacaoPromocao(new ProdutoEvent(link, cupom));
    }

    private void notificacaoDisponivel(ProdutoEvent event) {
        for (ProdutoListener listener : listeners) {
            listener.alertaDisponivel(event);
        }
    }

    private void notificacaoPromocao(ProdutoEvent event) {
        for (ProdutoListener listener : listeners) {
            listener.alertaPromocao(event);
        }
    }

    public String getNome() { return nome; }

    public double getFrete() { return frete; }

    public double getPreco() { return preco; }

    public String getLink() { return link; }

    public String getCupom() { return cupom; }

    public boolean isDisponivel() { return disponibilidade; }
}
