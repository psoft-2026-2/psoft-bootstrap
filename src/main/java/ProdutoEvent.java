public class ProdutoEvent {

    private Produto produto;
    private String codigo;

    public ProdutoEvent(Produto produto, String cod) {
        this.produto = produto;
        this.codigo = cod;
    }

    public Produto getProduto() {
        return this.produto;
    }

    public String getCodigo() {
        return this.codigo;
    }
}
