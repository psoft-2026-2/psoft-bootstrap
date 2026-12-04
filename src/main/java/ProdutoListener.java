public interface ProdutoListener {
    void notificaDisponivel(ProdutoEvent e);

    void notificaPromocional(ProdutoEvent e);
}
