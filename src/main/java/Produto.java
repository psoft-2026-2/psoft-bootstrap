
import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String nome;
    private double preco;
    private double frete;
    private boolean disponivel;
    private String link;
    private String codigoPromocional;

    private List<ProdutoObserver> observadores;

    public Produto(String nome, double preco,
                   double frete, String link) {

        this.nome = nome;
        this.preco = preco;
        this.frete = frete;
        this.link = link;
        this.disponivel = false;

        this.observadores = new ArrayList<>();
    }

    public void adicionarObservador(ProdutoObserver observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void removerObservador(ProdutoObserver observador) {
        observadores.remove(observador);
    }

    private void notificarObservadores(ProdutoEvento evento) {

        for (ProdutoObserver observador : observadores) {
            observador.atualizar(evento);
        }
    }

    public void alterarDisponibilidade(boolean disponivel) {

        if (this.disponivel == disponivel) {
            return;
        }

        this.disponivel = disponivel;

        if (disponivel) {

            ProdutoEvento evento = new ProdutoEvento(
                this,
                TipoEvento.DISPONIVEL,
                link,
                null
            );

            notificarObservadores(evento);
        }
    }

    public void ativarPromocao(String codigoPromocional) {

        this.codigoPromocional = codigoPromocional;

        ProdutoEvento evento = new ProdutoEvento(
            this,
            TipoEvento.PROMOCAO,
            link,
            codigoPromocional
        );

        notificarObservadores(evento);
    }

    public String getNome() {
        return nome;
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

    public String getLink() {
        return link;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}
