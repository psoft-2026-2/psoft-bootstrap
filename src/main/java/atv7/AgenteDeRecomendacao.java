package atv7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Ao saber que um produto entrou em promoção, atualiza as recomendações da categoria. */
public class AgenteDeRecomendacao extends ProdutoAdapter {

    private final Map<String, List<ProdutoSource>> recomendadosPorCategoria = new HashMap<>();

    @Override
    public void produtoEmPromocao(ProdutoEvent evento) {
        atualizarListaDeProdutos(evento.getProduto());
    }

    private void atualizarListaDeProdutos(ProdutoSource produto) {
        List<ProdutoSource> lista = recomendadosPorCategoria
                .computeIfAbsent(produto.getCategoria(), c -> new ArrayList<>());
        if (!lista.contains(produto)) {
            lista.add(produto);
        }
        System.out.println("[Recomendação] " + produto.getCategoria() + ": " + lista);
    }

    public List<ProdutoSource> getRecomendados(String categoria) {
        return Collections.unmodifiableList(
                recomendadosPorCategoria.getOrDefault(categoria, List.of()));
    }
}
