package atividade7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao implements PromocaoObserver {
    private final Map<String, List<Produto>> recomendadosPorCategoria = new HashMap<>();

    @Override
    public void aoEntrarEmPromocao(Produto produto) {
        recomendadosPorCategoria
                .computeIfAbsent(produto.getCategoria(), c -> new ArrayList<>())
                .add(produto);
        System.out.println("[Recomendação] " + produto.getNome()
                + " adicionado aos recomendados da categoria " + produto.getCategoria());
    }

    public List<Produto> getRecomendados(String categoria) {
        return recomendadosPorCategoria.getOrDefault(categoria, new ArrayList<>());
    }
}
