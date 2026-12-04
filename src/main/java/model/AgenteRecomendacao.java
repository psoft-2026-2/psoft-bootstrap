import java.util.LinkedHashMap;
import java.util.Map;

public class AgenteRecomendacao implements ObserverPromo {

    private final Map<String, Produto> produtosRecomendados = new LinkedHashMap<>();

    // Quando um produto entra em promoção, ele passa a fazer parte da lista de recomendados.
    @Override
    public String notificaPromocao(Produto produto) {
        atualizaLista(produto);
        return "[Agente de recomendação] Lista de recomendados atualizada com \"" + produto.getNome()
                + "\" (código promocional " + produto.getCodigoPromo() + "). Total de recomendados: "
                + produtosRecomendados.size() + ".";
    }

    public Map<String, Produto> atualizaLista(Produto produto) {
        produtosRecomendados.put(produto.getNome(), produto);
        return Map.copyOf(produtosRecomendados);
    }

    public Map<String, Produto> getProdutosRecomendados() {
        return Map.copyOf(produtosRecomendados);
    }
}
