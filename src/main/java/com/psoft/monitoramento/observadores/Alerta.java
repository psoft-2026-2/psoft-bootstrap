package com.psoft.monitoramento.observadores;

import com.psoft.monitoramento.evento.EventoProduto;
import com.psoft.monitoramento.model.Notificacao;
import com.psoft.monitoramento.model.Usuario;
import com.psoft.monitoramento.observer.ObservadorProduto;

/**
 * Observador que associa um usuário a um produto monitorado.
 *
 * <p>Cada evento recebido é convertido em uma {@link Notificacao} e
 * entregue ao usuário do alerta. Eventos de outros produtos são ignorados.</p>
 */
public class Alerta implements ObservadorProduto {

    private final Usuario usuario;
    private final ProdutoMonitorado produtoMonitorado;

    public Alerta(
            Usuario usuario,
            ProdutoMonitorado produtoMonitorado
    ) {
        if (usuario == null) {
            throw new IllegalArgumentException(
                    "O usuário do alerta deve ser informado."
            );
        }

        if (produtoMonitorado == null) {
            throw new IllegalArgumentException(
                    "O produto monitorado do alerta deve ser informado."
            );
        }

        this.usuario = usuario;
        this.produtoMonitorado = produtoMonitorado;
    }

    @Override
    public void atualizar(EventoProduto evento) {
        if (evento == null) {
            throw new IllegalArgumentException(
                    "O evento recebido pelo alerta deve ser informado."
            );
        }

        if (evento.getProduto() != produtoMonitorado.getProduto()) {
            return;
        }

        usuario.receberNotificacao(Notificacao.de(evento));
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public ProdutoMonitorado getProdutoMonitorado() {
        return produtoMonitorado;
    }

    @Override
    public String toString() {
        return "Alerta{"
                + "usuario=" + usuario.getNome()
                + ", produto=" + produtoMonitorado.getProduto().getNome()
                + '}';
    }
}
