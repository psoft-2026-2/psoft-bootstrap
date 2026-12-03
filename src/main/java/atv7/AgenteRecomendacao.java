package atv7;

/**
 * Só se interessa por promoções: estende o adapter e sobrescreve apenas esse evento.
 */
public class AgenteRecomendacao extends ProdutoAdapter {

    @Override
    public void produtoPromocao(ProdutoEvent s) {
        System.out.println("[Recomendação] Atualizando a lista de produtos recomendados com " + s.getNome() + ".");
    }
}
