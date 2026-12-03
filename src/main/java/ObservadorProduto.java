public interface ObservadorProduto {

    void atualizar(
        Produto produto,
        EventoProduto evento,
        Oferta oferta
    );
}