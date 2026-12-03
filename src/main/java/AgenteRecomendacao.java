public class AgenteRecomendacao extends InterresadoAdapter {
    @Override
    public void produtoEmPromocao(InformacoesEvento evento) {
        atualizarRecomendacoes(evento.getProduto());
    }

    private void atualizarRecomendacoes(Produto produto) {
        System.out.printf("Recomendação: adição de %s à lista da categoria %s (simulação).%n",
                produto.getNome(), produto.getCategoria());
    }
}
