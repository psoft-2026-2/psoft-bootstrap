public class AgenteRecomendacao extends ProdutoAdapter {
    @Override
    public void produtoEmPromocao(ProdutoEvent e) {
        atualizarRecomendacoes();
    }

    private void atualizarRecomendacoes() {
        System.out.println("Atualizando recomendações.");
    }
}
