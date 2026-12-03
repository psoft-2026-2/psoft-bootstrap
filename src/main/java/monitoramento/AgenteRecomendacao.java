package monitoramento;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao extends AgenteAdapter {

    private final Map<String, List<Produto>> recomendadosPorCategoria = new HashMap<>();

    @Override
    public void notificarPromocao(ProdutoEvent evento) {
        atualizarLista(evento.getProduto());
    }

    public void atualizarLista(Produto produto) {
        List<Produto> recomendados = recomendadosPorCategoria
                .computeIfAbsent(produto.getCategoria(), c -> new ArrayList<>());
        if (!recomendados.contains(produto)) {
            recomendados.add(produto);
        }
        System.out.println("[Recomendação] " + produto.getNome() + " recomendado em " + produto.getCategoria());
    }

    public List<Produto> getRecomendados(String categoria) {
        return List.copyOf(recomendadosPorCategoria.getOrDefault(categoria, List.of()));
    }
}
