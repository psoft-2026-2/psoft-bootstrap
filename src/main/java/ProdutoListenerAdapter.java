// Não faz nada
public abstract class ProdutoListenerAdapter implements ProdutoListener {

    @Override
    public void produtoDisponivel(ProdutoEvent p) {}

    @Override
    public void produtoEmPromocao(ProdutoEvent p) {}
}
