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
import static org.junit.jupiter.api.Assertions.assertTrue;

class AgentesIntegrationTest {

    private static final String LINK =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveRegistrarAmbosOsAgentesNoMesmoMonitor() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        monitor.registrarObservador(logistica);
        monitor.registrarObservador(recomendacao);

        monitor.atualizarDisponibilidade(oferta, true);
        monitor.ativarPromocao(oferta, "PROMO10");

        assertEquals(1, logistica.getEventosRecebidos().size());
        assertEquals(
                1,
                recomendacao
                        .getRecomendadosPorCategoria()
                        .get("Eletrônicos")
                        .size()
        );
    }

    @Test
    void disponibilidadeDeveNotificarSomenteLogistica() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        monitor.registrarObservador(logistica);
        monitor.registrarObservador(recomendacao);

        monitor.atualizarDisponibilidade(oferta, true);

        assertEquals(1, logistica.getEventosRecebidos().size());
        assertTrue(recomendacao.getRecomendadosPorCategoria().isEmpty());
    }

    @Test
    void promocaoDeveNotificarSomenteRecomendacao() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        monitor.registrarObservador(logistica);
        monitor.registrarObservador(recomendacao);

        monitor.ativarPromocao(oferta, "PROMO10");

        assertTrue(logistica.getEventosRecebidos().isEmpty());
        assertEquals(
                1,
                recomendacao
                        .getRecomendadosPorCategoria()
                        .get("Eletrônicos")
                        .size()
        );
    }

    @Test
    void agentesNaoDevemInterferirNoEstadoUmDoOutro() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        monitor.registrarObservador(logistica);
        monitor.registrarObservador(recomendacao);

        monitor.atualizarDisponibilidade(oferta, true);
        monitor.ativarPromocao(oferta, "PROMO10");
        monitor.atualizarDisponibilidade(oferta, false);
        monitor.atualizarDisponibilidade(oferta, true);

        List<EventoProduto> eventosLogistica =
                logistica.getEventosRecebidos();

        assertEquals(2, eventosLogistica.size());
        assertTrue(eventosLogistica.stream().allMatch(
                evento -> evento.getTipo()
                        == TipoEventoProduto.PRODUTO_DISPONIVEL
        ));
        assertEquals(
                1,
                recomendacao
                        .getRecomendadosPorCategoria()
                        .get("Eletrônicos")
                        .size()
        );
    }

    private static Oferta criarOferta(Produto produto) {
        return new Oferta(
                produto,
                new Loja("Loja Exemplo"),
                new BigDecimal("3500.00"),
                LINK
        );
    }

    private static ProdutoMonitorado criarMonitor(
            Produto produto,
            Oferta oferta
    ) {
        ProdutoMonitorado monitor = new ProdutoMonitorado(produto);
        monitor.registrarOferta(oferta);
        return monitor;
    }
}
