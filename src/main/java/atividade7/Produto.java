package atividade7;

import java.util.ArrayList;
import java.util.List;

public class Produto {
    private final String nome;
    private final String categoria;
    private final String linkLoja;
    private boolean disponivel;
    private boolean emPromocao;
    private String codigoPromocional;

    private final List<DisponibilidadeObserver> observersDisponibilidade = new ArrayList<>();
    private final List<PromocaoObserver> observersPromocao = new ArrayList<>();

    public Produto(String nome, String categoria, String linkLoja) {
        this.nome = nome;
        this.categoria = categoria;
        this.linkLoja = linkLoja;
    }

    public void adicionarObserverDisponibilidade(DisponibilidadeObserver o) {
        observersDisponibilidade.add(o);
    }

    public void removerObserverDisponibilidade(DisponibilidadeObserver o) {
        observersDisponibilidade.remove(o);
    }

    public void adicionarObserverPromocao(PromocaoObserver o) {
        observersPromocao.add(o);
    }

    public void removerObserverPromocao(PromocaoObserver o) {
        observersPromocao.remove(o);
    }

    public void setDisponivel(boolean novoValor) {
        boolean passouAFicarDisponivel = !this.disponivel && novoValor;
        this.disponivel = novoValor;
        if (passouAFicarDisponivel) {
            notificarDisponibilidade();
        }
    }

    public void entrarEmPromocao(String codigoPromocional) {
        if (this.emPromocao) {
            return;
        }
        this.emPromocao = true;
        this.codigoPromocional = codigoPromocional;
        notificarPromocao();
    }

    public void sairDePromocao() {
        this.emPromocao = false;
        this.codigoPromocional = null;
    }

    private void notificarDisponibilidade() {
        for (DisponibilidadeObserver o : new ArrayList<>(observersDisponibilidade)) {
            o.aoFicarDisponivel(this);
        }
    }

    private void notificarPromocao() {
        for (PromocaoObserver o : new ArrayList<>(observersPromocao)) {
            o.aoEntrarEmPromocao(this);
        }
    }

    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public String getLinkLoja() { return linkLoja; }
    public boolean isDisponivel() { return disponivel; }
    public boolean isEmPromocao() { return emPromocao; }
    public String getCodigoPromocional() { return codigoPromocional; }
}
