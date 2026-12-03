import java.util.ArrayList;
import java.util.List;

public class Produto {
    private String nome;
    private String categoria;
    private double preco;
    private String link;
    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;

    private List<ObservadorDisponibilidade> observadoresDisponibilidade;
    private List<ObservadorPromocao> observadoresPromocao;

    public Produto(String nome, String categoria, double preco, String link, boolean disponivel) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.link = link;
        this.disponivel = disponivel;
        this.emPromocao = false;
        this.codigoPromocional = "";
        this.observadoresDisponibilidade = new ArrayList<>();
        this.observadoresPromocao = new ArrayList<>();
    }

    public void adicionarObservadorDisponibilidade(ObservadorDisponibilidade observador) {
        if (observador != null && !observadoresDisponibilidade.contains(observador)) {
            observadoresDisponibilidade.add(observador);
        }
    }

    public void removerObservadorDisponibilidade(ObservadorDisponibilidade observador) {
        observadoresDisponibilidade.remove(observador);
    }

    public void adicionarObservadorPromocao(ObservadorPromocao observador) {
        if (observador != null && !observadoresPromocao.contains(observador)) {
            observadoresPromocao.add(observador);
        }
    }

    public void removerObservadorPromocao(ObservadorPromocao observador) {
        observadoresPromocao.remove(observador);
    }

    public void setDisponivel(boolean disponivel) {
        boolean ficouDisponivelAgora = !this.disponivel && disponivel;
        this.disponivel = disponivel;

        if (ficouDisponivelAgora) {
            notificarDisponibilidade();
        }
    }

    public void iniciarPromocao(double precoPromocional, String codigoPromocional) {
        this.preco = precoPromocional;
        this.codigoPromocional = codigoPromocional;
        this.emPromocao = true;
        notificarPromocao();
    }

    public void encerrarPromocao(double precoOriginal) {
        this.preco = precoOriginal;
        this.codigoPromocional = "";
        this.emPromocao = false;
    }

    private void notificarDisponibilidade() {
        for (ObservadorDisponibilidade observador : observadoresDisponibilidade) {
            observador.notificarDisponibilidade(this);
        }
    }

    private void notificarPromocao() {
        for (ObservadorPromocao observador : observadoresPromocao) {
            observador.notificarPromocao(this);
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPreco() {
        return preco;
    }

    public String getLink() {
        return link;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean isEmPromocao() {
        return emPromocao;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}