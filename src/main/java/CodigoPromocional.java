public class CodigoPromocional {
    private Produto produto;
    private double desconto;

    public CodigoPromocional(Produto produto, double desconto) {
        this.produto = produto;
        this.desconto = desconto;
    }

    public Produto getProduto() {
        return produto;
    }

    public double getDesconto() {
        return desconto;
    }

    @Override
    public String toString() {
        return "CodigoPromocional{" +
                "produto=" + (produto != null ? produto.getNome() : "null") +
                ", desconto=" + desconto +
                '}';
    }
}
