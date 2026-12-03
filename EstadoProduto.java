public interface EstadoProduto {
    default void tornarDisponivel(Produto p) {
        throw new IllegalStateException("Transição inválida a partir de " + nome());
    }
    default void iniciarPromocao(Produto p, String codigoPromocional) {
        throw new IllegalStateException("Transição inválida a partir de " + nome());
    }
    default void encerrarPromocao(Produto p) {
        throw new IllegalStateException("Transição inválida a partir de " + nome());
    }
    default void tornarIndisponivel(Produto p) {
        throw new IllegalStateException("Transição inválida a partir de " + nome());
    }
    String nome();
}