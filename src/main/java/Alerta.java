public class Alerta implements ObservadorDisponibilidade, ObservadorPromocao {
    private final Usuario usuario;
    private final Produto produto;

    Alerta(Usuario usuario, Produto produto) {
        if (usuario == null || produto == null)
            throw new IllegalArgumentException("Usuário e produto são obrigatórios");
        this.usuario = usuario;
        this.produto = produto;
        produto.inscreverDisponibilidade(this);
        produto.inscreverPromocao(this);
    }

    @Override
    public void produtoDisponivel(Produto p) {
        usuario.receberNotificacao(p.getNome() + " está disponível na loja "
                + p.getLoja().getNome() + ". Acesse: " + p.getLink());
    }

    @Override
    public void produtoEmPromocao(Produto p) {
        usuario.receberNotificacao(p.getNome() + " entrou em promoção na loja "
                + p.getLoja().getNome() + ". Acesse: " + p.getLink()
                + " | Código promocional: " + p.getCodigoPromocional());
    }

    void desativar() {
        produto.removerDisponibilidade(this);
        produto.removerPromocao(this);
    }

    public Usuario getUsuario() { return usuario; }
    public Produto getProduto() { return produto; }
}
