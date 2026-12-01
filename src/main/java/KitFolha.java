public class KitFolha implements Kit {

    private Produto produto;

    public KitFolha(Produto produto) {
        this.produto = produto;
    }

    @Override
    public void addProduto(Produto produto) {
        throw new UnsupportedOperationException("KitFolha nao aceita produtos");
    }

    @Override
    public double calculaPreco() {
        return produto.getPreco();
    }

    public Produto getProduto() {
        return produto;
    }
}
