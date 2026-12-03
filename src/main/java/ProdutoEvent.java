public class ProdutoEvent {
    private Produto produto;
    private String link;
    private String codigoPromocional;

    public ProdutoEvent(Produto produto, String link, String codigoPromocional) {
        this.produto = produto;
        this.link = link;
        this.codigoPromocional = codigoPromocional;
    }

    public Produto getProduto() {
        return produto;
    }

    public String getLink() {
        return link;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}
