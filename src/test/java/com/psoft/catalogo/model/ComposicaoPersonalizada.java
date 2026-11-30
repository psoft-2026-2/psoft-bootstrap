package com.psoft.catalogo.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Composição de apoio aos testes. Implementa o mesmo contrato de
 * {@link ProdutoComposto} que {@link KitPromocional}, sem depender da
 * classe concreta do kit.
 */
public class ComposicaoPersonalizada implements ProdutoComposto {

    private final String nome;
    private final String descricao;
    private final List<Produto> componentes = new ArrayList<>();

    public ComposicaoPersonalizada(String nome, String descricao) {
        this(nome, descricao, List.of());
    }

    public ComposicaoPersonalizada(
            String nome,
            String descricao,
            List<Produto> componentesIniciais
    ) {
        this.nome = nome;
        this.descricao = descricao;

        for (Produto componente : componentesIniciais) {
            adicionar(componente);
        }
    }

    @Override
    public void adicionar(Produto componente) {
        validarAdicao(componente);
        componentes.add(componente);
    }

    @Override
    public void remover(Produto componente) {
        if (componente == null) {
            throw new IllegalArgumentException("O componente não pode ser nulo.");
        }

        if (!componentes.remove(componente)) {
            throw new IllegalArgumentException(
                    "O componente informado não pertence a esta composição."
            );
        }
    }

    @Override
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
}
