import java.util.*;

public class AgenteRecomendacao implements ProdutoObserver {
    private final Map<String, List<Produto>> recomendados = new HashMap<>();

    @Override
    public void atualizar(Produto p, TipoEvento evento) {
        recomendados.computeIfAbsent(p.getCategoria(), c -> new ArrayList<>());
        List<Produto> lista = recomendados.get(p.getCategoria());
        if (!lista.contains(p)) lista.add(p);
        System.out.println("[Recomendação] Lista de '" + p.getCategoria()
            + "' atualizada com " + p.getNome());
    }

    public List<Produto> getRecomendados(String categoria) {
        return recomendados.getOrDefault(categoria, List.of());
    }
}