package com.psoft.catalogo.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProdutoIndividualTest {

    @Test
    void deveCriarProdutoComSeusAtributos() {
        ProdutoIndividual produto = new ProdutoIndividual(
                "Livro",
                "Livro didático",
                new BigDecimal("50.00")
        );

        assertEquals("Livro", produto.getNome());
        assertEquals("Livro didático", produto.getDescricao());
        assertEquals(0, new BigDecimal("50.00").compareTo(produto.calcularPreco()));
    }

    @Test
    void deveRetornarOProprioPrecoSemDependerDeOutrosProdutos() {
        ProdutoIndividual produto = new ProdutoIndividual(
                "Computador",
                "Computador pessoal",
                new BigDecimal("2000.00")
        );

        assertEquals(0, new BigDecimal("2000.00").compareTo(produto.calcularPreco()));
        assertEquals(0, produto.calcularPreco().compareTo(produto.calcularPreco()));
    }

    @Test
    void deveRejeitarAtributosObrigatoriosInvalidos() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProdutoIndividual(null, "Descrição", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class,
                () -> new ProdutoIndividual(" ", "Descrição", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class,
                () -> new ProdutoIndividual("Produto", null, BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class,
                () -> new ProdutoIndividual("Produto", " ", BigDecimal.TEN));
        assertThrows(IllegalArgumentException.class,
                () -> new ProdutoIndividual("Produto", "Descrição", null));
    }

    @Test
    void deveRejeitarPrecoNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new ProdutoIndividual(
                        "Produto",
                        "Descrição",
                        new BigDecimal("-0.01")
                ));
    }
}
