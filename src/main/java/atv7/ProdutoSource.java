package atv7;

import java.util.ArrayList;
import java.util.List;

/** Sujeito observado: um produto à venda em uma loja online. */
public class ProdutoSource {

    private final String nome;
    private final String categoria;
    private final String loja;
    private final String linkAcesso;
    private double preco;
    private double frete;
    private boolean disponivel;
    private String codigoPromocional;

    private final List<ProdutoListener> listeners = new ArrayList<>();

    public ProdutoSource(String nome, String categoria, String loja, String linkAcesso,
                         double preco, double frete) {
        this.nome = nome;
        this.categoria = categoria;
        this.loja = loja;
        this.linkAcesso = linkAcesso;
        this.preco = preco;
        this.frete = frete;
        this.disponivel = false;
    }

    public void addProdutoListener(ProdutoListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeProdutoListener(ProdutoListener listener) {
        listeners.remove(listener);
    }

    /** Notifica os observadores só quando o produto passa de indisponível para disponível. */
    public void setDisponivel(boolean disponivel) {
        boolean ficouDisponivel = !this.disponivel && disponivel;
        this.disponivel = disponivel;
        if (ficouDisponivel) {
            notificarDisponivel();
        }
    }

    /** Coloca o produto em promoção com um novo preço e um código promocional. */
    public void iniciarPromocao(double precoPromocional, String codigoPromocional) {
        if (precoPromocional < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
        this.preco = precoPromocional;
        this.codigoPromocional = codigoPromocional;
        notificarPromocao();
    }

    public void encerrarPromocao(double precoNormal) {
        this.preco = precoNormal;
        this.codigoPromocional = null;
    }

    private void notificarDisponivel() {
        ProdutoEvent evento = new ProdutoEvent(this, linkAcesso, null);
        for (ProdutoListener l : new ArrayList<>(listeners)) {
            l.produtoDisponivel(evento);
        }
    }

    private void notificarPromocao() {
        ProdutoEvent evento = new ProdutoEvent(this, linkAcesso, codigoPromocional);
        for (ProdutoListener l : new ArrayList<>(listeners)) {
            l.produtoEmPromocao(evento);
        }
    }

    public String getNome() { return nome; }

    public String getCategoria() { return categoria; }

    public String getLoja() { return loja; }

    public String getLinkAcesso() { return linkAcesso; }

    public double getPreco() { return preco; }

    public double getFrete() { return frete; }

    public void setFrete(double frete) { this.frete = frete; }

    public boolean isDisponivel() { return disponivel; }

    public boolean isEmPromocao() { return codigoPromocional != null; }

    @Override
    public String toString() {
        return nome + " (" + loja + ")";
    }
}
