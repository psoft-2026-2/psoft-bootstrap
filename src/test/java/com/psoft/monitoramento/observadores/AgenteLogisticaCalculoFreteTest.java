package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Loja;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AgenteLogisticaCalculoFreteTest {

    private static final String REGIAO = "Sudeste";

    @Test
    void deveSelecionarMenorFreteEntreLojasDisponiveis() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        OpcaoEntrega opcaoA = criarOpcao(lojaA, REGIAO, "25.00");
        OpcaoEntrega opcaoB = criarOpcao(lojaB, REGIAO, "18.50");
        AgenteLogistica agente = new AgenteLogistica(
                List.of(opcaoA, opcaoB)
        );

        agente.atualizar(criarEventoDisponibilidade(produto, lojaA));
        agente.atualizar(criarEventoDisponibilidade(produto, lojaB));

        Optional<OpcaoEntrega> resultado =
                agente.calcularMenorFrete(produto, REGIAO);

        assertTrue(resultado.isPresent());
        assertSame(opcaoB, resultado.get());
    }

    @Test
    void deveConsiderarSomenteLojasOndeProdutoFicouDisponivel() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Produto outroProduto = new Produto("Tablet", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        Loja lojaC = new Loja("Loja C");
        OpcaoEntrega opcaoA = criarOpcao(lojaA, REGIAO, "30.00");
        OpcaoEntrega opcaoB = criarOpcao(lojaB, REGIAO, "10.00");
        OpcaoEntrega opcaoC = criarOpcao(lojaC, REGIAO, "5.00");
        AgenteLogistica agente = new AgenteLogistica(
                List.of(opcaoA, opcaoB, opcaoC)
        );

        agente.atualizar(criarEventoDisponibilidade(produto, lojaA));
        agente.atualizar(
                criarEventoDisponibilidade(outroProduto, lojaB)
        );
        agente.atualizar(
                criarEventoDisponibilidade(outroProduto, lojaC)
        );

        Optional<OpcaoEntrega> resultado =
                agente.calcularMenorFrete(produto, REGIAO);

        assertTrue(resultado.isPresent());
        assertSame(opcaoA, resultado.get());
    }

    @Test
    void deveConsiderarSomenteARegiaoInformada() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        OpcaoEntrega opcaoSudeste = criarOpcao(lojaA, "Sudeste", "20.00");
        OpcaoEntrega opcaoSul = criarOpcao(lojaB, "Sul", "8.00");
        AgenteLogistica agente = new AgenteLogistica(
                List.of(opcaoSudeste, opcaoSul)
        );

        agente.atualizar(criarEventoDisponibilidade(produto, lojaA));
        agente.atualizar(criarEventoDisponibilidade(produto, lojaB));

        assertSame(
                opcaoSudeste,
                agente.calcularMenorFrete(produto, "Sudeste").orElseThrow()
        );
        assertSame(
                opcaoSul,
                agente.calcularMenorFrete(produto, "Sul").orElseThrow()
        );
    }

    @Test
    void deveRetornarVazioSemOpcaoCompativel() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        OpcaoEntrega opcaoA = criarOpcao(lojaA, REGIAO, "20.00");
        OpcaoEntrega opcaoB = criarOpcao(lojaB, "Sul", "8.00");
        AgenteLogistica agente = new AgenteLogistica(
                List.of(opcaoA, opcaoB)
        );

        agente.atualizar(criarEventoDisponibilidade(produto, lojaA));
        agente.atualizar(criarEventoDisponibilidade(produto, lojaB));

        assertTrue(
                agente.calcularMenorFrete(produto, "Norte").isEmpty()
        );
    }

    @Test
    void deveRetornarVazioSemOpcoesConfiguradas() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja loja = new Loja("Loja A");
        AgenteLogistica agente = new AgenteLogistica();

        agente.atualizar(criarEventoDisponibilidade(produto, loja));

        assertTrue(agente.calcularMenorFrete(produto, REGIAO).isEmpty());
    }

    @Test
    void deveRejeitarProdutoNulo() {
        AgenteLogistica agente = new AgenteLogistica();

        assertThrows(
                IllegalArgumentException.class,
                () -> agente.calcularMenorFrete(null, REGIAO)
        );
    }

    @Test
    void deveRejeitarRegiaoNulaOuEmBranco() {
        AgenteLogistica agente = new AgenteLogistica();
        Produto produto = new Produto("Notebook", "Eletrônicos");

        assertThrows(
                IllegalArgumentException.class,
                () -> agente.calcularMenorFrete(produto, null)
        );
        assertThrows(
                IllegalArgumentException.class,
                () -> agente.calcularMenorFrete(produto, "   ")
        );
    }

    @Test
    void deveManterPrimeiraOpcaoEmCasoDeEmpate() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        OpcaoEntrega opcaoA = criarOpcao(lojaA, REGIAO, "20.0");
        OpcaoEntrega opcaoB = criarOpcao(lojaB, REGIAO, "20.00");
        AgenteLogistica agente = new AgenteLogistica(
                List.of(opcaoA, opcaoB)
        );

        agente.atualizar(criarEventoDisponibilidade(produto, lojaA));
        agente.atualizar(criarEventoDisponibilidade(produto, lojaB));

        Optional<OpcaoEntrega> resultado =
                agente.calcularMenorFrete(produto, REGIAO);

        assertTrue(resultado.isPresent());
        assertSame(opcaoA, resultado.get());
        assertEquals(
                0,
                opcaoA.getFrete().compareTo(opcaoB.getFrete())
        );
    }

    @Test
    void deveFazerCopiaDefensivaDasOpcoes() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        OpcaoEntrega opcaoA = criarOpcao(lojaA, REGIAO, "20.00");
        OpcaoEntrega opcaoB = criarOpcao(lojaB, REGIAO, "5.00");
        List<OpcaoEntrega> opcoes = new ArrayList<>();
        opcoes.add(opcaoA);

        AgenteLogistica agente = new AgenteLogistica(opcoes);

        opcoes.clear();
        opcoes.add(opcaoB);

        agente.atualizar(criarEventoDisponibilidade(produto, lojaA));

        Optional<OpcaoEntrega> resultado =
                agente.calcularMenorFrete(produto, REGIAO);

        assertTrue(resultado.isPresent());
        assertSame(opcaoA, resultado.get());
    }

    @Test
    void deveCalcularAposReceberEventosDoProdutoMonitorado() {
        Produto produto = new Produto("Notebook", "Eletrônicos");
        Loja lojaA = new Loja("Loja A");
        Loja lojaB = new Loja("Loja B");
        Oferta ofertaA = criarOferta(produto, lojaA, "3500.00");
        Oferta ofertaB = criarOferta(produto, lojaB, "3600.00");
        OpcaoEntrega opcaoA = criarOpcao(lojaA, REGIAO, "22.00");
        OpcaoEntrega opcaoB = criarOpcao(lojaB, REGIAO, "12.00");
        AgenteLogistica agente = new AgenteLogistica(
                List.of(opcaoA, opcaoB)
        );
        ProdutoMonitorado monitoramento = new ProdutoMonitorado(produto);

        monitoramento.registrarOferta(ofertaA);
        monitoramento.registrarOferta(ofertaB);
        monitoramento.registrarObservador(agente);

        assertTrue(
                agente.calcularMenorFrete(produto, REGIAO).isEmpty()
        );

        monitoramento.atualizarDisponibilidade(ofertaA, true);

        assertSame(
                opcaoA,
                agente.calcularMenorFrete(produto, REGIAO).orElseThrow()
        );

        monitoramento.atualizarDisponibilidade(ofertaB, true);

        assertSame(
                opcaoB,
                agente.calcularMenorFrete(produto, REGIAO).orElseThrow()
        );
    }

    private static OpcaoEntrega criarOpcao(
            Loja loja,
            String regiao,
            String frete
    ) {
        return new OpcaoEntrega(
                loja,
                regiao,
                "Transportadora Exemplo",
                new BigDecimal(frete)
        );
    }

    private static Oferta criarOferta(
            Produto produto,
            Loja loja,
            String preco
    ) {
        return new Oferta(
                produto,
                loja,
                new BigDecimal(preco),
                "https://loja.exemplo.com/produtos/notebook"
        );
    }

    private static EventoProduto criarEventoDisponibilidade(
            Produto produto,
            Loja loja
    ) {
        return new EventoProduto(
                TipoEventoProduto.PRODUTO_DISPONIVEL,
                criarOferta(produto, loja, "3500.00"),
                null
        );
    }
}
