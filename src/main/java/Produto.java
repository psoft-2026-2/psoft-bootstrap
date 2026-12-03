import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Produto {
    private List<Observadores> observadores;
    private String link;
    private String id;
    private String codigoPromo;

    public Produto(String id) {
        this.id = id;
        this.observadores = new ArrayList<>();
    }

    public void addObserver(Observadores observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void removeObserver(Observadores observador) {
        observadores.remove(observador);
    }

    public String getLink() {
        return link;
    }

    public String getId() {
        return id;
    }

    public String getCodigoPromo() {
        return codigoPromo;
    }

    public void setLink(String link) {
        if (link != null && !link.equals(this.link)) {
            this.link = link;
            notificarLink();
        }
    }

    public void setCodigoPromo(String codigoPromo) {
        if (codigoPromo != null && !codigoPromo.equals(this.codigoPromo)) {
            this.codigoPromo = codigoPromo;
            notificarCodigoPromo();
        }
    }

    private Alteracao criarAlteracao() {
        return new Alteracao(LocalDateTime.now(), id, link, codigoPromo);
    }

    private void notificarLink() {
        Alteracao alteracao = criarAlteracao();

        for (Observadores observador : new ArrayList<>(observadores)) {
            observador.produtoAlertaLink(alteracao);
        }
    }

    private void notificarCodigoPromo() {
        Alteracao alteracao = criarAlteracao();

        for (Observadores observador : new ArrayList<>(observadores)) {
            observador.produtoAlertaCodigoPromo(alteracao);
        }
    }
}
