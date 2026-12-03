import java.time.LocalDateTime;

public class ProdutoEvent {

    private final Produto produto;
    private final String link;
    private final String codigoPromocional;
    private final LocalDateTime dateTime;

    public ProdutoEvent(Produto produto, String codigoPromocional) {
        this.produto = produto;
        this.link = produto.getLink();
        this.codigoPromocional = codigoPromocional;
        this.dateTime = LocalDateTime.now();
    }

    public ProdutoEvent(Produto produto) {
        this(produto, null);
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

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}
