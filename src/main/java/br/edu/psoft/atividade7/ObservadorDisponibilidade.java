package br.edu.psoft.atividade7;

public interface ObservadorDisponibilidade {
    void produtoDisponivel(Produto produto, Oferta oferta);

    default void produtoIndisponivel(Produto produto, Oferta oferta) {
    }
}
