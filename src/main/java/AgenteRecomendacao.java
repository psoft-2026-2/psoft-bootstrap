import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao implements PromocaoObserver {

    private final Map<String, List<Produto>> recomendados = new HashMap<>();

    @Override
    public void aoEntrarEmPromocao(Produto produto) {
        List<Produto> lista =
            recomendados.computeIfAbsent(produto.getCategoria(), c -> new ArrayList<>());
        if (!lista.contains(produto)) {
            lista.add(produto);
        }
        System.out.println("[Recomendação] \"" + produto.getNome()
            + "\" adicionado às recomendações de " + produto.getCategoria());
    }

    public List<Produto> getRecomendados(String categoria) {
        return recomendados.getOrDefault(categoria, new ArrayList<>());
    }
}