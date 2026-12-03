import java.util.ArrayList;
import java.util.List;

public class ProdutoSource {

    private String nome;
    private double preco;
    private String codPromo;
    private String frete;
    private String link;
    private boolean isDisponivel;
    private String categoria;
    private List<ProdutoListener> listeners;

    public ProdutoSource(String nome, double preco, String link, String frete, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.link = link;
        this.frete = frete;
        this.categoria = categoria;
        this.codPromo = null;
        this.isDisponivel = false;
        this.listeners = new ArrayList<>();
    }

    public void adicionarListener(ProdutoListener listen) {
        if (listen != null && !listeners.contains(listen)) {
            listeners.add(listen);
        }
    }

    public void removerListener(ProdutoListener listen) {
        listeners.remove(listen);
    }

    public void promocionarProduto(String codPromo) {
        if (codPromo == null || codPromo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código é inválido");
        }

        if (this.codPromo == null) {
            this.codPromo = codPromo;
            this.acionarPromocao();
        } else {
            this.codPromo = codPromo;
        }
    }

    public void disponibilizarProduto() {
        if (!isDisponivel) {
            this.isDisponivel = true;
            this.acionarDisponibilidade();
        }
    }

    private void acionarPromocao() {
        Alerta alerta = new Alerta(link, codPromo, isDisponivel, categoria);

        for (ProdutoListener listen : new ArrayList<>(listeners)) {
            listen.produtoEmPromocao(alerta);
        }
    }

    private void acionarDisponibilidade() {
        Alerta alerta = new Alerta(link, codPromo, isDisponivel, categoria);

        for (ProdutoListener listen : new ArrayList<>(listeners)) {
            listen.produtoDisponivel(alerta);
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getLink() {
        return link;
    }

    public String getFrete() {
        return frete;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean getDisponibilidade() {
        return isDisponivel;
    }
}
