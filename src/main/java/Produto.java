public interface Produto {

    String getNome();

    String getDescricao();

    double getPreco();

    String descrever(int nivel);

    default String descrever() {
        return descrever(0);
    }

    default boolean contem(Produto produto) {
        return this == produto;
    }
}
