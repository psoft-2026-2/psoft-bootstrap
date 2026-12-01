import java.math.BigDecimal;
import java.util.Objects;

public class Produto implements ItensVenda {
    private String nome;
    private String descricao;
    private BigDecimal preco;

    public Produto(String nome, String descricao, BigDecimal preco) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public BigDecimal getPreco() {
        return preco;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Produto)) return false;
        Produto other = (Produto) obj;
        return Objects.equals(nome, other.nome)
                && Objects.equals(descricao, other.descricao)
                && (preco == null ? other.preco == null : other.preco != null && preco.compareTo(other.preco) == 0);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, descricao, preco == null ? null : preco.stripTrailingZeros());
    }
}
