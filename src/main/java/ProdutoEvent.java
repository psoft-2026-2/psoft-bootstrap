import java.util.Objects;

public class ProdutoEvent {
    private final Produto produto;
    private final String link;
    private final String codigoPromocional;
    private final String regiao;

    public ProdutoEvent(Produto produto, String link, String codigoPromocional, String regiao) {
        this.produto = Objects.requireNonNull(produto, "Produto do evento nao pode ser nulo");
        this.link = validarTexto(link, "Link do evento nao pode ser nulo ou vazio");
        this.codigoPromocional = validarOpcional(codigoPromocional,
                "Codigo promocional do evento nao pode ser vazio");
        this.regiao = validarOpcional(regiao, "Regiao do evento nao pode ser vazia");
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

    public String getRegiao() {
        return regiao;
    }

    private static String validarTexto(String valor, String mensagem) {
        Objects.requireNonNull(valor, mensagem);
        if (valor.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
        return valor;
    }

    private static String validarOpcional(String valor, String mensagem) {
        if (valor == null) {
            return null;
        }
        if (valor.isBlank()) {
            throw new IllegalArgumentException(mensagem);
        }
        return valor;
    }
}
