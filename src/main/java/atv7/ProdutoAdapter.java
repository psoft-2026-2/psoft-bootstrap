package atv7;

/**
 * Implementação vazia de Listener: as subclasses sobrescrevem
 * apenas os eventos que lhes interessam.
 */
public abstract class ProdutoAdapter implements Listener {

    @Override
    public void produtoDisponivel(ProdutoEvent s) {
    }

    @Override
    public void produtoPromocao(ProdutoEvent s) {
    }
}
