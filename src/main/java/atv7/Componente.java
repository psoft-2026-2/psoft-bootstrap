package atv7;

public interface Componente {

    String produtoDisponivel(ProdutoEvent p);

    String promocaoProduto(ProdutoEvent p);

    int getId();
}
