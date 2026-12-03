package atv7;

public class AgenteRecomendacao extends ComponenteAdapter {

    private int id;

    public AgenteRecomendacao(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String promocaoProduto(ProdutoEvent p) {
        return "[Recomendação #" + id + "] Produto em promoção (" + p.getLink()
                + "): atualizando lista de recomendados por categoria.";
    }
}
