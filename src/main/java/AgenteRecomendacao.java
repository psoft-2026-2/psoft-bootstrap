import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao extends ProdutoAdapter {

    private final Map<String, List<Produto>> recomendadosPorCategoria;

    public AgenteRecomendacao() {
        this.recomendadosPorCategoria = new HashMap<>();
    }

    @Override
    public void produtoEmPromocao(ProdutoEvent event) {
        Produto produto = event.getProduto();
        String categoria = produto.getCategoria();
        List<Produto> listaCategoria = recomendadosPorCategoria.get(categoria);
        if (listaCategoria == null) {
            listaCategoria = new ArrayList<>();
            recomendadosPorCategoria.put(categoria, listaCategoria);
        }
        if (!listaCategoria.contains(produto)) {
            listaCategoria.add(produto);
        }
    }

    public List<Produto> consultarRecomendados(String categoria) {
        List<Produto> recomendados = recomendadosPorCategoria.get(categoria);
        if (recomendados == null) {
            return new ArrayList<>();
        }
        return recomendados;
    }
}
