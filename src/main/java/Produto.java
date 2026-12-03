import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String nome;
    private String link;
    private String categoria;
    private boolean disponivel;
    private String codigoPromocional;
    private boolean promocao;

    private final List<ObservadorDisponibilidade> obsDisponibilidade = new ArrayList<>();
    private final List<ObservadorPromocao> obsPromocao = new ArrayList<>();

    public Produto(String nome, String link, String categoria) {
        this.nome = nome;
        this.link = link;
        this.categoria = categoria;
        this.disponivel = false;
        this.promocao = false;
    }

    public void adicionarDisponibilidade(ObservadorDisponibilidade o) {
        obsDisponibilidade.add(o);
    }

    public void removerDisponibilidade(ObservadorDisponibilidade o) {
        obsDisponibilidade.remove(o);
    }

    public void adicionarPromocao(ObservadorPromocao o) {
        obsPromocao.add(o);
    }

    public void removerPromocao(ObservadorPromocao o) {
        obsPromocao.remove(o);
    }

    public void setDisponivel(boolean d) {
        boolean mudou = this.disponivel != d;
        this.disponivel = d;
        if (mudou && d) {
            notificarDisponibilidade();
        }
    }

    public void setPromocao(String codigo) {
        if (!this.promocao || !codigo.equals(this.codigoPromocional)) {
            this.promocao = true;
            this.codigoPromocional = codigo;
            notificarPromocao();
        }
    }

    public String getNome() {
        return nome;
    }

    public String getLink() {
        return link;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public boolean isPromocao() {
        return promocao;
    }

    private void notificarDisponibilidade() {
        for (ObservadorDisponibilidade o : obsDisponibilidade) {
            o.aoFicarDisponivel(this);
        }
    }

    private void notificarPromocao() {
        for (ObservadorPromocao o : obsPromocao) {
            o.aoEntrarEmPromocao(this);
        }
    }
}
