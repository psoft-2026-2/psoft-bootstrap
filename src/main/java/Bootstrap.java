import monitoramento.Produto;
import monitoramento.Oferta;
import monitoramento.Loja;
import monitoramento.Usuario;

import monitoramento.observadores.AgenteLogistica;
import monitoramento.observadores.AgenteRecomendacao;

public class Bootstrap {

    public static void main(String[] args) {

        // Criando lojas
        Loja lojaA = new Loja(
                "Loja A",
                "www.lojaa.com"
        );

        Loja lojaB = new Loja(
                "Loja B",
                "www.lojab.com"
        );

        // Criando produtos
        Produto notebook = new Produto(
                "Notebook",
                "Eletronicos"
        );

        Produto celular = new Produto(
                "Celular",
                "Eletronicos"
        );

        // Criando ofertas do notebook
        Oferta ofertaNotebookA = new Oferta(
                3500.00,
                false,
                "www.lojaa.com/notebook",
                null,
                lojaA
        );

        Oferta ofertaNotebookB = new Oferta(
                3400.00,
                true,
                "www.lojab.com/notebook",
                null,
                lojaB
        );

        // Fretes do notebook
        ofertaNotebookA.setFrete("Campina Grande", 30.00);
        ofertaNotebookA.setFrete("Joao Pessoa", 40.00);

        ofertaNotebookB.setFrete("Campina Grande", 80.00);
        ofertaNotebookB.setFrete("Joao Pessoa", 20.00);

        notebook.adicionarOferta(ofertaNotebookA);
        notebook.adicionarOferta(ofertaNotebookB);

        // Criando ofertas do celular
        Oferta ofertaCelularA = new Oferta(
                1800.00,
                true,
                "www.lojaa.com/celular",
                null,
                lojaA
        );

        Oferta ofertaCelularB = new Oferta(
                1750.00,
                true,
                "www.lojab.com/celular",
                null,
                lojaB
        );

        ofertaCelularA.setFrete("Campina Grande", 20.00);
        ofertaCelularA.setFrete("Joao Pessoa", 35.00);

        ofertaCelularB.setFrete("Campina Grande", 50.00);
        ofertaCelularB.setFrete("Joao Pessoa", 15.00);

        celular.adicionarOferta(ofertaCelularA);
        celular.adicionarOferta(ofertaCelularB);

        // Criando usuario
        Usuario usuario = new Usuario(
                "Mateus",
                "mateus@email.com"
        );

        // Criando alertas
        usuario.criarAlerta(notebook);
        usuario.criarAlerta(celular);

        // Criando agentes
        AgenteLogistica logistica = new AgenteLogistica(
                "Campina Grande",
                "Joao Pessoa"
        );

        AgenteRecomendacao recomendacao =
                new AgenteRecomendacao();

        // Inscrevendo os agentes nos produtos
        notebook.inscrever(logistica);
        notebook.inscrever(recomendacao);

        celular.inscrever(
                new AgenteLogistica(
                        "Campina Grande",
                        "Joao Pessoa"
                )
        );

        celular.inscrever(recomendacao);

        // TESTE 1: Produto fica disponivel
        System.out.println("\n========== TESTE 1 ==========");

        notebook.alterarDisponibilidade(
                ofertaNotebookA,
                true
        );

        // TESTE 2: Alteracao de preco
        System.out.println("\n========== TESTE 2 ==========");

        notebook.alterarPreco(
                ofertaNotebookA,
                3200.00
        );

        // TESTE 3: Alteracao de frete
        System.out.println("\n========== TESTE 3 ==========");

        notebook.alterarFrete(
                ofertaNotebookA,
                "Campina Grande",
                10.00
        );

        // TESTE 4: Produto entra em promocao
        System.out.println("\n========== TESTE 4 ==========");

        notebook.definirPromocao(
                ofertaNotebookA,
                "NOTEBOOK10"
        );

        // TESTE 5: Celular entra em promocao
        System.out.println("\n========== TESTE 5 ==========");

        celular.definirPromocao(
                ofertaCelularB,
                "CELULAR15"
        );
    }
}
