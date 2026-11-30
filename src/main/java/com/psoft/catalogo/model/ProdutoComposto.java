package com.psoft.catalogo.model;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/**
 * Abstração para componentes que podem conter outros produtos.
 *
 * <p>Toda composição deve expor seus componentes por meio de
 * {@link #getComponentes()} e utilizar {@link #validarAdicao(Produto)}
 * antes de alterar sua coleção interna. Dessa forma, a prevenção de
 * ciclos é aplicada da mesma maneira a qualquer implementação de
 * composição, sem depender de uma classe concreta.</p>
 */
public interface ProdutoComposto extends Produto {

    /**
     * Retorna uma visão imutável dos componentes atuais.
     */
    List<Produto> getComponentes();

    void adicionar(Produto componente);

    void remover(Produto componente);

    /**
     * Valida se um componente pode ser adicionado sem criar uma
     * composição circular.
     *
     * <p>Implementações de {@link ProdutoComposto} devem chamar este
     * método antes de adicionar o componente à sua coleção interna.</p>
     */
    default void validarAdicao(Produto componente) {
        if (componente == null) {
            throw new IllegalArgumentException("O componente não pode ser nulo.");
        }

        if (componente == this) {
            throw new IllegalArgumentException(
                    "Um componente composto não pode conter a si mesmo."
            );
        }

        Set<ProdutoComposto> visitados =
                Collections.newSetFromMap(new IdentityHashMap<>());

        if (componente instanceof ProdutoComposto composto
                && contem(composto, this, visitados)) {
            throw new IllegalArgumentException(
                    "A composição informada criaria um ciclo entre componentes."
            );
        }
    }

    /**
     * Verifica, por identidade, se o produto informado pertence a esta
     * composição. A travessia considera qualquer implementação de
     * {@link ProdutoComposto} e usa um conjunto de visitados para não
     * entrar em recursão infinita diante de uma estrutura inválida.
     */
    default boolean contem(Produto produto) {
        Set<ProdutoComposto> visitados =
                Collections.newSetFromMap(new IdentityHashMap<>());

        return contem(this, produto, visitados);
    }

    private static boolean contem(
            ProdutoComposto composto,
            Produto produto,
            Set<ProdutoComposto> visitados
    ) {
        if (!visitados.add(composto)) {
            return false;
        }

        for (Produto componente : composto.getComponentes()) {
            if (componente == produto) {
                return true;
            }

            if (componente instanceof ProdutoComposto filho
                    && contem(filho, produto, visitados)) {
                return true;
            }
        }

        return false;
    }
}
