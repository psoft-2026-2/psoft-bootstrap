public class Indisponivel implements EstadoProduto {
    @Override
    public void tornarDisponivel(Produto p) {
        p.setEstado(new Disponivel());
        p.notificar(TipoEvento.DISPONIVEL);
    }
    @Override public String nome() { return "INDISPONIVEL"; }
}