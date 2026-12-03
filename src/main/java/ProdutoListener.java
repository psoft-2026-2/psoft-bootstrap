/**
 * Interface Observer: quem quiser ser notificado sobre mudancas
 * em um Produto implementa esta interface
 */
public interface ProdutoListener {

    void notificarDisponivel(ProdutoEvent e);

    void notificarEmPromocao(ProdutoEvent e);
}