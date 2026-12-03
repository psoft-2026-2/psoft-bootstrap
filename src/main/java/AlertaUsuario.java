/**
 * Alerta criado pelo usuario: recebe notificacao de disponibilidade
 * (com o link) e de promocao (com o link e o codigo promocional)
 */
public class AlertaUsuario implements ProdutoListener {

    @Override
    public void notificarDisponivel(ProdutoEvent e) {
        System.out.println("[Alerta Usuario] " + e.getProduto().getNome()
                + " esta disponivel! Acesse: " + e.getLink());
    }

    @Override
    public void notificarEmPromocao(ProdutoEvent e) {
        System.out.println("[Alerta Usuario] " + e.getProduto().getNome()
                + " entrou em promocao! Acesse: " + e.getLink()
                + " | Cupom: " + e.getCodigo());
    }
}