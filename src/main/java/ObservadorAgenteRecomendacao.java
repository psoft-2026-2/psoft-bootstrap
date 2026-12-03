import java.util.ArrayList;
import java.util.List;

public class ObservadorAgenteRecomendacao extends ObservadorAdapter {
    private String id;
    private List<String> produtosRecomendados;

    public ObservadorAgenteRecomendacao(String id) {
        this.id = id;
        this.produtosRecomendados = new ArrayList<>();
    }

    @Override
    public void produtoAlertaCodigoPromo(Alteracao alteracao) {
        if (!produtosRecomendados.contains(alteracao.getIdProduto())) {
            produtosRecomendados.add(alteracao.getIdProduto());
        }
    }

    public String getId() {
        return id;
    }

    public List<String> getProdutosRecomendados() {
        return new ArrayList<>(produtosRecomendados);
    }
}
