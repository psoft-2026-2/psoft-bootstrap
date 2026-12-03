package atividade7;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Produto {

    private String nome;
    private String link;
    private boolean disponivel;
    private String codigoPromocional;

    private final Map<TipoEvento, List<ProdutoObserver>> observadores = new EnumMap<>(TipoEvento.class);

    public Produto(String nome, String link) {
        this.nome = nome;
        this.link = link;
        this.disponivel = false;
        this.codigoPromocional = null;
        for (TipoEvento tipo : TipoEvento.values()) {
            observadores.put(tipo, new ArrayList<>());
        }
    }

    public void registrar(ProdutoObserver obs, TipoEvento tipo) {
        List<ProdutoObserver> lista = observadores.get(tipo);
        if (!lista.contains(obs)) {
            lista.add(obs);
        }
    }

    public void remover(ProdutoObserver obs, TipoEvento tipo) {
        observadores.get(tipo).remove(obs);
    }

    public void marcarDisponivel() {
        if (disponivel) {
            return;
        }
        disponivel = true;
        notificar(new ProdutoEvent(this, TipoEvento.DISPONIVEL, null));
    }

    public void iniciarPromocao(String codigo) {
        codigoPromocional = codigo;
        notificar(new ProdutoEvent(this, TipoEvento.PROMOCAO, codigo));
    }

    private void notificar(ProdutoEvent evento) {
        for (ProdutoObserver obs : new ArrayList<>(observadores.get(evento.getTipo()))) {
            obs.atualizar(evento);
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    @Override
    public String toString() {
        return nome;
    }
}
