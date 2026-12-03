package br.edu.psoft.atividade7;

import java.util.Locale;
import java.util.Objects;

public final class Regiao {
    private final String codigo;
    private final String nome;

    public Regiao(String codigo, String nome) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da região é obrigatório.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da região é obrigatório.");
        }
        this.codigo = codigo.trim();
        this.nome = nome.trim();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Regiao)) {
            return false;
        }
        Regiao outra = (Regiao) objeto;
        return codigo.equalsIgnoreCase(outra.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo.toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return nome;
    }
}
