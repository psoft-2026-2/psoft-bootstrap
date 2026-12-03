import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AgenteLogistica extends ProdutoAdapter {

    private final List<String> regioes;
    private final Map<String, Map<String, String>> melhoresOpcoesPorProduto;

    public AgenteLogistica(List<String> regioes) {
        this.regioes = List.copyOf(regioes);
        this.melhoresOpcoesPorProduto = new HashMap<>();
    }

    public AgenteLogistica() {
        this(List.of("Norte", "Nordeste", "Centro-Oeste", "Sudeste", "Sul"));
    }

    @Override
    public void produtoDisponivel(ProdutoEvent event) {
        Produto produto = event.getProduto();
        Map<String, String> opcoesPorRegiao = new LinkedHashMap<>();
        for (String regiao : regioes) {
            String melhorOpcao = String.format(
                    "Melhor frete para %s: Entrega Expressa - R$ %.2f",
                    regiao,
                    calcularFreteEstimado(regiao, produto.getPreco()));
            opcoesPorRegiao.put(regiao, melhorOpcao);
        }
        melhoresOpcoesPorProduto.put(produto.getId(), opcoesPorRegiao);
    }

    private double calcularFreteEstimado(String regiao, double precoProduto) {
        if (precoProduto >= 300.0) {
            return 0.0;
        }
        return switch (regiao) {
            case "Sudeste", "Sul" -> 15.0;
            case "Centro-Oeste", "Nordeste" -> 25.0;
            default -> 35.0;
        };
    }

    public Map<String, String> consultarMelhoresOpcoes(String idProduto) {
        Map<String, String> opcoes = melhoresOpcoesPorProduto.get(idProduto);
        if (opcoes == null) {
            return new HashMap<>();
        }
        return opcoes;
    }
}
