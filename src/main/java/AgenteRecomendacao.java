import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AgenteRecomendacao implements ObservadorPromocao {
    private final Map<String, List<Produto>> recomendadosPorCategoria = new HashMap<>();

    @Override
    public void produtoEmPromocao(Produto p) {
        List<Produto> lista = recomendadosPorCategoria.computeIfAbsent(p.getCategoria(), c -> new ArrayList<>());
        if (!lista.contains(p)) lista.add(p);
        System.out.println("[Recomendação] " + p.getNome() + " adicionado às recomendações de " + p.getCategoria());
    }

    public List<Produto> getRecomendados(String categoria) {
        return List.copyOf(recomendadosPorCategoria.getOrDefault(categoria, List.of()));
    }
}
