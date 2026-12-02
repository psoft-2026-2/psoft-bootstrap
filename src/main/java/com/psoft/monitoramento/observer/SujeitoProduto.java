package com.psoft.monitoramento.observer;

/**
 * Contrato do subject que permite registrar e remover observadores.
 */
public interface SujeitoProduto {

    void registrarObservador(ObservadorProduto observador);

    void removerObservador(ObservadorProduto observador);
}
