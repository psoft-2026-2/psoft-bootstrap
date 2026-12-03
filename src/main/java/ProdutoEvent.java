public class ProdutoEvent {

    private final Produto source;
    private final String link;
    private final String codigoPromocional;

    public ProdutoEvent(Produto p, String link, String codigo) {
        this.source = p;
        this.link = link;
        this.codigoPromocional = codigo;
    }

    public Produto getSource() {
        return source;
    }

    public String getLink() {
        return link;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}
