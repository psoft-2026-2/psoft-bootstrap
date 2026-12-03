public class InformacoesEvento {
    private final Produto produto;
    private final String link;
    private final String codigoPromocional;

    public InformacoesEvento(Produto produto) {
        this.produto = produto;
        this.link = produto.getLink();
        this.codigoPromocional = produto.getCodigoPromocional();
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
