package atividade7;

public class ProdutoEvent {

    private final Produto produto;
    private final TipoEvento tipo;
    private final String codigo;

    public ProdutoEvent(Produto produto, TipoEvento tipo, String codigo) {
        this.produto = produto;
        this.tipo = tipo;
        this.codigo = codigo;
    }

    public Produto getProduto() {
        return produto;
    }

    public TipoEvento getTipo() {
        return tipo;
    }

    public String getCodigo() {
        return codigo;
    }

    @Override
    public String toString() {
        return "ProdutoEvent{tipo=" + tipo + ", produto=" + produto.getNome() + ", codigo=" + codigo + "}";
    }
}
