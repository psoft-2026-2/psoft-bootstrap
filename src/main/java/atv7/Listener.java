package atv7;

/**
 * Observer: recebe o ProdutoEvent quando um produto fica disponível ou entra em promoção.
 */
public interface Listener {

    void produtoDisponivel(ProdutoEvent s);

    void produtoPromocao(ProdutoEvent s);
}
