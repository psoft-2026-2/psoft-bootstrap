import java.util.ArrayList;
import java.util.List;

public class Produto {
    private final String nome;
    private final String link;
    private double preco;
    private double frete;
    private boolean disponibilidade;
    private String codigoPromocional;
    private final List<Observador> observadores = new ArrayList<>();

    public Produto(String nome, double preco, double frete, boolean disponibilidade, String link) {
        this.nome = nome;
        this.preco = preco;
        this.frete = frete;
        this.disponibilidade = disponibilidade;
        this.link = link;
    }

    public void criarAlerta(Observador o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
        }
    }

    public void setDisponibilidade(boolean disponibilidade) {
        boolean passouAEstarDisponivel = !this.disponibilidade && disponibilidade;
        this.disponibilidade = disponibilidade;
        if (passouAEstarDisponivel) {
            notificaProdutoDisponibilidade();
        }
    }

    // O produto entra em promoção com novo preço e código promocional.
    public void entrarEmPromocao(double novoPreco, String codigoPromocional) {
        this.preco = novoPreco;
        this.codigoPromocional = codigoPromocional;
        notificaProdutoPromocao();
    }

    private void notificaProdutoPromocao() {
        for (Observador o : new ArrayList<>(observadores)) {
            o.produtoPromo(this);
        }
    }

    private void notificaProdutoDisponibilidade() {
        for (Observador o : new ArrayList<>(observadores)) {
            o.produtoDispo(this);
        }
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public double getFrete() { return frete; }
    public boolean isDisponibilidade() { return disponibilidade; }
    public String getLink() { return link; }
    public String getCodigoPromocional() { return codigoPromocional; }
}