package atv7;

public abstract class ProdutoAdapter implements ProdutoListener {

    @Override
    public void alertaDisponivel(ProdutoEvent prod) {
        // Não faz nada
    }

    @Override
    public void alertaPromocao(ProdutoEvent prod) {
        // Não faz nada
    }
}
