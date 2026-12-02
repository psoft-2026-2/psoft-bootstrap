package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.model.Loja;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OpcaoEntregaTest {

    private static final String REGIAO = "Sudeste";
    private static final String TRANSPORTADORA = "Transportadora Exemplo";

    @Test
    void deveCriarOpcaoComDadosValidos() {
        Loja loja = new Loja("Loja A");
        BigDecimal frete = new BigDecimal("19.90");

        OpcaoEntrega opcao = new OpcaoEntrega(
                loja,
                REGIAO,
                TRANSPORTADORA,
                frete
        );

        assertSame(loja, opcao.getLoja());
        assertEquals(REGIAO, opcao.getRegiao());
        assertEquals(TRANSPORTADORA, opcao.getTransportadora());
        assertSame(frete, opcao.getFrete());
    }

    @Test
    void deveRejeitarLojaNula() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new OpcaoEntrega(
                        null,
                        REGIAO,
                        TRANSPORTADORA,
                        new BigDecimal("19.90")
                )
        );
    }

    @Test
    void deveRejeitarRegiaoNulaOuVazia() {
        Loja loja = new Loja("Loja A");

        assertThrows(
                IllegalArgumentException.class,
                () -> new OpcaoEntrega(
                        loja,
                        null,
                        TRANSPORTADORA,
                        new BigDecimal("19.90")
                )
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new OpcaoEntrega(
                        loja,
                        "   ",
                        TRANSPORTADORA,
                        new BigDecimal("19.90")
                )
        );
    }

    @Test
    void deveRejeitarTransportadoraNulaOuVazia() {
        Loja loja = new Loja("Loja A");

        assertThrows(
                IllegalArgumentException.class,
                () -> new OpcaoEntrega(
                        loja,
                        REGIAO,
                        null,
                        new BigDecimal("19.90")
                )
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new OpcaoEntrega(
                        loja,
                        REGIAO,
                        "   ",
                        new BigDecimal("19.90")
                )
        );
    }

    @Test
    void deveRejeitarFreteNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new OpcaoEntrega(
                        new Loja("Loja A"),
                        REGIAO,
                        TRANSPORTADORA,
                        null
                )
        );
    }

    @Test
    void deveRejeitarFreteNegativo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new OpcaoEntrega(
                        new Loja("Loja A"),
                        REGIAO,
                        TRANSPORTADORA,
                        new BigDecimal("-0.01")
                )
        );
    }

    @Test
    void deveAceitarFreteZero() {
        BigDecimal frete = BigDecimal.ZERO;

        OpcaoEntrega opcao = new OpcaoEntrega(
                new Loja("Loja A"),
                REGIAO,
                TRANSPORTADORA,
                frete
        );

        assertEquals(0, BigDecimal.ZERO.compareTo(opcao.getFrete()));
    }
}
