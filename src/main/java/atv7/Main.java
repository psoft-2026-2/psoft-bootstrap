package atv7;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        Produto notebook = new Produto("Notebook X", "Informática", "https://loja-a.com/notebook-x");
        Produto fone = new Produto("Fone Y", "Áudio", "https://loja-b.com/fone-y");

        Alerta alertaJoao = new Alerta("joao");
        Alerta alertaMaria = new Alerta("maria");
        AgenteLogistica logistica = new AgenteLogistica(List.of("Nordeste", "Sudeste", "Norte"));
        AgenteRecomendacao recomendacao = new AgenteRecomendacao();

        notebook.addProdutoListener(alertaJoao);
        notebook.addProdutoListener(logistica);
        notebook.addProdutoListener(recomendacao);

        fone.addProdutoListener(alertaMaria);
        fone.addProdutoListener(logistica);
        fone.addProdutoListener(recomendacao);

        System.out.println("== Notebook fica disponível ==");
        notebook.tornarDisponivel();

        System.out.println("\n== Notebook entra em promoção ==");
        notebook.entrarEmPromocao("NOTE10");

        System.out.println("\n== Fone entra em promoção ==");
        fone.entrarEmPromocao("FONE15");

        System.out.println("\n== Maria remove o alerta; fone fica disponível ==");
        fone.removeProdutoListener(alertaMaria);
        fone.tornarDisponivel();
    }
}
