import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String nome;
    private double preco;
    private String link;
    private String codPromo;
    private boolean isDisponivel;
    private String frete;
    private String categoria;

    private List<ProductObserver> observadores;

    public Produto(String nome, double preco,
                   String link, String frete, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.link = link;
        this.frete = frete;
        this.categoria = categoria;
        this.codPromo = null;
        this.isDisponivel = false;
        this.observadores = new ArrayList<>();
    }

    public void addObservador(ProductObserver p) {
        if (p != null && !observadores.contains(p)) {
            observadores.add(p);
        }
    }

    public void removerObservador(ProductObserver p) {
        observadores.remove(p);
    }

    public void entrarNaPromo(String codPromo) {
        if (codPromo == null || codPromo.trim().isEmpty()) {
            throw new IllegalArgumentException("Código inválido");
        }

        if (this.codPromo == null) {
            this.codPromo = codPromo;
            disparaPromocao();
        } else {
            this.codPromo = codPromo;
        }
    }

    public void disponibilizar() {
        if (!isDisponivel) {
            this.isDisponivel = true;
            disparaDisponibilidade();
        }
    }

    public void indisponibilizar() {
        this.isDisponivel = false;
    }

    public void sairDaPromo() {
        this.codPromo = null;
    }

    private void disparaPromocao() {
        ProductEvent evento = new ProductEvent(
                link, codPromo, isDisponivel, categoria
        );

        for (ProductObserver p : new ArrayList<>(observadores)) {
            p.entrouPromo(evento);
        }
    }

    private void disparaDisponibilidade() {
        ProductEvent evento = new ProductEvent(
                link, codPromo, isDisponivel, categoria
        );

        for (ProductObserver p : new ArrayList<>(observadores)) {
            p.disponivel(evento);
        }
    }

    public double getPreco() {
        return preco;
    }

    public String getNome() {
        return nome;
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
