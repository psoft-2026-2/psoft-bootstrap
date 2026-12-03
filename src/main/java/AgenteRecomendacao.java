public class AgenteRecomendacao extends ProdutoAdapter {

    @Override
    public void produtoEmPromocao(ProdutoEvent e) {
        System.out.println(
            "[Recomendação] Produto em promoção: "
            + e.getSource().getNome()
        );

        System.out.println(
            "Atualizando a lista de produtos recomendados "
            + "para diferentes categorias."
        );
    }
}