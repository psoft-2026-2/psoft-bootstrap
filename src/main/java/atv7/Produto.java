package atv7;

import java.util.ArrayList;
import java.util.List;

public class Produto {

    private final String nome;
    private final String categoria;
    private final String link;
    private boolean disponivel;
    private String codigoPromocional;

    private final List<ProdutoListener> listeners = new ArrayList<>();

    public Produto(String nome, String categoria, String link) {
        this.nome = nome;
        this.categoria = categoria;
        this.link = link;
        this.disponivel = false;
    }

    public void addProdutoListener(ProdutoListener l) {
        if (l != null && !listeners.contains(l)) {
            listeners.add(l);
        }
    }

    public void removeProdutoListener(ProdutoListener l) {
        listeners.remove(l);
    }

    public void tornarDisponivel() {
        if (!disponivel) {
            disponivel = true;
            fireProdutoDisponivel();
        }
    }

    public void tornarIndisponivel() {
        disponivel = false;
    }

    public void entrarEmPromocao(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código promocional não pode ser vazio");
        }
        this.codigoPromocional = codigo;
        fireProdutoEmPromocao();
    }

    private void fireProdutoDisponivel() {
        ProdutoEvent e = new ProdutoEvent(this, link);
        for (ProdutoListener l : new ArrayList<>(listeners)) {
            l.produtoDisponivel(e);
        }
    }

    private void fireProdutoEmPromocao() {
        ProdutoEvent e = new ProdutoEvent(this, link, codigoPromocional);
        for (ProdutoListener l : new ArrayList<>(listeners)) {
            l.produtoEmPromocao(e);
        }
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

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    @Override
    public String toString() {
        return nome;
    }
}
