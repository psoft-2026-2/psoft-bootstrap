import java.util.ArrayList;
import java.util.List;

public class Produto {

    private final String nome;
    private final String categoria;
    private final String loja;
    private final String link;
    private double preco;
    private double frete;
    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;

    private final List<DisponibilidadeObserver> observadoresDisponibilidade = new ArrayList<>();
    private final List<PromocaoObserver> observadoresPromocao = new ArrayList<>();

    public Produto(String nome, String categoria, String loja, String link,
                   double preco, double frete) {
        this.nome = nome;
        this.categoria = categoria;
        this.loja = loja;
        this.link = link;
        this.preco = preco;
        this.frete = frete;
        this.disponivel = false;
        this.emPromocao = false;
    }

    public void adicionarObservadorDisponibilidade(DisponibilidadeObserver o) {
        observadoresDisponibilidade.add(o);
    }

    public void removerObservadorDisponibilidade(DisponibilidadeObserver o) {
        observadoresDisponibilidade.remove(o);
    }

    public void adicionarObservadorPromocao(PromocaoObserver o) {
        observadoresPromocao.add(o);
    }

    public void removerObservadorPromocao(PromocaoObserver o) {
        observadoresPromocao.remove(o);
    }

    public void setDisponivel(boolean disponivel) {
        boolean ficouDisponivel = !this.disponivel && disponivel;
        this.disponivel = disponivel;
        if (ficouDisponivel) {
            notificarDisponibilidade();
        }
    }

    public void entrarEmPromocao(String codigoPromocional, double novoPreco) {
        boolean acabouDeEntrar = !this.emPromocao;
        this.emPromocao = true;
        this.codigoPromocional = codigoPromocional;
        this.preco = novoPreco;
        if (acabouDeEntrar) {
            notificarPromocao();
        }
    }

    public void sairDaPromocao(double precoNormal) {
        this.emPromocao = false;
        this.codigoPromocional = null;
        this.preco = precoNormal;
    }

    private void notificarDisponibilidade() {
        // cópia da lista: evita erro se um observador se remover durante a notificação
        for (DisponibilidadeObserver o : new ArrayList<>(observadoresDisponibilidade)) {
            o.aoFicarDisponivel(this);
        }
    }

    private void notificarPromocao() {
        for (PromocaoObserver o : new ArrayList<>(observadoresPromocao)) {
            o.aoEntrarEmPromocao(this);
        }
    }

    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public String getLoja() { return loja; }
    public String getLink() { return link; }
    public double getPreco() { return preco; }
    public double getFrete() { return frete; }
    public boolean isDisponivel() { return disponivel; }
    public boolean isEmPromocao() { return emPromocao; }
    public String getCodigoPromocional() { return codigoPromocional; }
}