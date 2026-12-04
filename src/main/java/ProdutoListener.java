public abstract class ProdutoListener {
    public abstract int getId();

    public abstract void notificaPromocao(ProdutoEvent PE);

    public abstract void notificaDisponibilidade(ProdutoEvent PE);
}
