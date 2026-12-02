package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import com.psoft.monitoramento.observer.ObservadorProduto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProdutoMonitoradoTest {

    private static final String LINK =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveRegistrarObservadorENotificar() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();

        monitor.registrarObservador(observador);
        monitor.atualizarDisponibilidade(oferta, true);

        assertEquals(1, observador.quantidadeEventos());
    }

    @Test
    void deveRejeitarObservadorNulo() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);

        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.registrarObservador(null)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.removerObservador(null)
        );
    }

    @Test
    void deveImpedirRegistroDuplicado() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();

        monitor.registrarObservador(observador);

        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.registrarObservador(observador)
        );

        monitor.atualizarDisponibilidade(oferta, true);
        assertEquals(1, observador.quantidadeEventos());
    }

    @Test
    void deveRemoverObservador() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();

        monitor.registrarObservador(observador);
        monitor.removerObservador(observador);
        monitor.removerObservador(observador);

        monitor.atualizarDisponibilidade(oferta, true);

        assertEquals(0, observador.quantidadeEventos());
    }

    @Test
    void observadorRemovidoNaoDeveReceberEventos() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador mantido = new ObservadorRegistrador();
        ObservadorRegistrador removido = new ObservadorRegistrador();

        monitor.registrarObservador(mantido);
        monitor.registrarObservador(removido);
        monitor.removerObservador(removido);

        monitor.atualizarDisponibilidade(oferta, true);

        assertEquals(1, mantido.quantidadeEventos());
        assertEquals(0, removido.quantidadeEventos());
    }

    @Test
    void deveEmitirEventoAoFicarDisponivel() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();
        monitor.registrarObservador(observador);

        assertFalse(oferta.estaDisponivel());

        monitor.atualizarDisponibilidade(oferta, true);

        assertTrue(oferta.estaDisponivel());
        assertEquals(1, observador.quantidadeEventos());

        EventoProduto evento = observador.ultimoEvento();
        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                evento.getTipo()
        );
        assertSame(produto, evento.getProduto());
        assertSame(oferta.getLoja(), evento.getLoja());
        assertEquals(
                0,
                new BigDecimal("3500.00").compareTo(evento.getPreco())
        );
        assertEquals(LINK, evento.getLink());
        assertNull(evento.getCodigoPromocional());
    }

    @Test
    void naoDeveEmitirEventoParaDisponibilidadeRepetida() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();
        monitor.registrarObservador(observador);

        monitor.atualizarDisponibilidade(oferta, true);
        monitor.atualizarDisponibilidade(oferta, true);

        assertEquals(1, observador.quantidadeEventos());
    }

    @Test
    void naoDeveEmitirEventoAoFicarIndisponivel() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();
        monitor.registrarObservador(observador);

        monitor.atualizarDisponibilidade(oferta, true);
        monitor.atualizarDisponibilidade(oferta, false);

        assertFalse(oferta.estaDisponivel());
        assertEquals(1, observador.quantidadeEventos());
    }

    @Test
    void deveEmitirEventoAoEntrarEmPromocao() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();
        monitor.registrarObservador(observador);

        monitor.ativarPromocao(oferta, "PROMO10");

        assertTrue(oferta.estaEmPromocao());
        assertEquals(1, observador.quantidadeEventos());
        assertEquals(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                observador.ultimoEvento().getTipo()
        );
    }

    @Test
    void eventoDePromocaoDeveConterCodigoPromocional() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();
        monitor.registrarObservador(observador);

        monitor.ativarPromocao(oferta, "PROMO10");

        assertEquals(
                "PROMO10",
                observador.ultimoEvento().getCodigoPromocional()
        );
    }

    @Test
    void naoDeveEmitirEventoAoAlterarCodigoDePromocaoAtiva() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();
        monitor.registrarObservador(observador);

        monitor.ativarPromocao(oferta, "PROMO10");
        monitor.ativarPromocao(oferta, "PROMO20");

        assertEquals(1, observador.quantidadeEventos());
        assertEquals("PROMO20", oferta.getCodigoPromocional());
        assertEquals(
                "PROMO10",
                observador.ultimoEvento().getCodigoPromocional()
        );
    }

    @Test
    void deveEncerrarPromocaoSemEmitirEvento() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();
        monitor.registrarObservador(observador);

        monitor.ativarPromocao(oferta, "PROMO10");
        monitor.encerrarPromocao(oferta);

        assertFalse(oferta.estaEmPromocao());
        assertNull(oferta.getCodigoPromocional());
        assertEquals(1, observador.quantidadeEventos());
    }

    @Test
    void deveRejeitarOfertaDeOutroProduto() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        ProdutoMonitorado monitor = new ProdutoMonitorado(produto);
        Produto outroProduto = new Produto("Cadeira", "Móveis");
        Oferta outraOferta = criarOferta(outroProduto);

        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.registrarOferta(outraOferta)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.atualizarDisponibilidade(outraOferta, true)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.ativarPromocao(outraOferta, "PROMO10")
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.encerrarPromocao(outraOferta)
        );
    }

    @Test
    void deveRejeitarOfertaNaoAssociadaAoMonitor() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        ProdutoMonitorado monitor = new ProdutoMonitorado(produto);
        Oferta oferta = criarOferta(produto);

        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.atualizarDisponibilidade(oferta, true)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.ativarPromocao(oferta, "PROMO10")
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> monitor.encerrarPromocao(oferta)
        );
    }

    @Test
    void deveRejeitarOfertaNula() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        ProdutoMonitorado monitor = new ProdutoMonitorado(produto);

        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> new ProdutoMonitorado(null)
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> monitor.registrarOferta(null)
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> monitor.atualizarDisponibilidade(null, true)
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> monitor.ativarPromocao(null, "PROMO10")
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> monitor.encerrarPromocao(null)
                )
        );
    }

    @Test
    void devePreservarDadosDoEventoAposAlteracaoDaOferta() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador observador = new ObservadorRegistrador();
        monitor.registrarObservador(observador);

        monitor.atualizarDisponibilidade(oferta, true);
        EventoProduto evento = observador.ultimoEvento();

        oferta.atualizarPreco(new BigDecimal("1999.90"));
        monitor.ativarPromocao(oferta, "PROMO10");

        assertEquals(
                0,
                new BigDecimal("3500.00").compareTo(evento.getPreco())
        );
        assertEquals(LINK, evento.getLink());
        assertNull(evento.getCodigoPromocional());
    }

    @Test
    void diferentesObservadoresDevemReceberOMesmoEvento() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador primeiro = new ObservadorRegistrador();
        ObservadorRegistrador segundo = new ObservadorRegistrador();

        monitor.registrarObservador(primeiro);
        monitor.registrarObservador(segundo);
        monitor.atualizarDisponibilidade(oferta, true);

        assertSame(primeiro.ultimoEvento(), segundo.ultimoEvento());
    }

    @Test
    void devePermitirAlterarObservadoresDuranteNotificacao() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        ObservadorRegistrador removido = new ObservadorRegistrador();
        ObservadorRegistrador adicionado = new ObservadorRegistrador();

        ObservadorComAcao alterador = new ObservadorComAcao(() -> {
            monitor.removerObservador(removido);
            monitor.registrarObservador(adicionado);
        });

        monitor.registrarObservador(alterador);
        monitor.registrarObservador(removido);

        assertDoesNotThrow(
                () -> monitor.atualizarDisponibilidade(oferta, true)
        );

        assertEquals(1, alterador.quantidadeNotificacoes());
        assertEquals(0, removido.quantidadeEventos());
        assertEquals(0, adicionado.quantidadeEventos());

        assertDoesNotThrow(
                () -> monitor.atualizarDisponibilidade(oferta, false)
        );
        assertDoesNotThrow(
                () -> monitor.atualizarDisponibilidade(oferta, true)
        );

        assertEquals(2, alterador.quantidadeNotificacoes());
        assertEquals(0, removido.quantidadeEventos());
        assertEquals(1, adicionado.quantidadeEventos());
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

    private static final class ObservadorRegistrador
            implements ObservadorProduto {

        private final List<EventoProduto> eventos = new ArrayList<>();

        @Override
        public void atualizar(EventoProduto evento) {
            eventos.add(evento);
        }

        int quantidadeEventos() {
            return eventos.size();
        }

        EventoProduto ultimoEvento() {
            return eventos.get(eventos.size() - 1);
        }
    }

    private static final class ObservadorComAcao
            implements ObservadorProduto {

        private final Runnable acaoNaPrimeiraNotificacao;
        private int notificacoes;
        private boolean acaoExecutada;

        private ObservadorComAcao(Runnable acaoNaPrimeiraNotificacao) {
            this.acaoNaPrimeiraNotificacao = acaoNaPrimeiraNotificacao;
        }

        @Override
        public void atualizar(EventoProduto evento) {
            notificacoes++;

            if (!acaoExecutada) {
                acaoExecutada = true;
                acaoNaPrimeiraNotificacao.run();
            }
        }

        int quantidadeNotificacoes() {
            return notificacoes;
        }
    }
}
