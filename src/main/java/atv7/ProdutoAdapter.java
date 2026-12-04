package atv7;

/**
 * Implementação vazia de ProdutoListener, para que cada observador
 * sobrescreva apenas os eventos que lhe interessam.
 */
public abstract class ProdutoAdapter implements ProdutoListener {

    @Override
    public void produtoDisponivel(ProdutoEvent evento) { }

    @Override
    public void produtoEmPromocao(ProdutoEvent evento) { }
}
