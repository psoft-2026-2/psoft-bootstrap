package monitoramento;

public class ProdutoEvent {

    private final Produto produto;
    private final String codigoPromocional;

    public ProdutoEvent(Produto produto, String codigoPromocional) {
        this.produto = produto;
        this.codigoPromocional = codigoPromocional;
    }

    public Produto getProduto() {
        return produto;
    }

    public String getLink() {
        return produto.getLink();
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}
