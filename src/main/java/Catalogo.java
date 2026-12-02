import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Catalogo {

    private final List<Produto> produtos = new ArrayList<>();

    public void adicionar(Produto produto) {
        produtos.add(Objects.requireNonNull(produto, "produto"));
    }

    public List<Produto> consultarProdutos() {
        return List.copyOf(produtos);
    }

    public BigDecimal consultarPreco(Produto produto) {
        return Objects.requireNonNull(produto, "produto").getPreco();
    }
}
