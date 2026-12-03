public interface ProdutoObserver {
    default void aoFicarDisponivel(Produto produto) {}
    default void aoEntrarEmPromocao(Produto produto) {}
}