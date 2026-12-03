import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String nome;
    private String link;
    private String cupomDesconto;
    private List<Listener> promocaoListeners = new ArrayList<>();
    private List<Listener> disponivelListeners = new ArrayList<>();
    private boolean disponivel;

    public Produto(String nome, String link) {
        if (nome == null) throw new IllegalArgumentException("Nome não pode ser nulo");
        if (link == null) throw new IllegalArgumentException("Link não pode ser nulo");
        this.nome = nome;
        this.link = link;
    }

    public void adicionaListenerPromocao(Listener l) {
        promocaoListeners.add(l);
    }

    public void removeListenerPromocao(Listener l) {
        promocaoListeners.remove(l);
    }

    public void adicionaListenerDisponivel(Listener l) {
        disponivelListeners.add(l);
    }

    public void removeListenerDisponivel(Listener l) {
        disponivelListeners.remove(l);
    }

    public void criaPromocao(String cupomDesconto) {
        if (cupomDesconto == null) throw new IllegalArgumentException("Cupom nao pode ser nulo");
        boolean jaEmPromocao = this.cupomDesconto != null;
        this.cupomDesconto = cupomDesconto;
        if (!jaEmPromocao) {
            notificaPromocao();
        }
    }

    public void encerraPromocao() {
        this.cupomDesconto = null;
    }

    public void setDisponivel(boolean d) {
        boolean passouADisponivel = !this.disponivel && d;
        this.disponivel = d;
        if (passouADisponivel) {
            notificaDisponivel();
        }
    }

    private void notificaDisponivel() {
        ProdutoEvent p = new ProdutoEvent(nome, link, cupomDesconto);
        for (Listener l : disponivelListeners) {
            l.notificaDisponivel(p);
        }
    }

    private void notificaPromocao() {
        ProdutoEvent p = new ProdutoEvent(nome, link, cupomDesconto);
        for (Listener l : promocaoListeners) {
            l.notificaPromocao(p);
        }
    }
}
