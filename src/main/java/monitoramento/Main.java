package monitoramento;

import monitoramento.observadores.AgenteLogistica;
import monitoramento.observadores.AgenteRecomendacao;

public class Main {

    public static void main(String[] args) {

        // Criando lojas
        Loja loja1 = new Loja(
                "Loja A",
                "www.lojaa.com"
        );

        Loja loja2 = new Loja(
                "Loja B",
                "www.lojab.com"
        );

        // Criando produto
        Produto produto = new Produto(
                "Notebook",
                "Eletronicos"
        );

        // Criando ofertas
        Oferta oferta1 = new Oferta(
                3500.00,
                false,
                "www.lojaa.com/notebook",
                null,
                loja1
        );

        Oferta oferta2 = new Oferta(
                3600.00,
                true,
                "www.lojab.com/notebook",
                null,
                loja2
        );

        // Cadastrando fretes por regiao
        oferta1.setFrete("Campina Grande", 50.00);
        oferta2.setFrete("Campina Grande", 30.00);

        oferta1.setFrete("Joao Pessoa", 40.00);
        oferta2.setFrete("Joao Pessoa", 25.00);

        produto.adicionarOferta(oferta1);
        produto.adicionarOferta(oferta2);

        // Criando usuario
        Usuario usuario = new Usuario(
                "Mateus",
                "mateus@email.com"
        );

        // Criando alerta
        usuario.criarAlerta(produto);

        // Criando agentes
        AgenteLogistica logistica =
                new AgenteLogistica(
                        "Campina Grande",
                        "Joao Pessoa"
                );

        AgenteRecomendacao recomendacao =
                new AgenteRecomendacao();

        // Inscrevendo observadores
        produto.inscrever(logistica);
        produto.inscrever(recomendacao);

        // Testando alteracoes
        System.out.println("\n--- ALTERANDO PRECO ---");
        produto.alterarPreco(oferta1, 3200.00);

        System.out.println("\n--- ALTERANDO FRETE ---");
        produto.alterarFrete(
                oferta1,
                "Campina Grande",
                40.00
        );

        System.out.println("\n--- PRODUTO DISPONIVEL ---");
        produto.alterarDisponibilidade(oferta1, true);

        System.out.println("\n--- PRODUTO EM PROMOCAO ---");
        produto.definirPromocao(
                oferta1,
                "NOTEBOOK10"
        );
    }
}
