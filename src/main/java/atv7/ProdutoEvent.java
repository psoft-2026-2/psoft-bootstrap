package atv7;

/**
 * Evento criado pelo Produto e passado aos listeners com os dados do produto.
 */
public class ProdutoEvent {
    private String nome;
    private String link;
    private String codigoPromocional;

    public ProdutoEvent(String nome, String link, String codigoPromocional) {
        this.nome = nome;
        this.link = link;
        this.codigoPromocional = codigoPromocional;
    }

    public String getNome() {
        return nome;
    }

    public String getLink() {
        return link;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }
}
