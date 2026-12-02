package com.psoft.monitoramento.model;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NotificacaoTest {

    private static final String LINK =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveConstruirNotificacaoDeDisponibilidade() {
        Oferta oferta = criarOferta();
        EventoProduto evento = new EventoProduto(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                oferta,
                null
        );

        Notificacao notificacao = Notificacao.de(evento);

        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                notificacao.getTipo()
        );
        assertEquals("Notebook", notificacao.getNomeProduto());
        assertEquals("Eletrônicos", notificacao.getCategoria());
        assertEquals("Loja Exemplo", notificacao.getNomeLoja());
        assertEquals(
                0,
                new BigDecimal("3500.00")
                        .compareTo(notificacao.getPreco())
        );
        assertEquals(LINK, notificacao.getLink());
        assertNull(notificacao.getCodigoPromocional());
    }

    @Test
    void deveConstruirNotificacaoDePromocaoComCodigo() {
        Oferta oferta = criarOferta();
        oferta.ativarPromocao("PROMO10");
        EventoProduto evento = new EventoProduto(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                oferta,
                "PROMO10"
        );

        Notificacao notificacao = Notificacao.de(evento);

        assertEquals(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                notificacao.getTipo()
        );
        assertEquals("PROMO10", notificacao.getCodigoPromocional());
        assertEquals(LINK, notificacao.getLink());
    }

    @Test
    void deveRejeitarDadosObrigatoriosInvalidos() {
        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                null,
                                "Notebook",
                                "Eletrônicos",
                                "Loja Exemplo",
                                new BigDecimal("100.00"),
                                LINK,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_DISPONIVEL,
                                " ",
                                "Eletrônicos",
                                "Loja Exemplo",
                                new BigDecimal("100.00"),
                                LINK,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_DISPONIVEL,
                                "Notebook",
                                null,
                                "Loja Exemplo",
                                new BigDecimal("100.00"),
                                LINK,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_DISPONIVEL,
                                "Notebook",
                                "Eletrônicos",
                                "",
                                new BigDecimal("100.00"),
                                LINK,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_DISPONIVEL,
                                "Notebook",
                                "Eletrônicos",
                                "Loja Exemplo",
                                null,
                                LINK,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_DISPONIVEL,
                                "Notebook",
                                "Eletrônicos",
                                "Loja Exemplo",
                                BigDecimal.ZERO,
                                LINK,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_DISPONIVEL,
                                "Notebook",
                                "Eletrônicos",
                                "Loja Exemplo",
                                new BigDecimal("-1.00"),
                                LINK,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_DISPONIVEL,
                                "Notebook",
                                "Eletrônicos",
                                "Loja Exemplo",
                                new BigDecimal("100.00"),
                                " ",
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                                "Notebook",
                                "Eletrônicos",
                                "Loja Exemplo",
                                new BigDecimal("100.00"),
                                LINK,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new Notificacao(
                                TipoEventoProduto.PRODUTO_DISPONIVEL,
                                "Notebook",
                                "Eletrônicos",
                                "Loja Exemplo",
                                new BigDecimal("100.00"),
                                LINK,
                                "PROMO10"
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> Notificacao.de(null)
                )
        );
    }

    @Test
    void devePreservarDadosOriginaisDoEvento() {
        Oferta oferta = criarOferta();
        oferta.ativarPromocao("PROMO10");
        EventoProduto evento = new EventoProduto(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                oferta,
                "PROMO10"
        );

        Notificacao notificacao = Notificacao.de(evento);

        oferta.atualizarPreco(new BigDecimal("1999.90"));
        oferta.ativarPromocao("PROMO20");
        oferta.atualizarDisponibilidade(true);

        assertEquals(
                0,
                new BigDecimal("3500.00")
                        .compareTo(notificacao.getPreco())
        );
        assertEquals(LINK, notificacao.getLink());
        assertEquals("PROMO10", notificacao.getCodigoPromocional());
    }

    private static Oferta criarOferta() {
        return new Oferta(
                new Produto("Notebook", "Eletrônicos"),
                new Loja("Loja Exemplo"),
                new BigDecimal("3500.00"),
                LINK
        );
    }
}
