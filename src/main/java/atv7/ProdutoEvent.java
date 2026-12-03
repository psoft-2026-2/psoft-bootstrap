package atv7;

public class ProdutoEvent {

    private final Produto fonte;
    private final String link;
    private final String codigoPromocional;

    public ProdutoEvent(Produto fonte, String link) {
        this(fonte, link, null);
    }

    public ProdutoEvent(Produto fonte, String link, String codigoPromocional) {
        this.fonte = fonte;
        this.link = link;
        this.codigoPromocional = codigoPromocional;
    }

    public Produto getFonte() {
        return fonte;
    }

    public String getLink() {
        return link;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}
