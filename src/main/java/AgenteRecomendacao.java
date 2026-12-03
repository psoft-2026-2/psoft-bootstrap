public class AgenteRecomendacao implements ObservadorPromocao {

    @Override
    public void aoEntrarEmPromocao(Produto p) {
        System.out.println("[AgenteRecomendacao] Produto em promocao: " + p.getNome()
                + " (categoria: " + p.getCategoria() + ")."
                + "\n  Atualizando lista de produtos recomendados para a categoria "
                + p.getCategoria() + " com codigo promocional " + p.getCodigoPromocional());
        atualizarRecomendacoes(p.getCategoria());
    }

    private void atualizarRecomendacoes(String categoria) {
        // atualiza lista de produtos recomendados para a categoria
    }
}
