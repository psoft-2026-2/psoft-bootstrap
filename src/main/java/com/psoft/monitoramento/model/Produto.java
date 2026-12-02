package com.psoft.monitoramento.model;

/**
 * Representa um produto monitorado pelo sistema.
 *
 * <p>O produto possui apenas os dados de identidade necessários para o
 * monitoramento. Informações específicas de uma loja, como preço e link,
 * pertencem à {@link Oferta}.</p>
 */
public class Produto {

    private final String nome;
    private final String categoria;

    public Produto(String nome, String categoria) {
        validarNome(nome);
        validarCategoria(categoria);

        this.nome = nome;
        this.categoria = categoria;
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do produto deve ser informado."
            );
        }
    }

    private static void validarCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException(
                    "A categoria do produto deve ser informada."
            );
        }
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return "Produto{"
                + "nome='" + nome + '\''
                + ", categoria='" + categoria + '\''
                + '}';
    }
}
