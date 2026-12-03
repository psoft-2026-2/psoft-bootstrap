public class AlertaUsuario implements ProdutoObserver {
    private final Usuario usuario;
    private final TipoAlerta tipo;

    public AlertaUsuario(Usuario usuario, TipoAlerta tipo) {
        this.usuario = usuario;
        this.tipo = tipo;
    }

    @Override
    public void aoFicarDisponivel(Produto p) {
        if (tipo == TipoAlerta.DISPONIBILIDADE) {
            usuario.receberNotificacao(p.getNome() + " está disponível! Link: " + p.getLinkLoja());
        }
    }

    @Override
    public void aoEntrarEmPromocao(Produto p) {
        if (tipo == TipoAlerta.PROMOCAO) {
            usuario.receberNotificacao(p.getNome() + " entrou em promoção (R$ " + p.getPreco()
                    + ")! Link: " + p.getLinkLoja() + " | Código: " + p.getCodigoPromocional());
        }
    }
}