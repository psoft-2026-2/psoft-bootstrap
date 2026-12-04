public class Evento {
    private String tipo;
    private Produto produto;

    public Evento(Produto p, String tipo) {
        this.produto = p;
        this.tipo = tipo;
    }

    public Produto getProduto() {
        return produto;
    }

    public String getTipo() {
        return tipo;
    }
}
