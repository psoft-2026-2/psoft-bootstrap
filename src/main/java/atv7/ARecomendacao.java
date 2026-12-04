package atv7;

public class ARecomendacao extends ProdutoAdapter {

    private final int id;

    public ARecomendacao(int id) {
        this.id = id;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void alertaPromocao(ProdutoEvent prod) {
        System.out.println("[Recomendação " + id + "] Produto em promoção em " + prod.getLink()
                + " (cupom " + prod.getCupom() + "). ");
    }
}
