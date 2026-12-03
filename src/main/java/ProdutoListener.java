public interface ProdutoListener {

    void produtoDisponivel(ProdutoEvent event);

    void produtoEmPromocao(ProdutoEvent event);
}
