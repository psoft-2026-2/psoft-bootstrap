
package atividade7;

public class ProdutoEvento {

    private Produto produto;
    private String link;
    private String codigoPromocional;

    public ProdutoEvento(Produto produto, String link, String codigo) {
        this.produto = produto;
        this.link = link;
        this.codigoPromocional = codigo;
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
