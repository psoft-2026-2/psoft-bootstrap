package atv7;

/**
 * Alerta do usuário: interessado nos dois eventos, por isso implementa Listener diretamente.
 */
public class ProdutoListener implements Listener {
    private String usuario;

    public ProdutoListener(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public void produtoDisponivel(ProdutoEvent s) {
        System.out.println("[" + usuario + "] " + s.getNome() + " está disponível! Acesse: " + s.getLink());
    }

    @Override
    public void produtoPromocao(ProdutoEvent s) {
        System.out.println("[" + usuario + "] " + s.getNome() + " entrou em promoção! Acesse: " + s.getLink()
                + " | Código promocional: " + s.getCodigoPromocional());
    }

    public String getUsuario() {
        return usuario;
    }
}
