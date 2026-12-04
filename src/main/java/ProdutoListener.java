public interface ProdutoListener {

    void notificaDisponibilidadeProduto(ProdutoEvent p);

    void notificaProdutoPromocao(ProdutoEvent p);
}
