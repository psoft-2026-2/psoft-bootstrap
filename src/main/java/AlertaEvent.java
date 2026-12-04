public class AlertaEvent {
    private final String link;
    private final String codigo;
    private final Produto produto;

    public AlertaEvent(String link, String codigo, Produto produto) {
        this.link = link;
        this.codigo = codigo;
        this.produto = produto;
    }

    public String getLink() { return link; }
    public String getCodigo() { return codigo; }
    public Produto getProduto() { return produto; }
}
