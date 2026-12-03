public class EmPromocao implements EstadoProduto {
    @Override
    public void encerrarPromocao(Produto p) {
        p.setCodigoPromocional(null);
        p.setEstado(new Disponivel());
    }
    @Override
    public void tornarIndisponivel(Produto p) {
        p.setCodigoPromocional(null);
        p.setEstado(new Indisponivel());
    }
    @Override public String nome() { return "EM_PROMOCAO"; }
}