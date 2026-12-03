package monitoramento;

import java.util.ArrayList;
import java.util.List;

public class Produto {

    private final String nome;
    private final String loja;
    private final String categoria;
    private final String link;
    private double preco;
    private double frete;
    private boolean disponivel;
    private final List<ProdutoListener> listeners = new ArrayList<>();

    public Produto(String nome, String loja, String categoria, String link, double preco, double frete) {
        if (vazio(nome) || vazio(loja) || vazio(categoria) || vazio(link)) {
            throw new IllegalArgumentException("Nome, loja, categoria e link são obrigatórios");
        }
        if (preco <= 0 || frete < 0) {
            throw new IllegalArgumentException("Preço deve ser positivo e frete não pode ser negativo");
        }
        this.nome = nome;
        this.loja = loja;
        this.categoria = categoria;
        this.link = link;
        this.preco = preco;
        this.frete = frete;
    }

    public void addListener(ProdutoListener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("Listener é obrigatório");
        }
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(ProdutoListener listener) {
        listeners.remove(listener);
    }

    public void setDisponivel(boolean disponivel) {
        boolean ficouDisponivel = disponivel && !this.disponivel;
        this.disponivel = disponivel;
        if (ficouDisponivel) {
            ProdutoEvent evento = new ProdutoEvent(this, null);
            for (ProdutoListener listener : new ArrayList<>(listeners)) {
                listener.notificarDisponibilidade(evento);
            }
        }
    }

    public void entrarEmPromocao(double precoPromocional, String codigoPromocional) {
        if (precoPromocional <= 0 || precoPromocional >= preco) {
            throw new IllegalArgumentException("Preço promocional deve ser positivo e menor que o preço atual");
        }
        if (vazio(codigoPromocional)) {
            throw new IllegalArgumentException("Código promocional é obrigatório");
        }
        this.preco = precoPromocional;
        ProdutoEvent evento = new ProdutoEvent(this, codigoPromocional);
        for (ProdutoListener listener : new ArrayList<>(listeners)) {
            listener.notificarPromocao(evento);
        }
    }

    public void setFrete(double frete) {
        if (frete < 0) {
            throw new IllegalArgumentException("Frete não pode ser negativo");
        }
        this.frete = frete;
    }

    public String getNome() {
        return nome;
    }

    public String getLoja() {
        return loja;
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

    public double getFrete() {
        return frete;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    private static boolean vazio(String texto) {
        return texto == null || texto.isBlank();
    }
}
