public class AlertaUsuario implements ObservableDisponibilidade, ObservablePromocao {

    private Usuario user;
    private Produto produto;
    private String link;

    public AlertaUsuario(Usuario user, Produto produto) {
        this.user = user;
        this.produto = produto;
        this.link = produto.getUrl();
    }

    @Override
    public void notificaDisponivel(Produto produto) {
        System.out.println(user.getNome() + ", o produto " + produto.getNome()
                + " está disponível em " + produto.getLoja()
                + ". Link: " + link);
    }

    @Override
    public void notificaPromocao(Produto produto) {
        System.out.println(user.getNome() + ", o produto " + produto.getNome()
                + " entrou em promoção em " + produto.getLoja()
                + ". Link: " + link
                + " | Código promocional: " + produto.getCodigoPromocional());
    }
}
