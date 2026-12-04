import java.util.*;

public class Produto {
    private String link;
    private String codigoPromocional;
    private List<ProdutoListener> produtoDisponivel;
    private List<ProdutoListener> produtoPromocional;
    private boolean disponivel;
    private String categoria;

    public Produto(String link, String categoria) {
        if (link == null || link.isBlank()) throw new IllegalArgumentException("Link nao pode ser nulo ou em branco");
        if (categoria == null || categoria.isBlank()) throw new IllegalArgumentException("Categoria nao pode ser nula ou em branco");

        this.link = link;
        this.categoria = categoria;
        this.codigoPromocional = null;
        this.disponivel = false;
        this.produtoDisponivel = new ArrayList<>();
        this.produtoPromocional = new ArrayList<>();
    }

    public void setDisponivel() {
        if (disponivel) return;
        disponivel = true;
        notificaDisponivel();
    }

    public void setIndisponivel() {
        disponivel = false;
    }

    public void setPromocao(String codigo) {
        this.codigoPromocional = codigo;
        notificaPromocional();
    }

    public void cancelarPromocao() {
        this.codigoPromocional = null;
    }

    public void adicionarDisponivel(ProdutoListener p) {
        if (p == null) throw new IllegalArgumentException("Listener nao pode ser nulo");
        produtoDisponivel.add(p);
    }

    public void removerDisponivel(ProdutoListener p) {
        produtoDisponivel.remove(p);
    }

    public void adicionarPromocional(ProdutoListener p) {
        if (p == null) throw new IllegalArgumentException("Listener nao pode ser nulo");
        produtoPromocional.add(p);
    }

    public void removerPromocional(ProdutoListener p) {
        produtoPromocional.remove(p);
    }

    public String getCategoria() {
        return categoria;
    }

    private void notificaDisponivel() {
        ProdutoEvent e = new ProdutoEvent(this, link, null);
        for (ProdutoListener l : new ArrayList<>(produtoDisponivel)) {
            l.notificaDisponivel(e);
        }
    }

    private void notificaPromocional() {
        ProdutoEvent e = new ProdutoEvent(this, link, codigoPromocional);
        for (ProdutoListener l : new ArrayList<>(produtoPromocional)) {
            l.notificaPromocional(e);
        }
    }
}
