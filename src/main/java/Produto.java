import java.util.ArrayList;
import java.util.List;

public class Produto {
    private final String nome;
    private final String categoria;
    private final String linkLoja;
    private double preco;
    private boolean disponivel;
    private String codigoPromocional;
    private final List<ProdutoObserver> observers = new ArrayList<>();

    public Produto(String nome, String categoria, String linkLoja, double preco) {
        this.nome = nome;
        this.categoria = categoria;
        this.linkLoja = linkLoja;
        this.preco = preco;
    }

    public void adicionarObserver(ProdutoObserver o) { observers.add(o); }
    public void removerObserver(ProdutoObserver o) { observers.remove(o); }

    public void setDisponivel(boolean disponivel) {
        boolean passouAEstarDisponivel = !this.disponivel && disponivel;
        this.disponivel = disponivel;
        if (passouAEstarDisponivel) {
            new ArrayList<>(observers).forEach(o -> o.aoFicarDisponivel(this));
        }
    }

    public void entrarEmPromocao(double novoPreco, String codigoPromocional) {
        this.preco = novoPreco;
        this.codigoPromocional = codigoPromocional;
        new ArrayList<>(observers).forEach(o -> o.aoEntrarEmPromocao(this));
    }

    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public String getLinkLoja() { return linkLoja; }
    public double getPreco() { return preco; }
    public boolean isDisponivel() { return disponivel; }
    public String getCodigoPromocional() { return codigoPromocional; }
}