import java.util.HashMap;
import java.util.Map;

public class AgenteRecomendacao extends ListenerAdapter {

    private Map<String, String> produtosRecomendados;

    public AgenteRecomendacao() {
        this.produtosRecomendados = new HashMap<>();
    }

    @Override
    public void notificaPromocao(ProdutoEvent p) {
        produtosRecomendados.put(p.getLink(), p.getCupomDesconto());
    }
}
