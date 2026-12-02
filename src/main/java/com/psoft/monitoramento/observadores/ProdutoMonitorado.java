package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.evento.TipoEventoProduto;
import com.psoft.monitoramento.model.Oferta;
import com.psoft.monitoramento.model.Produto;
import com.psoft.monitoramento.observer.ObservadorProduto;
import com.psoft.monitoramento.observer.SujeitoProduto;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject concreto do padrão Observer para um produto monitorado.
 *
 * <p>Mantém as ofertas associadas ao produto e os observadores interessados
 * nos eventos gerados por essas ofertas. As notificações são síncronas e
 * usam uma cópia da lista de observadores, permitindo que um observador se
 * registre ou seja removido durante uma notificação sem causar
 * {@link java.util.ConcurrentModificationException}.</p>
 */
public class ProdutoMonitorado implements SujeitoProduto {

    private final Produto produto;
    private final List<Oferta> ofertas;
    private final List<ObservadorProduto> observadores;

    public ProdutoMonitorado(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException(
                    "O produto monitorado deve ser informado."
            );
        }

        this.produto = produto;
        this.ofertas = new ArrayList<>();
        this.observadores = new ArrayList<>();
    }

    public void registrarOferta(Oferta oferta) {
        validarOfertaNaoNula(oferta);
        validarProdutoDaOferta(oferta);

        if (ofertas.contains(oferta)) {
            throw new IllegalArgumentException(
                    "A oferta já está associada a este produto monitorado."
            );
        }

        ofertas.add(oferta);
    }

    @Override
    public void registrarObservador(ObservadorProduto observador) {
        validarObservadorNaoNulo(observador);

        if (observadores.contains(observador)) {
            throw new IllegalArgumentException(
                    "O observador já está registrado neste produto monitorado."
            );
        }

        observadores.add(observador);
    }

    @Override
    public void removerObservador(ObservadorProduto observador) {
        validarObservadorNaoNulo(observador);
        observadores.remove(observador);
    }

    /**
     * Atualiza a disponibilidade de uma oferta associada.
     *
     * <p>Somente a transição de indisponível para disponível gera um evento.
     * Atualizações repetidas e a transição para indisponível apenas alteram
     * o estado da oferta.</p>
     */
    public void atualizarDisponibilidade(
            Oferta oferta,
            boolean disponivel
    ) {
        validarOfertaAssociada(oferta);

        boolean estavaDisponivel = oferta.estaDisponivel();
        oferta.atualizarDisponibilidade(disponivel);

        if (!estavaDisponivel && disponivel) {
            notificarObservadores(
                    new EventoProduto(
                            TipoEventoProduto.PRODUTO_DISPONIVEL,
                            oferta,
                            null
                    )
            );
        }
    }

    /**
     * Ativa ou atualiza a promoção de uma oferta associada.
     *
     * <p>Somente a entrada em promoção gera evento. A alteração do código
     * promocional de uma promoção já ativa atualiza o estado da oferta sem
     * emitir um novo evento.</p>
     */
    public void ativarPromocao(
            Oferta oferta,
            String codigoPromocional
    ) {
        validarOfertaAssociada(oferta);

        boolean estavaEmPromocao = oferta.estaEmPromocao();
        oferta.ativarPromocao(codigoPromocional);

        if (!estavaEmPromocao) {
            notificarObservadores(
                    new EventoProduto(
                            TipoEventoProduto.PRODUTO_EM_PROMOCAO,
                            oferta,
                            codigoPromocional
                    )
            );
        }
    }

    /**
     * Encerra a promoção de uma oferta associada sem emitir evento.
     */
    public void encerrarPromocao(Oferta oferta) {
        validarOfertaAssociada(oferta);
        oferta.encerrarPromocao();
    }

    public Produto getProduto() {
        return produto;
    }

    public List<Oferta> getOfertas() {
        return List.copyOf(ofertas);
    }

    private void validarOfertaAssociada(Oferta oferta) {
        validarOfertaNaoNula(oferta);
        validarProdutoDaOferta(oferta);

        if (!ofertas.contains(oferta)) {
            throw new IllegalArgumentException(
                    "A oferta não está associada a este produto monitorado."
            );
        }
    }

    private static void validarOfertaNaoNula(Oferta oferta) {
        if (oferta == null) {
            throw new IllegalArgumentException(
                    "A oferta deve ser informada."
            );
        }
    }

    private void validarProdutoDaOferta(Oferta oferta) {
        if (oferta.getProduto() != produto) {
            throw new IllegalArgumentException(
                    "A oferta não pertence ao produto monitorado."
            );
        }
    }

    private static void validarObservadorNaoNulo(
            ObservadorProduto observador
    ) {
        if (observador == null) {
            throw new IllegalArgumentException(
                    "O observador deve ser informado."
            );
        }
    }

    private void notificarObservadores(EventoProduto evento) {
        for (ObservadorProduto observador : List.copyOf(observadores)) {
            if (observadores.contains(observador)) {
                observador.atualizar(evento);
            }
        }
    }

    @Override
    public String toString() {
        return "ProdutoMonitorado{"
                + "produto=" + produto
                + ", ofertas=" + ofertas
                + ", observadores=" + observadores.size()
                + '}';
    }
}
