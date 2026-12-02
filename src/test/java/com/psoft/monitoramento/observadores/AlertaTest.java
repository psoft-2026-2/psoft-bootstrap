package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Notificacao;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import com.psoft.monitoramento.model.Usuario;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AlertaTest {

    private static final String LINK =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveRegistrarAlertaENotificarDisponibilidade() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        Usuario usuario = new Usuario("Maria");
        Alerta alerta = new Alerta(usuario, monitor);

        monitor.registrarObservador(alerta);
        monitor.atualizarDisponibilidade(oferta, true);

        assertEquals(1, usuario.getNotificacoes().size());

        Notificacao notificacao = usuario.getNotificacoes().get(0);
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
    void deveNotificarPromocaoComCodigoPromocional() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        Usuario usuario = new Usuario("Maria");
        Alerta alerta = new Alerta(usuario, monitor);

        monitor.registrarObservador(alerta);
        monitor.ativarPromocao(oferta, "PROMO10");

        assertEquals(1, usuario.getNotificacoes().size());

        Notificacao notificacao = usuario.getNotificacoes().get(0);
        assertEquals(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                notificacao.getTipo()
        );
        assertEquals("PROMO10", notificacao.getCodigoPromocional());
        assertEquals(LINK, notificacao.getLink());
    }

    @Test
    void naoDeveNotificarEventoDeProdutoNaoAcompanhado() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        Usuario usuario = new Usuario("Maria");
        Alerta alerta = new Alerta(usuario, monitor);

        Produto outroProduto = new Produto("Cadeira", "Móveis");
        Oferta outraOferta = criarOferta(outroProduto);
        EventoProduto eventoDeOutroProduto = new EventoProduto(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                outraOferta,
                null
        );

        alerta.atualizar(eventoDeOutroProduto);

        assertEquals(0, usuario.getNotificacoes().size());
    }

    @Test
    void usuariosDiferentesDevemReceberNotificacoesIndependentes() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        Usuario maria = new Usuario("Maria");
        Usuario joao = new Usuario("João");
        Alerta alertaMaria = new Alerta(maria, monitor);
        Alerta alertaJoao = new Alerta(joao, monitor);

        monitor.registrarObservador(alertaMaria);
        monitor.registrarObservador(alertaJoao);
        monitor.atualizarDisponibilidade(oferta, true);

        assertEquals(1, maria.getNotificacoes().size());
        assertEquals(1, joao.getNotificacoes().size());
        assertNotSame(
                maria.getNotificacoes().get(0),
                joao.getNotificacoes().get(0)
        );
    }

    @Test
    void naoDeveNotificarEventoDeProdutoEquivalenteMasDiferente() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        Usuario usuario = new Usuario("Maria");
        Alerta alerta = new Alerta(usuario, monitor);

        Produto produtoEquivalente = new Produto("Notebook", "Eletrônicos");
        Oferta ofertaEquivalente = criarOferta(produtoEquivalente);
        EventoProduto eventoIrrelevante = new EventoProduto(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                ofertaEquivalente,
                null
        );

        alerta.atualizar(eventoIrrelevante);

        assertEquals(0, usuario.getNotificacoes().size());
    }

    @Test
    void deveRejeitarReferenciasNulas() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        Usuario usuario = new Usuario("Maria");

        assertThrows(
                IllegalArgumentException.class,
                () -> new Alerta(null, monitor)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> new Alerta(usuario, null)
        );

        Alerta alerta = new Alerta(usuario, monitor);
        assertThrows(
                IllegalArgumentException.class,
                () -> alerta.atualizar(null)
        );
    }

    @Test
    void deveExporUsuarioEProdutoMonitorado() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        ProdutoMonitorado monitor = criarMonitor(produto, oferta);
        Usuario usuario = new Usuario("Maria");
        Alerta alerta = new Alerta(usuario, monitor);

        assertSame(usuario, alerta.getUsuario());
        assertSame(monitor, alerta.getProdutoMonitorado());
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
