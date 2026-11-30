import java.util.List;

public class ConsultaPrecoProduto implements Consulta {

    private Produto produto;

    public ConsultaPrecoProduto(Produto produto) {
        this.produto = produto;
    }

    @Override
    public double preco() {
        return produto.getPreco();
    }

    @Override
    public List<Produto> composicao() {
        return produto.consultaComposicao();
    }
}
