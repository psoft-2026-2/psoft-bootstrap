public class Alerta implements ObservadorProduto {

    private Usuario usuario;
    private Produto produto;

    public Alerta(Usuario usuario, Produto produto) {
        this.usuario = usuario;
        this.produto = produto;
    }

    @Override
    public void atualizar(
        Produto produto,
        EventoProduto evento,
        Oferta oferta
    ) {

        if (evento instanceof ProdutoDisponivel) {

            Notificacao notificacao = new Notificacao(
                produto.getNome() + " esta disponivel!",
                oferta.getLink(),
                null
            );

            usuario.receberNotificacao(notificacao);
        }

        if (evento instanceof ProdutoEmPromocao) {

            Notificacao notificacao = new Notificacao(
                produto.getNome() + " entrou em promocao!",
                oferta.getLink(),
                oferta.getCodigoPromocional()
            );

            usuario.receberNotificacao(notificacao);
        }
    }
}