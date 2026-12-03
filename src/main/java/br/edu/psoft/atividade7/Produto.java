package br.edu.psoft.atividade7;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public final class Produto {
    private final String id;
    private final String nome;
    private final Categoria categoria;
    private final List<Oferta> ofertas = new CopyOnWriteArrayList<>();
    private final Set<ObservadorDisponibilidade> observadoresDisponibilidade =
            new CopyOnWriteArraySet<>();
    private final Set<ObservadorPromocao> observadoresPromocao =
            new CopyOnWriteArraySet<>();

    public Produto(String id, String nome, Categoria categoria) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador do produto é obrigatório.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        this.id = id.trim();
        this.nome = nome.trim();
        this.categoria = Objects.requireNonNull(categoria, "A categoria é obrigatória.");
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public synchronized Oferta adicionarOferta(
            String idOferta, Loja loja, BigDecimal preco, String link) {
        for (Oferta oferta : ofertas) {
            if (oferta.getId().equalsIgnoreCase(idOferta)) {
                throw new IllegalArgumentException("Já existe uma oferta com o identificador " + idOferta + ".");
            }
        }
        Oferta oferta = new Oferta(idOferta, this, loja, preco, link);
        ofertas.add(oferta);
        return oferta;
    }

    public List<Oferta> getOfertas() {
        return Collections.unmodifiableList(new ArrayList<>(ofertas));
    }

    public void registrarObservadorDisponibilidade(ObservadorDisponibilidade observador) {
        observadoresDisponibilidade.add(
                Objects.requireNonNull(observador, "O observador de disponibilidade é obrigatório."));
    }

    public void removerObservadorDisponibilidade(ObservadorDisponibilidade observador) {
        observadoresDisponibilidade.remove(observador);
    }

    public void registrarObservadorPromocao(ObservadorPromocao observador) {
        observadoresPromocao.add(
                Objects.requireNonNull(observador, "O observador de promoção é obrigatório."));
    }

    public void removerObservadorPromocao(ObservadorPromocao observador) {
        observadoresPromocao.remove(observador);
    }

    public boolean temOfertaEmPromocao() {
        for (Oferta oferta : ofertas) {
            if (oferta.isEmPromocao()) {
                return true;
            }
        }
        return false;
    }

    void notificarDisponibilidade(Oferta oferta) {
        for (ObservadorDisponibilidade observador : observadoresDisponibilidade) {
            observador.produtoDisponivel(this, oferta);
        }
    }

    void notificarIndisponibilidade(Oferta oferta) {
        for (ObservadorDisponibilidade observador : observadoresDisponibilidade) {
            observador.produtoIndisponivel(this, oferta);
        }
    }

    void notificarEntradaEmPromocao(Oferta oferta) {
        for (ObservadorPromocao observador : observadoresPromocao) {
            observador.produtoEntrouEmPromocao(this, oferta);
        }
    }

    void notificarSaidaDePromocao(Oferta oferta) {
        for (ObservadorPromocao observador : observadoresPromocao) {
            observador.produtoSaiuDaPromocao(this, oferta);
        }
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Produto)) {
            return false;
        }
        Produto outro = (Produto) objeto;
        return id.equalsIgnoreCase(outro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id.toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return nome + " [" + categoria + "]";
    }
}
