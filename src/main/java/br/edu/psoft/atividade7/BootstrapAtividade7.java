package br.edu.psoft.atividade7;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

public final class BootstrapAtividade7 {
    private BootstrapAtividade7() {
    }

    public static void main(String[] args) {
        Categoria eletronicos = new Categoria("Eletrônicos");
        Regiao campinaGrande = new Regiao("PB-CG", "Campina Grande");
        Regiao joaoPessoa = new Regiao("PB-JP", "João Pessoa");

        Produto celular = new Produto("P-100", "Celular X", eletronicos);
        Oferta ofertaLojaA = celular.adicionarOferta(
                "O-100-A", new Loja("L-A", "Loja A"),
                new BigDecimal("950.00"), "https://loja-a.example/celular-x");
        Oferta ofertaLojaB = celular.adicionarOferta(
                "O-100-B", new Loja("L-B", "Loja B"),
                new BigDecimal("900.00"), "https://loja-b.example/celular-x");

        ofertaLojaA.atualizarOpcaoEntrega(
                new OpcaoEntrega(campinaGrande, new BigDecimal("8.00"), 2));
        ofertaLojaA.atualizarOpcaoEntrega(
                new OpcaoEntrega(joaoPessoa, new BigDecimal("10.00"), 3));
        ofertaLojaB.atualizarOpcaoEntrega(
                new OpcaoEntrega(campinaGrande, new BigDecimal("5.00"), 3));
        ofertaLojaB.atualizarOpcaoEntrega(
                new OpcaoEntrega(joaoPessoa, new BigDecimal("15.00"), 2));

        ServicoDeBusca busca = new ServicoDeBusca();
        busca.registrarProduto(celular);

        Usuario usuario = new Usuario("U-1", "Ana Silva", "ana@example.com");
        usuario.criarAlerta(celular);

        AgenteLogistica logistica = new AgenteLogistica(
                Arrays.asList(campinaGrande, joaoPessoa));
        logistica.monitorar(celular);

        AgenteRecomendacao recomendacao = new AgenteRecomendacao();
        recomendacao.monitorar(celular);

        ofertaLojaA.marcarDisponivel();
        ofertaLojaB.marcarDisponivel();
        ofertaLojaB.iniciarPromocao("CELULAR10");

        System.out.println("Ofertas ordenadas para Campina Grande:");
        for (Oferta oferta : busca.pesquisar("celular", campinaGrande)) {
            OpcaoEntrega entrega = oferta.getOpcaoEntrega(campinaGrande).get();
            BigDecimal total = oferta.getPreco().add(entrega.getCustoFrete());
            System.out.printf("  %s — total R$ %s%n", oferta,
                    total.toPlainString());
        }

        imprimirMelhorEntrega(logistica, celular, campinaGrande);
        imprimirMelhorEntrega(logistica, celular, joaoPessoa);

        System.out.println("Produtos recomendados em " + eletronicos + ": "
                + recomendacao.produtosRecomendados(eletronicos));
        System.out.println("Notificações de " + usuario.getNome() + ":");
        for (Notificacao notificacao : usuario.getNotificacoes()) {
            System.out.println("  " + notificacao);
        }
    }

    private static void imprimirMelhorEntrega(
            AgenteLogistica logistica, Produto produto, Regiao regiao) {
        Optional<ResultadoEntrega> resultado = logistica.melhorEntrega(produto, regiao);
        System.out.println("Melhor entrega para " + regiao + ": "
                + (resultado.isPresent() ? resultado.get() : "sem opção disponível"));
    }
}
