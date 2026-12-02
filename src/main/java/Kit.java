import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Kit implements Produto {

    private final String nome;
    private final String descricao;
    private final List<Produto> produtos = new ArrayList<>();

    public Kit(String nome, String descricao) {
        this.nome = Objects.requireNonNull(nome, "nome");
        this.descricao = Objects.requireNonNull(descricao, "descricao");
    }

    public void adicionar(Produto produto) {
        Objects.requireNonNull(produto, "produto");
        if (contem(produto, this)) {
            throw new IllegalArgumentException("O produto criaria um ciclo na composição do kit.");
        }

        produtos.add(produto);
    }

    public boolean remover(Produto produto) {
        return produtos.remove(produto);
    }

    @Override
    public List<Produto> consultarComposicao() {
        return List.copyOf(produtos);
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
        BigDecimal total = BigDecimal.ZERO;
        for (Produto produto : produtos) {
            total = total.add(produto.getPreco());
        }
        return total;
    }

    private static boolean contem(Produto raiz, Produto procurado) {
        if (raiz == procurado) {
            return true;
        }
        return raiz.consultarComposicao().stream()
                .anyMatch(componente -> contem(componente, procurado));
    }
}
