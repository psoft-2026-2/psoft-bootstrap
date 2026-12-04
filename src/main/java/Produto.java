import java.util.ArrayList;
import java.util.List;

public class Produto {
    private String nome;
    private double preco;
    private double frete;
    private List<ProdutoListener> listeners;
    private boolean disponivel;

    public Produto(String nome, double preco, double frete, boolean disponivel, List<ProdutoListener> listener) {
        this.nome = nome;
        this.preco = preco;
        this.frete = frete;
        this.disponivel = disponivel;
        this.listeners = new ArrayList<>(listener);

        if (disponivel) {
            disparaAlertaDisponibilidade();
        }
    }

    public void addListener(ProdutoListener PE) {
        listeners.add(PE);
    }

    public void removeListener(int id) {
        for (int i = 0; i < listeners.size(); i++) {
            if (listeners.get(i).getId() == id) {
                listeners.remove(i);
                return;
            }
        }
    }

    public void alertaPromocao(int i) {
        if (i >= 0 && i < listeners.size()) {
            ProdutoEvent PE = new ProdutoEvent("PROMO-" + nome, nome);
            listeners.get(i).notificaPromocao(PE);
        }
    }

    public void alertaDisponibilidade(int i) {
        if (i >= 0 && i < listeners.size()) {
            ProdutoEvent PE = new ProdutoEvent("", nome);
            listeners.get(i).notificaDisponibilidade(PE);
        }
    }

    private void disparaAlertaPromocao() {
        for (int i = 0; i < listeners.size(); i++) {
            alertaPromocao(i);
        }
    }

    private void disparaAlertaDisponibilidade() {
        for (int i = 0; i < listeners.size(); i++) {
            alertaDisponibilidade(i);
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public double getFrete() {
        return frete;
    }

    public void setPreco(double d) {
        boolean promocao = d < preco;
        preco = d;
        if (promocao) {
            disparaAlertaPromocao();
        }
    }
}
