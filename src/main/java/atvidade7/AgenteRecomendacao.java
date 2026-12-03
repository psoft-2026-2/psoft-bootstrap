package atvidade7;

public class AgenteRecomendacao  implements  Observador{

    @Override
    public void atualizar(EventoProduto e) {
        if (e.getTipoEvento() == TipoEvento.PROMOCAO) {
            System.out.println("[Agente de Recomendação] Produto '" + e.getProduto().getNome()
                    + "' entrou em promoção. Atualizando lista de produtos recomendados.");
        }
    }
    
}
