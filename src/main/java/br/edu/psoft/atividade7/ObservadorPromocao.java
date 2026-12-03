package br.edu.psoft.atividade7;

public interface ObservadorPromocao {
    void produtoEntrouEmPromocao(Produto produto, Oferta oferta);

    default void produtoSaiuDaPromocao(Produto produto, Oferta oferta) {
    }
}
