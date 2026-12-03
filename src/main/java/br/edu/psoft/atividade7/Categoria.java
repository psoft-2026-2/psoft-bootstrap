package br.edu.psoft.atividade7;

import java.util.Locale;
import java.util.Objects;

public final class Categoria implements Comparable<Categoria> {
    private final String nome;

    public Categoria(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da categoria é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getNome() {
        return nome;
    }

    @Override
    public int compareTo(Categoria outra) {
        return nome.compareToIgnoreCase(outra.nome);
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Categoria)) {
            return false;
        }
        Categoria outra = (Categoria) objeto;
        return nome.equalsIgnoreCase(outra.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return nome;
    }
}
