public class AgenteRecomendacao implements ObservablePromocao {

    @Override
    public void notificaPromocao(Produto produto) {
        atualizaRecomendacoes(produto);
    }

    public void atualizaRecomendacoes(Produto produto) {
        System.out.println("Atualizando a lista de recomendados com "
                + produto.getNome() + " (loja: " + produto.getLoja() + ")");
    }
}
