package com.psoft.catalogo.model;

import java.math.BigDecimal;

/**
 * Abstração comum a todos os itens do catálogo.
 *
 * <p>Um produto individual e um kit promocional são tratados de forma
 * uniforme pelos clientes, que não precisam conhecer a implementação
 * concreta para consultar nome, descrição ou preço.</p>
 */
public interface Produto {

    String getNome();

    String getDescricao();

    BigDecimal calcularPreco();
}
