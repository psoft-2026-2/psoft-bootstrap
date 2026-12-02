package com.psoft.monitoramento.evento;

import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EventoProdutoTest {

    private static final String LINK =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveCriarEventoDeDisponibilidade() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja loja = new Loja("Loja Exemplo");
        Oferta oferta = new Oferta(
                produto,
                loja,
                new BigDecimal("3500.00"),
                LINK
        );

        EventoProduto evento = new EventoProduto(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                oferta,
                null
        );

        assertEquals(TipoEventoProduto.PRODUTO_DISPONIVEL, evento.getTipo());
        assertSame(produto, evento.getProduto());
        assertSame(loja, evento.getLoja());
        assertEquals(
                0,
                new BigDecimal("3500.00").compareTo(evento.getPreco())
        );
        assertEquals(LINK, evento.getLink());
        assertNull(evento.getCodigoPromocional());
    }

    @Test
    void deveCriarEventoDePromocao() {
        Oferta oferta = criarOferta();

        EventoProduto evento = new EventoProduto(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                oferta,
                "PROMO10"
        );

        assertEquals(TipoEventoProduto.PRODUTO_EM_PROMOCAO, evento.getTipo());
        assertEquals("PROMO10", evento.getCodigoPromocional());
    }

    @Test
    void deveRejeitarTipoNulo() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EventoProduto(null, criarOferta(), null)
        );
    }

    @Test
    void deveRejeitarOfertaNula() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EventoProduto(
                        TipoEventoProduto.PRODUTO_DISPONIVEL,
                        null,
                        null
                )
        );
    }

    @Test
    void deveExigirCodigoEmEventoDePromocao() {
        Oferta oferta = criarOferta();

        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new EventoProduto(
                                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                                oferta,
                                null
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new EventoProduto(
                                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                                oferta,
                                "   "
                        )
                )
        );
    }

    @Test
    void deveRejeitarCodigoEmEventoDeDisponibilidade() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new EventoProduto(
                        TipoEventoProduto.PRODUTO_DISPONIVEL,
                        criarOferta(),
                        "PROMO10"
                )
        );
    }

    @Test
    void devePreservarDadosDoMomentoDaCriacao() {
        Oferta oferta = criarOferta();

        EventoProduto evento = new EventoProduto(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                oferta,
                "PROMO10"
        );

        oferta.atualizarPreco(new BigDecimal("1999.90"));
        oferta.ativarPromocao("PROMO20");
        oferta.atualizarDisponibilidade(true);

        assertEquals(
                0,
                new BigDecimal("3500.00").compareTo(evento.getPreco())
        );
        assertEquals(LINK, evento.getLink());
        assertEquals("PROMO10", evento.getCodigoPromocional());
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
