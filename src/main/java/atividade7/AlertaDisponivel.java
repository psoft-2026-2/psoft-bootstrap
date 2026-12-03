package atividade7;

public class AlertaDisponivel implements ProdutoObserver {

    private final Usuario usuario;
    private final Produto produto;

    public AlertaDisponivel(Usuario usuario, Produto produto) {
        this.usuario = usuario;
        this.produto = produto;
    }

    @Override
    public void atualizar(ProdutoEvent produtoEvent) {
        if (produtoEvent.getTipo() != TipoEvento.DISPONIVEL || produtoEvent.getProduto() != produto) {
            return;
        }
        usuario.receber("O produto " + produto.getNome() + " esta disponivel! Link: " + produto.getLink());
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Produto getProduto() {
        return produto;
    }
}
