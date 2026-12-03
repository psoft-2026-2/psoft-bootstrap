package atividade7;

public class AlertaPromocao implements ProdutoObserver {

    private final Usuario usuario;
    private final Produto produto;

    public AlertaPromocao(Usuario usuario, Produto produto) {
        this.usuario = usuario;
        this.produto = produto;
    }

    @Override
    public void atualizar(ProdutoEvent produtoEvent) {
        if (produtoEvent.getTipo() != TipoEvento.PROMOCAO || produtoEvent.getProduto() != produto) {
            return;
        }
        usuario.receber("O produto " + produto.getNome() + " entrou em promocao! Link: " + produto.getLink()
                + " | Codigo promocional: " + produtoEvent.getCodigo());
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Produto getProduto() {
        return produto;
    }
}
