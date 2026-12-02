package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AgenteRecomendacaoTest {

    private static final String LINK =
            "https://loja.exemplo.com/produtos/notebook";

    @Test
    void deveReceberEventoDePromocao() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        EventoProduto evento = criarEventoPromocao(
                criarOferta(produto),
                "PROMO10"
        );
        AgenteRecomendacao agente = new AgenteRecomendacao();

        agente.atualizar(evento);

        List<Produto> recomendados = agente
                .getRecomendadosPorCategoria()
                .get("Eletrônicos");

        assertEquals(1, recomendados.size());
        assertSame(produto, recomendados.get(0));
    }

    @Test
    void deveIgnorarEventoDeDisponibilidade() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        EventoProduto evento = criarEventoDisponibilidade(criarOferta(produto));
        AgenteRecomendacao agente = new AgenteRecomendacao();

        agente.atualizar(evento);

        assertTrue(agente.getRecomendadosPorCategoria().isEmpty());
    }

    @Test
    void deveInserirProdutoNaCategoriaCorreta() {
        Produto produto = new Produto("Cadeira", "Móveis");
        EventoProduto evento = criarEventoPromocao(
                criarOferta(produto),
                "MOVEIS10"
        );
        AgenteRecomendacao agente = new AgenteRecomendacao();

        agente.atualizar(evento);

        Map<String, List<Produto>> recomendados =
                agente.getRecomendadosPorCategoria();

        assertTrue(recomendados.containsKey("Móveis"));
        assertEquals(1, recomendados.get("Móveis").size());
        assertSame(produto, recomendados.get("Móveis").get(0));
    }

    @Test
    void naoDeveDuplicarProdutoNaMesmaCategoria() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Oferta oferta = criarOferta(produto);
        AgenteRecomendacao agente = new AgenteRecomendacao();

        agente.atualizar(criarEventoPromocao(oferta, "PROMO10"));
        agente.atualizar(criarEventoPromocao(oferta, "PROMO20"));

        List<Produto> recomendados = agente
                .getRecomendadosPorCategoria()
                .get("Eletrônicos");

        assertEquals(1, recomendados.size());
    }

    @Test
    void devePermitirConsultarCategoriasEProdutos() {
        Produto notebook = new Produto("Notebook", "Eletrônicos");
        Produto cadeira = new Produto("Cadeira", "Móveis");
        AgenteRecomendacao agente = new AgenteRecomendacao();

        agente.atualizar(criarEventoPromocao(
                criarOferta(notebook),
                "TECH10"
        ));
        agente.atualizar(criarEventoPromocao(
                criarOferta(cadeira),
                "MOVEIS10"
        ));

        Map<String, List<Produto>> recomendados =
                agente.getRecomendadosPorCategoria();

        assertEquals(2, recomendados.size());
        assertTrue(recomendados.containsKey("Eletrônicos"));
        assertTrue(recomendados.containsKey("Móveis"));
    }

    @Test
    void naoDevePermitirAlteracaoExternaDasRecomendacoes() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        AgenteRecomendacao agente = new AgenteRecomendacao();
        agente.atualizar(criarEventoPromocao(
                criarOferta(produto),
                "PROMO10"
        ));

        Map<String, List<Produto>> recomendados =
                agente.getRecomendadosPorCategoria();
        List<Produto> produtos = recomendados.get("Eletrônicos");

        assertThrows(
                UnsupportedOperationException.class,
                () -> recomendados.put("Móveis", List.of())
        );
        assertThrows(
                UnsupportedOperationException.class,
                () -> produtos.add(new Produto("Cadeira", "Móveis"))
        );
        assertEquals(1, agente
                .getRecomendadosPorCategoria()
                .get("Eletrônicos")
                .size());
    }

    @Test
    void deveTrabalharComProdutosDeCategoriasDiferentes() {
        Produto notebook = new Produto("Notebook", "Eletrônicos");
        Produto mouse = new Produto("Mouse", "Eletrônicos");
        Produto cadeira = new Produto("Cadeira", "Móveis");
        AgenteRecomendacao agente = new AgenteRecomendacao();

        agente.atualizar(criarEventoPromocao(
                criarOferta(notebook),
                "TECH10"
        ));
        agente.atualizar(criarEventoPromocao(
                criarOferta(mouse),
                "TECH20"
        ));
        agente.atualizar(criarEventoPromocao(
                criarOferta(cadeira),
                "MOVEIS10"
        ));

        Map<String, List<Produto>> recomendados =
                agente.getRecomendadosPorCategoria();

        assertEquals(2, recomendados.get("Eletrônicos").size());
        assertEquals(1, recomendados.get("Móveis").size());
        assertSame(notebook, recomendados.get("Eletrônicos").get(0));
        assertSame(mouse, recomendados.get("Eletrônicos").get(1));
        assertSame(cadeira, recomendados.get("Móveis").get(0));
    }

    @Test
    void deveRejeitarEventoNulo() {
        AgenteRecomendacao agente = new AgenteRecomendacao();

        assertThrows(
                IllegalArgumentException.class,
                () -> agente.atualizar(null)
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
