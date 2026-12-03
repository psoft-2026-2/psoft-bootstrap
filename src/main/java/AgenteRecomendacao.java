/**
 * Agente de recomendacao: so se interessa quando o produto entra em promocao
 * para atualizar a lista de produtos recomendados por categoria.
 */
public class AgenteRecomendacao extends AlertaAdapter {

    @Override
    public void notificarEmPromocao(ProdutoEvent e) {
        System.out.println("[Agente Recomendacao] Atualizando lista de recomendados com "
                + e.getProduto().getNome() + " em promocao");
    }
}