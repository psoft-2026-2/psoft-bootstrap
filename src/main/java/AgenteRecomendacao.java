public class AgenteRecomendacao {
    private Sistema sistema;

    public void setSistema(Sistema sistema) {
        this.sistema = sistema;
    }

    private void atualizaRecomendacao(Evento e) {
        System.out.println("Recomendacao: atualizando lista apos promocao de " + e.getProduto().getNome());
        for (Produto p : sistema.listProduto()) {
            if (p.getCupom() != null) {
                System.out.println("  recomendado: " + p.getNome());
            }
        }
    }

    public void notificaDesconto(Evento e) {
        atualizaRecomendacao(e);
    }
}
