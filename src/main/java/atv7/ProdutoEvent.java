package atv7;

public class ProdutoEvent {

    private final String link;
    private final String cupom;

    public ProdutoEvent(String link, String cupom) {
        this.link = link;
        this.cupom = cupom;
    }

    public String getLink() { return link; }

    public String getCupom() { return cupom; }
}
