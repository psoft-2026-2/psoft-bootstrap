package com.psoft.monitoramento.model;

/**
 * Representa uma loja online onde produtos são comercializados.
 */
public class Loja {

    private final String nome;

    public Loja(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome da loja deve ser informado."
            );
        }

        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Loja{"
                + "nome='" + nome + '\''
                + '}';
    }
}
