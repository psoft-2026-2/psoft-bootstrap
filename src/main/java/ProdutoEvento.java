public class ProdutoEvento {

    private Produto produto;
    private TipoEvento tipo;
    private String link;
    private String codigoPromocional;

    public ProdutoEvento(
            Produto produto,
            TipoEvento tipo,
            String link,
            String codigoPromocional) {

        this.produto = produto;
        this.tipo = tipo;
        this.link = link;
        this.codigoPromocional = codigoPromocional;
    }

    public Produto getProduto() {
        return produto;
    }

    public TipoEvento getTipo() {
        return tipo;
    }

    public String getLink() {
        return link;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}
