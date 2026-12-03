package atv7;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class AgenteLogistica extends ProdutoAdapter {

    private final List<String> regioes;
    private final Map<Produto, Map<String, String>> opcoesDeEntrega = new LinkedHashMap<>();

    public AgenteLogistica(List<String> regioes) {
        this.regioes = List.copyOf(regioes);
    }

    @Override
    public void produtoDisponivel(ProdutoEvent e) {
        Produto produto = e.getFonte();
        Map<String, String> melhores = new LinkedHashMap<>();
        for (String regiao : regioes) {
            melhores.put(regiao, calcularMelhorEntrega(produto, regiao));
        }
        opcoesDeEntrega.put(produto, melhores);
        System.out.println("[Logística] Melhores entregas para " + produto.getNome() + ": " + melhores);
    }

    private String calcularMelhorEntrega(Produto produto, String regiao) {
        return switch (regiao) {
            case "Nordeste" -> "Transportadora local (2 dias)";
            case "Sudeste", "Sul" -> "Correios SEDEX (4 dias)";
            default -> "Correios PAC (8 dias)";
        };
    }

    public Map<String, String> getOpcoesDeEntrega(Produto produto) {
        return opcoesDeEntrega.getOrDefault(produto, Map.of());
    }
}
