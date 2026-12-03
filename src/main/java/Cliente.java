import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Cliente {
    
    private List<ProdutoSource> produtos;
    private AgenteLogistica agenteLogistica;
    private AgenteRecomendacao agenteRecomendacao;

    public Cliente(AgenteLogistica agenteLogistica, AgenteRecomendacao agenteRecomendacao) {
        this.produtos = new ArrayList<>();
        this.agenteLogistica = agenteLogistica;
        this.agenteRecomendacao = agenteRecomendacao;
    }

    public void adicionarProduto(ProdutoSource prod) {
        if (!produtos.contains(prod)) {
            
            produtos.add(prod);
            
            prod.adicionarListener(agenteLogistica);
            prod.adicionarListener(agenteRecomendacao);
        }
    }

    public void removerProduto(ProdutoSource prod) {
        if (produtos.remove(prod)) {
            prod.removerListener(agenteLogistica);
            prod.removerListener(agenteRecomendacao);
        }
    }

    public List<ProdutoSource> buscarProdutos(String nome) {
        List<ProdutoSource> existentes = new ArrayList<>();

        for (ProdutoSource p : produtos) {
            if (p.getNome().toLowerCase()
                    .contains(nome.toLowerCase())) {
                existentes.add(p);
            }
        }

        existentes.sort(Comparator.comparingDouble(ProdutoSource::getPreco));

        return existentes;
    }

}
