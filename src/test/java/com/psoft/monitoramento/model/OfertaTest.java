package com.psoft.monitoramento.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OfertaTest {

    private static final String LINK_VALIDO =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveCriarOfertaValida() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja loja = new Loja("Loja Exemplo");

        Oferta oferta = new Oferta(
                produto,
                loja,
                new BigDecimal("3500.00"),
                LINK_VALIDO
        );

        assertSame(produto, oferta.getProduto());
        assertSame(loja, oferta.getLoja());
        assertEquals(
                0,
                new BigDecimal("3500.00")
                        .compareTo(oferta.getPrecoAtual())
        );
        assertEquals(LINK_VALIDO, oferta.getLink());
        assertFalse(oferta.estaDisponivel());
        assertFalse(oferta.estaEmPromocao());
        assertNull(oferta.getCodigoPromocional());
    }

    @Test
    void deveRejeitarPrecoInvalido() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja loja = new Loja("Loja Exemplo");

        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Oferta(produto, loja, null, LINK_VALIDO)
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Oferta(
                                produto,
                                loja,
                                BigDecimal.ZERO,
                                LINK_VALIDO
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Oferta(
                                produto,
                                loja,
                                new BigDecimal("-1.00"),
                                LINK_VALIDO
                        )
                )
        );
    }

    @Test
    void deveRejeitarProdutoOuLojaNulos() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja loja = new Loja("Loja Exemplo");

        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Oferta(
                                null,
                                loja,
                                new BigDecimal("3500.00"),
                                LINK_VALIDO
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Oferta(
                                produto,
                                null,
                                new BigDecimal("3500.00"),
                                LINK_VALIDO
                        )
                )
        );
    }

    @Test
    void deveRejeitarLinkInvalido() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja loja = new Loja("Loja Exemplo");

        List<String> linksInvalidos = List.of(
                "",
                "   ",
                "sem-esquema",
                "ftp://loja.exemplo.com/produtos/notebook",
                "https://",
                "https://exemplo inválido.com/produto"
        );

        for (String link : linksInvalidos) {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new Oferta(
                            produto,
                            loja,
                            new BigDecimal("3500.00"),
                            link
                    ),
                    "Link deveria ser rejeitado: " + link
            );
        }
    }

    @Test
    void deveAtualizarPreco() {
        Oferta oferta = criarOfertaValida();

        oferta.atualizarPreco(new BigDecimal("2999.90"));

        assertEquals(
                0,
                new BigDecimal("2999.90")
                        .compareTo(oferta.getPrecoAtual())
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> oferta.atualizarPreco(new BigDecimal("-0.01"))
        );
        assertEquals(
                0,
                new BigDecimal("2999.90")
                        .compareTo(oferta.getPrecoAtual())
        );
    }

    @Test
    void deveAtualizarDisponibilidade() {
        Oferta oferta = criarOfertaValida();

        assertFalse(oferta.estaDisponivel());

        oferta.atualizarDisponibilidade(true);
        assertTrue(oferta.estaDisponivel());

        oferta.atualizarDisponibilidade(false);
        assertFalse(oferta.estaDisponivel());
    }

    @Test
    void deveValidarCodigoPromocional() {
        Oferta oferta = criarOfertaValida();

        assertThrows(
                IllegalArgumentException.class,
                () -> oferta.ativarPromocao(null)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> oferta.ativarPromocao("   ")
        );
        assertFalse(oferta.estaEmPromocao());
        assertNull(oferta.getCodigoPromocional());

        oferta.ativarPromocao("PROMO10");

        assertTrue(oferta.estaEmPromocao());
        assertEquals("PROMO10", oferta.getCodigoPromocional());

        oferta.encerrarPromocao();

        assertFalse(oferta.estaEmPromocao());
        assertNull(oferta.getCodigoPromocional());
    }

    private static Oferta criarOfertaValida() {
        return new Oferta(
                new Produto("Notebook", "Eletrônicos"),
                new Loja("Loja Exemplo"),
                new BigDecimal("3500.00"),
                LINK_VALIDO
        );
    }
}
