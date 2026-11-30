package com.psoft.catalogo.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Composto do padrão Composite: representa um kit formado por produtos
 * individuais e/ou outros kits.
 *
 * <p>O preço é calculado recursivamente por meio do polimorfismo da
 * abstração {@link Produto}, sem verificar o tipo concreto dos componentes.</p>
 */
public class KitPromocional implements Produto {

    private final String nome;
    private final String descricao;
    private final List<Produto> componentes = new ArrayList<>();

    public KitPromocional(String nome, String descricao) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do kit deve ser informado.");
        }

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição do kit deve ser informada.");
        }

        this.nome = nome;
        this.descricao = descricao;
    }

    public void adicionar(Produto componente) {
        if (componente == null) {
            throw new IllegalArgumentException("O componente não pode ser nulo.");
        }

        if (componente == this) {
            throw new IllegalArgumentException("Um kit não pode conter a si mesmo.");
        }

        if (componente instanceof KitPromocional kit && kit.contem(this)) {
            throw new IllegalArgumentException(
                    "A composição informada criaria um ciclo entre os kits."
            );
        }

        componentes.add(componente);
    }

    public void remover(Produto componente) {
        if (componente == null) {
            throw new IllegalArgumentException("O componente não pode ser nulo.");
        }

        if (!componentes.remove(componente)) {
            throw new IllegalArgumentException(
                    "O componente informado não pertence a este kit."
            );
        }
    }

    public List<Produto> getComponentes() {
        return List.copyOf(componentes);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public BigDecimal calcularPreco() {
        BigDecimal total = BigDecimal.ZERO;

        for (Produto componente : componentes) {
            total = total.add(componente.calcularPreco());
        }

        return total;
    }

    private boolean contem(Produto produto) {
        for (Produto componente : componentes) {
            if (componente == produto) {
                return true;
            }

            if (componente instanceof KitPromocional kit && kit.contem(produto)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {
        return "KitPromocional{"
                + "nome='" + nome + '\''
                + ", descricao='" + descricao + '\''
                + ", componentes=" + componentes
                + '}';
    }
}
