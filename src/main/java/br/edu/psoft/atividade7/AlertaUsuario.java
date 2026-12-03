package br.edu.psoft.atividade7;

import java.util.Objects;

public final class AlertaUsuario
        implements ObservadorDisponibilidade, ObservadorPromocao {
    private final Usuario usuario;
    private final Produto produto;
    private volatile boolean ativo = true;

    AlertaUsuario(Usuario usuario, Produto produto) {
        this.usuario = Objects.requireNonNull(usuario, "O usuário é obrigatório.");
        this.produto = Objects.requireNonNull(produto, "O produto é obrigatório.");
        produto.registrarObservadorDisponibilidade(this);
        produto.registrarObservadorPromocao(this);
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Produto getProduto() {
        return produto;
    }

    public boolean isAtivo() {
        return ativo;
    }

    @Override
    public void produtoDisponivel(Produto produto, Oferta oferta) {
        if (ativo) {
            usuario.receberNotificacao(Notificacao.disponibilidade(produto, oferta));
        }
    }

    @Override
    public void produtoEntrouEmPromocao(Produto produto, Oferta oferta) {
        if (ativo) {
            usuario.receberNotificacao(Notificacao.promocao(produto, oferta));
        }
    }

    void cancelar() {
        if (!ativo) {
            return;
        }
        ativo = false;
        produto.removerObservadorDisponibilidade(this);
        produto.removerObservadorPromocao(this);
    }

    @Override
    public String toString() {
        return "Alerta de " + usuario.getNome() + " para " + produto.getNome()
                + (ativo ? " (ativo)" : " (cancelado)");
    }
}
