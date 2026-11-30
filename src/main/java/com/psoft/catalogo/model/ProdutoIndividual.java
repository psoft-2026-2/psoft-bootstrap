package com.psoft.catalogo.model;

import java.math.BigDecimal;

/**
 * Folha do padrão Composite: representa um produto individual do catálogo.
 */
public final class ProdutoIndividual implements Produto {

    private final String nome;
    private final String descricao;
    private final BigDecimal preco;

    public ProdutoIndividual(String nome, String descricao, BigDecimal preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto deve ser informado.");
        }

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição do produto deve ser informada.");
        }

        if (preco == null) {
            throw new IllegalArgumentException("O preço do produto deve ser informado.");
        }

        if (preco.signum() < 0) {
            throw new IllegalArgumentException("O preço do produto não pode ser negativo.");
        }

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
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
        return preco;
    }

    @Override
    public String toString() {
        return "ProdutoIndividual{"
                + "nome='" + nome + '\''
                + ", descricao='" + descricao + '\''
                + ", preco=" + preco.toPlainString()
                + '}';
    }
}
