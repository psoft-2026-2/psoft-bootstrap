package br.edu.psoft.atividade7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class AgenteRecomendacao implements ObservadorPromocao {
    private final Map<Categoria, Set<Produto>> recomendadosPorCategoria = new LinkedHashMap<>();

    public synchronized void monitorar(Produto produto) {
        Produto observado = Objects.requireNonNull(produto, "O produto é obrigatório.");
        observado.registrarObservadorPromocao(this);
        if (observado.temOfertaEmPromocao()) {
            adicionarRecomendacao(observado);
        }
    }

    @Override
    public synchronized void produtoEntrouEmPromocao(Produto produto, Oferta oferta) {
        adicionarRecomendacao(produto);
    }

    @Override
    public synchronized void produtoSaiuDaPromocao(Produto produto, Oferta oferta) {
        if (!produto.temOfertaEmPromocao()) {
            Set<Produto> produtos = recomendadosPorCategoria.get(produto.getCategoria());
            if (produtos != null) {
                produtos.remove(produto);
                if (produtos.isEmpty()) {
                    recomendadosPorCategoria.remove(produto.getCategoria());
                }
            }
        }
    }

    public synchronized List<Produto> produtosRecomendados(Categoria categoria) {
        Objects.requireNonNull(categoria, "A categoria é obrigatória.");
        Set<Produto> produtos = recomendadosPorCategoria.get(categoria);
        if (produtos == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(new ArrayList<>(produtos));
    }

    private void adicionarRecomendacao(Produto produto) {
        recomendadosPorCategoria
                .computeIfAbsent(produto.getCategoria(), chave -> new LinkedHashSet<>())
                .add(produto);
    }
}
