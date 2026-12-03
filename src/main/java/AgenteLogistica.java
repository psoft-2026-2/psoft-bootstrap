public class AgenteLogistica implements ObservadorProduto {

    @Override
    public void atualizar(
        Produto produto,
        EventoProduto evento,
        Oferta oferta
    ) {

        if (evento instanceof ProdutoDisponivel) {
            calcularMelhorEntrega(produto, oferta);
        }
    }

    public void calcularMelhorEntrega(
        Produto produto,
        Oferta oferta
    ) {

        System.out.println(
            "\nAgente de Logistica: calculando entrega para "
            + produto.getNome()
        );

        System.out.println(
            "Loja: " + oferta.getLoja().getNome()
        );

        System.out.println(
            "Frete: R$ " + oferta.getFrete()
        );
    }
}