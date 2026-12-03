public class AgenteRecomendacao implements ObservadorProduto {

    @Override
    public void atualizar(
        Produto produto,
        EventoProduto evento,
        Oferta oferta
    ) {

        if (evento instanceof ProdutoEmPromocao) {
            atualizarRecomendacoes(
                produto.getCategoria(),
                produto
            );
        }
    }

    public void atualizarRecomendacoes(
        String categoria,
        Produto produto
    ) {

        System.out.println(
            "\nAgente de Recomendacao: atualizando lista."
        );

        System.out.println(
            "Produto: " + produto.getNome()
        );

        System.out.println(
            "Categoria: " + categoria
        );
    }
}