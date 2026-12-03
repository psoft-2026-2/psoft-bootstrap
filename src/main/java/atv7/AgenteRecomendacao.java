package atv7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao extends ProdutoAdapter {

    private final Map<String, List<Produto>> recomendadosPorCategoria = new LinkedHashMap<>();

    @Override
    public void produtoEmPromocao(ProdutoEvent e) {
        Produto produto = e.getFonte();
        List<Produto> lista = recomendadosPorCategoria
                .computeIfAbsent(produto.getCategoria(), c -> new ArrayList<>());
        if (!lista.contains(produto)) {
            lista.add(produto);
        }
        System.out.println("[Recomendação] Categoria " + produto.getCategoria()
                + " atualizada: " + lista);
    }

    public List<Produto> getRecomendados(String categoria) {
        return List.copyOf(recomendadosPorCategoria.getOrDefault(categoria, List.of()));
    }
}
