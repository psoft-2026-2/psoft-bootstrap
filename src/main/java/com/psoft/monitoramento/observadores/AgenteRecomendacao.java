package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Produto;
import com.psoft.monitoramento.observer.ObservadorProduto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Observador responsável por atualizar a lista de produtos recomendados
 * quando um produto entra em promoção.
 *
 * <p>As recomendações são agrupadas pela categoria informada pelo próprio
 * {@link Produto}. O agente não cria categorias e não remove produtos
 * quando uma promoção termina, pois esse comportamento não está definido
 * no enunciado.</p>
 */
public class AgenteRecomendacao implements ObservadorProduto {

    private final Map<String, List<Produto>> recomendadosPorCategoria;

    public AgenteRecomendacao() {
        this.recomendadosPorCategoria = new LinkedHashMap<>();
    }

    @Override
    public void atualizar(EventoProduto evento) {
        if (evento == null) {
            throw new IllegalArgumentException(
                    "O evento recebido pelo agente de recomendação deve ser"
                    + " informado."
            );
        }

        if (evento.getTipo() != TipoEventoProduto.PRODUTO_EM_PROMOCAO) {
            return;
        }

        Produto produto = evento.getProduto();
        List<Produto> recomendados = recomendadosPorCategoria.computeIfAbsent(
                produto.getCategoria(),
                categoria -> new ArrayList<>()
        );

        if (!recomendados.contains(produto)) {
            recomendados.add(produto);
        }
    }

    /**
     * Retorna uma cópia não modificável das recomendações agrupadas por
     * categoria. As listas internas também não podem ser alteradas
     * externamente.
     */
    public Map<String, List<Produto>> getRecomendadosPorCategoria() {
        Map<String, List<Produto>> copia = new LinkedHashMap<>();

        for (Map.Entry<String, List<Produto>> entrada
                : recomendadosPorCategoria.entrySet()) {
            copia.put(entrada.getKey(), List.copyOf(entrada.getValue()));
        }

        return Collections.unmodifiableMap(copia);
    }

    @Override
    public String toString() {
        return "AgenteRecomendacao{"
                + "categorias=" + recomendadosPorCategoria.size()
                + '}';
    }
}
