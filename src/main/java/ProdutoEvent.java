public class ProdutoEvent {
    private Produto produto;
    private String cupomPromocao;

    public ProdutoEvent(Produto produto, String cupomPromocao) {
        this.produto = produto;
        this.cupomPromocao = cupomPromocao;
    }

    public ProdutoEvent(Produto produto) {
        this.produto = produto;
    }

    public Produto getProduto() {
        return this.produto;
    }

    public String getCupomPromocao() {
        return this.cupomPromocao;
    }
}
