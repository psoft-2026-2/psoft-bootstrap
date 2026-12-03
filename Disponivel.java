public class Disponivel implements EstadoProduto {
    @Override
    public void iniciarPromocao(Produto p, String codigoPromocional) {
        p.setCodigoPromocional(codigoPromocional);
        p.setEstado(new EmPromocao());
        p.notificar(TipoEvento.PROMOCAO);
    }
    @Override
    public void tornarIndisponivel(Produto p) {
        p.setEstado(new Indisponivel());
    }
    @Override public String nome() { return "DISPONIVEL"; }
}