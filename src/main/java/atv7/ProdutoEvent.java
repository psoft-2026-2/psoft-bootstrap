package atv7;

public class ProdutoEvent {

    private final String link;
    private final String codigo;

    public ProdutoEvent(String link, String codigo) {
        this.link = link;
        this.codigo = codigo;
    }

    public String getLink() {
        return link;
    }

    public String getCodigo() {
        return codigo;
    }
}

