package atv7;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/** Ao saber que um produto ficou disponível, calcula a melhor entrega para cada região. */
public class AgenteDeLogistica extends ProdutoAdapter {

    /** Multiplicador do frete por região (quanto mais distante, maior). */
    private final Map<String, Double> fatorPorRegiao = new LinkedHashMap<>();
    private final Map<ProdutoSource, Map<String, String>> melhorEntrega = new HashMap<>();

    public AgenteDeLogistica() {
        fatorPorRegiao.put("Nordeste", 1.0);
        fatorPorRegiao.put("Sudeste", 1.3);
        fatorPorRegiao.put("Norte", 1.8);
    }

    @Override
    public void produtoDisponivel(ProdutoEvent evento) {
        ProdutoSource produto = evento.getProduto();
        melhorEntrega.put(produto, calcularMelhorEntrega(produto));
        System.out.println("[Logística] Entrega calculada para " + produto.getNome()
                + ": " + melhorEntrega.get(produto));
    }

    private Map<String, String> calcularMelhorEntrega(ProdutoSource produto) {
        Map<String, String> opcoes = new LinkedHashMap<>();
        for (Map.Entry<String, Double> regiao : fatorPorRegiao.entrySet()) {
            double custo = produto.getFrete() * regiao.getValue();
            String modalidade = regiao.getValue() <= 1.3 ? "Expressa" : "Econômica";
            opcoes.put(regiao.getKey(), String.format("%s R$ %.2f", modalidade, custo));
        }
        return opcoes;
    }

    public Map<String, String> getMelhorEntrega(ProdutoSource produto) {
        return Collections.unmodifiableMap(melhorEntrega.getOrDefault(produto, Map.of()));
    }
}
