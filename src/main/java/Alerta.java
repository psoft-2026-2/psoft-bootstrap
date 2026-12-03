public class Alerta implements DisponibilidadeObserver, PromocaoObserver {

    private final Usuario usuario;
    private final Produto produto;

    public Alerta(Usuario usuario, Produto produto) {
        this.usuario = usuario;
        this.produto = produto;
    }

    @Override
    public void aoFicarDisponivel(Produto p) {
        usuario.receberNotificacao(
            "O produto \"" + p.getNome() + "\" está disponível! Acesse: " + p.getLink());
    }

    @Override
    public void aoEntrarEmPromocao(Produto p) {
        usuario.receberNotificacao(
            "O produto \"" + p.getNome() + "\" entrou em promoção! Acesse: " + p.getLink()
            + " | Código promocional: " + p.getCodigoPromocional());
    }

    public Usuario getUsuario() { return usuario; }
    public Produto getProduto() { return produto; }
}