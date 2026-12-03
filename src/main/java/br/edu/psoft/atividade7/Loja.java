package br.edu.psoft.atividade7;

import java.util.Locale;
import java.util.Objects;

public final class Loja {
    private final String id;
    private final String nome;

    public Loja(String id, String nome) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("O identificador da loja é obrigatório.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da loja é obrigatório.");
        }
        this.id = id.trim();
        this.nome = nome.trim();
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Loja)) {
            return false;
        }
        Loja outra = (Loja) objeto;
        return id.equalsIgnoreCase(outra.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id.toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return nome;
    }
}
