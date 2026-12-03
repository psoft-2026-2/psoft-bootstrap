public class Alerta implements ProdutoObserver {
    private final Usuario usuario;
    private final Produto produto;

    public Alerta(Usuario usuario, Produto produto) {
        this.usuario = usuario;
        this.produto = produto;
    }

    @Override
    public void atualizar(Produto p, TipoEvento evento) {
        switch (evento) {
            case DISPONIVEL -> usuario.receberNotificacao(
                p.getNome() + " está disponível: " + p.getLinkLoja());
            case PROMOCAO -> usuario.receberNotificacao(
                p.getNome() + " em promoção: " + p.getLinkLoja()
                + " | código: " + p.getCodigoPromocional());
        }
    }
}