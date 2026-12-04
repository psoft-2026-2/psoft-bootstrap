public class AgenteRecomendacao extends ProdutoAdapter {
    private int id;

    public AgenteRecomendacao(int id) {
        this.id = id;
    }

    @Override
    public void notificaPromocao(ProdutoEvent PE) {
        System.out.println("Agente de recomendação " + id + " recebeu a promoção " + PE.getCodigoPromocao() + ": " + PE.getLink());
    }

    public int getId() {
        return id;
    }
}
