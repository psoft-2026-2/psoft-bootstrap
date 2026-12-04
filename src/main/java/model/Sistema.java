import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Sistema {

    private final Map<String, Produto> produtos;
    private final AgenteLogistica agenteLogistica;
    private final AgenteRecomendacao agenteRecomendacao;

    public Sistema() {
        this.produtos = new HashMap<>();
        this.agenteLogistica = new AgenteLogistica();
        this.agenteRecomendacao = new AgenteRecomendacao();
    }


    public void adicionaProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto é obrigatório.");
        }
        if (produtos.containsKey(produto.getNome())) {
            throw new IllegalArgumentException("Já existe um produto com o nome \"" + produto.getNome() + "\".");
        }
        produtos.put(produto.getNome(), produto);
        produto.adicionaObserverDisponivel(agenteLogistica);
        produto.adicionaObserverPromo(agenteRecomendacao);
    }

    public void removeProduto(Produto produto) {
        if (produto != null && produtos.remove(produto.getNome(), produto)) {
            produto.removeObserverDisponivel(agenteLogistica);
            produto.removeObserverPromo(agenteRecomendacao);
        }
    }

    public Produto getProduto(String nome) {
        Produto produto = produtos.get(nome);
        if (produto == null) {
            throw new IllegalArgumentException("Produto não encontrado: " + nome);
        }
        return produto;
    }

    public Collection<Produto> getProdutos() {
        return Map.copyOf(produtos).values();
    }

    public AgenteLogistica getAgenteLogistica() {
        return agenteLogistica;
    }

    public AgenteRecomendacao getAgenteRecomendacao() {
        return agenteRecomendacao;
    }
}
