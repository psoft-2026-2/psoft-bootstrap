import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String id;
    private String nome;
    private String url;
    private String loja;
    private double frete;
    private double preco;

    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;

    private final List<ObservableDisponibilidade> observadoresDisponibilidade = new ArrayList<>();
    private final List<ObservablePromocao> observadoresPromocao = new ArrayList<>();

    public Produto(String id, String nome, String url, String loja, double frete, double preco) {
        this.id = id;
        this.nome = nome;
        this.url = url;
        this.loja = loja;
        this.frete = frete;
        this.preco = preco;
    }

    public void addObservadorDisponibilidade(ObservableDisponibilidade observador) {
        observadoresDisponibilidade.add(observador);
    }

    public void removeObservadorDisponibilidade(ObservableDisponibilidade observador) {
        observadoresDisponibilidade.remove(observador);
    }

    public void addObservadorPromocao(ObservablePromocao observador) {
        observadoresPromocao.add(observador);
    }

    public void removeObservadorPromocao(ObservablePromocao observador) {
        observadoresPromocao.remove(observador);
    }

    public void notificaDispo() {
        for (ObservableDisponibilidade observador : observadoresDisponibilidade) {
            observador.notificaDisponivel(this);
        }
    }

    public void notificaPromo() {
        for (ObservablePromocao observador : observadoresPromocao) {
            observador.notificaPromocao(this);
        }
    }

    public void disponibilizar() {
        if (!disponivel) {
            disponivel = true;
            notificaDispo();
        }
    }

    public void promover(String codigoPromocional) {
        this.emPromocao = true;
        this.codigoPromocional = codigoPromocional;
        notificaPromo();
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getUrl() {
        return url;
    }

    public String getLoja() {
        return loja;
    }

    public double getFrete() {
        return frete;
    }

    public double getPreco() {
        return preco;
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
