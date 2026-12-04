public class ProdutoEvent {
    private String codigoPromocao;
    private String link;

    public ProdutoEvent(String codigoPromocao, String link) {
        this.codigoPromocao = codigoPromocao;
        this.link = link;
    }

    public String getCodigoPromocao() {
        return codigoPromocao;
    }

    public String getLink() {
        return link;
    }
}
