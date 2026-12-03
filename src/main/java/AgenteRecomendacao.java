public class AgenteRecomendacao extends ObservadorAdapter {

    @Override
    public void produtoPromo(Produto p) {
        System.out.println("[Recomendação] " + p.getNome()
                + " em promoção: atualizando lista de produtos recomendados");
    }
}