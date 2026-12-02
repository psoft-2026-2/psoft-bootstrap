package com.psoft.monitoramento.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProdutoTest {

    @Test
    void deveCriarProdutoValido() {
        Produto produto = new Produto("Notebook", "Eletrônicos");

        assertEquals("Notebook", produto.getNome());
        assertEquals("Eletrônicos", produto.getCategoria());
    }

    @Test
    void deveRejeitarProdutoComNomeInvalido() {
        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Produto(null, "Eletrônicos")
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Produto("", "Eletrônicos")
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Produto("   ", "Eletrônicos")
                )
        );
    }

    @Test
    void deveRejeitarProdutoComCategoriaInvalida() {
        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Produto("Notebook", null)
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Produto("Notebook", "")
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Produto("Notebook", "   ")
                )
        );
    }
}
