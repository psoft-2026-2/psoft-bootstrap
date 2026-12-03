import java.util.ArrayList;
import java.util.List;

public class Produto {
    private final String id;
    private final String nome;
    private final String categoria;
    private final String link;
    private double preco;
    private boolean disponivel;
    private final List<String> cupons;

    private final List<ProdutoListener> listeners;

    public Produto(
            String id,
            String nome,
            String categoria,
            String link,
            double preco,
            boolean disponivel) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.link = link;
        this.preco = preco;
        this.disponivel = disponivel;
        this.cupons = new ArrayList<>();
        this.listeners = new ArrayList<>();
    }

    public void addListener(ProdutoListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(ProdutoListener listener) {
        listeners.remove(listener);
    }

    public void setDisponivel(boolean disponivel) {
        boolean tornouSeDisponivel = !this.disponivel && disponivel;
        this.disponivel = disponivel;
        if (tornouSeDisponivel) {
            disparaProdutoDisponivel();
        }
    }

    public void adicionarCupom(String codigoCupom) {
        cupons.add(codigoCupom);
        disparaProdutoEmPromocao(codigoCupom);
    }

    public boolean removerCupom(String codigoCupom) {
        return cupons.remove(codigoCupom);
    }

    private void disparaProdutoDisponivel() {
        ProdutoEvent event = new ProdutoEvent(this);
        for (ProdutoListener listener : new ArrayList<>(listeners)) {
            listener.produtoDisponivel(event);
        }
    }

    private void disparaProdutoEmPromocao(String codigoCupom) {
        ProdutoEvent event = new ProdutoEvent(this, codigoCupom);
        for (ProdutoListener listener : new ArrayList<>(listeners)) {
            listener.produtoEmPromocao(event);
        }
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getLink() {
        return link;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean isEmPromocao() {
        return !cupons.isEmpty();
    }

    public List<String> getCupons() {
        return cupons;
    }
}