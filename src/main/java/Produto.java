import java.math.BigDecimal;
import java.util.List;

public interface Produto {

    String getNome();

    String getDescricao();

    BigDecimal getPreco();

    default List<Produto> consultarComposicao() {
        return List.of();
    }
}
