package alertas;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Concrete Observer: notificado quando um produto passa a estar disponível,
 * calcula a melhor opção de entrega para cada região.
 */
public class AgenteLogistica implements ObservadorDisponibilidade {
    private final List<String> regioes;
    private final Map<String, String> melhoresEntregas = new HashMap<>();

    public AgenteLogistica(List<String> regioes) {
        this.regioes = List.copyOf(regioes);
    }

    @Override
    public void produtoDisponivel(Produto p) {
        for (String regiao : regioes) {
            String opcao = calcularMelhorEntrega(p, regiao);
            melhoresEntregas.put(p.getNome() + "@" + regiao, opcao);
            System.out.println("[Logística] " + p.getNome() + " -> " + regiao + ": " + opcao);
        }
    }

    // Regra simplificada apenas para demonstração.
    private String calcularMelhorEntrega(Produto p, String regiao) {
        return regiao.equalsIgnoreCase("Nordeste") ? "Entrega expressa (2 dias)" : "Entrega padrão (5 dias)";
    }

    public String getMelhorEntrega(Produto p, String regiao) {
        return melhoresEntregas.get(p.getNome() + "@" + regiao);
    }
}
