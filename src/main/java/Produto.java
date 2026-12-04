import java.util.ArrayList;
import java.util.List;

public class Produto {

    private String name;
    private String link;
    private String codigoPromo;
    private boolean disponivel;
    private boolean emPromocao;
    private List<ObserverDisp> obsDiponiveis;
    private List<ObserverPromo> obsPromocoes;

    public Produto(String name) {
        this.name = name;
        this.obsDiponiveis = new ArrayList<>();
        this.obsPromocoes = new ArrayList<>();
    }

    public void adicionarDisp(ObserverDisp o) {
        if (!obsDiponiveis.contains(o)) {
            obsDiponiveis.add(o);
        }
    }

    public void removerDisp(ObserverDisp o) {
        obsDiponiveis.remove(o);
    }

    public void adicionarPromo(ObserverPromo o) {
        if (!obsPromocoes.contains(o)) {
            obsPromocoes.add(o);
        }
    }

    public void removerPromo(ObserverPromo o) {
        obsPromocoes.remove(o);
    }

    private void notificarDisp() {
        for (ObserverDisp obs : new ArrayList<>(this.obsDiponiveis)) {
            obs.onDisponivel(this);
        }
    }

    private void notificarPromo() {
        for (ObserverPromo obs : new ArrayList<>(this.obsPromocoes)) {
            obs.onPromocao(this);
        }
    }

    public void tornarDisponivel(String link) {
        if (!this.disponivel) {
            this.disponivel = true;
            this.link = link;
            notificarDisp();
        }
    }

    public void ativarPromocao(String link, String codigoPromo) {
        if (!this.emPromocao) {
            this.emPromocao = true;
            this.link = link;
            this.codigoPromo = codigoPromo;
            notificarPromo();
        }
    }

    public String getName() {
        return this.name;
    }

    public String getLink() {
        return this.link;
    }

    public String getCodigoPromo() {
        return this.codigoPromo;
    }

}