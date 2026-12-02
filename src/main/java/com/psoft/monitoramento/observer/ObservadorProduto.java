package com.psoft.monitoramento.observer;

import com.psoft.monitoramento.evento.EventoProduto;

/**
 * Contrato dos componentes interessados em eventos de monitoramento.
 */
public interface ObservadorProduto {

    void atualizar(EventoProduto evento);
}
