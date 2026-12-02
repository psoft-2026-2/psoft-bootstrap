package com.psoft.monitoramento.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa um usuário do sistema de monitoramento.
 *
 * <p>O usuário mantém o histórico das notificações recebidas. A coleção
 * interna não é exposta diretamente; a consulta retorna uma cópia não
 * modificável.</p>
 */
public class Usuario {

    private final String nome;
    private final List<Notificacao> notificacoes;

    public Usuario(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do usuário deve ser informado."
            );
        }

        this.nome = nome;
        this.notificacoes = new ArrayList<>();
    }

    public void receberNotificacao(Notificacao notificacao) {
        if (notificacao == null) {
            throw new IllegalArgumentException(
                    "A notificação deve ser informada."
            );
        }

        notificacoes.add(notificacao);
    }

    public String getNome() {
        return nome;
    }

    public List<Notificacao> getNotificacoes() {
        return List.copyOf(notificacoes);
    }

    @Override
    public String toString() {
        return "Usuario{"
                + "nome='" + nome + '\''
                + ", notificacoes=" + notificacoes.size()
                + '}';
    }
}
