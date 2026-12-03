import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AgenteRecomendacao implements ProdutoObserver {
    private final Map<String, Set<String>> recomendadosPorCategoria = new HashMap<>();

    @Override
    public void aoEntrarEmPromocao(Produto p) {
        recomendadosPorCategoria
                .computeIfAbsent(p.getCategoria(), c -> new HashSet<>())
                .add(p.getNome());
        System.out.println("[Recomendação] Lista da categoria '" + p.getCategoria()
                + "' atualizada: " + recomendadosPorCategoria.get(p.getCategoria()));
    }
}