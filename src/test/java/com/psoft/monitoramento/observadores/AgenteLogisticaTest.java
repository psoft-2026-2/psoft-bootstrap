package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AgenteLogisticaTest {

    private static final String LINK =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveReceberEventoDeDisponibilidade() {
        Oferta oferta = criarOferta();
        EventoProduto evento = criarEventoDisponibilidade(oferta);
        AgenteLogistica agente = new AgenteLogistica();

        agente.atualizar(evento);

        assertEquals(1, agente.getEventosRecebidos().size());
        assertSame(evento, agente.getEventosRecebidos().get(0));
    }

    @Test
    void deveIgnorarEventoDePromocao() {
        Oferta oferta = criarOferta();
        EventoProduto evento = criarEventoPromocao(oferta, "PROMO10");
        AgenteLogistica agente = new AgenteLogistica();

        agente.atualizar(evento);

        assertEquals(0, agente.getEventosRecebidos().size());
    }

    @Test
    void devePreservarDadosDaOfertaRecebida() {
        Oferta oferta = criarOferta();
        EventoProduto evento = criarEventoDisponibilidade(oferta);
        AgenteLogistica agente = new AgenteLogistica();

        agente.atualizar(evento);

        EventoProduto recebido = agente.getEventosRecebidos().get(0);

        assertEquals(TipoEventoProduto.PRODUTO_DISPONIVEL, recebido.getTipo());
        assertSame(oferta.getProduto(), recebido.getProduto());
        assertSame(oferta.getLoja(), recebido.getLoja());
        assertEquals(
                0,
                new BigDecimal("3500.00").compareTo(recebido.getPreco())
        );
        assertEquals(LINK, recebido.getLink());
        assertNull(recebido.getCodigoPromocional());
    }

    @Test
    void devePermitirConsultarEventosRecebidos() {
        Oferta primeiraOferta = criarOferta();
        Oferta segundaOferta = criarOferta();
        EventoProduto primeiro = criarEventoDisponibilidade(primeiraOferta);
        EventoProduto segundo = criarEventoDisponibilidade(segundaOferta);
        AgenteLogistica agente = new AgenteLogistica();

        agente.atualizar(primeiro);
        agente.atualizar(segundo);

        List<EventoProduto> recebidos = agente.getEventosRecebidos();

        assertEquals(2, recebidos.size());
        assertSame(primeiro, recebidos.get(0));
        assertSame(segundo, recebidos.get(1));
        assertThrows(
                UnsupportedOperationException.class,
                () -> recebidos.add(primeiro)
        );
    }

    @Test
    void naoDeveAlterarDadosOriginaisDoEvento() {
        Oferta oferta = criarOferta();
        EventoProduto evento = criarEventoDisponibilidade(oferta);
        AgenteLogistica agente = new AgenteLogistica();

        agente.atualizar(evento);

        oferta.atualizarPreco(new BigDecimal("1999.90"));
        oferta.atualizarDisponibilidade(true);

        EventoProduto recebido = agente.getEventosRecebidos().get(0);

        assertEquals(
                0,
                new BigDecimal("3500.00").compareTo(recebido.getPreco())
        );
        assertEquals(LINK, recebido.getLink());
        assertNull(recebido.getCodigoPromocional());
    }

    @Test
    void deveRejeitarEventoNulo() {
        AgenteLogistica agente = new AgenteLogistica();

        assertThrows(
                IllegalArgumentException.class,
                () -> agente.atualizar(null)
        );
    }

    @Test
    void naoDeveDuplicarEventoRecebido() {
        EventoProduto evento = criarEventoDisponibilidade(criarOferta());
        AgenteLogistica agente = new AgenteLogistica();

        agente.atualizar(evento);
        agente.atualizar(evento);

        assertEquals(1, agente.getEventosRecebidos().size());
    }

    private static Oferta criarOferta() {
        return new Oferta(
                new Produto("Notebook", "Eletrônicos"),
                new Loja("Loja Exemplo"),
                new BigDecimal("3500.00"),
                LINK
        );
    }

    private static EventoProduto criarEventoDisponibilidade(Oferta oferta) {
        return new EventoProduto(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                oferta,
                null
        );
    }

    private static EventoProduto criarEventoPromocao(
            Oferta oferta,
            String codigoPromocional
    ) {
        return new EventoProduto(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                oferta,
                codigoPromocional
        );
    }
}
