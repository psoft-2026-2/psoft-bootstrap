/**
 * Evento disparado pelo Produto para seus listeners
 * Carrega o link de acesso, o codigo promocional (quando houver) e o produto
 */
public class ProdutoEvent {

    private String link;
    private String codigo;
    private Produto produto;

    public ProdutoEvent(Produto produto, String link, String codigo) {
        this.produto = produto;
        this.link = link;
        this.codigo = codigo;
    }

    public String getLink() {
        return this.link;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public Produto getProduto() {
        return this.produto;
    }
}