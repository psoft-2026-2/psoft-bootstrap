import java.util.LinkedHashMap;
import java.util.Map;

public class AgenteLogistica implements ObserverDisponivel {

    private static final double TARIFA_PADRAO = 40.0;
    private static final double PERCENTUAL_DO_PRECO = 0.02;

    private final Map<String, Double> tarifasPorRegiao = new LinkedHashMap<>();

    public AgenteLogistica() {
        tarifasPorRegiao.put("Nordeste", 15.0);
        tarifasPorRegiao.put("Norte", 35.0);
        tarifasPorRegiao.put("Centro-Oeste", 30.0);
        tarifasPorRegiao.put("Sudeste", 25.0);
        tarifasPorRegiao.put("Sul", 28.0);
    }

    // Quando o produto fica disponível, calcula o frete para cada região e indica a melhor opção.
    @Override
    public String notificaDisponivel(Produto produto) {
        StringBuilder fretes = new StringBuilder();
        String melhorRegiao = null;
        double menorFrete = Double.MAX_VALUE;
        for (String regiao : tarifasPorRegiao.keySet()) {
            double frete = calcularFrete(produto, regiao);
            fretes.append(String.format("%n    - %s: R$ %.2f", regiao, frete));
            if (frete < menorFrete) {
                menorFrete = frete;
                melhorRegiao = regiao;
            }
        }
        return "[Agente de logística] \"" + produto.getNome() + "\" disponível. Frete por região:" + fretes
                + String.format("%n    Melhor opção de entrega: %s (R$ %.2f)", melhorRegiao, menorFrete);
    }

    // O endereço é interpretado como a região de entrega; 
    public double calcularFrete(Produto produto, String endereco) {
        double tarifa = TARIFA_PADRAO;
        if (endereco != null) {
            for (Map.Entry<String, Double> regiao : tarifasPorRegiao.entrySet()) {
                if (regiao.getKey().equalsIgnoreCase(endereco.trim())) {
                    tarifa = regiao.getValue();
                    break;
                }
            }
        }
        return tarifa + produto.getPreco() * PERCENTUAL_DO_PRECO;
    }
}