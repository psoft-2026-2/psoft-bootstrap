package br.edu.psoft.atividade7;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public final class Atividade7Test {
    private Atividade7Test() {
    }

    public static void main(String[] args) {
        testaNotificacoesEAlerta();
        testaBuscaEOrdenacaoDeOfertas();
        testaMelhorEntregaPorRegiao();
        testaRecomendacoesPorCategoria();
        System.out.println("Todos os testes da Atividade 7 passaram.");
    }

    private static void testaNotificacoesEAlerta() {
        Categoria categoria = new Categoria("Informática");
        Produto produto = new Produto("P-1", "Notebook", categoria);
        Oferta oferta = criarOferta(produto, "O-1", "Loja A", "1200.00", "https://loja-a.example/notebook");
        Usuario usuario = new Usuario("U-1", "Ana", "ana@example.com");
        AlertaUsuario alerta = usuario.criarAlerta(produto);

        oferta.marcarDisponivel();
        oferta.marcarDisponivel();
        assertEquals(1, usuario.getNotificacoes().size(),
                "Disponibilidade repetida não deve gerar notificação duplicada");
        Notificacao disponibilidade = usuario.getNotificacoes().get(0);
        assertEquals(Notificacao.Tipo.DISPONIBILIDADE, disponibilidade.getTipo(),
                "Tipo da notificação de disponibilidade incorreto");
        assertEquals(oferta.getLink(), disponibilidade.getLink(),
                "A notificação deve conter o link da loja");

        oferta.iniciarPromocao("NOTE10");
        assertEquals(2, usuario.getNotificacoes().size(),
                "A entrada em promoção deve notificar o usuário");
        Notificacao promocao = usuario.getNotificacoes().get(1);
        assertEquals(Notificacao.Tipo.PROMOCAO, promocao.getTipo(),
                "Tipo da notificação de promoção incorreto");
        assertEquals("NOTE10", promocao.getCodigoPromocional(),
                "A notificação deve conter o código promocional");

        assertTrue(usuario.cancelarAlerta(alerta), "O alerta deve ser cancelado");
        oferta.encerrarPromocao();
        oferta.iniciarPromocao("NOTE15");
        assertEquals(2, usuario.getNotificacoes().size(),
                "Um alerta cancelado não deve receber novas notificações");
    }

    private static void testaBuscaEOrdenacaoDeOfertas() {
        Regiao regiao = new Regiao("PB-CG", "Campina Grande");
        Produto produto = new Produto("P-2", "Fone Bluetooth", new Categoria("Áudio"));
        Oferta ofertaA = criarOferta(produto, "O-2-A", "Loja A", "100.00", "https://a.example/fone");
        Oferta ofertaB = criarOferta(produto, "O-2-B", "Loja B", "90.00", "https://b.example/fone");
        ofertaA.atualizarOpcaoEntrega(
                new OpcaoEntrega(regiao, new BigDecimal("10.00"), 2));
        ofertaB.atualizarOpcaoEntrega(
                new OpcaoEntrega(regiao, new BigDecimal("5.00"), 4));
        ofertaA.marcarDisponivel();

        ServicoDeBusca busca = new ServicoDeBusca();
        busca.registrarProduto(produto);

        List<Oferta> resultados = busca.pesquisar("fone", regiao);
        assertSame(ofertaA, resultados.get(0),
                "Uma oferta disponível deve aparecer antes de uma indisponível");

        ofertaB.marcarDisponivel();
        resultados = busca.pesquisar("áudio", regiao);
        assertSame(ofertaB, resultados.get(0),
                "A busca deve priorizar o menor preço total (produto + frete)");
        assertSame(ofertaB, busca.melhorOferta(produto, regiao).get(),
                "A melhor oferta disponível deve ser retornada");
    }

    private static void testaMelhorEntregaPorRegiao() {
        Regiao campinaGrande = new Regiao("PB-CG", "Campina Grande");
        Regiao joaoPessoa = new Regiao("PB-JP", "João Pessoa");
        Produto produto = new Produto("P-3", "Monitor", new Categoria("Informática"));

        Oferta ofertaA = criarOferta(produto, "O-3-A", "Loja A", "800.00", "https://a.example/monitor");
        Oferta ofertaB = criarOferta(produto, "O-3-B", "Loja B", "780.00", "https://b.example/monitor");
        ofertaA.atualizarOpcaoEntrega(
                new OpcaoEntrega(campinaGrande, new BigDecimal("8.00"), 2));
        ofertaA.atualizarOpcaoEntrega(
                new OpcaoEntrega(joaoPessoa, new BigDecimal("10.00"), 3));
        ofertaB.atualizarOpcaoEntrega(
                new OpcaoEntrega(campinaGrande, new BigDecimal("5.00"), 3));
        ofertaB.atualizarOpcaoEntrega(
                new OpcaoEntrega(joaoPessoa, new BigDecimal("15.00"), 2));

        AgenteLogistica agente = new AgenteLogistica(Arrays.asList(campinaGrande, joaoPessoa));
        agente.monitorar(produto);
        ofertaA.marcarDisponivel();
        ofertaB.marcarDisponivel();

        assertSame(ofertaB, agente.melhorEntrega(produto, campinaGrande).get().getOferta(),
                "Campina Grande deve usar o menor frete da Loja B");
        assertSame(ofertaA, agente.melhorEntrega(produto, joaoPessoa).get().getOferta(),
                "João Pessoa deve usar o menor frete da Loja A");

        ofertaA.marcarIndisponivel();
        ofertaB.marcarIndisponivel();
        assertFalse(agente.melhorEntrega(produto, campinaGrande).isPresent(),
                "Não deve existir entrega quando todas as ofertas estão indisponíveis");
    }

    private static void testaRecomendacoesPorCategoria() {
        Categoria categoria = new Categoria("Livros");
        Produto produto = new Produto("P-4", "Livro de Java", categoria);
        Oferta ofertaA = criarOferta(produto, "O-4-A", "Loja A", "60.00", "https://a.example/java");
        Oferta ofertaB = criarOferta(produto, "O-4-B", "Loja B", "55.00", "https://b.example/java");
        AgenteRecomendacao agente = new AgenteRecomendacao();
        agente.monitorar(produto);

        ofertaA.iniciarPromocao("JAVA10");
        assertTrue(agente.produtosRecomendados(categoria).contains(produto),
                "Produto em promoção deve entrar nas recomendações da categoria");

        ofertaB.iniciarPromocao("JAVA15");
        ofertaA.encerrarPromocao();
        assertTrue(agente.produtosRecomendados(categoria).contains(produto),
                "Produto deve continuar recomendado enquanto outra oferta estiver em promoção");

        ofertaB.encerrarPromocao();
        assertFalse(agente.produtosRecomendados(categoria).contains(produto),
                "Produto deve sair das recomendações quando nenhuma oferta estiver em promoção");
    }

    private static Oferta criarOferta(
            Produto produto, String id, String nomeLoja, String preco, String link) {
        String idLoja = nomeLoja.toLowerCase().replace(" ", "-");
        return produto.adicionarOferta(id, new Loja(idLoja, nomeLoja),
                new BigDecimal(preco), link);
    }

    private static void assertEquals(Object esperado, Object obtido, String mensagem) {
        if (!esperado.equals(obtido)) {
            throw new AssertionError(mensagem + ": esperado " + esperado + ", obtido " + obtido);
        }
    }

    private static void assertSame(Object esperado, Object obtido, String mensagem) {
        if (esperado != obtido) {
            throw new AssertionError(mensagem);
        }
    }

    private static void assertTrue(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
    }

    private static void assertFalse(boolean condicao, String mensagem) {
        assertTrue(!condicao, mensagem);
    }
}
