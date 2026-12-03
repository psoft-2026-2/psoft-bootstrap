package atv7;

public abstract class ComponenteAdapter implements Componente {

    @Override
    public String produtoDisponivel(ProdutoEvent p) {
        return "";
    }

    @Override
    public String promocaoProduto(ProdutoEvent p) {
        return "";
    }
}
