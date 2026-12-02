package atv7;

public class AgenteRecomendacao implements Observer {

    @Override
    public void atualizar(EventoProduto evento) {
        if (evento.getTipo() == TipoEvento.PROMOCAO) {
            atualizarRecomendacoes(evento.getProduto());
        }
    }

    public void atualizarRecomendacoes(Produto p) {
        System.out.println("[Recomendacao] Atualizando recomendados da categoria '"
                + p.getCategoria() + "' com: " + p.getNome());
    }
}
