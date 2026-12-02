package com.psoft.monitoramento.service;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Notificacao;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import com.psoft.monitoramento.model.Usuario;
import com.psoft.monitoramento.observadores.AgenteLogistica;
import com.psoft.monitoramento.observadores.AgenteRecomendacao;
import com.psoft.monitoramento.observadores.Alerta;
import com.psoft.monitoramento.observadores.ProdutoMonitorado;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CentralMonitoramentoTest {

    private static final String LINK =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveRegistrarProduto() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);

        assertSame(produto, monitoramento.getProduto());
        assertEquals(1, central.getQuantidadeProdutosMonitorados());
        assertEquals(List.of(produto), central.getProdutosMonitorados());
    }

    @Test
    void deveRejeitarProdutoNulo() {
        CentralMonitoramento central = new CentralMonitoramento();

        assertThrows(
                IllegalArgumentException.class,
                () -> central.registrarProduto(null)
        );
        assertEquals(0, central.getQuantidadeProdutosMonitorados());
    }

    @Test
    void deveRejeitarRegistroDuplicado() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");

        central.registrarProduto(produto);

        assertThrows(
                IllegalArgumentException.class,
                () -> central.registrarProduto(produto)
        );
        assertEquals(1, central.getQuantidadeProdutosMonitorados());
    }

    @Test
    void deveConsultarMonitoramentoExistente() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");

        ProdutoMonitorado criado = central.registrarProduto(produto);
        ProdutoMonitorado consultado = central.getProdutoMonitorado(produto);

        assertSame(criado, consultado);
    }

    @Test
    void deveRejeitarBuscaDeProdutoNaoCadastrado() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");

        assertThrows(
                IllegalArgumentException.class,
                () -> central.getProdutoMonitorado(produto)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> central.getProdutoMonitorado(null)
        );
    }

    @Test
    void produtosComMesmoNomeECategoriaDevemSerIndependentes() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto primeiro = new Produto("Notebook", "Eletrônicos");
        Produto segundo = new Produto("Notebook", "Eletrônicos");
        Oferta ofertaPrimeiro = criarOferta(primeiro);
        Oferta ofertaSegundo = criarOferta(segundo);

        ProdutoMonitorado monitorPrimeiro = central.registrarProduto(primeiro);
        ProdutoMonitorado monitorSegundo = central.registrarProduto(segundo);
        central.adicionarOferta(primeiro, ofertaPrimeiro);
        central.adicionarOferta(segundo, ofertaSegundo);

        assertNotSame(monitorPrimeiro, monitorSegundo);
        assertEquals(2, central.getQuantidadeProdutosMonitorados());
        assertEquals(1, monitorPrimeiro.getOfertas().size());
        assertEquals(1, monitorSegundo.getOfertas().size());
        assertSame(ofertaPrimeiro, monitorPrimeiro.getOfertas().get(0));
        assertSame(ofertaSegundo, monitorSegundo.getOfertas().get(0));
    }

    @Test
    void deveAdicionarOfertaAoProdutoCorreto() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);
        central.adicionarOferta(produto, oferta);

        assertEquals(1, monitoramento.getOfertas().size());
        assertSame(oferta, monitoramento.getOfertas().get(0));
    }

    @Test
    void deveRejeitarOfertaNula() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        central.registrarProduto(produto);

        assertThrows(
                IllegalArgumentException.class,
                () -> central.adicionarOferta(produto, null)
        );
    }

    @Test
    void deveRejeitarOfertaDeOutroProduto() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Produto outroProduto = new Produto("Cadeira", "Móveis");
        Oferta ofertaDeOutroProduto = criarOferta(outroProduto);

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);
        central.registrarProduto(outroProduto);

        assertThrows(
                IllegalArgumentException.class,
                () -> central.adicionarOferta(produto, ofertaDeOutroProduto)
        );
        assertTrue(monitoramento.getOfertas().isEmpty());
    }

    @Test
    void deveRejeitarOfertaParaProdutoNaoCadastrado() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);

        assertThrows(
                IllegalArgumentException.class,
                () -> central.adicionarOferta(produto, oferta)
        );
    }

    @Test
    void naoDeveDuplicarOfertaNoMonitoramento() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);

        central.registrarProduto(produto);
        central.adicionarOferta(produto, oferta);

        assertThrows(
                IllegalArgumentException.class,
                () -> central.adicionarOferta(produto, oferta)
        );
        assertEquals(
                1,
                central.getProdutoMonitorado(produto).getOfertas().size()
        );
    }

    @Test
    void deveRegistrarAgenteLogisticaEmProdutosJaCadastrados() {
        CentralMonitoramento central = new CentralMonitoramento();
        List<Produto> produtos = List.of(
                new Produto("Notebook", "Eletrônicos"),
                new Produto("Cadeira", "Móveis"),
                new Produto("Livro", "Livros")
        );
        AgenteLogistica logistica = new AgenteLogistica();

        for (Produto produto : produtos) {
            central.registrarProduto(produto);
            central.adicionarOferta(produto, criarOferta(produto));
        }

        assertTrue(central.registrarObservadorGlobal(logistica));

        for (Produto produto : produtos) {
            ProdutoMonitorado monitoramento =
                    central.getProdutoMonitorado(produto);
            monitoramento.atualizarDisponibilidade(
                    monitoramento.getOfertas().get(0),
                    true
            );
        }

        assertEquals(3, logistica.getEventosRecebidos().size());
    }

    @Test
    void deveRegistrarAgenteRecomendacaoEmProdutosJaCadastrados() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto notebook = new Produto("Notebook", "Eletrônicos");
        Produto cadeira = new Produto("Cadeira", "Móveis");
        Produto livro = new Produto("Livro", "Livros");
        List<Produto> produtos = List.of(notebook, cadeira, livro);
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        for (Produto produto : produtos) {
            central.registrarProduto(produto);
            central.adicionarOferta(produto, criarOferta(produto));
        }

        assertTrue(central.registrarObservadorGlobal(recomendacao));

        for (Produto produto : produtos) {
            ProdutoMonitorado monitoramento =
                    central.getProdutoMonitorado(produto);
            monitoramento.ativarPromocao(
                    monitoramento.getOfertas().get(0),
                    "PROMO"
            );
        }

        Map<String, List<Produto>> recomendados =
                recomendacao.getRecomendadosPorCategoria();

        assertEquals(3, recomendados.size());
        assertEquals(List.of(notebook), recomendados.get("Eletrônicos"));
        assertEquals(List.of(cadeira), recomendados.get("Móveis"));
        assertEquals(List.of(livro), recomendados.get("Livros"));
    }

    @Test
    void deveRegistrarAgenteAntesDosProdutos() {
        CentralMonitoramento central = new CentralMonitoramento();
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();
        Produto primeiro = new Produto("Notebook", "Eletrônicos");
        Produto segundo = new Produto("Cadeira", "Móveis");

        assertTrue(central.registrarObservadorGlobal(logistica));
        assertTrue(central.registrarObservadorGlobal(recomendacao));

        for (Produto produto : List.of(primeiro, segundo)) {
            central.registrarProduto(produto);
            central.adicionarOferta(produto, criarOferta(produto));
        }

        for (Produto produto : List.of(primeiro, segundo)) {
            ProdutoMonitorado monitoramento =
                    central.getProdutoMonitorado(produto);
            Oferta oferta = monitoramento.getOfertas().get(0);
            monitoramento.atualizarDisponibilidade(oferta, true);
            monitoramento.ativarPromocao(oferta, "PROMO");
        }

        assertEquals(2, logistica.getEventosRecebidos().size());
        assertEquals(
                2,
                recomendacao.getRecomendadosPorCategoria().size()
        );
        assertTrue(recomendacao
                .getRecomendadosPorCategoria()
                .get("Eletrônicos")
                .contains(primeiro));
        assertTrue(recomendacao
                .getRecomendadosPorCategoria()
                .get("Móveis")
                .contains(segundo));
    }

    @Test
    void naoDeveDuplicarRegistroDeAgente() {
        CentralMonitoramento central = new CentralMonitoramento();
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();
        Produto produto = new Produto("Notebook", "Eletrônicos");

        assertTrue(central.registrarObservadorGlobal(logistica));
        assertFalse(central.registrarObservadorGlobal(logistica));
        assertTrue(central.registrarObservadorGlobal(recomendacao));
        assertFalse(central.registrarObservadorGlobal(recomendacao));

        central.registrarProduto(produto);
        central.adicionarOferta(produto, criarOferta(produto));

        ProdutoMonitorado monitoramento =
                central.getProdutoMonitorado(produto);
        Oferta oferta = monitoramento.getOfertas().get(0);
        monitoramento.atualizarDisponibilidade(oferta, true);
        monitoramento.ativarPromocao(oferta, "PROMO");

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
    void deveRejeitarObservadorGlobalNulo() {
        CentralMonitoramento central = new CentralMonitoramento();

        assertThrows(
                IllegalArgumentException.class,
                () -> central.registrarObservadorGlobal(null)
        );
    }

    @Test
    void logisticaDeveReceberApenasDisponibilidade() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        central.registrarProduto(produto);
        central.adicionarOferta(produto, criarOferta(produto));
        central.registrarObservadorGlobal(logistica);
        central.registrarObservadorGlobal(recomendacao);

        ProdutoMonitorado monitoramento =
                central.getProdutoMonitorado(produto);
        Oferta oferta = monitoramento.getOfertas().get(0);
        monitoramento.atualizarDisponibilidade(oferta, true);
        monitoramento.ativarPromocao(oferta, "PROMO");

        List<EventoProduto> eventos = logistica.getEventosRecebidos();

        assertEquals(1, eventos.size());
        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                eventos.get(0).getTipo()
        );
    }

    @Test
    void recomendacaoDeveReceberApenasPromocao() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        central.registrarProduto(produto);
        central.adicionarOferta(produto, criarOferta(produto));
        central.registrarObservadorGlobal(logistica);
        central.registrarObservadorGlobal(recomendacao);

        ProdutoMonitorado monitoramento =
                central.getProdutoMonitorado(produto);
        Oferta oferta = monitoramento.getOfertas().get(0);
        monitoramento.atualizarDisponibilidade(oferta, true);

        assertTrue(recomendacao.getRecomendadosPorCategoria().isEmpty());

        monitoramento.ativarPromocao(oferta, "PROMO");

        assertEquals(
                List.of(produto),
                recomendacao
                        .getRecomendadosPorCategoria()
                        .get("Eletrônicos")
        );
    }

    @Test
    void deveCriarAlertaValido() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Usuario usuario = new Usuario("Maria");

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);
        central.adicionarOferta(produto, criarOferta(produto));

        Alerta alerta = central.criarAlerta(usuario, produto);
        monitoramento.atualizarDisponibilidade(
                monitoramento.getOfertas().get(0),
                true
        );

        assertSame(usuario, alerta.getUsuario());
        assertSame(monitoramento, alerta.getProdutoMonitorado());
        assertEquals(1, usuario.getNotificacoes().size());

        Notificacao notificacao = usuario.getNotificacoes().get(0);
        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                notificacao.getTipo()
        );
        assertEquals("Notebook", notificacao.getNomeProduto());
    }

    @Test
    void deveRejeitarUsuarioNuloAoCriarAlerta() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        central.registrarProduto(produto);

        assertThrows(
                IllegalArgumentException.class,
                () -> central.criarAlerta(null, produto)
        );
    }

    @Test
    void deveRejeitarProdutoNuloAoCriarAlerta() {
        CentralMonitoramento central = new CentralMonitoramento();
        Usuario usuario = new Usuario("Maria");

        assertThrows(
                IllegalArgumentException.class,
                () -> central.criarAlerta(usuario, null)
        );
    }

    @Test
    void deveRejeitarAlertaParaProdutoNaoCadastrado() {
        CentralMonitoramento central = new CentralMonitoramento();
        Usuario usuario = new Usuario("Maria");
        Produto produto = new Produto("Notebook", "Eletrônicos");

        assertThrows(
                IllegalArgumentException.class,
                () -> central.criarAlerta(usuario, produto)
        );
    }

    @Test
    void doisUsuariosPodemAcompanharOMesmoProduto() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Usuario maria = new Usuario("Maria");
        Usuario joao = new Usuario("João");

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);
        central.adicionarOferta(produto, criarOferta(produto));
        central.criarAlerta(maria, produto);
        central.criarAlerta(joao, produto);

        monitoramento.atualizarDisponibilidade(
                monitoramento.getOfertas().get(0),
                true
        );

        assertEquals(1, maria.getNotificacoes().size());
        assertEquals(1, joao.getNotificacoes().size());
        assertNotSame(
                maria.getNotificacoes().get(0),
                joao.getNotificacoes().get(0)
        );
    }

    @Test
    void umUsuarioPodeAcompanharDoisProdutos() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto notebook = new Produto("Notebook", "Eletrônicos");
        Produto cadeira = new Produto("Cadeira", "Móveis");
        Usuario usuario = new Usuario("Maria");

        ProdutoMonitorado monitorNotebook =
                central.registrarProduto(notebook);
        ProdutoMonitorado monitorCadeira = central.registrarProduto(cadeira);
        central.adicionarOferta(notebook, criarOferta(notebook));
        central.adicionarOferta(cadeira, criarOferta(cadeira));
        central.criarAlerta(usuario, notebook);
        central.criarAlerta(usuario, cadeira);

        monitorNotebook.atualizarDisponibilidade(
                monitorNotebook.getOfertas().get(0),
                true
        );
        monitorCadeira.atualizarDisponibilidade(
                monitorCadeira.getOfertas().get(0),
                true
        );

        List<Notificacao> notificacoes = usuario.getNotificacoes();

        assertEquals(2, notificacoes.size());
        assertEquals("Notebook", notificacoes.get(0).getNomeProduto());
        assertEquals("Cadeira", notificacoes.get(1).getNomeProduto());
    }

    @Test
    void naoDeveCriarAlertaDuplicado() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Usuario usuario = new Usuario("Maria");

        ProdutoMonitorado monitoramento = central.registrarProduto(produto);
        central.adicionarOferta(produto, criarOferta(produto));

        Alerta primeiro = central.criarAlerta(usuario, produto);
        Alerta segundo = central.criarAlerta(usuario, produto);

        assertSame(primeiro, segundo);

        monitoramento.atualizarDisponibilidade(
                monitoramento.getOfertas().get(0),
                true
        );

        assertEquals(1, usuario.getNotificacoes().size());
    }

    @Test
    void alertaDeveReceberEventosApenasDoProdutoAcompanhado() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto acompanhado = new Produto("Notebook", "Eletrônicos");
        Produto outro = new Produto("Cadeira", "Móveis");
        Usuario usuario = new Usuario("Maria");

        ProdutoMonitorado monitorAcompanhado =
                central.registrarProduto(acompanhado);
        ProdutoMonitorado monitorOutro = central.registrarProduto(outro);
        central.adicionarOferta(acompanhado, criarOferta(acompanhado));
        central.adicionarOferta(outro, criarOferta(outro));
        central.criarAlerta(usuario, acompanhado);

        monitorOutro.atualizarDisponibilidade(
                monitorOutro.getOfertas().get(0),
                true
        );

        assertEquals(0, usuario.getNotificacoes().size());

        monitorAcompanhado.atualizarDisponibilidade(
                monitorAcompanhado.getOfertas().get(0),
                true
        );

        assertEquals(1, usuario.getNotificacoes().size());
        assertEquals(
                "Notebook",
                usuario.getNotificacoes().get(0).getNomeProduto()
        );
    }

    @Test
    void naoDeveExporColecaoDeProdutosModificavel() {
        CentralMonitoramento central = new CentralMonitoramento();
        central.registrarProduto(new Produto("Notebook", "Eletrônicos"));

        List<Produto> produtos = central.getProdutosMonitorados();

        assertThrows(
                UnsupportedOperationException.class,
                () -> produtos.add(new Produto("Cadeira", "Móveis"))
        );
    }

    @Test
    void deveCadastrarProdutoEOfertaNaCentral() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);

        central.registrarProduto(produto);
        central.adicionarOferta(produto, oferta);

        ProdutoMonitorado monitoramento =
                central.getProdutoMonitorado(produto);

        assertEquals(1, central.getQuantidadeProdutosMonitorados());
        assertEquals(List.of(oferta), monitoramento.getOfertas());
        assertSame(produto, monitoramento.getProduto());
    }

    @Test
    void deveIntegrarDisponibilidadeEntreUsuarioELogistica() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        Usuario usuario = new Usuario("Maria");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        central.registrarProduto(produto);
        central.adicionarOferta(produto, oferta);
        central.registrarObservadorGlobal(logistica);
        central.registrarObservadorGlobal(recomendacao);
        central.criarAlerta(usuario, produto);

        central.getProdutoMonitorado(produto)
                .atualizarDisponibilidade(oferta, true);

        assertEquals(1, usuario.getNotificacoes().size());
        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                usuario.getNotificacoes().get(0).getTipo()
        );
        assertEquals(1, logistica.getEventosRecebidos().size());
        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                logistica.getEventosRecebidos().get(0).getTipo()
        );
        assertTrue(recomendacao.getRecomendadosPorCategoria().isEmpty());
    }

    @Test
    void deveIntegrarPromocaoEntreUsuarioERecomendacao() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        Usuario usuario = new Usuario("Maria");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        central.registrarProduto(produto);
        central.adicionarOferta(produto, oferta);
        central.registrarObservadorGlobal(logistica);
        central.registrarObservadorGlobal(recomendacao);
        central.criarAlerta(usuario, produto);

        central.getProdutoMonitorado(produto)
                .ativarPromocao(oferta, "PROMO10");

        assertEquals(1, usuario.getNotificacoes().size());
        assertEquals(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                usuario.getNotificacoes().get(0).getTipo()
        );
        assertEquals(
                "PROMO10",
                usuario.getNotificacoes().get(0).getCodigoPromocional()
        );
        assertEquals(
                List.of(produto),
                recomendacao
                        .getRecomendadosPorCategoria()
                        .get("Eletrônicos")
        );
        assertTrue(logistica.getEventosRecebidos().isEmpty());
    }

    @Test
    void deveExecutarFluxoCompletoComAlertasEAgentes() {
        CentralMonitoramento central = new CentralMonitoramento();
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        Usuario usuario = new Usuario("Maria");
        AgenteLogistica logistica = new AgenteLogistica();
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        central.registrarProduto(produto);
        central.adicionarOferta(produto, oferta);
        central.registrarObservadorGlobal(logistica);
        central.registrarObservadorGlobal(recomendacao);
        central.criarAlerta(usuario, produto);

        ProdutoMonitorado monitoramento =
                central.getProdutoMonitorado(produto);
        monitoramento.atualizarDisponibilidade(oferta, true);
        monitoramento.ativarPromocao(oferta, "PROMO10");

        assertEquals(1, logistica.getEventosRecebidos().size());
        assertEquals(
                "Notebook",
                logistica.getEventosRecebidos().get(0).getProduto().getNome()
        );
        assertEquals(
                List.of(produto),
                recomendacao
                        .getRecomendadosPorCategoria()
                        .get("Eletrônicos")
        );

        List<Notificacao> notificacoes = usuario.getNotificacoes();
        assertEquals(2, notificacoes.size());
        assertEquals(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                notificacoes.get(0).getTipo()
        );
        assertEquals(
                TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                notificacoes.get(1).getTipo()
        );
        assertEquals("PROMO10", notificacoes.get(1).getCodigoPromocional());
    }

    private static Oferta criarOferta(Produto produto) {
        return new Oferta(
                produto,
                new Loja("Loja Exemplo"),
                new BigDecimal("3500.00"),
                LINK
        );
    }
}
