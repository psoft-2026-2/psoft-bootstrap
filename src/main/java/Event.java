public class Event {
    private final Produto produto;
    private String codigo;
    private final EnumEvent tipo;

    public Event(EnumEvent tipo, Produto produto, String codigo) {
        this.tipo = tipo;
        this.produto = produto;
        this.codigo = codigo;
    }

    public Event(EnumEvent tipo, Produto produto) {
        this.tipo = tipo;
        this.produto = produto;
        this.codigo = null;
    }

    public String getLink() {
        return produto.getLink();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public EnumEvent getTipo() {
        return tipo;
    }

    public Produto getProduto() {
        return produto;
    }
}