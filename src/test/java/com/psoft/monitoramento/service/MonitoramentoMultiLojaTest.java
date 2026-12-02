package com.psoft.monitoramento.service;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Notificacao;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import com.psoft.monitoramento.model.Usuario;
import com.psoft.monitoramento.observadores.AgenteLogistica;
import com.psoft.monitoramento.observadores.ProdutoMonitorado;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MonitoramentoMultiLojaTest {

    private static final String LINK_LOJA_A =
            "https://loja-a.exemplo.com/produtos/notebook";
    private static final String LINK_LOJA_B =
            "https://loja-b.exemplo.com/produtos/notebook";

    @Test
    void deveManterDuasOfertasIndependentesNoMesmoProdutoMonitorado() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        Oferta ofertaA = criarOferta(
                produto,
                lojaA,
                "3500.00",
                LINK_LOJA_A
        );
        Oferta ofertaB = criarOferta(
                produto,
                lojaB,
                "3999.90",
                LINK_LOJA_B
        );

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);
        central.adicionarOferta(produto, ofertaA);
        central.adicionarOferta(produto, ofertaB);

        List<Oferta> ofertas = monitoramento.getOfertas();

        assertEquals(2, ofertas.size());
        assertSame(ofertaA, ofertas.get(0));
        assertSame(ofertaB, ofertas.get(1));
        assertSame(produto, ofertaA.getProduto());
        assertSame(produto, ofertaB.getProduto());
        assertSame(lojaA, ofertaA.getLoja());
        assertSame(lojaB, ofertaB.getLoja());
        assertNotSame(ofertaA.getLoja(), ofertaB.getLoja());
        assertEquals(
                0,
                new BigDecimal("3500.00")
                        .compareTo(ofertaA.getPrecoAtual())
        );
        assertEquals(
                0,
                new BigDecimal("3999.90")
                        .compareTo(ofertaB.getPrecoAtual())
        );
        assertEquals(LINK_LOJA_A, ofertaA.getLink());
        assertEquals(LINK_LOJA_B, ofertaB.getLink());
        assertFalse(ofertaA.estaDisponivel());
        assertFalse(ofertaB.estaDisponivel());

        monitoramento.atualizarDisponibilidade(ofertaA, true);
        ofertaA.atualizarPreco(new BigDecimal("3299.90"));

        assertTrue(ofertaA.estaDisponivel());
        assertFalse(ofertaB.estaDisponivel());
        assertEquals(
                0,
                new BigDecimal("3299.90")
                        .compareTo(ofertaA.getPrecoAtual())
        );
        assertEquals(
                0,
                new BigDecimal("3999.90")
                        .compareTo(ofertaB.getPrecoAtual())
        );
        assertEquals(LINK_LOJA_A, ofertaA.getLink());
        assertEquals(LINK_LOJA_B, ofertaB.getLink());
    }

    @Test
    void deveNotificarUsuarioELogisticaComAsLojasCorretas() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        Oferta ofertaA = criarOferta(
                produto,
                lojaA,
                "3500.00",
                LINK_LOJA_A
        );
        Oferta ofertaB = criarOferta(
                produto,
                lojaB,
                "3999.90",
                LINK_LOJA_B
        );
        Usuario usuario = new Usuario("Maria");
        AgenteLogistica logistica = new AgenteLogistica();

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);
        central.adicionarOferta(produto, ofertaA);
        central.adicionarOferta(produto, ofertaB);
        central.criarAlerta(usuario, produto);
        central.registrarObservadorGlobal(logistica);

        assertEquals(2, monitoramento.getOfertas().size());

        monitoramento.atualizarDisponibilidade(ofertaA, true);

        assertTrue(ofertaA.estaDisponivel());
        assertFalse(ofertaB.estaDisponivel());
        assertEquals(1, usuario.getNotificacoes().size());
        assertEquals(1, logistica.getEventosRecebidos().size());

        Notificacao primeiraNotificacao = usuario.getNotificacoes().get(0);
        EventoProduto primeiroEvento = logistica.getEventosRecebidos().get(0);

        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                primeiroEvento.getTipo()
        );
        assertEquals("Loja A", primeiroEvento.getLoja().getNome());
        assertEquals(LINK_LOJA_A, primeiroEvento.getLink());
        assertEquals(
                0,
                new BigDecimal("3500.00")
                        .compareTo(primeiroEvento.getPreco())
        );
        assertEquals("Loja A", primeiraNotificacao.getNomeLoja());
        assertEquals(LINK_LOJA_A, primeiraNotificacao.getLink());
        assertEquals("Notebook", primeiraNotificacao.getNomeProduto());

        monitoramento.atualizarDisponibilidade(ofertaB, true);

        assertTrue(ofertaA.estaDisponivel());
        assertTrue(ofertaB.estaDisponivel());
        assertEquals(2, usuario.getNotificacoes().size());
        assertEquals(2, logistica.getEventosRecebidos().size());

        Notificacao segundaNotificacao = usuario.getNotificacoes().get(1);
        EventoProduto segundoEvento = logistica.getEventosRecebidos().get(1);

        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                segundoEvento.getTipo()
        );
        assertEquals("Loja B", segundoEvento.getLoja().getNome());
        assertEquals(LINK_LOJA_B, segundoEvento.getLink());
        assertEquals(
                0,
                new BigDecimal("3999.90")
                        .compareTo(segundoEvento.getPreco())
        );
        assertEquals("Loja B", segundaNotificacao.getNomeLoja());
        assertEquals(LINK_LOJA_B, segundaNotificacao.getLink());
        assertEquals("Notebook", segundaNotificacao.getNomeProduto());
    }

    @Test
    void naoDeveAlterarDadosDaOutraOfertaNemDoEventoAnterior() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        Oferta ofertaA = criarOferta(
                produto,
                lojaA,
                "3500.00",
                LINK_LOJA_A
        );
        Oferta ofertaB = criarOferta(
                produto,
                lojaB,
                "3999.90",
                LINK_LOJA_B
        );
        Usuario usuario = new Usuario("Maria");
        AgenteLogistica logistica = new AgenteLogistica();

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);
        central.adicionarOferta(produto, ofertaA);
        central.adicionarOferta(produto, ofertaB);
        central.criarAlerta(usuario, produto);
        central.registrarObservadorGlobal(logistica);

        monitoramento.atualizarDisponibilidade(ofertaA, true);

        EventoProduto primeiroEvento = logistica.getEventosRecebidos().get(0);
        Notificacao primeiraNotificacao = usuario.getNotificacoes().get(0);

        ofertaB.atualizarPreco(new BigDecimal("2999.90"));
        monitoramento.atualizarDisponibilidade(ofertaB, true);

        assertEquals(
                0,
                new BigDecimal("3500.00")
                        .compareTo(ofertaA.getPrecoAtual())
        );
        assertEquals(
                0,
                new BigDecimal("2999.90")
                        .compareTo(ofertaB.getPrecoAtual())
        );
        assertEquals(LINK_LOJA_A, ofertaA.getLink());
        assertEquals(LINK_LOJA_B, ofertaB.getLink());

        assertEquals(
                0,
                new BigDecimal("3500.00")
                        .compareTo(primeiroEvento.getPreco())
        );
        assertEquals("Loja A", primeiroEvento.getLoja().getNome());
        assertEquals(LINK_LOJA_A, primeiroEvento.getLink());
        assertEquals(
                0,
                new BigDecimal("3500.00")
                        .compareTo(primeiraNotificacao.getPreco())
        );
        assertEquals("Loja A", primeiraNotificacao.getNomeLoja());
        assertEquals(LINK_LOJA_A, primeiraNotificacao.getLink());

        EventoProduto segundoEvento = logistica.getEventosRecebidos().get(1);
        Notificacao segundaNotificacao = usuario.getNotificacoes().get(1);

        assertEquals(
                0,
                new BigDecimal("2999.90")
                        .compareTo(segundoEvento.getPreco())
        );
        assertEquals("Loja B", segundoEvento.getLoja().getNome());
        assertEquals(LINK_LOJA_B, segundoEvento.getLink());
        assertEquals(
                0,
                new BigDecimal("2999.90")
                        .compareTo(segundaNotificacao.getPreco())
        );
        assertEquals("Loja B", segundaNotificacao.getNomeLoja());
        assertEquals(LINK_LOJA_B, segundaNotificacao.getLink());
    }

    private static Oferta criarOferta(
            Produto produto,
            Loja loja,
            String preco,
            String link
    ) {
        return new Oferta(
                produto,
                loja,
                new BigDecimal(preco),
                link
        );
    }
}
