import java.math.BigDecimal;
import java.util.Objects;

public final class ProdutoIndividual implements Produto {

    private final String nome;
    private final String descricao;
    private final BigDecimal preco;

    public ProdutoIndividual(String nome, String descricao, BigDecimal preco) {
        this.nome = Objects.requireNonNull(nome, "nome");
        this.descricao = Objects.requireNonNull(descricao, "descricao");
        this.preco = Objects.requireNonNull(preco, "preco");
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    @Override
    public BigDecimal getPreco() {
        return preco;
    }
}
