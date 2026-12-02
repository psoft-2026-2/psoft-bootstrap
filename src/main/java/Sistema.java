import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Sistema {

    private List<Produto> produtos;

    private AgenteLogistica agenteLogistica;
    private AgenteRecomendacao agenteRecomendacao;

    public Sistema(AgenteLogistica agenteLogistica,
                   AgenteRecomendacao agenteRecomendacao) {
        this.produtos = new ArrayList<>();
        this.agenteLogistica = agenteLogistica;
        this.agenteRecomendacao = agenteRecomendacao;
    }

    public void addProduto(Produto p) {
        if (!produtos.contains(p)) {

            produtos.add(p);

            p.addObservador(agenteLogistica);
            p.addObservador(agenteRecomendacao);
        }
    }

    public void removerProduto(Produto p) {
        if (produtos.remove(p)) {
            p.removerObservador(agenteLogistica);
            p.removerObservador(agenteRecomendacao);
        }
    }

    public List<Produto> buscarProdutos(String nome) {
        List<Produto> encontrados = new ArrayList<>();

        for (Produto p : produtos) {

            if (p.getNome().toLowerCase()
                    .contains(nome.toLowerCase())) {

                encontrados.add(p);
            }
        }

        encontrados.sort(
                Comparator.comparingDouble(Produto::getPreco)
        );

        return encontrados;
    }
}
