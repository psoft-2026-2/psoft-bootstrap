public class AgenteRecomendacao extends InteressadoAbstrato{

    public AgenteRecomendacao() {
    }

    @Override
    public void recebeNotfPromocao(ProdutoPromocaoEvent evento) {
        System.out.println("Produto em promoção: " + evento.getLink()
                + ". Atualizando a lista de recomendadso.");
    }
}
