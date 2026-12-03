import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String nome;
    private double preco;
    private boolean disponivel;
    private String promocao;

    private List<Watcher> watchers = new ArrayList<>();

    public Produto(String nome, double preco, boolean disponivel) {
        this.nome = nome;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    public void adicionarWatcher(Watcher watcher) {
        watchers.add(watcher);
    }

    public void removerWatcher(Watcher watcher) {
        watchers.remove(watcher);
    }

    public void notificar(String evento) {
        for (Watcher watcher : watchers) {
            watcher.update(this, evento);
        }
    }

    public void alterarDisponibilidade(boolean disponivel) {
        this.disponivel = disponivel;

        if (disponivel) {
            notificar("DISPONIVEL");
        }
    }

    public void alterarPromocao(String promocao) {
        this.promocao = promocao;
        notificar("PROMOCAO");
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getPromocao() {
        return promocao;
    }

    public List<Watcher> getWatchers() {
        return watchers;
    }
}