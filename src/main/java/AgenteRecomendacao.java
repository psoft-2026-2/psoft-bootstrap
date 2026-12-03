import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao implements ObservadorPromocao {
    private Map<String, List<Produto>> recomendadosPorCategoria;

    public AgenteRecomendacao() {
        this.recomendadosPorCategoria = new HashMap<>();
    }

    @Override
    public void notificarPromocao(Produto produto) {
        String categoria = produto.getCategoria();
        recomendadosPorCategoria.putIfAbsent(categoria, new ArrayList<>());

        List<Produto> listaCategoria = recomendadosPorCategoria.get(categoria);
        if (!listaCategoria.contains(produto)) {
            listaCategoria.add(produto);
        }

        System.out.println("[Agente de Recomendação] Lista da categoria '" + categoria
                + "' atualizada com o produto promocional: " + produto.getNome());
    }

    public List<Produto> getRecomendados(String categoria) {
        List<Produto> lista = recomendadosPorCategoria.getOrDefault(categoria, Collections.emptyList());
        return Collections.unmodifiableList(lista);
    }
}